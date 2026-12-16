// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.AddListResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsAddListQuery extends AbstractQueryBuilder<FriendsAddListQuery, AddListResponse>
{
    public FriendsAddListQuery(final VkApiClient client, final UserActor actor, final String name) {
        super(client, "friends.addList", AddListResponse.class);
        this.accessToken(actor.getAccessToken());
        this.name(name);
    }
    
    public FriendsAddListQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.addList", AddListResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("name")
    public FriendsAddListQuery name(final String value) {
        return ((AbstractQueryBuilder<FriendsAddListQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("user_ids")
    public FriendsAddListQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<FriendsAddListQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public FriendsAddListQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsAddListQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected FriendsAddListQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("name", "access_token");
    }
}
