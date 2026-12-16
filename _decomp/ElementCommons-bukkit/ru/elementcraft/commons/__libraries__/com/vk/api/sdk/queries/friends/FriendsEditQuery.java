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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsEditQuery extends AbstractQueryBuilder<FriendsEditQuery, OkResponse>
{
    public FriendsEditQuery(final VkApiClient client, final UserActor actor, final Long userId) {
        super(client, "friends.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.userId(userId);
    }
    
    public FriendsEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FriendsEditQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsEditQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("list_ids")
    public FriendsEditQuery listIds(final Integer... value) {
        return ((AbstractQueryBuilder<FriendsEditQuery, R>)this).unsafeParam("list_ids", value);
    }
    
    @ApiParam("list_ids")
    public FriendsEditQuery listIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<FriendsEditQuery, R>)this).unsafeParam("list_ids", value);
    }
    
    @Override
    protected FriendsEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_id", "access_token");
    }
}
