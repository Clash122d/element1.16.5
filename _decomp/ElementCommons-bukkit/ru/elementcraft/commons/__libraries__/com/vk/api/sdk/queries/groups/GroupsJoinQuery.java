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

public class GroupsJoinQuery extends AbstractQueryBuilder<GroupsJoinQuery, OkResponse>
{
    public GroupsJoinQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.join", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsJoinQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.join", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsJoinQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsJoinQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("not_sure")
    public GroupsJoinQuery notSure(final String value) {
        return ((AbstractQueryBuilder<GroupsJoinQuery, R>)this).unsafeParam("not_sure", value);
    }
    
    @Override
    protected GroupsJoinQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
