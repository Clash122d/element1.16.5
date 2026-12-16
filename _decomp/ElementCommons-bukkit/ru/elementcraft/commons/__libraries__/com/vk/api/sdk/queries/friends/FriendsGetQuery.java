// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.GetOrder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetQuery extends AbstractQueryBuilder<FriendsGetQuery, GetResponse>
{
    public FriendsGetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "friends.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public FriendsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FriendsGetQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("order")
    public FriendsGetQuery order(final GetOrder value) {
        return ((AbstractQueryBuilder<FriendsGetQuery, R>)this).unsafeParam("order", (EnumParam)value);
    }
    
    @ApiParam("list_id")
    public FriendsGetQuery listId(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetQuery, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @ApiParam("count")
    public FriendsGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("ref")
    public FriendsGetQuery ref(final String value) {
        return ((AbstractQueryBuilder<FriendsGetQuery, R>)this).unsafeParam("ref", value);
    }
    
    @ApiParam("fields")
    public FriendsGetQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<FriendsGetQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FriendsGetQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FriendsGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FriendsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
