// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.GetRequestsSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetRequestsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetRequestsQuery extends AbstractQueryBuilder<FriendsGetRequestsQuery, GetRequestsResponse>
{
    public FriendsGetRequestsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getRequests", GetRequestsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public FriendsGetRequestsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public FriendsGetRequestsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public FriendsGetRequestsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("need_mutual")
    public FriendsGetRequestsQuery needMutual(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("need_mutual", (boolean)value);
    }
    
    @ApiParam("out")
    public FriendsGetRequestsQuery out(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("out", (boolean)value);
    }
    
    @ApiParam("sort")
    public FriendsGetRequestsQuery sort(final GetRequestsSort value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("need_viewed")
    public FriendsGetRequestsQuery needViewed(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("need_viewed", (boolean)value);
    }
    
    @ApiParam("suggested")
    public FriendsGetRequestsQuery suggested(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("suggested", (boolean)value);
    }
    
    @ApiParam("ref")
    public FriendsGetRequestsQuery ref(final String value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("ref", value);
    }
    
    @ApiParam("fields")
    public FriendsGetRequestsQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FriendsGetRequestsQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FriendsGetRequestsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
