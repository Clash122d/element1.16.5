// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsDeleteAppRequestsQuery extends AbstractQueryBuilder<AppsDeleteAppRequestsQuery, OkResponse>
{
    public AppsDeleteAppRequestsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.deleteAppRequests", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected AppsDeleteAppRequestsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
