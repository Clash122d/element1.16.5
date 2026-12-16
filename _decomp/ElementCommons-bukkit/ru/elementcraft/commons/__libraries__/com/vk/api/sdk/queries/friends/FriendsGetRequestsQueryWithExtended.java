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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetRequestsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetRequestsQueryWithExtended extends AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, GetRequestsExtendedResponse>
{
    public FriendsGetRequestsQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getRequests", GetRequestsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("offset")
    public FriendsGetRequestsQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public FriendsGetRequestsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected FriendsGetRequestsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("need_mutual")
    public FriendsGetRequestsQueryWithExtended needMutual(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("need_mutual", (boolean)value);
    }
    
    @ApiParam("out")
    public FriendsGetRequestsQueryWithExtended out(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("out", (boolean)value);
    }
    
    @ApiParam("sort")
    public FriendsGetRequestsQueryWithExtended sort(final GetRequestsSort value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("need_viewed")
    public FriendsGetRequestsQueryWithExtended needViewed(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("need_viewed", (boolean)value);
    }
    
    @ApiParam("suggested")
    public FriendsGetRequestsQueryWithExtended suggested(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("suggested", (boolean)value);
    }
    
    @ApiParam("ref")
    public FriendsGetRequestsQueryWithExtended ref(final String value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("ref", value);
    }
    
    @ApiParam("fields")
    public FriendsGetRequestsQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FriendsGetRequestsQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FriendsGetRequestsQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FriendsGetRequestsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
