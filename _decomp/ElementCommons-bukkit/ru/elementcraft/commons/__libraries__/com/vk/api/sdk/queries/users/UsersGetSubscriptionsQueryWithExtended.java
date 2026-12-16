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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses.GetSubscriptionsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UsersGetSubscriptionsQueryWithExtended extends AbstractQueryBuilder<UsersGetSubscriptionsQueryWithExtended, GetSubscriptionsExtendedResponse>
{
    public UsersGetSubscriptionsQueryWithExtended(final VkApiClient client, final ServiceActor actor) {
        super(client, "users.getSubscriptions", GetSubscriptionsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.extended(true);
    }
    
    public UsersGetSubscriptionsQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "users.getSubscriptions", GetSubscriptionsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("user_id")
    public UsersGetSubscriptionsQueryWithExtended userId(final Long value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQueryWithExtended, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("extended")
    protected UsersGetSubscriptionsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("offset")
    public UsersGetSubscriptionsQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public UsersGetSubscriptionsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    public UsersGetSubscriptionsQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public UsersGetSubscriptionsQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<UsersGetSubscriptionsQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected UsersGetSubscriptionsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
