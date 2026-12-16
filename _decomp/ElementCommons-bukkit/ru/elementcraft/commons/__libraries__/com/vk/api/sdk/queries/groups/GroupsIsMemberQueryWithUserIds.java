// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.IsMemberUserIdsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsIsMemberQueryWithUserIds extends AbstractQueryBuilder<GroupsIsMemberQueryWithUserIds, List<IsMemberUserIdsResponse>>
{
    public GroupsIsMemberQueryWithUserIds(final VkApiClient client, final GroupActor actor, final String groupId, final Long... userIds) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userIds(userIds);
    }
    
    public GroupsIsMemberQueryWithUserIds(final VkApiClient client, final GroupActor actor, final String groupId, final List<Long> userIds) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userIds(userIds);
    }
    
    public GroupsIsMemberQueryWithUserIds(final VkApiClient client, final ServiceActor actor, final String groupId, final Long... userIds) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.userIds(userIds);
    }
    
    public GroupsIsMemberQueryWithUserIds(final VkApiClient client, final ServiceActor actor, final String groupId, final List<Long> userIds) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.userIds(userIds);
    }
    
    public GroupsIsMemberQueryWithUserIds(final VkApiClient client, final UserActor actor, final String groupId, final Long... userIds) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userIds(userIds);
    }
    
    public GroupsIsMemberQueryWithUserIds(final VkApiClient client, final UserActor actor, final String groupId, final List<Long> userIds) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userIds(userIds);
    }
    
    @ApiParam("group_id")
    public GroupsIsMemberQueryWithUserIds groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIds, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsIsMemberQueryWithUserIds userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIds, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("extended")
    public GroupsIsMemberQueryWithUserIds extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIds, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("user_ids")
    protected GroupsIsMemberQueryWithUserIds userIds(final Long... value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIds, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    protected GroupsIsMemberQueryWithUserIds userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIds, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected GroupsIsMemberQueryWithUserIds getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
