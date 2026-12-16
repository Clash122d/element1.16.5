// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.EditOrderPaymentStatus;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketEditOrderQuery extends AbstractQueryBuilder<MarketEditOrderQuery, OkResponse>
{
    public MarketEditOrderQuery(final VkApiClient client, final GroupActor actor, final Long userId, final Integer orderId) {
        super(client, "market.editOrder", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.userId(userId);
        this.orderId(orderId);
    }
    
    public MarketEditOrderQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "market.editOrder", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MarketEditOrderQuery(final VkApiClient client, final UserActor actor, final Long userId, final Integer orderId) {
        super(client, "market.editOrder", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.userId(userId);
        this.orderId(orderId);
    }
    
    public MarketEditOrderQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.editOrder", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public MarketEditOrderQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("order_id")
    public MarketEditOrderQuery orderId(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("order_id", (int)value);
    }
    
    @ApiParam("merchant_comment")
    public MarketEditOrderQuery merchantComment(final String value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("merchant_comment", value);
    }
    
    @ApiParam("status")
    public MarketEditOrderQuery status(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("status", (int)value);
    }
    
    @ApiParam("track_number")
    public MarketEditOrderQuery trackNumber(final String value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("track_number", value);
    }
    
    @ApiParam("payment_status")
    public MarketEditOrderQuery paymentStatus(final EditOrderPaymentStatus value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("payment_status", (EnumParam)value);
    }
    
    @ApiParam("delivery_price")
    public MarketEditOrderQuery deliveryPrice(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("delivery_price", (int)value);
    }
    
    @ApiParam("width")
    public MarketEditOrderQuery width(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("width", (int)value);
    }
    
    @ApiParam("length")
    public MarketEditOrderQuery length(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("length", (int)value);
    }
    
    @ApiParam("height")
    public MarketEditOrderQuery height(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("height", (int)value);
    }
    
    @ApiParam("weight")
    public MarketEditOrderQuery weight(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("weight", (int)value);
    }
    
    @ApiParam("comment_for_user")
    public MarketEditOrderQuery commentForUser(final String value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("comment_for_user", value);
    }
    
    @ApiParam("receipt_link")
    public MarketEditOrderQuery receiptLink(final String value) {
        return ((AbstractQueryBuilder<MarketEditOrderQuery, R>)this).unsafeParam("receipt_link", value);
    }
    
    @Override
    protected MarketEditOrderQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("order_id", "user_id", "access_token");
    }
}
