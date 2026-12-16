// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.TagAddTagColor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsTagAddQuery extends AbstractQueryBuilder<GroupsTagAddQuery, BoolResponse>
{
    public GroupsTagAddQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final String tagName) {
        super(client, "groups.tagAdd", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.tagName(tagName);
    }
    
    public GroupsTagAddQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.tagAdd", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsTagAddQuery(final VkApiClient client, final UserActor actor, final Long groupId, final String tagName) {
        super(client, "groups.tagAdd", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.tagName(tagName);
    }
    
    public GroupsTagAddQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.tagAdd", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsTagAddQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsTagAddQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("tag_name")
    public GroupsTagAddQuery tagName(final String value) {
        return ((AbstractQueryBuilder<GroupsTagAddQuery, R>)this).unsafeParam("tag_name", value);
    }
    
    @ApiParam("tag_color")
    public GroupsTagAddQuery tagColor(final TagAddTagColor value) {
        return ((AbstractQueryBuilder<GroupsTagAddQuery, R>)this).unsafeParam("tag_color", (EnumParam)value);
    }
    
    @Override
    protected GroupsTagAddQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token", "tag_name");
    }
}
