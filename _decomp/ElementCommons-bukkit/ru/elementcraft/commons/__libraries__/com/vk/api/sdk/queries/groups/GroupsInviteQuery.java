// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsInviteQuery extends AbstractQueryBuilder<GroupsInviteQuery, OkResponse>
{
    public GroupsInviteQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.invite", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsInviteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.invite", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsInviteQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsInviteQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsInviteQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsInviteQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("user_ids_list")
    public GroupsInviteQuery userIdsList(final Long... value) {
        return ((AbstractQueryBuilder<GroupsInviteQuery, R>)this).unsafeParam("user_ids_list", value);
    }
    
    @ApiParam("user_ids_list")
    public GroupsInviteQuery userIdsList(final List<Long> value) {
        return ((AbstractQueryBuilder<GroupsInviteQuery, R>)this).unsafeParam("user_ids_list", value);
    }
    
    @Override
    protected GroupsInviteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
