// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import javax.net.ssl.SSLSession;
import java.util.concurrent.TimeUnit;
import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.OutputStream;
import de.Keyle.MyPet.util.sentry.event.Event;
import java.io.IOException;
import de.Keyle.MyPet.util.sentry.environment.SentryEnvironment;
import javax.net.ssl.HttpsURLConnection;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import de.Keyle.MyPet.util.sentry.marshaller.Marshaller;
import java.net.Proxy;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;
import java.nio.charset.Charset;

public class HttpConnection extends AbstractConnection
{
    public static final int HTTP_TOO_MANY_REQUESTS = 429;
    private static final Charset UTF_8;
    private static final Logger logger;
    private static final String USER_AGENT = "User-Agent";
    private static final String SENTRY_AUTH = "X-Sentry-Auth";
    private static final int DEFAULT_CONNECTION_TIMEOUT;
    private static final int DEFAULT_READ_TIMEOUT;
    private static final HostnameVerifier NAIVE_VERIFIER;
    private final URL sentryUrl;
    private final Proxy proxy;
    private EventSampler eventSampler;
    private Marshaller marshaller;
    private int connectionTimeout;
    private int readTimeout;
    private boolean bypassSecurity;
    
    public HttpConnection(final URL sentryUrl, final String publicKey, final String secretKey, final Proxy proxy, final EventSampler eventSampler) {
        super(publicKey, secretKey);
        this.connectionTimeout = HttpConnection.DEFAULT_CONNECTION_TIMEOUT;
        this.readTimeout = HttpConnection.DEFAULT_READ_TIMEOUT;
        this.bypassSecurity = false;
        this.sentryUrl = sentryUrl;
        this.proxy = proxy;
        this.eventSampler = eventSampler;
    }
    
    public static URL getSentryApiUrl(final URI sentryUri, final String projectId) {
        try {
            final String url = sentryUri.toString() + "api/" + projectId + "/store/";
            return new URL(url);
        }
        catch (final MalformedURLException e) {
            throw new IllegalArgumentException("Couldn't build a valid URL from the Sentry API.", e);
        }
    }
    
    protected HttpURLConnection getConnection() {
        try {
            HttpURLConnection connection;
            if (this.proxy != null) {
                connection = (HttpURLConnection)this.sentryUrl.openConnection(this.proxy);
            }
            else {
                connection = (HttpURLConnection)this.sentryUrl.openConnection();
            }
            if (this.bypassSecurity && connection instanceof HttpsURLConnection) {
                ((HttpsURLConnection)connection).setHostnameVerifier(HttpConnection.NAIVE_VERIFIER);
            }
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setConnectTimeout(this.connectionTimeout);
            connection.setReadTimeout(this.readTimeout);
            connection.setRequestProperty("User-Agent", SentryEnvironment.getSentryName());
            connection.setRequestProperty("X-Sentry-Auth", this.getAuthHeader());
            if (this.marshaller.getContentType() != null) {
                connection.setRequestProperty("Content-Type", this.marshaller.getContentType());
            }
            if (this.marshaller.getContentEncoding() != null) {
                connection.setRequestProperty("Content-Encoding", this.marshaller.getContentEncoding());
            }
            return connection;
        }
        catch (final IOException e) {
            throw new IllegalStateException("Couldn't set up a connection to the Sentry server.", e);
        }
    }
    
    @Override
    protected void doSend(final Event event) throws ConnectionException {
        if (this.eventSampler != null && !this.eventSampler.shouldSendEvent(event)) {
            return;
        }
        final HttpURLConnection connection = this.getConnection();
        try {
            connection.connect();
            final OutputStream outputStream = connection.getOutputStream();
            this.marshaller.marshall(event, outputStream);
            outputStream.close();
            connection.getInputStream().close();
        }
        catch (final IOException e) {
            Long retryAfterMs = null;
            final String retryAfterHeader = connection.getHeaderField("Retry-After");
            if (retryAfterHeader != null) {
                try {
                    retryAfterMs = (long)(Double.parseDouble(retryAfterHeader) * 1000.0);
                }
                catch (final NumberFormatException ex) {}
            }
            Integer responseCode = null;
            try {
                responseCode = connection.getResponseCode();
                if (responseCode == 403) {
                    HttpConnection.logger.debug("Event '" + event.getId() + "' was rejected by the Sentry server due to a filter.");
                    return;
                }
                if (responseCode == 429) {
                    throw new TooManyRequestsException("Too many requests to Sentry: https://docs.sentry.io/learn/quotas/", e, retryAfterMs, responseCode);
                }
            }
            catch (final IOException ex2) {}
            String errorMessage = null;
            final InputStream errorStream = connection.getErrorStream();
            if (errorStream != null) {
                errorMessage = this.getErrorMessageFromStream(errorStream);
            }
            if (null == errorMessage || errorMessage.isEmpty()) {
                errorMessage = "An exception occurred while submitting the event to the Sentry server.";
            }
            throw new ConnectionException(errorMessage, e, retryAfterMs, responseCode);
        }
        finally {
            connection.disconnect();
        }
    }
    
    private String getErrorMessageFromStream(final InputStream errorStream) {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(errorStream, HttpConnection.UTF_8));
        final StringBuilder sb = new StringBuilder();
        try {
            boolean first = true;
            String line;
            while ((line = reader.readLine()) != null) {
                if (!first) {
                    sb.append("\n");
                }
                sb.append(line);
                first = false;
            }
        }
        catch (final IOException | RuntimeException e2) {
            HttpConnection.logger.error("Exception while reading the error message from the connection.", e2);
        }
        return sb.toString();
    }
    
    @Deprecated
    public void setTimeout(final int timeout) {
        this.connectionTimeout = timeout;
    }
    
    public void setConnectionTimeout(final int timeout) {
        this.connectionTimeout = timeout;
    }
    
    public void setReadTimeout(final int timeout) {
        this.readTimeout = timeout;
    }
    
    public void setMarshaller(final Marshaller marshaller) {
        this.marshaller = marshaller;
    }
    
    public void setBypassSecurity(final boolean bypassSecurity) {
        this.bypassSecurity = bypassSecurity;
    }
    
    @Override
    public void close() throws IOException {
    }
    
    static {
        UTF_8 = Charset.forName("UTF-8");
        logger = LoggerFactory.getLogger(HttpConnection.class);
        DEFAULT_CONNECTION_TIMEOUT = (int)TimeUnit.SECONDS.toMillis(1L);
        DEFAULT_READ_TIMEOUT = (int)TimeUnit.SECONDS.toMillis(5L);
        NAIVE_VERIFIER = new HostnameVerifier() {
            @Override
            public boolean verify(final String hostname, final SSLSession sslSession) {
                return true;
            }
        };
    }
}
