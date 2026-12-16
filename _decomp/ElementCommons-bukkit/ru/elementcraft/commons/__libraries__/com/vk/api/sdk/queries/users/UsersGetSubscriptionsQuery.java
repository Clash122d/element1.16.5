// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses.GetSubscriptionsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UsersGetSubscriptionsQuery extends AbstractQueryBuilder<UsersGetSubscriptionsQuery, GetSubscriptionsResponse>
{
    public UsersGetSubscriptionsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "users.getSubscriptions", GetSubscriptionsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public UsersGetSubscriptionsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "users.getSubscriptions", GetSubscriptionsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public UsersGetSubscriptionsQuery userId(final Long value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("extended")
    public UsersGetSubscriptionsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("offset")
    public UsersGetSubscriptionsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public UsersGetSubscriptionsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    public UsersGetSubscriptionsQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public UsersGetSubscriptionsQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected UsersGetSubscriptionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
