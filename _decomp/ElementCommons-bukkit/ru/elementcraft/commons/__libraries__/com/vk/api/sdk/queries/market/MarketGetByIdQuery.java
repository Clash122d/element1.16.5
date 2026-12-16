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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetByIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetByIdQuery extends AbstractQueryBuilder<MarketGetByIdQuery, GetByIdResponse>
{
    public MarketGetByIdQuery(final VkApiClient client, final UserActor actor, final String... itemIds) {
        super(client, "market.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.itemIds(itemIds);
    }
    
    public MarketGetByIdQuery(final VkApiClient client, final UserActor actor, final List<String> itemIds) {
        super(client, "market.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.itemIds(itemIds);
    }
    
    public MarketGetByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public MarketGetByIdQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetByIdQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("item_ids")
    public MarketGetByIdQuery itemIds(final String... value) {
        return ((AbstractQueryBuilder<MarketGetByIdQuery, R>)this).unsafeParam("item_ids", value);
    }
    
    @ApiParam("item_ids")
    public MarketGetByIdQuery itemIds(final List<String> value) {
        return ((AbstractQueryBuilder<MarketGetByIdQuery, R>)this).unsafeParam("item_ids", value);
    }
    
    @Override
    protected MarketGetByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_ids", "access_token");
    }
}
