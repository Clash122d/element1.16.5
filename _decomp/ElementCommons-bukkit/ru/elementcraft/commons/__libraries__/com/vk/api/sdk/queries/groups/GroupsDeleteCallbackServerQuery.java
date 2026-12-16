// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsDeleteCallbackServerQuery extends AbstractQueryBuilder<GroupsDeleteCallbackServerQuery, OkResponse>
{
    public GroupsDeleteCallbackServerQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Integer serverId) {
        super(client, "groups.deleteCallbackServer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.serverId(serverId);
    }
    
    public GroupsDeleteCallbackServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.deleteCallbackServer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsDeleteCallbackServerQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer serverId) {
        super(client, "groups.deleteCallbackServer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.serverId(serverId);
    }
    
    public GroupsDeleteCallbackServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.deleteCallbackServer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsDeleteCallbackServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsDeleteCallbackServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("server_id")
    public GroupsDeleteCallbackServerQuery serverId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsDeleteCallbackServerQuery, R>)this).unsafeParam("server_id", (int)value);
    }
    
    @Override
    protected GroupsDeleteCallbackServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("server_id", "group_id", "access_token");
    }
}
