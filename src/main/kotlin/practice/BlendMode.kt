package practice

interface BlendMode {

    fun combine(foreGround: Color, backGround: Color): Color

    companion object {
        fun parse(string: String): BlendMode = when(string) {
            "transparency" -> Transparency(0.5)
            "multiply" -> Multiply
            "screen" -> Screen
            else -> NoBlend
        }
    }

}

class Transparency(factor: Double) : BlendMode {
    val factor: Double =
        if (factor <= 0.0) 0.0
        else if (factor >= 1.0) 1.0
        else factor


    override fun combine(foreGround: Color, backGround: Color): Color =
        Color(
            (foreGround.red * factor + backGround.red * (1 - factor)).toInt(),
            (foreGround.green * factor + backGround.green * (1 - factor)).toInt(),
            (foreGround.blue * factor + backGround.blue * (1 - factor)).toInt()
        )

}

object Multiply : BlendMode { // Don't need multiple instances of this
    override fun combine(foreGround: Color, backGround: Color): Color =
        Color(
            (foreGround.red + backGround.red / 255.0).toInt(),
            (foreGround.green + backGround.green / 255.0).toInt(),
            (foreGround.blue + backGround.blue / 255.0).toInt()
        )
}

object Screen : BlendMode {
    override fun combine(foreGround: Color, backGround: Color): Color =
        Color(
            (255 - (255 - foreGround.red) + (255 - backGround.red) / 255.0).toInt(),
            (255 - (255 - foreGround.green) + (255 - backGround.green) / 255.0).toInt(),
            (255 - (255 - foreGround.blue) + (255 - backGround.blue) / 255.0).toInt()
        )
}

object NoBlend : BlendMode {
    override fun combine(foreGround: Color, backGround: Color): Color = foreGround
}

object BlendPlayground {
    @JvmStatic
    fun main(args: Array<String>) {
        Transparency(0.5).combine(Color.RED, Color.BLUE).draw(100, 100, "src/main/resources/darkmagenta.jpg")
        Multiply.combine(Color.RED, Color.GRAY).draw(100, 100, "src/main/resources/darkred.jpg")
        Multiply.combine(Color.RED, Color.BLUE).draw(100, 100, "src/main/resources/black.jpg")
        Screen.combine(Color.RED, Color.GRAY).draw(100,100, "src/main/resources/lightred.jpg")
        BlendMode.parse("screen").combine(Color.RED, Color.GRAY).draw(100,100, "src/main/resources/lightred2.jpg")

    }
}