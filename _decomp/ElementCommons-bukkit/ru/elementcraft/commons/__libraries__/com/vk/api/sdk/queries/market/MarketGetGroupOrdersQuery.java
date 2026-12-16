// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetGroupOrdersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetGroupOrdersQuery extends AbstractQueryBuilder<MarketGetGroupOrdersQuery, GetGroupOrdersResponse>
{
    public MarketGetGroupOrdersQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "market.getGroupOrders", GetGroupOrdersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MarketGetGroupOrdersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getGroupOrders", GetGroupOrdersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketGetGroupOrdersQuery groupId(final String value) {
        return ((AbstractQueryBuilder<MarketGetGroupOrdersQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("offset")
    public MarketGetGroupOrdersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetGroupOrdersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketGetGroupOrdersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetGroupOrdersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected MarketGetGroupOrdersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
