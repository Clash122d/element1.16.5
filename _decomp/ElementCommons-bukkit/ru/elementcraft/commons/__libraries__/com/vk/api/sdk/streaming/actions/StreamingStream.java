// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.actions;

import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.stream.StreamingStreamQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.StreamingEventHandler;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors.StreamingActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;

public class StreamingStream extends StreamingAbstractAction
{
    public StreamingStream(final VkStreamingApiClient streamingClient) {
        super(streamingClient);
    }
    
    public StreamingStreamQuery get(final StreamingActor actor, final StreamingEventHandler handler) throws ExecutionException, InterruptedException {
        return new StreamingStreamQuery(this.getClient(), actor, handler);
    }
}
