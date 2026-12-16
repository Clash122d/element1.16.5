// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsIsMemberQuery extends AbstractQueryBuilder<GroupsIsMemberQuery, BoolResponse>
{
    public GroupsIsMemberQuery(final VkApiClient client, final GroupActor actor, final String groupId) {
        super(client, "groups.isMember", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsIsMemberQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.isMember", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public GroupsIsMemberQuery(final VkApiClient client, final ServiceActor actor, final String groupId) {
        super(client, "groups.isMember", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
    }
    
    public GroupsIsMemberQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "groups.isMember", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public GroupsIsMemberQuery(final VkApiClient client, final UserActor actor, final String groupId) {
        super(client, "groups.isMember", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsIsMemberQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.isMember", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsIsMemberQuery groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsIsMemberQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("extended")
    public GroupsIsMemberQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("user_ids")
    public GroupsIsMemberQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public GroupsIsMemberQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected GroupsIsMemberQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
