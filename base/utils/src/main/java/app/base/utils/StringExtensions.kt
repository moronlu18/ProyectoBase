package app.base.utils

/**
 * Extensión para `String.Companion` que devuelve una cadena vacía.
 *
 * Permite acceder a una cadena vacía de manera más legible y elegante usando `String.Empty` en lugar de `""`.
 */
val String.Companion.Empty: String
    get() = ""

/**
 * Verifica si una cadena contiene caracteres especiales.
 *
 * Se considera un carácter especial cualquier símbolo que no sea una letra (a-z, A-Z) o un número (0-9).
 *
 * @return `true` si la cadena contiene caracteres especiales, `false` si solo tiene letras y números.
 */
fun String.containsSpecialCharacters(): Boolean {
    val regex = Regex("[^a-zA-Z0-9]")
    return regex.matches(this)
}
