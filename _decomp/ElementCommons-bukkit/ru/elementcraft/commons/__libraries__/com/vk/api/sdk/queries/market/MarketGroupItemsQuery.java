// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GroupItemsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGroupItemsQuery extends AbstractQueryBuilder<MarketGroupItemsQuery, GroupItemsResponse>
{
    public MarketGroupItemsQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer... itemIds) {
        super(client, "market.groupItems", GroupItemsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.itemIds(itemIds);
    }
    
    public MarketGroupItemsQuery(final VkApiClient client, final UserActor actor, final Long groupId, final List<Integer> itemIds) {
        super(client, "market.groupItems", GroupItemsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.itemIds(itemIds);
    }
    
    public MarketGroupItemsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.groupItems", GroupItemsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketGroupItemsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketGroupItemsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("item_group_id")
    public MarketGroupItemsQuery itemGroupId(final Integer value) {
        return ((AbstractQueryBuilder<MarketGroupItemsQuery, R>)this).unsafeParam("item_group_id", (int)value);
    }
    
    @ApiParam("item_ids")
    public MarketGroupItemsQuery itemIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketGroupItemsQuery, R>)this).unsafeParam("item_ids", value);
    }
    
    @ApiParam("item_ids")
    public MarketGroupItemsQuery itemIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketGroupItemsQuery, R>)this).unsafeParam("item_ids", value);
    }
    
    @Override
    protected MarketGroupItemsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "item_ids", "access_token");
    }
}
