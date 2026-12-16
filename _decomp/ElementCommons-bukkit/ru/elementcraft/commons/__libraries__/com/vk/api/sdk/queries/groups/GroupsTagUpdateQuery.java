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

public class GroupsTagUpdateQuery extends AbstractQueryBuilder<GroupsTagUpdateQuery, BoolResponse>
{
    public GroupsTagUpdateQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Integer tagId, final String tagName) {
        super(client, "groups.tagUpdate", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.tagId(tagId);
        this.tagName(tagName);
    }
    
    public GroupsTagUpdateQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.tagUpdate", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsTagUpdateQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer tagId, final String tagName) {
        super(client, "groups.tagUpdate", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.tagId(tagId);
        this.tagName(tagName);
    }
    
    public GroupsTagUpdateQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.tagUpdate", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsTagUpdateQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsTagUpdateQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("tag_id")
    public GroupsTagUpdateQuery tagId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsTagUpdateQuery, R>)this).unsafeParam("tag_id", (int)value);
    }
    
    @ApiParam("tag_name")
    public GroupsTagUpdateQuery tagName(final String value) {
        return ((AbstractQueryBuilder<GroupsTagUpdateQuery, R>)this).unsafeParam("tag_name", value);
    }
    
    @Override
    protected GroupsTagUpdateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "tag_id", "access_token", "tag_name");
    }
}
