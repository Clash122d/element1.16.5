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

public class MarketReorderItemsQuery extends AbstractQueryBuilder<MarketReorderItemsQuery, OkResponse>
{
    public MarketReorderItemsQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer itemId) {
        super(client, "market.reorderItems", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemId(itemId);
    }
    
    public MarketReorderItemsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.reorderItems", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketReorderItemsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketReorderItemsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public MarketReorderItemsQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketReorderItemsQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("item_id")
    public MarketReorderItemsQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<MarketReorderItemsQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("before")
    public MarketReorderItemsQuery before(final Integer value) {
        return ((AbstractQueryBuilder<MarketReorderItemsQuery, R>)this).unsafeParam("before", (int)value);
    }
    
    @ApiParam("after")
    public MarketReorderItemsQuery after(final Integer value) {
        return ((AbstractQueryBuilder<MarketReorderItemsQuery, R>)this).unsafeParam("after", (int)value);
    }
    
    @Override
    protected MarketReorderItemsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "owner_id", "access_token");
    }
}
