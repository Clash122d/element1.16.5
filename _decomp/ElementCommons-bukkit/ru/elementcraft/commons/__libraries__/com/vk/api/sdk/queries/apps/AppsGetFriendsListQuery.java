// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.GetFriendsListType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetFriendsListResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetFriendsListQuery extends AbstractQueryBuilder<AppsGetFriendsListQuery, GetFriendsListResponse>
{
    public AppsGetFriendsListQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.getFriendsList", GetFriendsListResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public AppsGetFriendsListQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("count")
    public AppsGetFriendsListQuery count(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public AppsGetFriendsListQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("type")
    public AppsGetFriendsListQuery type(final GetFriendsListType value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("query")
    public AppsGetFriendsListQuery query(final String value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQuery, R>)this).unsafeParam("query", value);
    }
    
    @ApiParam("fields")
    public AppsGetFriendsListQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public AppsGetFriendsListQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected AppsGetFriendsListQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
