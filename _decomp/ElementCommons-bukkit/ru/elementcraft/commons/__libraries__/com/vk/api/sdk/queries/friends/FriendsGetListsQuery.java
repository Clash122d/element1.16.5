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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetListsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetListsQuery extends AbstractQueryBuilder<FriendsGetListsQuery, GetListsResponse>
{
    public FriendsGetListsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getLists", GetListsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FriendsGetListsQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetListsQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("return_system")
    public FriendsGetListsQuery returnSystem(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetListsQuery, R>)this).unsafeParam("return_system", (boolean)value);
    }
    
    @Override
    protected FriendsGetListsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
