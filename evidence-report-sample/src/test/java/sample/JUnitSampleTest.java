package sample;

import br.com.empresa.evidence.junit.EvidenceJUnitExtension;
import br.com.empresa.evidence.logger.EvidenceLogger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(EvidenceJUnitExtension.class)
class JUnitSampleTest {

    @Test
    void dadoEventoKafka_quandoConsumir_entaoRegistrarEvidencia() {
        EvidenceLogger.step("Publicar evento Kafka");
        EvidenceLogger.kafka("topico-pix", "{\"txid\":\"TX123456\",\"status\":\"CONCLUIDA\"}");
        assertEquals("CONCLUIDA", "CONCLUIDA");
        EvidenceLogger.validation("Evento processado com sucesso");
    }
}
