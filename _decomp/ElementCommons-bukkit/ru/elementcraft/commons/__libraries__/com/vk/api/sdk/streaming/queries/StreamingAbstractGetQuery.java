// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries;

import org.slf4j.LoggerFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.exceptions.StreamingClientException;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors.StreamingActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;
import org.slf4j.Logger;

public abstract class StreamingAbstractGetQuery extends StreamingAbstractQuery
{
    private static final Logger LOG;
    private static final String CONTENT_TYPE = "application/json";
    
    public StreamingAbstractGetQuery(final VkStreamingApiClient client, final StreamingActor actor, final String path, final Type responseClass) {
        super(client, actor, path, responseClass);
    }
    
    @Override
    public String executeAsString() throws StreamingClientException {
        try {
            return this.getHttpClient().get(this.getUrl(), "application/json").getContent();
        }
        catch (final IOException e) {
            StreamingAbstractGetQuery.LOG.error("Problems with request: " + this.getUrl(), (Throwable)e);
            throw new StreamingClientException("I/O exception");
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)StreamingAbstractGetQuery.class);
    }
}
