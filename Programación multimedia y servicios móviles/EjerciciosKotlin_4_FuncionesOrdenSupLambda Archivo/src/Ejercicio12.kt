fun formatearTexto(texto: String, formato: (String) -> String): String {
    return formato(texto)
}

fun main() {
    val r1 = formatearTexto("hola") { it.uppercase() + "!" }
    val r2 = formatearTexto("mi archivo") { it.replace("", "_") }
    val r3 = formatearTexto("Kotlin") { it.take(3) }
    println("$r1 - $r2 - $r3")
}