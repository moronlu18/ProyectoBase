package app.infrastructure.database.mapper

import app.domain.ddd.model.Account
import app.infrastructure.database.entity.AccountEntity


/**
 * Mapper para convertir entre:
 * - AccountEntity (infraestructura / Room)
 * - Account (dominio)
 */
object AccountMapper {

    // Entity → Domain
    fun toDomain(entity: AccountEntity): Account {
        return Account(
            id = entity.id,
            name = entity.name,
            email = entity.email
        )
    }

    // Domain → Entity
    fun toEntity(account: Account): AccountEntity {
        return AccountEntity(
            id = account.id,
            name = account.name,
            email = account.email
        )
    }
}
