package app.domain.ddd.repository

import app.domain.ddd.model.Account

interface AccountRepository {
    suspend fun createAccount(account: Account)
    suspend fun getAccount(id: String): Account?
    suspend fun save(account: Account)
}
