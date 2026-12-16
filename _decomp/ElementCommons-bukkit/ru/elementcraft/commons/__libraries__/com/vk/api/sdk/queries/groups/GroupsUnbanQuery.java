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

public class GroupsUnbanQuery extends AbstractQueryBuilder<GroupsUnbanQuery, OkResponse>
{
    public GroupsUnbanQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.unban", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsUnbanQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.unban", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsUnbanQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsUnbanQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("owner_id")
    public GroupsUnbanQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<GroupsUnbanQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected GroupsUnbanQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
