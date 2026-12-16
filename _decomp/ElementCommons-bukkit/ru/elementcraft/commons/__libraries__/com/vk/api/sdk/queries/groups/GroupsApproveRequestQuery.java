// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsApproveRequestQuery extends AbstractQueryBuilder<GroupsApproveRequestQuery, OkResponse>
{
    public GroupsApproveRequestQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Long userId) {
        super(client, "groups.approveRequest", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userId(userId);
    }
    
    public GroupsApproveRequestQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.approveRequest", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsApproveRequestQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsApproveRequestQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsApproveRequestQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsApproveRequestQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected GroupsApproveRequestQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "user_id", "access_token");
    }
}
