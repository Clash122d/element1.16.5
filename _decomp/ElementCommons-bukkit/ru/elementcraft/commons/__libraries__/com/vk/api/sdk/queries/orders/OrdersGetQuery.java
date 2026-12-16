// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders.responses.GetResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OrdersGetQuery extends AbstractQueryBuilder<OrdersGetQuery, List<GetResponse>>
{
    public OrdersGetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "orders.get", Utils.buildParametrizedType(List.class, GetResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("offset")
    public OrdersGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<OrdersGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public OrdersGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<OrdersGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("test_mode")
    public OrdersGetQuery testMode(final Boolean value) {
        return ((AbstractQueryBuilder<OrdersGetQuery, R>)this).unsafeParam("test_mode", (boolean)value);
    }
    
    @Override
    protected OrdersGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
