// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.longpoll;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSyntaxException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.LongPollServerKeyExpiredException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.LongPollServerTsException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParser;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonReader;
import java.io.StringReader;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ApiExtendedException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.ClientResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.ClientResponseTypeable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ClientException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ApiException;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.BasicHeader;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.reflect.Type;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.ApiRequest;

public abstract class LongPollQueryBuilder<T, R> extends ApiRequest<R>
{
    private static final Logger LOG;
    private static final Integer RETRY_ATTEMPTS;
    private static final int INCORRECT_TS_VALUE_ERROR_CODE = 1;
    private static final int TOKEN_EXPIRED_ERROR_CODE = 2;
    private static final String FAILED_CODE = "failed";
    private final Map<String, String> params;
    private final List<Header> headers;
    
    public LongPollQueryBuilder(final VkApiClient client, final URI url, final Type type) {
        super(url.toString(), client.getTransportClient(), LongPollQueryBuilder.RETRY_ATTEMPTS, type);
        this.params = new HashMap<String, String>();
        this.headers = new ArrayList<Header>();
    }
    
    private static String escape(final String data) {
        try {
            return URLEncoder.encode(data, "UTF-8");
        }
        catch (final UnsupportedEncodingException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    protected T key(final String key) {
        return this.unsafeParam("key", key);
    }
    
    public T unsafeParam(final String key, final String value) {
        this.params.put(key, value);
        return this.getThis();
    }
    
    public T unsafeParam(final String key, final int value) {
        return this.unsafeParam(key, Integer.toString(value));
    }
    
    private static String mapToGetString(final Map<String, String> params) {
        return params.entrySet().stream().map(entry -> entry.getKey() + "=" + ((entry.getValue() != null) ? escape(entry.getValue()) : "")).collect((Collector<? super Object, ?, String>)Collectors.joining("&"));
    }
    
    public T withHeader(final BasicHeader header) {
        this.headers.add(header);
        return this.getThis();
    }
    
    public T withHeaders(final List<BasicHeader> list) {
        this.headers.addAll(list);
        return this.getThis();
    }
    
    @Override
    protected String getBody() {
        return mapToGetString(this.build());
    }
    
    @Override
    protected Header[] getQueryHeaders() {
        final List<Header> result = new ArrayList<Header>(this.headers);
        return result.toArray(new Header[0]);
    }
    
    protected abstract T getThis();
    
    protected abstract Collection<String> essentialKeys();
    
    public Map<String, String> build() {
        if (!this.params.keySet().containsAll(this.essentialKeys())) {
            throw new IllegalArgumentException("Not all the keys are passed: essential keys are " + this.essentialKeys());
        }
        return Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.params);
    }
    
    @Override
    public R execute() throws ApiException, ClientException {
        return this.parseClientResponse(this.executeAsStringWithReturningFullInfo());
    }
    
    @Override
    public ClientResponseTypeable<R> executeTypeable() throws ApiExtendedException, ClientException {
        final ClientResponse response = this.executeAsStringWithReturningFullInfo();
        return new ClientResponseTypeable<R>(response.getStatusCode(), this.parseClientResponse(response), response.getHeaders());
    }
    
    private R parseClientResponse(final ClientResponse response) throws ClientException, ApiExtendedException {
        final String textResponse = response.getContent();
        final JsonReader jsonReader = new JsonReader(new StringReader(textResponse));
        final JsonObject json = (JsonObject)new JsonParser().parse(jsonReader);
        if (json.has("failed")) {
            final JsonPrimitive failedParam = json.getAsJsonPrimitive("failed");
            final int code = failedParam.getAsInt();
            final Error error = new Error().setErrorCode(LongPollServerTsException.ERROR_CODE).setErrorText("Incorrect 'ts' value");
            switch (code) {
                case 1: {
                    final int ts = json.getAsJsonPrimitive("ts").getAsInt();
                    error.setErrorMsg("\\'ts\\' value is incorrect, minimal value is 1, maximal value is " + ts);
                    throw new LongPollServerTsException(error, response.getStatusCode(), response.getHeaders());
                }
                case 2: {
                    error.setErrorMsg("Try to generate a new key.");
                    throw new LongPollServerKeyExpiredException(error, response.getStatusCode(), response.getHeaders());
                }
                default: {
                    throw new ClientException("Unknown LongPollServer exception, something went wrong.");
                }
            }
        }
        else {
            try {
                return this.getGson().fromJson(json, this.getResponseClass());
            }
            catch (final JsonSyntaxException e) {
                LongPollQueryBuilder.LOG.error("Invalid JSON: " + textResponse, (Throwable)e);
                throw new ClientException("Can't parse json response");
            }
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)LongPollQueryBuilder.class);
        RETRY_ATTEMPTS = 3;
    }
}
