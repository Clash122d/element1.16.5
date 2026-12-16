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

public class MarketRestoreQuery extends AbstractQueryBuilder<MarketRestoreQuery, OkResponse>
{
    public MarketRestoreQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer itemId) {
        super(client, "market.restore", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemId(itemId);
    }
    
    public MarketRestoreQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.restore", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketRestoreQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketRestoreQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public MarketRestoreQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<MarketRestoreQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @Override
    protected MarketRestoreQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "owner_id", "access_token");
    }
}
