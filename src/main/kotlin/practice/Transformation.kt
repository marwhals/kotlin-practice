package practice

import java.io.IOException

/**
 * 1) Create an interface Transformation with a single "process" method taking an Image and returning another Image
 * 2) Create 3 subclasses of Transformation
 *  - Crop - x,y,w,h as constructor args
 *  - Blend - foregroundImagee, blendMode as constructor args
 *  - Noop - does nothing
 *  - stub the process method e.g. printing something
 *  3) Add a 'parse' method in the Transformation companion taking a String and returning a Transformation instance
 *      - parse("crop 0 10 100 200") -> Crop(0,10,100,200)
 *      - parse("blend paris.jpg transparency")
 *      - parse("master yoda") -> Noop
 *
 *  hints
 *  - string.split(" ") -> array of strings (words)
 *  - string.toInt() -> convert a String to a number
 *  - BlendMode.parse()
 *  4) Application main method
 */

interface Transformation {
    fun process(image: Image): Image

    companion object {
        fun parse(string: String): Transformation {
            val words = string.split(" ")
            val command = words[0]
            return when (command) {
                "crop" -> try {
                    Crop(words[1].toInt(), words[2].toInt(), words[3].toInt(), words[4].toInt())
                } catch (e: Exception) {
                    println("Invalid crop format. Usage: 'crop [X] [Y] [w] [h]")
                    Noop
                }

                "blend" ->
                    try {
                        Blend(Image.loadResource(words[1]), BlendMode.parse(words[2]))
                    } catch (e: IOException) {
                        println("Invalid image.")
                        Noop
                    } catch (e: Exception) {
                        println("Invalid blend format. Usage: 'blend [path] [mode]'")
                        Noop
                    }

                else -> Noop
            }
        }
    }


}

class Crop(val x: Int, val y: Int, val w: Int, val h: Int) : Transformation {
    override fun process(image: Image): Image {
        // TODO - actually crop the image
        println("Cropping the image at some coordinates")
        return image
    }
}

class Blend(val foregroundImage: Image, val mode: BlendMode) : Transformation {
    override fun process(backgroundImage: Image): Image {
        println("Blending 2 images")
        return backgroundImage
    }
}

object Noop : Transformation {
    override fun process(image: Image): Image = image
}