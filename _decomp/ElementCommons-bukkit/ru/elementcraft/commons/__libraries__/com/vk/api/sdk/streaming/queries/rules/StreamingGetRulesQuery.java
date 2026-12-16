// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.rules;

import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.responses.StreamingGetRulesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors.StreamingActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.StreamingAbstractGetQuery;

public class StreamingGetRulesQuery extends StreamingAbstractGetQuery
{
    public StreamingGetRulesQuery(final VkStreamingApiClient client, final StreamingActor actor) {
        super(client, actor, "rules", StreamingGetRulesResponse.class);
    }
}
