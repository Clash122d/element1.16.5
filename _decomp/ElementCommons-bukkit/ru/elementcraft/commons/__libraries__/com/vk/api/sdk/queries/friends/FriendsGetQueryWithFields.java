// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.GetOrder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetFieldsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetQueryWithFields extends AbstractQueryBuilder<FriendsGetQueryWithFields, GetFieldsResponse>
{
    public FriendsGetQueryWithFields(final VkApiClient client, final ServiceActor actor, final Fields... fields) {
        super(client, "friends.get", GetFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.fields(fields);
    }
    
    public FriendsGetQueryWithFields(final VkApiClient client, final ServiceActor actor, final List<Fields> fields) {
        super(client, "friends.get", GetFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.fields(fields);
    }
    
    public FriendsGetQueryWithFields(final VkApiClient client, final UserActor actor, final Fields... fields) {
        super(client, "friends.get", GetFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    public FriendsGetQueryWithFields(final VkApiClient client, final UserActor actor, final List<Fields> fields) {
        super(client, "friends.get", GetFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    @ApiParam("user_id")
    public FriendsGetQueryWithFields userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetQueryWithFields, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("order")
    public FriendsGetQueryWithFields order(final GetOrder value) {
        return ((AbstractQueryBuilder<FriendsGetQueryWithFields, R>)this).unsafeParam("order", (EnumParam)value);
    }
    
    @ApiParam("list_id")
    public FriendsGetQueryWithFields listId(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetQueryWithFields, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @ApiParam("count")
    public FriendsGetQueryWithFields count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetQueryWithFields, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetQueryWithFields offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetQueryWithFields, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("ref")
    public FriendsGetQueryWithFields ref(final String value) {
        return ((AbstractQueryBuilder<FriendsGetQueryWithFields, R>)this).unsafeParam("ref", value);
    }
    
    @ApiParam("fields")
    protected FriendsGetQueryWithFields fields(final Fields... value) {
        return ((AbstractQueryBuilder<FriendsGetQueryWithFields, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    protected FriendsGetQueryWithFields fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FriendsGetQueryWithFields, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FriendsGetQueryWithFields getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
