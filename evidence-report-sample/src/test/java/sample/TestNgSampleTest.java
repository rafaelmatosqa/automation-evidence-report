package sample;

import br.com.empresa.evidence.logger.EvidenceLogger;
import br.com.empresa.evidence.testng.EvidenceTestNgListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(EvidenceTestNgListener.class)
public class TestNgSampleTest {

    @Test(groups = {"sample", "regression"}, description = "Exemplo de evidência com TestNG")
    public void dadoPayload_quandoExecutarJornada_entaoRegistrarEvidencias() {
        EvidenceLogger.step("Gerar massa de teste");
        EvidenceLogger.context("txid", "TX123456");

        EvidenceLogger.step("Enviar request de criação");
        EvidenceLogger.request("PUT", "/cob/TX123456", "{\"valor\":{\"original\":\"10.00\"}}");
        EvidenceLogger.response(201, "{\"txid\":\"TX123456\",\"status\":\"ATIVA\"}");

        EvidenceLogger.step("Validar persistência");
        EvidenceLogger.database("SELECT STATUS FROM COBRANCA WHERE TXID = 'TX123456'", "ATIVA");

        String resultado = "ATIVA";
        Assert.assertEquals(resultado, "ATIVA");
        EvidenceLogger.validation("Cobrança criada com status ATIVA");
    }
}
