fun main() {
    println("Hello World")
    println("New Game Start!!!")
    println("\u001B[31m${showMonster(MonsterType.Slime)}\u001B[0m")
    print("What your name? : ")
    val rText = readLine()
    println("hello $rText")
}

enum class MonsterType{
    Slime
}

fun showMonster(monsterType: MonsterType): String{
    when(monsterType){
        MonsterType.Slime -> return """
    ___^___
 ／  ●   ●  ＼
|      ∪     |
 ＼＿＿＿＿＿／
    """.trimIndent()
    }
}
