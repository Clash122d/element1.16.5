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

public class GroupsSetSettingsQuery extends AbstractQueryBuilder<GroupsSetSettingsQuery, OkResponse>
{
    public GroupsSetSettingsQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.setSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsSetSettingsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.setSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsSetSettingsQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.setSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsSetSettingsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.setSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsSetSettingsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsSetSettingsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("messages")
    public GroupsSetSettingsQuery messages(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetSettingsQuery, R>)this).unsafeParam("messages", (boolean)value);
    }
    
    @ApiParam("bots_capabilities")
    public GroupsSetSettingsQuery botsCapabilities(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetSettingsQuery, R>)this).unsafeParam("bots_capabilities", (boolean)value);
    }
    
    @ApiParam("bots_start_button")
    public GroupsSetSettingsQuery botsStartButton(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetSettingsQuery, R>)this).unsafeParam("bots_start_button", (boolean)value);
    }
    
    @ApiParam("bots_add_to_chat")
    public GroupsSetSettingsQuery botsAddToChat(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetSettingsQuery, R>)this).unsafeParam("bots_add_to_chat", (boolean)value);
    }
    
    @Override
    protected GroupsSetSettingsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
