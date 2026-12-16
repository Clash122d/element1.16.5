// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetSuggestionsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetSuggestionsQuery extends AbstractQueryBuilder<FriendsGetSuggestionsQuery, GetSuggestionsResponse>
{
    public FriendsGetSuggestionsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getSuggestions", GetSuggestionsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("count")
    public FriendsGetSuggestionsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetSuggestionsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetSuggestionsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetSuggestionsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("name_case")
    public FriendsGetSuggestionsQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<FriendsGetSuggestionsQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("filter")
    public FriendsGetSuggestionsQuery filter(final String... value) {
        return ((AbstractQueryBuilder<FriendsGetSuggestionsQuery, R>)this).unsafeParam("filter", value);
    }
    
    @ApiParam("filter")
    public FriendsGetSuggestionsQuery filter(final List<String> value) {
        return ((AbstractQueryBuilder<FriendsGetSuggestionsQuery, R>)this).unsafeParam("filter", value);
    }
    
    @ApiParam("fields")
    public FriendsGetSuggestionsQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<FriendsGetSuggestionsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FriendsGetSuggestionsQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FriendsGetSuggestionsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FriendsGetSuggestionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
