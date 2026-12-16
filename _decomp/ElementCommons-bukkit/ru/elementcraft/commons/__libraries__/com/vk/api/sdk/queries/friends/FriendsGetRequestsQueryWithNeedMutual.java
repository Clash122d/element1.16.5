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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetRequestsNeedMutualResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetRequestsQueryWithNeedMutual extends AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, GetRequestsNeedMutualResponse>
{
    public FriendsGetRequestsQueryWithNeedMutual(final VkApiClient client, final UserActor actor, final Boolean needMutual) {
        super(client, "friends.getRequests", GetRequestsNeedMutualResponse.class);
        this.accessToken(actor.getAccessToken());
        this.needMutual(needMutual);
    }
    
    @ApiParam("offset")
    public FriendsGetRequestsQueryWithNeedMutual offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public FriendsGetRequestsQueryWithNeedMutual count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public FriendsGetRequestsQueryWithNeedMutual extended(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("need_mutual")
    protected FriendsGetRequestsQueryWithNeedMutual needMutual(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("need_mutual", (boolean)value);
    }
    
    @ApiParam("out")
    public FriendsGetRequestsQueryWithNeedMutual out(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("out", (boolean)value);
    }
    
    @ApiParam("sort")
    public FriendsGetRequestsQueryWithNeedMutual sort(final GetRequestsSort value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("need_viewed")
    public FriendsGetRequestsQueryWithNeedMutual needViewed(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("need_viewed", (boolean)value);
    }
    
    @ApiParam("suggested")
    public FriendsGetRequestsQueryWithNeedMutual suggested(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("suggested", (boolean)value);
    }
    
    @ApiParam("ref")
    public FriendsGetRequestsQueryWithNeedMutual ref(final String value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("ref", value);
    }
    
    @ApiParam("fields")
    public FriendsGetRequestsQueryWithNeedMutual fields(final Fields... value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FriendsGetRequestsQueryWithNeedMutual fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithNeedMutual, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FriendsGetRequestsQueryWithNeedMutual getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
