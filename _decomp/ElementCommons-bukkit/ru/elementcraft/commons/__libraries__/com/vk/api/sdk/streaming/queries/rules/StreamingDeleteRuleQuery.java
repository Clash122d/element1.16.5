// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.rules;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.rules.payloads.StreamingDeleteRulePayload;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.responses.StreamingResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors.StreamingActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.StreamingAbstractDeleteQuery;

public class StreamingDeleteRuleQuery extends StreamingAbstractDeleteQuery
{
    public StreamingDeleteRuleQuery(final VkStreamingApiClient client, final StreamingActor actor, final String tag) {
        super(client, actor, "rules", StreamingResponse.class);
        this.setBody(new StreamingDeleteRulePayload(tag));
    }
}
