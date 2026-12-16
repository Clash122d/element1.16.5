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

public class MarketFilterCategoriesQueryWithNew extends AbstractQueryBuilder<MarketFilterCategoriesQueryWithNew, GetCategoriesNewResponse>
{
    public MarketFilterCategoriesQueryWithNew(final VkApiClient client, final UserActor actor) {
        super(client, "market.filterCategories", GetCategoriesNewResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("category_id")
    public MarketFilterCategoriesQueryWithNew categoryId(final Integer value) {
        return ((AbstractQueryBuilder<MarketFilterCategoriesQueryWithNew, R>)this).unsafeParam("category_id", (int)value);
    }
    
    @ApiParam("query")
    public MarketFilterCategoriesQueryWithNew query(final String value) {
        return ((AbstractQueryBuilder<MarketFilterCategoriesQueryWithNew, R>)this).unsafeParam("query", value);
    }
    
    @ApiParam("count")
    public MarketFilterCategoriesQueryWithNew count(final Integer value) {
        return ((AbstractQueryBuilder<MarketFilterCategoriesQueryWithNew, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected MarketFilterCategoriesQueryWithNew getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
