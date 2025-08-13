fun main() {
    print("Quantos cigarros você fuma por dia? ")
    val cigarrosPorDia = readLine()?.toIntOrNull()
    if (cigarrosPorDia == null || cigarrosPorDia < 0) {
        println("Valor inválido para quantidade de cigarros")
        return
    }

    print("Há quantos anos você fuma? ")
    val anosFumando = readLine()?.toIntOrNull()
    if (anosFumando == null || anosFumando < 0) {
        println("Valor inválido para anos fumando")
        return
    }

    val totalCigarros = cigarrosPorDia * anosFumando * 365
    val minutosPerdidos = totalCigarros * 10
    val diasPerdidos = minutosPerdidos / 1440

    println("\nVocê fumou um total de $totalCigarros cigarros")
    println("Você perdeu aproximadamente $diasPerdidos dias de vida devido ao fumo")
}
