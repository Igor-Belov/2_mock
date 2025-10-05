package tech.inno.mock;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

public class СheckGradeMock {

    private static WireMockServer wireMockServer;

    public static void startServer() {
        wireMockServer = new WireMockServer(wireMockConfig().port(5352));
        wireMockServer.start();
        WireMock.configureFor("localhost", 5352);

        WireMock.stubFor(
                WireMock.get(WireMock.urlPathEqualTo("/checkGrade"))
                        .withQueryParam("grade", WireMock.matching("2|3|4|5"))
                        .willReturn(WireMock.aResponse()
                                .withStatus(200)
                                .withBody("true"))
        );

        WireMock.stubFor(
                WireMock.get(WireMock.urlPathEqualTo("/checkGrade"))
                        .withQueryParam("grade", WireMock.notMatching("2|3|4|5"))
                        .willReturn(WireMock.aResponse()
                                .withStatus(200)
                                .withBody("false"))
        );
    }

    public static void stopServer() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }
}
