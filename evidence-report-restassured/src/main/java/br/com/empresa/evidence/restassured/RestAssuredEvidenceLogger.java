package br.com.empresa.evidence.restassured;

import br.com.empresa.evidence.logger.EvidenceLogger;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public final class RestAssuredEvidenceLogger {
    private RestAssuredEvidenceLogger() {}

    public static void request(String method, String endpoint, Object body) {
        EvidenceLogger.request(method, endpoint, body);
    }

    public static void response(ValidatableResponse response) {
        if (response == null) {
            EvidenceLogger.warn("ValidatableResponse nulo");
            return;
        }
        Response extracted = response.extract().response();
        EvidenceLogger.response(extracted.statusCode(), extracted.asPrettyString());
    }

    public static void response(Response response) {
        if (response == null) {
            EvidenceLogger.warn("Response nulo");
            return;
        }
        EvidenceLogger.response(response.statusCode(), response.asPrettyString());
    }
}
