# automation-evidence-report

Lib Java/Gradle multi-module para gerar evidências de automação com Extent Report.

## Módulos

- `evidence-report-core`: configuração, Extent Report, logger genérico e utilitários.
- `evidence-report-restassured`: suporte a RestAssured `Response` e `ValidatableResponse`.
- `evidence-report-testng`: listener para TestNG.
- `evidence-report-junit`: extension para JUnit 5.
- `evidence-report-sample`: exemplos de uso.

## Configuração no projeto consumidor

Crie `src/test/resources/evidence-report.properties`:

```properties
evidence.report.name=Jornada API Pix
evidence.report.title=Evidências - Jornada API Pix
evidence.report.path=target/extent-report
evidence.report.fileName=index.html
evidence.report.theme=DARK
evidence.project.name=Jornada API Pix
evidence.project.context=Backend Recebedor
evidence.project.team=QE Pix
```

## Dependências Gradle para projeto TestNG + RestAssured

```groovy
dependencies {
    testImplementation 'br.com.empresa.quality:evidence-report-core:1.0.0'
    testImplementation 'br.com.empresa.quality:evidence-report-testng:1.0.0'
    testImplementation 'br.com.empresa.quality:evidence-report-restassured:1.0.0'
}
```

## Uso TestNG

```java
@Listeners(EvidenceTestNgListener.class)
public class CobrancaTest {
    @Test
    public void teste() {
        EvidenceLogger.step("Criar cobrança");
        EvidenceLogger.request("PUT", "/cob/{txid}", payload);
        EvidenceLogger.response(201, responseBody);
        EvidenceLogger.database(query, resultado);
        EvidenceLogger.kafka("topico", payloadKafka);
        EvidenceLogger.validation("Status validado com sucesso");
    }
}
```

## Pipeline

A pipeline `.gitlab-ci.yml` executa validate, test, build e publish no GitLab Package Registry.
