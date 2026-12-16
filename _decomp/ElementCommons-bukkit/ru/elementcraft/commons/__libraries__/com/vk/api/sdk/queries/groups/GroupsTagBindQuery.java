// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.TagBindAct;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsTagBindQuery extends AbstractQueryBuilder<GroupsTagBindQuery, BoolResponse>
{
    public GroupsTagBindQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Integer tagId, final Long userId, final TagBindAct act) {
        super(client, "groups.tagBind", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.tagId(tagId);
        this.userId(userId);
        this.act(act);
    }
    
    public GroupsTagBindQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.tagBind", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsTagBindQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer tagId, final Long userId, final TagBindAct act) {
        super(client, "groups.tagBind", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.tagId(tagId);
        this.userId(userId);
        this.act(act);
    }
    
    public GroupsTagBindQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.tagBind", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsTagBindQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsTagBindQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("tag_id")
    public GroupsTagBindQuery tagId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsTagBindQuery, R>)this).unsafeParam("tag_id", (int)value);
    }
    
    @ApiParam("user_id")
    public GroupsTagBindQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsTagBindQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("act")
    public GroupsTagBindQuery act(final TagBindAct value) {
        return ((AbstractQueryBuilder<GroupsTagBindQuery, R>)this).unsafeParam("act", (EnumParam)value);
    }
    
    @Override
    protected GroupsTagBindQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "tag_id", "user_id", "act", "access_token");
    }
}
