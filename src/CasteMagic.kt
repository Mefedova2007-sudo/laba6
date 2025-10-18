import magic.Spell

fun main() {
    val fireWall = Spell(
        name = "Огненная Стена",
        width = 5,
        height = 3,
        symbol = "\uD83D\uDD25"
    )
    fireWall.cast()

    val iceSheet = Spell(
        name = "Ледяной щит",
        size = 4,
        symbol = "\u2744\uFE0F"
    )
    iceSheet.cast()

    val spell = Spell()
    spell.cast()

    println("Площадь огненной стены: ${fireWall.area()}")
    println("Площадь ледяного щита: ${iceSheet.area()}")
    println("Площадь пустого заклинания: ${spell.area()}")

    println(fireWall.description())
    println(iceSheet.description())
}