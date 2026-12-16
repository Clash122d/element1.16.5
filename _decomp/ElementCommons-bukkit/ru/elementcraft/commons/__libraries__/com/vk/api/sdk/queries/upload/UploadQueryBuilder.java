// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.BasicHeader;
import java.util.Collection;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSyntaxException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.UploadException;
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
import java.util.ArrayList;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.io.File;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import java.util.List;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.ApiRequest;

public abstract class UploadQueryBuilder<T, R> extends ApiRequest<R>
{
    private static final Logger LOG;
    private final List<Header> headers;
    private final Map<String, File> files;
    
    public UploadQueryBuilder(final VkApiClient client, final String uploadUrl, final Map<String, File> files, final Type type) {
        super(uploadUrl, client.getTransportClient(), 0, type);
        this.headers = new ArrayList<Header>();
        this.files = files;
    }
    
    protected abstract T getThis();
    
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
        final JsonObject json = (JsonObject)JsonParser.parseReader(jsonReader);
        if (json.has("error")) {
            final Error error = new Error().setErrorCode(0).setErrorText(textResponse).setErrorMsg("");
            final UploadException uploadException = new UploadException(error, response.getStatusCode(), response.getHeaders());
            UploadQueryBuilder.LOG.error("API error", (Throwable)uploadException);
            throw uploadException;
        }
        final JsonElement json_response = json.has("response") ? json.get("response") : json;
        try {
            return this.getGson().fromJson(json_response, this.getResponseClass());
        }
        catch (final JsonSyntaxException e) {
            UploadQueryBuilder.LOG.error("Invalid JSON: " + textResponse, (Throwable)e);
            throw new ClientException("Can't parse json response");
        }
    }
    
    @Override
    public ClientResponse executeAsStringWithReturningFullInfo() throws ClientException {
        ClientResponse response;
        try {
            if (this.files != null) {
                response = this.getClient().post(this.getUrl(), this.files);
            }
            else {
                response = this.getClient().post(this.getUrl());
            }
        }
        catch (final IOException e) {
            UploadQueryBuilder.LOG.error("Problems with request: " + this.getUrl(), (Throwable)e);
            throw new ClientException("I/O exception");
        }
        if (response.getStatusCode() != 200) {
            UploadQueryBuilder.LOG.error("Invalid HTTP status " + response.getStatusCode() + " from " + this.getUrl());
            throw new ClientException("Internal API server error");
        }
        return response;
    }
    
    @Override
    public String executeAsString() throws ClientException {
        return this.executeAsStringWithReturningFullInfo().getContent();
    }
    
    @Override
    protected String getBody() {
        throw new UnsupportedOperationException("not supported");
    }
    
    @Override
    protected Header[] getQueryHeaders() {
        final List<Header> result = new ArrayList<Header>(this.headers);
        return result.toArray(new Header[0]);
    }
    
    public T withHeader(final BasicHeader header) {
        this.headers.add(header);
        return this.getThis();
    }
    
    public T withHeaders(final List<BasicHeader> list) {
        this.headers.addAll(list);
        return this.getThis();
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)UploadQueryBuilder.class);
    }
}
