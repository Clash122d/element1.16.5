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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketEditQuery extends AbstractQueryBuilder<MarketEditQuery, OkResponse>
{
    public MarketEditQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer itemId) {
        super(client, "market.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemId(itemId);
    }
    
    public MarketEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketEditQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public MarketEditQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("name")
    public MarketEditQuery name(final String value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("description")
    public MarketEditQuery description(final String value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("category_id")
    public MarketEditQuery categoryId(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("category_id", (int)value);
    }
    
    @ApiParam("price")
    public MarketEditQuery price(final Number value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("price", new Number[] { value });
    }
    
    @ApiParam("old_price")
    public MarketEditQuery oldPrice(final Number value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("old_price", new Number[] { value });
    }
    
    @ApiParam("deleted")
    public MarketEditQuery deleted(final Boolean value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("deleted", (boolean)value);
    }
    
    @ApiParam("main_photo_id")
    public MarketEditQuery mainPhotoId(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("main_photo_id", (int)value);
    }
    
    @ApiParam("url")
    public MarketEditQuery url(final String value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("url", value);
    }
    
    @ApiParam("is_main_variant")
    public MarketEditQuery isMainVariant(final Boolean value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("is_main_variant", (boolean)value);
    }
    
    @ApiParam("dimension_width")
    public MarketEditQuery dimensionWidth(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("dimension_width", (int)value);
    }
    
    @ApiParam("dimension_height")
    public MarketEditQuery dimensionHeight(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("dimension_height", (int)value);
    }
    
    @ApiParam("dimension_length")
    public MarketEditQuery dimensionLength(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("dimension_length", (int)value);
    }
    
    @ApiParam("weight")
    public MarketEditQuery weight(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("weight", (int)value);
    }
    
    @ApiParam("sku")
    public MarketEditQuery sku(final String value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("sku", value);
    }
    
    @ApiParam("stock_amount")
    public MarketEditQuery stockAmount(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("stock_amount", (int)value);
    }
    
    @ApiParam("photo_ids")
    public MarketEditQuery photoIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("photo_ids", value);
    }
    
    @ApiParam("photo_ids")
    public MarketEditQuery photoIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("photo_ids", value);
    }
    
    @ApiParam("video_ids")
    public MarketEditQuery videoIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("video_ids", value);
    }
    
    @ApiParam("video_ids")
    public MarketEditQuery videoIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("video_ids", value);
    }
    
    @ApiParam("variant_ids")
    public MarketEditQuery variantIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("variant_ids", value);
    }
    
    @ApiParam("variant_ids")
    public MarketEditQuery variantIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketEditQuery, R>)this).unsafeParam("variant_ids", value);
    }
    
    @Override
    protected MarketEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "owner_id", "access_token");
    }
}
