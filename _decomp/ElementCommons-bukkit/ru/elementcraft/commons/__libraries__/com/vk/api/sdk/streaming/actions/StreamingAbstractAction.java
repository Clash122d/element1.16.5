// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;

public abstract class StreamingAbstractAction
{
    private VkStreamingApiClient streamingClient;
    
    public StreamingAbstractAction(final VkStreamingApiClient streamingClient) {
        this.streamingClient = streamingClient;
    }
    
    protected VkStreamingApiClient getClient() {
        return this.streamingClient;
    }
}
