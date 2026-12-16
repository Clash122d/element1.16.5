// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.store;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.store.responses.GetProductsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoreGetProductsQuery extends AbstractQueryBuilder<StoreGetProductsQuery, GetProductsResponse>
{
    public StoreGetProductsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "store.getProducts", GetProductsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public StoreGetProductsQuery type(final String value) {
        return ((AbstractQueryBuilder<StoreGetProductsQuery, R>)this).unsafeParam("type", value);
    }
    
    @ApiParam("merchant")
    public StoreGetProductsQuery merchant(final String value) {
        return ((AbstractQueryBuilder<StoreGetProductsQuery, R>)this).unsafeParam("merchant", value);
    }
    
    @ApiParam("section")
    public StoreGetProductsQuery section(final String value) {
        return ((AbstractQueryBuilder<StoreGetProductsQuery, R>)this).unsafeParam("section", value);
    }
    
    @ApiParam("extended")
    public StoreGetProductsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<StoreGetProductsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("product_ids")
    public StoreGetProductsQuery productIds(final Integer... value) {
        return ((AbstractQueryBuilder<StoreGetProductsQuery, R>)this).unsafeParam("product_ids", value);
    }
    
    @ApiParam("product_ids")
    public StoreGetProductsQuery productIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<StoreGetProductsQuery, R>)this).unsafeParam("product_ids", value);
    }
    
    @ApiParam("filters")
    public StoreGetProductsQuery filters(final String... value) {
        return ((AbstractQueryBuilder<StoreGetProductsQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("filters")
    public StoreGetProductsQuery filters(final List<String> value) {
        return ((AbstractQueryBuilder<StoreGetProductsQuery, R>)this).unsafeParam("filters", value);
    }
    
    @Override
    protected StoreGetProductsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
