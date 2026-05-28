package br.com.empresa.evidence.restassured;

import br.com.empresa.evidence.logger.EvidenceLogger;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class EvidenceRestAssuredFilter implements Filter {
    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {
        String method = requestSpec.getMethod();
        String uri = requestSpec.getURI();
        Object body = requestSpec.getBody();
        EvidenceLogger.request(method, uri, body == null ? "" : body);

        Response response = ctx.next(requestSpec, responseSpec);
        EvidenceLogger.response(response.statusCode(), response.asPrettyString());
        return response;
    }
}
