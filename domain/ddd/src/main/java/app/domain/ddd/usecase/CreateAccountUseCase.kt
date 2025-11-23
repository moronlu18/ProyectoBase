package app.domain.ddd.usecase

import app.domain.ddd.model.Account
import app.domain.ddd.repository.AccountRepository
import java.util.UUID


/**
 * Caso de uso: creación de una nueva cuenta en el dominio.
 *
 * Este caso de uso encapsula la lógica de negocio necesaria para registrar una cuenta,
 * asegurando que se cumplen las reglas del dominio antes de delegar la persistencia al
 * repositorio correspondiente.
 *
 * Reglas de negocio aplicadas:
 * - El nombre no puede estar vacío.
 * - El email debe contener el carácter '@'.
 * - Se genera un identificador único en el dominio para la nueva cuenta.
 *
 * Este caso de uso pertenece a la capa de dominio porque representa una
 * operación significativa del negocio y solo depende de la interfaz
 * [AccountRepository], nunca de implementaciones concretas ni detalles técnicos.
 *
 * @property repository Repositorio de cuentas que abstrae la persistencia.
 */

class CreateAccountUseCase(
    private val repository: AccountRepository
) {

    suspend operator fun invoke(name: String, email: String): Account {
        require(name.isNotBlank()) { "El nombre no puede estar vacío" }
        require(email.contains("@")) { "Email inválido" }

        val account = Account(
            id = UUID.randomUUID().toString(),
            name = name,
            email = email
        )

        repository.save(account)

        return account
    }
}

