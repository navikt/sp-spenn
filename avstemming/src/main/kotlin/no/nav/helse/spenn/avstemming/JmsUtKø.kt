package no.nav.helse.spenn.avstemming

import javax.jms.ConnectionFactory

// Avstemmingen sender bare noen få meldinger i døgnet. En ny tilkobling per melding gjør at vi aldri sender på
// en tilkobling som har blitt brutt siden forrige avstemming.
class JmsUtKø(
    private val connectionFactory: ConnectionFactory,
    private val brukernavn: String,
    private val passord: String,
    private val sendQueue: String,
) : UtKø {
    override fun send(messageString: String) {
        connectionFactory.createConnection(brukernavn, passord).use { connection ->
            val session = connection.createSession()
            session.createProducer(session.createQueue(sendQueue)).send(session.createTextMessage(messageString))
        }
    }
}
