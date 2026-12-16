package no.nav.helse.spenn.avstemming

import kotliquery.queryOf
import kotliquery.sessionOf
import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.assertEquals
import java.time.LocalDateTime
import java.util.*

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
internal class AvstemmingDaoTest {
    private companion object {
        private const val FAGOMRÅDE_REFUSJON = "SPREF"
        private val ID = UUID.randomUUID()
        private val OPPRETTET = LocalDateTime.now()
        private val AVSTEMMINGSNØKKEL_TOM = System.currentTimeMillis()
        private const val ANTALL_AVSTEMTE_OPPDRAG = 1
    }

    private val avstemmingDao = AvstemmingDao { TestDatabase.dataSource }

    @BeforeEach
    fun setup() {
        TestDatabase.tøm()
    }

    @Test
    fun `ny avstemming`() {
        avstemmingDao.nyAvstemming(
            ID,
            FAGOMRÅDE_REFUSJON,
            AVSTEMMINGSNØKKEL_TOM,
            ANTALL_AVSTEMTE_OPPDRAG,
        )
        finnAvstemming().also {
            assertEquals(ID, it.id)
            assertEquals(FAGOMRÅDE_REFUSJON, it.fagområde)
            assertEquals(AVSTEMMINGSNØKKEL_TOM, it.avstemmingsnøkkelTom)
            assertEquals(ANTALL_AVSTEMTE_OPPDRAG, it.antallAvstemteOppdrag)
            assertEquals(OPPRETTET.toLocalDate(), it.opprettet.toLocalDate())
        }
    }

    private fun finnAvstemming() =
        sessionOf(TestDatabase.dataSource).use { session ->
            session.run(
                queryOf("SELECT * FROM avstemming LIMIT 1")
                    .map {
                        TestAvstemmingDto(
                            id = UUID.fromString(it.string("id")),
                            opprettet = it.localDateTime("opprettet"),
                            fagområde = it.string("fagomrade"),
                            avstemmingsnøkkelTom = it.long("avstemmingsnokkel_tom"),
                            antallAvstemteOppdrag = it.int("antall_avstemte_oppdrag"),
                        )
                    }.asSingle,
            )
        } ?: fail { "Fant ikke noen avstemming" }

    private class TestAvstemmingDto(
        val id: UUID,
        val opprettet: LocalDateTime,
        val fagområde: String,
        val avstemmingsnøkkelTom: Long,
        val antallAvstemteOppdrag: Int,
    )
}
