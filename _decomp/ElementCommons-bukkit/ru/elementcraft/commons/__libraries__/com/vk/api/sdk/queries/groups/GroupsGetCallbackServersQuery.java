// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetCallbackServersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetCallbackServersQuery extends AbstractQueryBuilder<GroupsGetCallbackServersQuery, GetCallbackServersResponse>
{
    public GroupsGetCallbackServersQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.getCallbackServers", GetCallbackServersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsGetCallbackServersQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.getCallbackServers", GetCallbackServersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsGetCallbackServersQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.getCallbackServers", GetCallbackServersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetCallbackServersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getCallbackServers", GetCallbackServersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetCallbackServersQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetCallbackServersQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("server_ids")
    public GroupsGetCallbackServersQuery serverIds(final Integer... value) {
        return ((AbstractQueryBuilder<GroupsGetCallbackServersQuery, R>)this).unsafeParam("server_ids", value);
    }
    
    @ApiParam("server_ids")
    public GroupsGetCallbackServersQuery serverIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<GroupsGetCallbackServersQuery, R>)this).unsafeParam("server_ids", value);
    }
    
    @Override
    protected GroupsGetCallbackServersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
