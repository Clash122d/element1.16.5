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

public class GroupsRemoveUserQuery extends AbstractQueryBuilder<GroupsRemoveUserQuery, OkResponse>
{
    public GroupsRemoveUserQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Long userId) {
        super(client, "groups.removeUser", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userId(userId);
    }
    
    public GroupsRemoveUserQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.removeUser", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsRemoveUserQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsRemoveUserQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsRemoveUserQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsRemoveUserQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected GroupsRemoveUserQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "user_id", "access_token");
    }
}
