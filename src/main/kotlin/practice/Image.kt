package practice

import java.awt.Graphics
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

/**
 * Requirements
 * - Crop a picture
 * - Needs coordinates: x,y, width and height
 */

class Image(private val bufferedImage: BufferedImage) {
    val width = bufferedImage.width
    val height = bufferedImage.height

    fun getColor(x: Int, y: Int): Color =
        Color.fromHex(bufferedImage.getRGB(x, y))

    fun setColor(x: Int, y: Int, color: Color) =
        bufferedImage.setRGB(x, y, color.toInt())

    fun save(path: String) =
        ImageIO.write(bufferedImage, "JPG", File(path))

    fun saveResource(path: String) =
        save("src/main/resources/$path")

    /**
     * Requirements
     * - Check dimensions - return null if any dimension is invalid
     * - Create a black image of width x height
     * - Iterate through coordinates x .. < x + w, y < .. < y + h
     *  - Use buffImage.getRGB to get a pixel from the original image
     *  - Use resultImage.buffImage.setRGB to set a pixel in the result
     *  - Calculate the coordinates
     * - Return the resulting image
     */

    fun crop(x: Int, y: Int, w: Int, h: Int): Image? {
        // Dimension checks
        if (x < 0 || x >= width || y < 0 || y >= height) return null
        if (w < 0 || x + w >= width || h < 0 || x + h >= height) return null

        val result = Image.black(w, h)
        for (i in x..<(x + w))
            for (j in y..<(y + h)) {
                val originalPixel = bufferedImage.getRGB(i, j)
                result.bufferedImage.setRGB(i - x, j - y, originalPixel)
            }
        return result
    }

    fun draw(g: Graphics) {
        g.drawImage(bufferedImage, 0, 0, null)
    }

    fun window(xCentre: Int, yCentre: Int, width: Int, height: Int): Window {
        val offsetX = (width - 1) / 2
        val offsetY = (height - 1) / 2

        val horizontalCoordinates = ((xCentre - offsetX) .. (xCentre + offsetX))
            .map { x ->
                if (x <= 0) 0
                else if (x >= this.width) this.width - 1
                else x
            }

        val verticalCoordinates = ((yCentre - offsetY) .. (yCentre + offsetY))
            .map { y ->
                if (y <= 0) 0
                else if (y >= this.height) this.height - 1
                else y
            }

        val colors = verticalCoordinates
            .flatMap { y ->
                horizontalCoordinates.map { x -> getColor(x,y) }
            }

        return Window(width, height, colors)
    }

    companion object {
        fun black(width: Int, height: Int): Image {
            val buffImage = BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)
            val pixels = IntArray(width * height) { 0 }
            buffImage.setRGB(0, 0, width, height, pixels, 0, width)
            return Image(buffImage)
        }

        fun fromColors(width: Int, height: Int, colors: List<Color>): Image {
            val bufferedImage = BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)
            val pixels = colors
                .map { color -> color.toInt() }
                .toIntArray()
            bufferedImage.setRGB(0,0, width, height, pixels, 0, width)
            return Image(bufferedImage)
        }

        fun load(path: String) =
            Image(ImageIO.read(File(path)))

        fun loadResource(path: String) =
            load("src/main/resources/$path")

    }
}

object ImagePlayground {
    @JvmStatic
    fun main(args: Array<String>) {
        Image.loadResource("").crop(640, 400, 640, 400)?.saveResource("cropped.jpg")
    }
}