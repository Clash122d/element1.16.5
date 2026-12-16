// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses.GetFollowersFieldsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UsersGetFollowersQueryWithFields extends AbstractQueryBuilder<UsersGetFollowersQueryWithFields, GetFollowersFieldsResponse>
{
    public UsersGetFollowersQueryWithFields(final VkApiClient client, final ServiceActor actor, final Fields... fields) {
        super(client, "users.getFollowers", GetFollowersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.fields(fields);
    }
    
    public UsersGetFollowersQueryWithFields(final VkApiClient client, final ServiceActor actor, final List<Fields> fields) {
        super(client, "users.getFollowers", GetFollowersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.fields(fields);
    }
    
    public UsersGetFollowersQueryWithFields(final VkApiClient client, final UserActor actor, final Fields... fields) {
        super(client, "users.getFollowers", GetFollowersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    public UsersGetFollowersQueryWithFields(final VkApiClient client, final UserActor actor, final List<Fields> fields) {
        super(client, "users.getFollowers", GetFollowersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    @ApiParam("user_id")
    public UsersGetFollowersQueryWithFields userId(final Long value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQueryWithFields, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("offset")
    public UsersGetFollowersQueryWithFields offset(final Integer value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQueryWithFields, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public UsersGetFollowersQueryWithFields count(final Integer value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQueryWithFields, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("name_case")
    public UsersGetFollowersQueryWithFields nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQueryWithFields, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("fields")
    protected UsersGetFollowersQueryWithFields fields(final Fields... value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQueryWithFields, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    protected UsersGetFollowersQueryWithFields fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<UsersGetFollowersQueryWithFields, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected UsersGetFollowersQueryWithFields getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
