package no.nav.helse.spenn.oppdrag

import org.apache.activemq.artemis.api.core.TransportConfiguration
import org.apache.activemq.artemis.core.config.impl.ConfigurationImpl
import org.apache.activemq.artemis.core.remoting.impl.invm.InVMAcceptorFactory
import org.apache.activemq.artemis.core.server.embedded.EmbeddedActiveMQ
import org.apache.activemq.artemis.jms.client.ActiveMQConnectionFactory
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

internal class JmsTest {
    @Test
    fun `sier fra når MQ-tilkoblingen brytes`() {
        val server =
            EmbeddedActiveMQ()
                .setConfiguration(
                    ConfigurationImpl()
                        .setPersistenceEnabled(false)
                        .setSecurityEnabled(false)
                        .addAcceptorConfiguration(TransportConfiguration(InVMAcceptorFactory::class.java.name)),
                ).also { it.start() }
        val tilkoblingBrutt = CountDownLatch(1)
        ActiveMQConnectionFactory("vm://0").createConnection().use { connection ->
            val jms = Jms(connection, "sendQueue", "mottakQueue") { tilkoblingBrutt.countDown() }
            jms.setMessageListener {}
            jms.start()

            server.stop()

            assertTrue(tilkoblingBrutt.await(5, TimeUnit.SECONDS)) { "forventet beskjed om at MQ-tilkoblingen er brutt" }
        }
    }
}
