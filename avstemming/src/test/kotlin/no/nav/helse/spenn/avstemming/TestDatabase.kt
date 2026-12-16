package no.nav.helse.spenn.avstemming

import javax.sql.DataSource
import no.nav.sykepenger.libs.postgres.TestDatabase as PostgresTestDatabase

internal object TestDatabase {
    private val database = PostgresTestDatabase.start(postgresImage = "postgres:17-alpine").also { it.migrer() }

    val dataSource: DataSource = database.dataSource

    fun tøm() = database.tøm("avstemming", "oppdrag")
}
