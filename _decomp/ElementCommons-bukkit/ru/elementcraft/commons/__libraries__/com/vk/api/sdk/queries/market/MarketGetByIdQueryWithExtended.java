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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetByIdExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetByIdQueryWithExtended extends AbstractQueryBuilder<MarketGetByIdQueryWithExtended, GetByIdExtendedResponse>
{
    public MarketGetByIdQueryWithExtended(final VkApiClient client, final UserActor actor, final String... itemIds) {
        super(client, "market.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.itemIds(itemIds);
        this.extended(true);
    }
    
    public MarketGetByIdQueryWithExtended(final VkApiClient client, final UserActor actor, final List<String> itemIds) {
        super(client, "market.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.itemIds(itemIds);
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected MarketGetByIdQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetByIdQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("item_ids")
    public MarketGetByIdQueryWithExtended itemIds(final String... value) {
        return ((AbstractQueryBuilder<MarketGetByIdQueryWithExtended, R>)this).unsafeParam("item_ids", value);
    }
    
    @ApiParam("item_ids")
    public MarketGetByIdQueryWithExtended itemIds(final List<String> value) {
        return ((AbstractQueryBuilder<MarketGetByIdQueryWithExtended, R>)this).unsafeParam("item_ids", value);
    }
    
    @Override
    protected MarketGetByIdQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_ids", "access_token");
    }
}
