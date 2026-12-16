// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetScoreQuery extends AbstractQueryBuilder<AppsGetScoreQuery, Integer>
{
    public AppsGetScoreQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.getScore", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public AppsGetScoreQuery userId(final Long value) {
        return ((AbstractQueryBuilder<AppsGetScoreQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected AppsGetScoreQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
