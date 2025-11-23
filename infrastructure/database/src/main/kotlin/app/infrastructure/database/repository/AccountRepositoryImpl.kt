package app.infrastructure.database.repository

import app.domain.ddd.model.Account
import app.domain.ddd.repository.AccountRepository

class AccountRepositoryImpl(): AccountRepository {
    override suspend fun createAccount(account: Account) {
        TODO("Not yet implemented")
    }

    override suspend fun getAccount(id: String): Account? {
        TODO("Not yet implemented")
    }

    override suspend fun save(account: Account) {
        TODO("Not yet implemented")
    }
}