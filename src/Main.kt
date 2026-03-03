fun main() {

    println("Digite a conta (ex: 5 + 7): ")
    val op = readln().replace(" ", "")

    if(op.contains("+")){
        val soma = op.split("+")
        println(soma[0].toInt() + soma[1].toInt())
    }else if (op.contains("-")){
        val soma = op.split("-")
        println(soma[0].toInt() - soma[1].toInt())
    }else if (op.contains("*")){
        val soma = op.split("*")
        println(soma[0].toInt() * soma[1].toInt())
    }else if(op.contains("/")){
        val soma = op.split("/")
        println(soma[0].toInt() / soma[1].toInt())
    }

}