package app.domain.ddd.model

/**
 * Entidad de dominio que representa una cuenta de usuario.
 * No contiene anotaciones de infraestructura (Room, JSON, etc.),
 * ya que forma parte del núcleo del dominio.
 */
data class Account(
    val id: String,
    val name: String,
    val email: String
)
