package practice

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

/**
 *
 * Requirements
 * - Manipulate images
 * - 24 bit integer / Int
 * 00000000-rrrrrrrr-gggggggg-bbbbbbbb
 *
 * Define a color class that takes 3 integers as arguments
 * - red
 * - green
 * - blue
 *
 * Make sure that the properties of the color (R,G,B) are always between 0 and 255
 * Add a method toInt() that returns a single integer with the representation
 * - 00000000rrrrrrrrggggggggbbbbbbbb
 * - Use Shift Left, Shift Right, AND, OR, and XOR
 *
 * Add a draw method draw(width, height, path) that draws an image of width x height, all with the same color
 */


class Color(red: Int, green: Int, blue: Int) {
    val red: Int = clampColor(red)
    val green: Int = clampColor(red)
    val blue: Int = clampColor(red)

    fun toInt(): Int = (red shl 16) or (green shl 8) or blue

    fun draw(width: Int, height: Int, path: String) {
        val pixelInt = toInt()
        val image = BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)
        val pixels = IntArray(width * height) { pixelInt }
        image.setRGB(0, 0, width, height, pixels, 0, width)
        ImageIO.write(image, "JPG", File(path))
    }

    fun clampColor(v: Int) =
        if (v <= 0) 0
        else if (v >= 255) 255
        else v

    operator fun plus(other: Color): Color =
        Color(
            clampColor(red + other.red),
            clampColor(green + other.green),
            clampColor(blue + other.blue)
        )

    /**
     * IDE generated
     */
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Color

        if (red != other.red) return false
        if (green != other.green) return false
        if (blue != other.blue) return false

        return true
    }

    /**
     * IDE generated
     */
    override fun hashCode(): Int {
        var result = red
        result = 31 * result + green
        result = 31 * result + blue
        return result
    }


    companion object {
        val BLACK = Color(0, 0, 0)
        val RED = Color(255, 0, 0)
        val GREEN = Color(0, 255, 0)
        val BLUE = Color(0, 0, 255)
        val GRAY = Color(128, 128, 128)

        fun fromHex(arg: Int): Color {
            val red = (arg and 0xFF0000) shr 16
            val green = (arg and 0xFF00) shr 8
            val blue = arg and 0xFF
            return Color(red, green, blue)
        }
    }

}

fun main() {
//    val shape: Color = Color(123, 433, 12)
//    shape.draw(13, 54, "src/main/resources/shape.jpg")
    Color.BLUE.draw(1000, 560, "src/main/resources/blue.jpg")
}