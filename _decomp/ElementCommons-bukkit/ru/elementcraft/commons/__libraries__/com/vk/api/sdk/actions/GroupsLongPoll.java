// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsSetLongPollSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetLongPollSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetLongPollServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;

public class GroupsLongPoll extends Groups
{
    public GroupsLongPoll(final VkApiClient client) {
        super(client);
    }
    
    @Override
    public GroupsGetLongPollServerQuery getLongPollServer(final UserActor actor, final Long groupId) {
        return new GroupsGetLongPollServerQuery(this.getClient(), actor, groupId);
    }
    
    @Override
    public GroupsGetLongPollServerQuery getLongPollServer(final GroupActor actor, final Long groupId) {
        return new GroupsGetLongPollServerQuery(this.getClient(), actor, groupId);
    }
    
    @Override
    public GroupsGetLongPollSettingsQuery getLongPollSettings(final UserActor actor, final Long groupId) {
        return new GroupsGetLongPollSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @Override
    public GroupsGetLongPollSettingsQuery getLongPollSettings(final GroupActor actor, final Long groupId) {
        return new GroupsGetLongPollSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @Override
    public GroupsSetLongPollSettingsQuery setLongPollSettings(final UserActor actor, final Long groupId) {
        return new GroupsSetLongPollSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @Override
    public GroupsSetLongPollSettingsQuery setLongPollSettings(final GroupActor actor) {
        return new GroupsSetLongPollSettingsQuery(this.getClient(), actor, actor.getGroupId());
    }
}
