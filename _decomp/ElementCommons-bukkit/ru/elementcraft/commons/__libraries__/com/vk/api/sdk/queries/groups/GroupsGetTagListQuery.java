// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetTagListResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetTagListQuery extends AbstractQueryBuilder<GroupsGetTagListQuery, List<GetTagListResponse>>
{
    public GroupsGetTagListQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.getTagList", Utils.buildParametrizedType(List.class, GetTagListResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsGetTagListQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.getTagList", Utils.buildParametrizedType(List.class, GetTagListResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsGetTagListQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.getTagList", Utils.buildParametrizedType(List.class, GetTagListResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetTagListQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getTagList", Utils.buildParametrizedType(List.class, GetTagListResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetTagListQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetTagListQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected GroupsGetTagListQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
