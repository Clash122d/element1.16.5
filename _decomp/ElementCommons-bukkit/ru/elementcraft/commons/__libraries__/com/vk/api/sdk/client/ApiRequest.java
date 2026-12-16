// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

import org.slf4j.LoggerFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.RequiredFieldException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ExceptionMapper;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSyntaxException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParser;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonReader;
import java.io.StringReader;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ApiExtendedException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ClientException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ApiException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ApiServerException;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.BasicHeader;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import org.slf4j.Logger;

public abstract class ApiRequest<T>
{
    private static final Logger LOG;
    private TransportClient client;
    private Gson gson;
    private String url;
    private Type responseClass;
    private int retryAttempts;
    private List<Header> headers;
    private Map<String, String> cookies;
    
    public ApiRequest(final String url, final TransportClient client, final int retryAttempts, final Type responseClass) {
        this.headers = new ArrayList<Header>();
        this.cookies = new HashMap<String, String>();
        this.client = client;
        this.url = url;
        this.responseClass = responseClass;
        this.gson = new GsonHolder().getGsonBuilder().disableHtmlEscaping().create();
        this.retryAttempts = retryAttempts;
    }
    
    public ApiRequest<T> setCookie(final String name, final String value) {
        this.cookies.put(name, value);
        return this;
    }
    
    public ApiRequest<T> setCookies(final Map<String, String> entries) {
        this.cookies.putAll(entries);
        return this;
    }
    
    public String getCookie(final String name) {
        return this.cookies.get(name);
    }
    
    private Header getCookies() {
        return new BasicHeader("Cookie", this.cookies.entrySet().stream().map(entry -> String.format("%s=%s", entry.getKey(), entry.getValue())).reduce("", (result, cookie) -> result + cookie + ";"));
    }
    
    public ApiRequest<T> setHeaders(final Header[] headers) {
        if (headers != null) {
            this.headers = Arrays.asList(headers);
        }
        return this;
    }
    
    public ApiRequest<T> addHeader(final Header header) {
        if (header != null) {
            this.headers.add(header);
        }
        return this;
    }
    
    public ApiRequest<T> addHeaders(final List<Header> headers) {
        if (headers != null && !headers.isEmpty()) {
            this.headers.addAll(headers);
        }
        return this;
    }
    
    public ApiRequest<T> setHeaders(final List<Header> headers) {
        if (headers != null) {
            this.headers = new ArrayList<Header>(headers);
        }
        return this;
    }
    
    public Header[] getHeaders() {
        final List<Header> result = new ArrayList<Header>(this.headers);
        result.addAll(Arrays.asList(this.getQueryHeaders()));
        if (!this.cookies.isEmpty()) {
            result.add(this.getCookies());
        }
        return result.toArray(new Header[0]);
    }
    
    public String getUrl() {
        return this.url;
    }
    
    protected Gson getGson() {
        return this.gson;
    }
    
    protected TransportClient getClient() {
        return this.client;
    }
    
    public Type getResponseClass() {
        return this.responseClass;
    }
    
    public T execute() throws ApiException, ClientException {
        ApiServerException exception = null;
        int i = 0;
        while (i < this.retryAttempts) {
            try {
                return this.executeWithoutRetry();
            }
            catch (final ApiServerException e) {
                ApiRequest.LOG.warn("API Server error", (Throwable)e);
                exception = e;
                ++i;
                continue;
            }
            break;
        }
        throw exception;
    }
    
    public ClientResponseTypeable<T> executeTypeable() throws ApiExtendedException, ClientException {
        ApiExtendedException exception = null;
        int i = 0;
        while (i < this.retryAttempts) {
            try {
                return this.executeTypeableWithoutRetry();
            }
            catch (final ApiExtendedException e) {
                ApiRequest.LOG.warn("API Server error", (Throwable)e);
                exception = e;
                ++i;
                continue;
            }
            break;
        }
        throw exception;
    }
    
    public T executeWithoutRetry() throws ClientException, ApiException {
        return this.parseClientResponse(this.executeAsStringWithReturningFullInfo());
    }
    
    public ClientResponseTypeable<T> executeTypeableWithoutRetry() throws ClientException, ApiExtendedException {
        final ClientResponse response = this.executeAsStringWithReturningFullInfo();
        return new ClientResponseTypeable<T>(response.getStatusCode(), this.parseClientResponse(response), response.getHeaders());
    }
    
    private T parseClientResponse(final ClientResponse clientResponse) throws ClientException, ApiExtendedException {
        final String textResponse = clientResponse.getContent();
        final JsonReader jsonReader = new JsonReader(new StringReader(textResponse));
        final JsonObject json = (JsonObject)new JsonParser().parse(jsonReader);
        if (json.has("error")) {
            final JsonElement errorElement = json.get("error");
            Error error;
            try {
                error = this.gson.fromJson(errorElement, Error.class);
            }
            catch (final JsonSyntaxException e) {
                ApiRequest.LOG.error("Invalid JSON: " + textResponse, (Throwable)e);
                throw new ClientException("Can't parse json response");
            }
            final ApiException exc = ExceptionMapper.parseException(error);
            final ApiExtendedException extendedException = new ApiExtendedException(error.setErrorText(exc.getDescription()), clientResponse.getStatusCode(), clientResponse.getHeaders());
            ApiRequest.LOG.error("API error", (Throwable)extendedException);
            throw extendedException;
        }
        JsonElement response = json;
        if (json.has("response")) {
            response = json.get("response");
        }
        try {
            final T result = this.gson.fromJson(response, this.responseClass);
            if (result instanceof Validable) {
                try {
                    final Validable validable = (Validable)result;
                    validable.validateRequired();
                }
                catch (final RequiredFieldException e2) {
                    throw new ClientException("JSON validate fail: " + textResponse + "\n" + e2.toString());
                }
                catch (final ClassNotFoundException | NoSuchFieldException | IllegalAccessException e3) {
                    throw new ClientException("JSON validate fail:" + textResponse + e3.toString());
                }
            }
            return result;
        }
        catch (final JsonSyntaxException e4) {
            throw new ClientException("Can't parse json response: " + textResponse + "\n" + e4.toString());
        }
    }
    
    public ClientResponse executeAsStringWithReturningFullInfo() throws ClientException {
        ClientResponse response;
        try {
            response = this.client.post(this.url, this.getBody(), this.getHeaders());
        }
        catch (final IOException e) {
            ApiRequest.LOG.error("Problems with request: " + this.url, (Throwable)e);
            throw new ClientException("I/O exception");
        }
        if (response.getStatusCode() != 200) {
            throw new ClientException("Internal API server error. Wrong status code: " + response.getStatusCode() + ". Content: " + response.getContent());
        }
        final Map<String, String> headers = response.getHeaders();
        if (!headers.containsKey("Content-Type")) {
            throw new ClientException("No content type header");
        }
        final String contentType = headers.get("Content-Type");
        if (!contentType.contains("application/json") && !contentType.contains("text/javascript")) {
            throw new ClientException("Invalid content type");
        }
        return response;
    }
    
    public String executeAsString() throws ClientException {
        return this.executeAsStringWithReturningFullInfo().getContent();
    }
    
    public ClientResponse executeAsRaw() throws ClientException {
        try {
            return this.client.post(this.url, this.getBody(), this.getHeaders());
        }
        catch (final IOException e) {
            ApiRequest.LOG.error("Problems with request: " + this.url, (Throwable)e);
            throw new ClientException("I/O exception");
        }
    }
    
    protected abstract String getBody();
    
    protected abstract Header[] getQueryHeaders();
    
    static {
        LOG = LoggerFactory.getLogger((Class)ApiRequest.class);
    }
}
