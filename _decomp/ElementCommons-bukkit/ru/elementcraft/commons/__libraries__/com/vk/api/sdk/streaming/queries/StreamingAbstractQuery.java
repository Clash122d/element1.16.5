// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.longpoll.LongPollQueryBuilder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.exceptions.StreamingApiException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSyntaxException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.responses.StreamingResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.exceptions.StreamingClientException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors.StreamingActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.TransportClient;
import org.slf4j.Logger;

public abstract class StreamingAbstractQuery
{
    private static final Logger LOG;
    private TransportClient httpClient;
    private Gson gson;
    private Type responseClass;
    private String url;
    
    public StreamingAbstractQuery(final VkStreamingApiClient client, final StreamingActor actor, final String path, final Type responseClass) {
        this.responseClass = responseClass;
        this.gson = client.getGson();
        this.httpClient = client.getTransportClient();
        this.url = this.buildUrl(actor, path);
    }
    
    TransportClient getHttpClient() {
        return this.httpClient;
    }
    
    Gson getGson() {
        return this.gson;
    }
    
    String getUrl() {
        return this.url;
    }
    
    private String buildUrl(final StreamingActor actor, final String path) {
        return "https://" + actor.getEndpoint() + "/" + path + "?key=" + actor.getKey();
    }
    
    public abstract String executeAsString() throws StreamingClientException;
    
    public <T extends StreamingResponse> T execute() throws StreamingClientException, StreamingApiException {
        final String json = this.executeAsString();
        T response;
        try {
            response = this.gson.fromJson(json, this.responseClass);
        }
        catch (final JsonSyntaxException e) {
            StreamingAbstractQuery.LOG.error("Invalid JSON: " + json, (Throwable)e);
            throw new StreamingClientException("Can't parse json response");
        }
        if (response.getError() != null) {
            throw new StreamingApiException(response.getError());
        }
        return response;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)LongPollQueryBuilder.class);
    }
}
