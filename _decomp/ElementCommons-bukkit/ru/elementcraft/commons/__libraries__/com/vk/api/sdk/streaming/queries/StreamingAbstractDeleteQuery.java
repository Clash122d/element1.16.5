// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries;

import org.slf4j.LoggerFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.exceptions.StreamingClientException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.StringUtils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors.StreamingActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;
import org.slf4j.Logger;

public abstract class StreamingAbstractDeleteQuery extends StreamingAbstractQuery
{
    private static final Logger LOG;
    private static final String CONTENT_TYPE = "application/json";
    private String body;
    
    public StreamingAbstractDeleteQuery(final VkStreamingApiClient client, final StreamingActor actor, final String path, final Type responseClass) {
        super(client, actor, path, responseClass);
    }
    
    @Override
    public String executeAsString() throws StreamingClientException {
        try {
            if (StringUtils.isNotEmpty(this.body)) {
                return this.getHttpClient().delete(this.getUrl(), this.body, "application/json").getContent();
            }
            return this.getHttpClient().delete(this.getUrl(), null, "application/json").getContent();
        }
        catch (final IOException e) {
            StreamingAbstractDeleteQuery.LOG.error("Problems with request: " + this.getUrl(), (Throwable)e);
            throw new StreamingClientException("I/O exception");
        }
    }
    
    protected void setBody(final Object object) {
        this.body = this.getGson().toJson(object);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)StreamingAbstractDeleteQuery.class);
    }
}
