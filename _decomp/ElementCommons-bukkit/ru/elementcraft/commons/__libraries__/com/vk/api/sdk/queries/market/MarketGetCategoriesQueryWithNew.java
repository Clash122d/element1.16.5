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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetCategoriesNewResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetCategoriesQueryWithNew extends AbstractQueryBuilder<MarketGetCategoriesQueryWithNew, GetCategoriesNewResponse>
{
    public MarketGetCategoriesQueryWithNew(final VkApiClient client, final UserActor actor) {
        super(client, "market.getCategories", GetCategoriesNewResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketGetCategoriesQueryWithNew groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetCategoriesQueryWithNew, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("album_id")
    public MarketGetCategoriesQueryWithNew albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetCategoriesQueryWithNew, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @Override
    protected MarketGetCategoriesQueryWithNew getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
