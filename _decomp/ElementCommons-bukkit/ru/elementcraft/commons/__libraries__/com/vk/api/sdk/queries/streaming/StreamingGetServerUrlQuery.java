// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.streaming;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming.responses.GetServerUrlResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StreamingGetServerUrlQuery extends AbstractQueryBuilder<StreamingGetServerUrlQuery, GetServerUrlResponse>
{
    public StreamingGetServerUrlQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "streaming.getServerUrl", GetServerUrlResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @Override
    protected StreamingGetServerUrlQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
