// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses.GetFollowersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UsersGetFollowersQuery extends AbstractQueryBuilder<UsersGetFollowersQuery, GetFollowersResponse>
{
    public UsersGetFollowersQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "users.getFollowers", GetFollowersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public UsersGetFollowersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "users.getFollowers", GetFollowersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public UsersGetFollowersQuery userId(final Long value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("offset")
    public UsersGetFollowersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public UsersGetFollowersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("name_case")
    public UsersGetFollowersQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("fields")
    public UsersGetFollowersQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public UsersGetFollowersQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected UsersGetFollowersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
