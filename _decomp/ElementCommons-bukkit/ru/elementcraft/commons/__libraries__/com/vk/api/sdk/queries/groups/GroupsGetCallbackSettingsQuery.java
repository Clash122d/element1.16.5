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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetCallbackSettingsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetCallbackSettingsQuery extends AbstractQueryBuilder<GroupsGetCallbackSettingsQuery, GetCallbackSettingsResponse>
{
    public GroupsGetCallbackSettingsQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.getCallbackSettings", GetCallbackSettingsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsGetCallbackSettingsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.getCallbackSettings", GetCallbackSettingsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsGetCallbackSettingsQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.getCallbackSettings", GetCallbackSettingsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetCallbackSettingsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getCallbackSettings", GetCallbackSettingsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetCallbackSettingsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetCallbackSettingsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("server_id")
    public GroupsGetCallbackSettingsQuery serverId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetCallbackSettingsQuery, R>)this).unsafeParam("server_id", (int)value);
    }
    
    @Override
    protected GroupsGetCallbackSettingsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
