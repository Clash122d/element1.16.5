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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetOnlineExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetOnlineQueryWithExtended extends AbstractQueryBuilder<FriendsGetOnlineQueryWithExtended, GetOnlineExtendedResponse>
{
    public FriendsGetOnlineQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getOnline", GetOnlineExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FriendsGetOnlineQueryWithExtended userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithExtended, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("list_id")
    public FriendsGetOnlineQueryWithExtended listId(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithExtended, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @ApiParam("online_mobile")
    public FriendsGetOnlineQueryWithExtended onlineMobile(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithExtended, R>)this).unsafeParam("online_mobile", (boolean)value);
    }
    
    @ApiParam("order")
    public FriendsGetOnlineQueryWithExtended order(final String value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithExtended, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("count")
    public FriendsGetOnlineQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetOnlineQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected FriendsGetOnlineQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
