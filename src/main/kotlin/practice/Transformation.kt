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
 *  Useful:
 *  - string.split(" ") -> array of strings (words)
 *  - string.toInt() -> convert a String to a number
 *  - BlendMode.parse()
 *  4) Application main method
 *  5) Parse transformations in the main app
 *  6) Implement the transformations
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
    override fun process(image: Image): Image =
        //Look into using Elvis operator
        try {
            image.crop(x, y, w, h)!! // can crash due to Index out of bounds
        } catch (e: Exception) {
            println("Error: coordinates are out of bounds. Bounds: ${image.width} x ${image.height}")
            image
        }
}


/** Requirements
    1. make sure that the images have the exact same dimensions
    2. create a black image from those dimensions
    3. for every pixel in fgImage with every _corresponding_ pixel in bgImage,
        use the blendMode to combine the colors
        write that pixel in those coordinates in the result image
    4. return the image
 */

class Blend(val foregroundImage: Image, val mode: BlendMode) : Transformation {
    override fun process(backgroundImage: Image): Image {
        // 1 - Dimension check
        if (foregroundImage.width != backgroundImage.width || foregroundImage.height != backgroundImage.height) {
            println("Error: images don't have the same sizes: ${foregroundImage.width} x ${foregroundImage.height} vs  ${backgroundImage.width} x ${backgroundImage.height} ")
            return backgroundImage
        }

        val width = foregroundImage.width
        val height = foregroundImage.width
        // 2 - Create the black image
        val result = Image.black(width, height)
        // 3 - combine colors pixel by pixel and write to corresponding resulting image
        for (x in 0 ..< width)
            for (y in 0 ..< height)
                result.setColor(
                    x,
                    y,
                    mode.combine(
                        foregroundImage.getColor(x,y),
                        backgroundImage.getColor(x,y)
                    )
                )
        // 4 - return the resulting image
        return result

    }
}

object Noop : Transformation {
    override fun process(image: Image): Image = image
}