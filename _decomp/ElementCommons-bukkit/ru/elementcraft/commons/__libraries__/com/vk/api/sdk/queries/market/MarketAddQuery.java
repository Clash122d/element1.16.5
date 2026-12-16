// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.AddResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketAddQuery extends AbstractQueryBuilder<MarketAddQuery, AddResponse>
{
    public MarketAddQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final String name, final String description, final Integer categoryId) {
        super(client, "market.add", AddResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.name(name);
        this.description(description);
        this.categoryId(categoryId);
    }
    
    public MarketAddQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.add", AddResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketAddQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("name")
    public MarketAddQuery name(final String value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("description")
    public MarketAddQuery description(final String value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("category_id")
    public MarketAddQuery categoryId(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("category_id", (int)value);
    }
    
    @ApiParam("price")
    public MarketAddQuery price(final Number value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("price", new Number[] { value });
    }
    
    @ApiParam("old_price")
    public MarketAddQuery oldPrice(final Number value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("old_price", new Number[] { value });
    }
    
    @ApiParam("deleted")
    public MarketAddQuery deleted(final Boolean value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("deleted", (boolean)value);
    }
    
    @ApiParam("main_photo_id")
    public MarketAddQuery mainPhotoId(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("main_photo_id", (int)value);
    }
    
    @ApiParam("url")
    public MarketAddQuery url(final String value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("url", value);
    }
    
    @ApiParam("is_main_variant")
    public MarketAddQuery isMainVariant(final Boolean value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("is_main_variant", (boolean)value);
    }
    
    @ApiParam("dimension_width")
    public MarketAddQuery dimensionWidth(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("dimension_width", (int)value);
    }
    
    @ApiParam("dimension_height")
    public MarketAddQuery dimensionHeight(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("dimension_height", (int)value);
    }
    
    @ApiParam("dimension_length")
    public MarketAddQuery dimensionLength(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("dimension_length", (int)value);
    }
    
    @ApiParam("weight")
    public MarketAddQuery weight(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("weight", (int)value);
    }
    
    @ApiParam("sku")
    public MarketAddQuery sku(final String value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("sku", value);
    }
    
    @ApiParam("stock_amount")
    public MarketAddQuery stockAmount(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("stock_amount", (int)value);
    }
    
    @ApiParam("photo_ids")
    public MarketAddQuery photoIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("photo_ids", value);
    }
    
    @ApiParam("photo_ids")
    public MarketAddQuery photoIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("photo_ids", value);
    }
    
    @ApiParam("video_ids")
    public MarketAddQuery videoIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("video_ids", value);
    }
    
    @ApiParam("video_ids")
    public MarketAddQuery videoIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("video_ids", value);
    }
    
    @ApiParam("variant_ids")
    public MarketAddQuery variantIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("variant_ids", value);
    }
    
    @ApiParam("variant_ids")
    public MarketAddQuery variantIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketAddQuery, R>)this).unsafeParam("variant_ids", value);
    }
    
    @Override
    protected MarketAddQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("name", "description", "owner_id", "category_id", "access_token");
    }
}
