// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetPropertiesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetPropertiesQuery extends AbstractQueryBuilder<MarketGetPropertiesQuery, GetPropertiesResponse>
{
    public MarketGetPropertiesQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "market.getProperties", GetPropertiesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public MarketGetPropertiesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getProperties", GetPropertiesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketGetPropertiesQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetPropertiesQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected MarketGetPropertiesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
