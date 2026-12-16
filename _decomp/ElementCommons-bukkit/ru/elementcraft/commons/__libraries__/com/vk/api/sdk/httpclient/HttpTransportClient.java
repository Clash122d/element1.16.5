// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.httpclient;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.apache.http.entity.mime.content.ContentBody;
import ru.elementcraft.commons.__libraries__.org.apache.http.entity.mime.content.FileBody;
import ru.elementcraft.commons.__libraries__.org.apache.http.entity.mime.MultipartEntityBuilder;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpEntity;
import ru.elementcraft.commons.__libraries__.org.apache.http.entity.StringEntity;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpGet;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.StringUtils;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpPost;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import java.net.SocketException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpUriRequest;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.ClientResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpRequestBase;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.CookieStore;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.HttpClientConnectionManager;
import ru.elementcraft.commons.__libraries__.org.apache.http.impl.client.HttpClients;
import ru.elementcraft.commons.__libraries__.org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.config.RequestConfig;
import ru.elementcraft.commons.__libraries__.org.apache.http.impl.client.BasicCookieStore;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.HttpClient;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.TransportClient;

public class HttpTransportClient implements TransportClient
{
    protected static final Logger LOG;
    protected static final String ENCODING = "UTF-8";
    protected static final String FORM_CONTENT_TYPE = "application/x-www-form-urlencoded";
    protected static final String CONTENT_TYPE_HEADER = "Content-Type";
    protected static final String USER_AGENT = "Java VK SDK/1.0";
    protected static final String EMPTY_PAYLOAD = "-";
    protected static final String EMPTY_BODY = "-";
    protected static final int MAX_SIMULTANEOUS_CONNECTIONS = 300;
    protected static final int DEFAULT_RETRY_ATTEMPTS_NETWORK_ERROR_COUNT = 3;
    protected static final int DEFAULT_RETRY_INVALID_STATUS_COUNT = 3;
    protected static final int FULL_CONNECTION_TIMEOUT_S = 60;
    protected static final int CONNECTION_TIMEOUT_MS = 5000;
    protected static final int SOCKET_TIMEOUT_MS = 60000;
    protected static final ConnectionsSupervisor SUPERVISOR;
    protected static HttpTransportClient instance;
    protected static HttpClient httpClient;
    protected int retryAttemptsNetworkErrorCount;
    protected int retryAttemptsInvalidStatusCount;
    
    public HttpTransportClient() {
        this(3, 3);
    }
    
    public HttpTransportClient(final int retryAttemptsNetworkErrorCount, final int retryAttemptsInvalidStatusCount) {
        this.retryAttemptsNetworkErrorCount = retryAttemptsNetworkErrorCount;
        this.retryAttemptsInvalidStatusCount = retryAttemptsInvalidStatusCount;
        final CookieStore cookieStore = new BasicCookieStore();
        final RequestConfig requestConfig = RequestConfig.custom().setSocketTimeout(60000).setConnectTimeout(5000).setConnectionRequestTimeout(5000).setCookieSpec("standard").build();
        final PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager();
        connectionManager.setMaxTotal(300);
        connectionManager.setDefaultMaxPerRoute(300);
        HttpTransportClient.httpClient = HttpClients.custom().setConnectionManager(connectionManager).setDefaultRequestConfig(requestConfig).setDefaultCookieStore(cookieStore).setUserAgent("Java VK SDK/1.0").build();
    }
    
    public static HttpTransportClient getInstance() {
        if (HttpTransportClient.instance == null) {
            HttpTransportClient.instance = new HttpTransportClient();
        }
        return HttpTransportClient.instance;
    }
    
    protected static Map<String, String> getHeaders(final Header[] headers) {
        final Map<String, String> result = new HashMap<String, String>();
        for (final Header header : headers) {
            result.put(header.getName(), header.getValue());
        }
        return result;
    }
    
    protected ClientResponse callWithStatusCheck(final HttpRequestBase request) throws IOException {
        int attempts = 0;
        ClientResponse response;
        do {
            response = this.call(request);
        } while (++attempts < this.retryAttemptsInvalidStatusCount && this.isInvalidGatewayStatus(response.getStatusCode()));
        return response;
    }
    
    protected boolean isInvalidGatewayStatus(final int status) {
        return status == 502 || status == 504;
    }
    
    protected ClientResponse call(final HttpRequestBase request) throws IOException {
        SocketException exception = null;
        int i = 0;
        while (i < this.retryAttemptsNetworkErrorCount) {
            try {
                HttpTransportClient.SUPERVISOR.addRequest(request);
                final long startTime = System.currentTimeMillis();
                final HttpResponse response = HttpTransportClient.httpClient.execute(request);
                final long endTime = System.currentTimeMillis();
                final long resultTime = endTime - startTime;
                try (final InputStream content = response.getEntity().getContent()) {
                    final String result = IOUtils.toString(content, "UTF-8");
                    final Map<String, String> responseHeaders = getHeaders(response.getAllHeaders());
                    final Map<String, String> requestHeaders = getHeaders(request.getAllHeaders());
                    this.logRequest(request, requestHeaders, response, responseHeaders, result, resultTime);
                    return new ClientResponse(response.getStatusLine().getStatusCode(), result, responseHeaders);
                }
                finally {
                    HttpTransportClient.SUPERVISOR.removeRequest(request);
                }
            }
            catch (final SocketException e) {
                this.logRequest(request);
                HttpTransportClient.LOG.warn("Network troubles", (Throwable)e);
                exception = e;
                ++i;
                continue;
            }
            break;
        }
        throw exception;
    }
    
    protected void logRequest(final HttpRequestBase request) throws IOException {
        this.logRequest(request, null, null, null, null, null);
    }
    
    protected String getRequestPayload(final HttpRequestBase request) throws IOException {
        if (!(request instanceof HttpPost)) {
            return "-";
        }
        final HttpPost postRequest = (HttpPost)request;
        if (postRequest.getEntity() == null) {
            return "-";
        }
        if (StringUtils.isNotEmpty(postRequest.getEntity().getContentType().getValue())) {
            final String contentType = postRequest.getEntity().getContentType().getValue();
            if (contentType.contains("multipart/form-data")) {
                return "-";
            }
        }
        return IOUtils.toString(postRequest.getEntity().getContent(), StandardCharsets.UTF_8);
    }
    
    protected String getURI(final HttpRequestBase request) {
        return request.getURI().toString();
    }
    
    protected void logRequest(final HttpRequestBase request, final Map<String, String> requestHeaders, final HttpResponse response, final Map<String, String> responseHeaders, final String body, final Long time) throws IOException {
        if (HttpTransportClient.LOG.isDebugEnabled()) {
            final String modifiedPayload = this.coverSensitiveInfo(this.getRequestPayload(request));
            final String modifiedURI = this.coverSensitiveInfo(this.getURI(request));
            final String modifiedBody = this.coverSensitiveInfo(body);
            final StringBuilder builder = new StringBuilder("\n").append("Request:\n").append("\t").append("Headers: ").append((requestHeaders != null) ? requestHeaders : "-").append("\n").append("\t").append("Method: ").append(request.getMethod()).append("\n").append("\t").append("URI: ").append(modifiedURI).append("\n").append("\t").append("Payload: ").append(modifiedPayload).append("\n").append("\t").append("Time: ").append((time != null) ? time : "-").append("\n");
            if (response != null) {
                builder.append("Response:\n").append("\t").append("Status: ").append(response.getStatusLine().toString()).append("\n").append("\t").append("Headers: ").append((responseHeaders != null) ? responseHeaders : "-").append("\n").append("\t").append("Body: ").append((modifiedBody != null) ? modifiedBody : "-").append("\n");
            }
            HttpTransportClient.LOG.debug(builder.toString());
        }
        else if (HttpTransportClient.LOG.isTraceEnabled()) {
            final StringBuilder builder2 = new StringBuilder().append("Request: ").append(request.getURI().toURL().toString());
            if (time != null) {
                builder2.append("\t\t").append(time);
            }
            HttpTransportClient.LOG.info(builder2.toString());
        }
    }
    
    protected String coverSensitiveInfo(final String creds) {
        return creds.replaceFirst("access_token(=|:)([0-9a-f]{3})[0-9a-f]+([0-9a-f]{3})", "access_token$1$2...$3").replaceFirst("anonymous_token(=|:)([0-9a-f]{3})[0-9a-f]+([0-9a-f]{3})", "anonymous_token$1$2...$3").replaceFirst("client_secret(=|:)([0-9a-zA-z]{3})[0-9a-zA-Z]+([0-9a-zA-Z]{3})", "client_secret$1$2...$3").replaceFirst("login(=|:)([0-9a-z]{3})([0-9a-z_])+@([0-9a-z]+)(\\.[a-z]{3})", "login$1$2...$5").replaceFirst("password(=|:)([0-9a-zA-z]{3})[0-9a-zA-Z]+([0-9a-zA-Z]{3})", "password$1$2...$3").replaceFirst("hash(=|:)([0-9a-z]{3})[0-9a-z]+([0-9a-z]{3})", "hash$1$2...$3").replaceFirst("rhash(=|:)([0-9a-z]{3})[0-9a-z]+([0-9a-z]{3})", "rhash$1$2...$3");
    }
    
    @Override
    public ClientResponse get(final String url) throws IOException {
        return this.get(url, "application/x-www-form-urlencoded");
    }
    
    @Override
    public ClientResponse get(final String url, final String contentType) throws IOException {
        final HttpGet request = new HttpGet(url);
        request.setHeader("Content-Type", contentType);
        return this.callWithStatusCheck(request);
    }
    
    @Override
    public ClientResponse get(final String url, final Header[] headers) throws IOException {
        final HttpGet request = new HttpGet(url);
        request.setHeader("Content-Type", "application/x-www-form-urlencoded");
        for (final Header header : headers) {
            request.setHeader(header);
        }
        return this.callWithStatusCheck(request);
    }
    
    @Override
    public ClientResponse post(final String url) throws IOException {
        return this.post(url, null, "application/x-www-form-urlencoded");
    }
    
    @Override
    public ClientResponse post(final String url, final String body) throws IOException {
        return this.post(url, body, "application/x-www-form-urlencoded");
    }
    
    @Override
    public ClientResponse post(final String url, final String body, final String contentType) throws IOException {
        final HttpPost request = new HttpPost(url);
        request.setHeader("Content-Type", contentType);
        if (body != null) {
            request.setEntity(new StringEntity(body, "UTF-8"));
        }
        return this.callWithStatusCheck(request);
    }
    
    @Override
    public ClientResponse post(final String url, final String body, final Header[] headers) throws IOException {
        final HttpPost request = new HttpPost(url);
        request.setHeader("Content-Type", "application/x-www-form-urlencoded");
        for (final Header header : headers) {
            request.setHeader(header);
        }
        if (body != null) {
            request.setEntity(new StringEntity(body, "UTF-8"));
        }
        return this.callWithStatusCheck(request);
    }
    
    @Override
    public ClientResponse post(final String url, final Map<String, File> files) throws IOException {
        final HttpPost request = new HttpPost(url);
        final MultipartEntityBuilder builder = MultipartEntityBuilder.create();
        files.forEach((key, file) -> builder.addPart(key, new FileBody(file)));
        request.setEntity(builder.build());
        return this.callWithStatusCheck(request);
    }
    
    @Override
    public ClientResponse delete(final String url) throws IOException {
        return this.delete(url, null, "application/x-www-form-urlencoded");
    }
    
    @Override
    public ClientResponse delete(final String url, final String body) throws IOException {
        return this.delete(url, body, "application/x-www-form-urlencoded");
    }
    
    @Override
    public ClientResponse delete(final String url, final String body, final String contentType) throws IOException {
        final HttpDeleteWithBody request = new HttpDeleteWithBody(url);
        request.setHeader("Content-Type", contentType);
        if (body != null) {
            request.setEntity(new StringEntity(body));
        }
        return this.callWithStatusCheck(request);
    }
    
    @Override
    public ClientResponse delete(final String url, final String body, final Header[] headers) throws IOException {
        final HttpDeleteWithBody request = new HttpDeleteWithBody(url);
        request.setHeader("Content-Type", "application/x-www-form-urlencoded");
        for (final Header header : headers) {
            request.setHeader(header);
        }
        if (body != null) {
            request.setEntity(new StringEntity(body));
        }
        return this.callWithStatusCheck(request);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)HttpTransportClient.class);
        SUPERVISOR = new ConnectionsSupervisor();
    }
}
