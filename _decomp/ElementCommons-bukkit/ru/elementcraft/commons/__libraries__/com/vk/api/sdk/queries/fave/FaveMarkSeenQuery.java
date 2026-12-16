// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveMarkSeenQuery extends AbstractQueryBuilder<FaveMarkSeenQuery, BoolResponse>
{
    public FaveMarkSeenQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.markSeen", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected FaveMarkSeenQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
