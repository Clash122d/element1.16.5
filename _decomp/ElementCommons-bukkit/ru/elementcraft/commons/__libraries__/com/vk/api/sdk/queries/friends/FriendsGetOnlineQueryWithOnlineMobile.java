// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetOnlineOnlineMobileResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetOnlineQueryWithOnlineMobile extends AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobile, GetOnlineOnlineMobileResponse>
{
    public FriendsGetOnlineQueryWithOnlineMobile(final VkApiClient client, final UserActor actor, final Boolean onlineMobile) {
        super(client, "friends.getOnline", GetOnlineOnlineMobileResponse.class);
        this.accessToken(actor.getAccessToken());
        this.onlineMobile(onlineMobile);
    }
    
    @ApiParam("user_id")
    public FriendsGetOnlineQueryWithOnlineMobile userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobile, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("list_id")
    public FriendsGetOnlineQueryWithOnlineMobile listId(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobile, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @ApiParam("online_mobile")
    protected FriendsGetOnlineQueryWithOnlineMobile onlineMobile(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobile, R>)this).unsafeParam("online_mobile", (boolean)value);
    }
    
    @ApiParam("order")
    public FriendsGetOnlineQueryWithOnlineMobile order(final String value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobile, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("count")
    public FriendsGetOnlineQueryWithOnlineMobile count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobile, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetOnlineQueryWithOnlineMobile offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobile, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected FriendsGetOnlineQueryWithOnlineMobile getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
