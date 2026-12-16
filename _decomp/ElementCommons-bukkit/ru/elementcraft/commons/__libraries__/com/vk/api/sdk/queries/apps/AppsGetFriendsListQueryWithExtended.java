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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetFriendsListExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetFriendsListQueryWithExtended extends AbstractQueryBuilder<AppsGetFriendsListQueryWithExtended, GetFriendsListExtendedResponse>
{
    public AppsGetFriendsListQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "apps.getFriendsList", GetFriendsListExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected AppsGetFriendsListQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("count")
    public AppsGetFriendsListQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public AppsGetFriendsListQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("type")
    public AppsGetFriendsListQueryWithExtended type(final GetFriendsListType value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQueryWithExtended, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("query")
    public AppsGetFriendsListQueryWithExtended query(final String value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQueryWithExtended, R>)this).unsafeParam("query", value);
    }
    
    @ApiParam("fields")
    public AppsGetFriendsListQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public AppsGetFriendsListQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<AppsGetFriendsListQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected AppsGetFriendsListQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
