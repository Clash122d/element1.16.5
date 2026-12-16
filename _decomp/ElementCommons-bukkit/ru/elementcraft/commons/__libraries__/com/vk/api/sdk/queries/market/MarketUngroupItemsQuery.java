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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketUngroupItemsQuery extends AbstractQueryBuilder<MarketUngroupItemsQuery, OkResponse>
{
    public MarketUngroupItemsQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer itemGroupId) {
        super(client, "market.ungroupItems", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.itemGroupId(itemGroupId);
    }
    
    public MarketUngroupItemsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.ungroupItems", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketUngroupItemsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketUngroupItemsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("item_group_id")
    public MarketUngroupItemsQuery itemGroupId(final Integer value) {
        return ((AbstractQueryBuilder<MarketUngroupItemsQuery, R>)this).unsafeParam("item_group_id", (int)value);
    }
    
    @Override
    protected MarketUngroupItemsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token", "item_group_id");
    }
}
