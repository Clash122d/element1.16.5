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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetOnlineOnlineMobileExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetOnlineQueryWithOnlineMobileExtended extends AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobileExtended, GetOnlineOnlineMobileExtendedResponse>
{
    public FriendsGetOnlineQueryWithOnlineMobileExtended(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getOnline", GetOnlineOnlineMobileExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FriendsGetOnlineQueryWithOnlineMobileExtended userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobileExtended, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("list_id")
    public FriendsGetOnlineQueryWithOnlineMobileExtended listId(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobileExtended, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @ApiParam("online_mobile")
    public FriendsGetOnlineQueryWithOnlineMobileExtended onlineMobile(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobileExtended, R>)this).unsafeParam("online_mobile", (boolean)value);
    }
    
    @ApiParam("order")
    public FriendsGetOnlineQueryWithOnlineMobileExtended order(final String value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobileExtended, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("count")
    public FriendsGetOnlineQueryWithOnlineMobileExtended count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobileExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetOnlineQueryWithOnlineMobileExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithOnlineMobileExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected FriendsGetOnlineQueryWithOnlineMobileExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
