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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.store.responses.GetStickersKeywordsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoreGetStickersKeywordsQuery extends AbstractQueryBuilder<StoreGetStickersKeywordsQuery, GetStickersKeywordsResponse>
{
    public StoreGetStickersKeywordsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "store.getStickersKeywords", GetStickersKeywordsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("aliases")
    public StoreGetStickersKeywordsQuery aliases(final Boolean value) {
        return ((AbstractQueryBuilder<StoreGetStickersKeywordsQuery, R>)this).unsafeParam("aliases", (boolean)value);
    }
    
    @ApiParam("all_products")
    public StoreGetStickersKeywordsQuery allProducts(final Boolean value) {
        return ((AbstractQueryBuilder<StoreGetStickersKeywordsQuery, R>)this).unsafeParam("all_products", (boolean)value);
    }
    
    @ApiParam("need_stickers")
    public StoreGetStickersKeywordsQuery needStickers(final Boolean value) {
        return ((AbstractQueryBuilder<StoreGetStickersKeywordsQuery, R>)this).unsafeParam("need_stickers", (boolean)value);
    }
    
    @ApiParam("stickers_ids")
    public StoreGetStickersKeywordsQuery stickersIds(final Integer... value) {
        return ((AbstractQueryBuilder<StoreGetStickersKeywordsQuery, R>)this).unsafeParam("stickers_ids", value);
    }
    
    @ApiParam("stickers_ids")
    public StoreGetStickersKeywordsQuery stickersIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<StoreGetStickersKeywordsQuery, R>)this).unsafeParam("stickers_ids", value);
    }
    
    @ApiParam("products_ids")
    public StoreGetStickersKeywordsQuery productsIds(final Integer... value) {
        return ((AbstractQueryBuilder<StoreGetStickersKeywordsQuery, R>)this).unsafeParam("products_ids", value);
    }
    
    @ApiParam("products_ids")
    public StoreGetStickersKeywordsQuery productsIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<StoreGetStickersKeywordsQuery, R>)this).unsafeParam("products_ids", value);
    }
    
    @Override
    protected StoreGetStickersKeywordsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
