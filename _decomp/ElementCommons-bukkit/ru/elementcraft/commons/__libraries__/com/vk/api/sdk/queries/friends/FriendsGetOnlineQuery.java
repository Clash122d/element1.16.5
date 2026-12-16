// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetOnlineQuery extends AbstractQueryBuilder<FriendsGetOnlineQuery, List<Long>>
{
    public FriendsGetOnlineQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getOnline", Utils.buildParametrizedType(List.class, Long.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FriendsGetOnlineQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("list_id")
    public FriendsGetOnlineQuery listId(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQuery, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @ApiParam("online_mobile")
    public FriendsGetOnlineQuery onlineMobile(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQuery, R>)this).unsafeParam("online_mobile", (boolean)value);
    }
    
    @ApiParam("order")
    public FriendsGetOnlineQuery order(final String value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQuery, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("count")
    public FriendsGetOnlineQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetOnlineQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetOnlineQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected FriendsGetOnlineQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
