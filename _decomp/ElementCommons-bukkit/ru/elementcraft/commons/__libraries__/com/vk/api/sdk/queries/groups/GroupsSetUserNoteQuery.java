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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsSetUserNoteQuery extends AbstractQueryBuilder<GroupsSetUserNoteQuery, BoolResponse>
{
    public GroupsSetUserNoteQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Long userId) {
        super(client, "groups.setUserNote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.userId(userId);
    }
    
    public GroupsSetUserNoteQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.setUserNote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsSetUserNoteQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Long userId) {
        super(client, "groups.setUserNote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userId(userId);
    }
    
    public GroupsSetUserNoteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.setUserNote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsSetUserNoteQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsSetUserNoteQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsSetUserNoteQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsSetUserNoteQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("note")
    public GroupsSetUserNoteQuery note(final String value) {
        return ((AbstractQueryBuilder<GroupsSetUserNoteQuery, R>)this).unsafeParam("note", value);
    }
    
    @Override
    protected GroupsSetUserNoteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "user_id", "access_token");
    }
}
