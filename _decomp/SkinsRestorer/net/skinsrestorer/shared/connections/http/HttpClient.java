// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.http;

import java.util.Objects;
import net.skinsrestorer.shadow.javax.inject.Inject;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.net.URL;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.HttpsURLConnection;
import java.io.IOException;
import net.skinsrestorer.shared.config.AdvancedConfig;
import java.util.Map;
import java.net.URI;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.log.SRLogger;

public class HttpClient
{
    final SRLogger logger;
    final SettingsManager settings;
    
    public HttpResponse execute(final URI uri, final RequestBody requestBody, final HttpType accepts, final String userAgent, final HttpMethod method, final Map<String, String> headers, final int timeout) throws IOException {
        if (this.settings.getProperty(AdvancedConfig.NO_CONNECTIONS)) {
            throw new IOException("Connections are disabled.");
        }
        final long start = System.currentTimeMillis();
        final URL url = uri.toURL();
        if (!url.getProtocol().equals("https")) {
            throw new IOException("Only HTTPS is supported.");
        }
        this.logger.debug("Sending " + method + " request to " + url + " with body: " + requestBody);
        final HttpsURLConnection connection = (HttpsURLConnection)url.openConnection();
        connection.setRequestMethod(method.name());
        connection.setConnectTimeout(timeout);
        connection.setReadTimeout(timeout);
        connection.setDoInput(true);
        connection.setUseCaches(false);
        connection.setRequestProperty("Accept", accepts.getContentType());
        connection.setRequestProperty("User-Agent", userAgent);
        for (final Map.Entry<String, String> header : headers.entrySet()) {
            connection.setRequestProperty(header.getKey(), header.getValue());
        }
        connection.setDoOutput(requestBody != null);
        if (requestBody != null) {
            connection.setRequestProperty("Content-Type", requestBody.type().getContentType());
            final byte[] body = requestBody.body().getBytes(StandardCharsets.UTF_8);
            connection.setFixedLengthStreamingMode(body.length);
            try (final OutputStream output = connection.getOutputStream()) {
                output.write(body);
            }
        }
        connection.connect();
        InputStream is;
        try {
            is = connection.getInputStream();
        }
        catch (final IOException e) {
            this.logger.debug("Failed to get input stream, falling back to error stream.", e);
            is = connection.getErrorStream();
        }
        if (is == null) {
            throw new IOException("Failed to get input stream.");
        }
        final ByteArrayOutputStream byteData = new ByteArrayOutputStream();
        final byte[] buffer = new byte[4096];
        int read;
        while ((read = is.read(buffer)) != -1) {
            byteData.write(buffer, 0, read);
        }
        final HttpResponse response = new HttpResponse(connection.getResponseCode(), byteData.toString(StandardCharsets.UTF_8.name()), connection.getHeaderFields());
        this.logger.debug("Response body: " + (Object)response.body().replace("\n", "").replace("\r", ""));
        this.logger.debug("Response code: " + response.statusCode());
        this.logger.debug("Request took " + (System.currentTimeMillis() - start) + "ms.");
        return response;
    }
    
    @Inject
    public HttpClient(final SRLogger logger, final SettingsManager settings) {
        this.logger = logger;
        this.settings = settings;
    }
    
    public enum HttpMethod
    {
        GET, 
        POST, 
        PUT, 
        DELETE;
        
        static {
            $VALUES = new HttpMethod[] { HttpMethod.GET, HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE };
        }
    }
    
    public enum HttpType
    {
        JSON("application/json");
        
        final String contentType;
        
        public String getContentType() {
            return this.contentType;
        }
        
        HttpType(final String contentType) {
            this.contentType = contentType;
        }
        
        static {
            $VALUES = new HttpType[] { HttpType.JSON };
        }
    }
    
    public static final class RequestBody
    {
        final String body;
        final HttpType type;
        
        public RequestBody(final String body, final HttpType type) {
            this.body = body;
            this.type = type;
        }
        
        public String body() {
            return this.body;
        }
        
        public HttpType type() {
            return this.type;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof RequestBody)) {
                return false;
            }
            final RequestBody requestBody = (RequestBody)o;
            return Objects.equals(this.body, requestBody.body) && Objects.equals(this.type, requestBody.type);
        }
        
        @Override
        public int hashCode() {
            return (0 * 31 + Objects.hashCode(this.body)) * 31 + Objects.hashCode(this.type);
        }
        
        @Override
        public String toString() {
            return String.format("%s[body=%s, type=%s]", this.getClass().getSimpleName(), Objects.toString(this.body), Objects.toString(this.type));
        }
    }
}
