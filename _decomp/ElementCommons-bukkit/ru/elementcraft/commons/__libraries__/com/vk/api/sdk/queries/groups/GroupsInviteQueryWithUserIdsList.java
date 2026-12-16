// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.InviteUserIdsListResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsInviteQueryWithUserIdsList extends AbstractQueryBuilder<GroupsInviteQueryWithUserIdsList, InviteUserIdsListResponse>
{
    public GroupsInviteQueryWithUserIdsList(final VkApiClient client, final UserActor actor, final Long groupId, final Long... userIdsList) {
        super(client, "groups.invite", InviteUserIdsListResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userIdsList(userIdsList);
    }
    
    public GroupsInviteQueryWithUserIdsList(final VkApiClient client, final UserActor actor, final Long groupId, final List<Long> userIdsList) {
        super(client, "groups.invite", InviteUserIdsListResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userIdsList(userIdsList);
    }
    
    @ApiParam("group_id")
    public GroupsInviteQueryWithUserIdsList groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsInviteQueryWithUserIdsList, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsInviteQueryWithUserIdsList userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsInviteQueryWithUserIdsList, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("user_ids_list")
    protected GroupsInviteQueryWithUserIdsList userIdsList(final Long... value) {
        return ((AbstractQueryBuilder<GroupsInviteQueryWithUserIdsList, R>)this).unsafeParam("user_ids_list", value);
    }
    
    @ApiParam("user_ids_list")
    protected GroupsInviteQueryWithUserIdsList userIdsList(final List<Long> value) {
        return ((AbstractQueryBuilder<GroupsInviteQueryWithUserIdsList, R>)this).unsafeParam("user_ids_list", value);
    }
    
    @Override
    protected GroupsInviteQueryWithUserIdsList getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
