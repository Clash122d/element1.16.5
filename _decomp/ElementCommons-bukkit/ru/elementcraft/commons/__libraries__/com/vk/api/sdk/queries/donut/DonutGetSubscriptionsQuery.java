// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.donut;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.donut.responses.GetSubscriptionsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DonutGetSubscriptionsQuery extends AbstractQueryBuilder<DonutGetSubscriptionsQuery, GetSubscriptionsResponse>
{
    public DonutGetSubscriptionsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "donut.getSubscriptions", GetSubscriptionsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public DonutGetSubscriptionsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DonutGetSubscriptionsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DonutGetSubscriptionsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DonutGetSubscriptionsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    public DonutGetSubscriptionsQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<DonutGetSubscriptionsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public DonutGetSubscriptionsQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<DonutGetSubscriptionsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected DonutGetSubscriptionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
