// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.streaming.StreamingGetStemQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.streaming.StreamingGetStatsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.streaming.StreamingGetServerUrlQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Streaming extends AbstractAction
{
    public Streaming(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("streaming.getServerUrl")
    public StreamingGetServerUrlQuery getServerUrl(final ServiceActor actor) {
        return new StreamingGetServerUrlQuery(this.getClient(), actor);
    }
    
    @ApiMethod("streaming.getStats")
    public StreamingGetStatsQuery getStats(final ServiceActor actor) {
        return new StreamingGetStatsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("streaming.getStem")
    public StreamingGetStemQuery getStem(final ServiceActor actor, final String word) {
        return new StreamingGetStemQuery(this.getClient(), actor, word);
    }
    
    @ApiMethod("streaming.getStem")
    public StreamingGetStemQuery getStem(final ServiceActor actor) {
        return new StreamingGetStemQuery(this.getClient(), actor);
    }
}
