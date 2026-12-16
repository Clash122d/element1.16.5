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

public class FriendsEditListQuery extends AbstractQueryBuilder<FriendsEditListQuery, OkResponse>
{
    public FriendsEditListQuery(final VkApiClient client, final UserActor actor, final Integer listId) {
        super(client, "friends.editList", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.listId(listId);
    }
    
    public FriendsEditListQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.editList", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("name")
    public FriendsEditListQuery name(final String value) {
        return ((AbstractQueryBuilder<FriendsEditListQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("list_id")
    public FriendsEditListQuery listId(final Integer value) {
        return ((AbstractQueryBuilder<FriendsEditListQuery, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @ApiParam("user_ids")
    public FriendsEditListQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<FriendsEditListQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public FriendsEditListQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsEditListQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("add_user_ids")
    public FriendsEditListQuery addUserIds(final Long... value) {
        return ((AbstractQueryBuilder<FriendsEditListQuery, R>)this).unsafeParam("add_user_ids", value);
    }
    
    @ApiParam("add_user_ids")
    public FriendsEditListQuery addUserIds(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsEditListQuery, R>)this).unsafeParam("add_user_ids", value);
    }
    
    @ApiParam("delete_user_ids")
    public FriendsEditListQuery deleteUserIds(final Long... value) {
        return ((AbstractQueryBuilder<FriendsEditListQuery, R>)this).unsafeParam("delete_user_ids", value);
    }
    
    @ApiParam("delete_user_ids")
    public FriendsEditListQuery deleteUserIds(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsEditListQuery, R>)this).unsafeParam("delete_user_ids", value);
    }
    
    @Override
    protected FriendsEditListQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("list_id", "access_token");
    }
}
