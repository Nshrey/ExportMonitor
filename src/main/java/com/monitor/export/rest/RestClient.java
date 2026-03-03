package com.monitor.export.rest;

import com.monitor.export.config.ConfigLoader;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

public class RestClient {

    public static String executeGet(String url) throws Exception {

        String username = ConfigLoader.get("api.username");
        String password = ConfigLoader.get("api.password");

        CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
        credentialsProvider.setCredentials(
                AuthScope.ANY,
                new UsernamePasswordCredentials(username, password)
        );

        try (CloseableHttpClient client = HttpClients.custom()
                .setDefaultCredentialsProvider(credentialsProvider)
                .build()) {

            HttpGet request = new HttpGet(url);
            request.setHeader("Accept", "application/json");

            HttpResponse response = client.execute(request);

            int statusCode = response.getStatusLine().getStatusCode();
            String responseBody = EntityUtils.toString(response.getEntity());

            if (statusCode != 200) {
                throw new RuntimeException(
                        "REST call failed. HTTP " + statusCode + " : " + responseBody
                );
            }

            return responseBody;
        }
    }
}
