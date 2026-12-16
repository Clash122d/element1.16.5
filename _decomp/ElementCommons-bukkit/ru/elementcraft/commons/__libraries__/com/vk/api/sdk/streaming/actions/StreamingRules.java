// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.rules.StreamingDeleteRuleQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.rules.StreamingAddRuleQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.exceptions.StreamingApiException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.exceptions.StreamingClientException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.rules.StreamingGetRulesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors.StreamingActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;

public class StreamingRules extends StreamingAbstractAction
{
    public StreamingRules(final VkStreamingApiClient streamingClient) {
        super(streamingClient);
    }
    
    public StreamingGetRulesQuery get(final StreamingActor actor) throws StreamingClientException, StreamingApiException {
        return new StreamingGetRulesQuery(this.getClient(), actor);
    }
    
    public StreamingAddRuleQuery add(final StreamingActor actor, final String tag, final String value) throws StreamingClientException, StreamingApiException {
        return new StreamingAddRuleQuery(this.getClient(), actor, tag, value);
    }
    
    public StreamingDeleteRuleQuery delete(final StreamingActor actor, final String tag) throws StreamingClientException, StreamingApiException {
        return new StreamingDeleteRuleQuery(this.getClient(), actor, tag);
    }
}
