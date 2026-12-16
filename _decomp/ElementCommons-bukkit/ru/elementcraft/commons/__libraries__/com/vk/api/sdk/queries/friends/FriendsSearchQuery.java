// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsSearchQuery extends AbstractQueryBuilder<FriendsSearchQuery, SearchResponse>
{
    public FriendsSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FriendsSearchQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsSearchQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("q")
    public FriendsSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<FriendsSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("name_case")
    public FriendsSearchQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<FriendsSearchQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public FriendsSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public FriendsSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    public FriendsSearchQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<FriendsSearchQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FriendsSearchQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FriendsSearchQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FriendsSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
