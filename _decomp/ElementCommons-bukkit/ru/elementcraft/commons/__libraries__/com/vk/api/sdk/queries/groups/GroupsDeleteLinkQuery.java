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

public class GroupsDeleteLinkQuery extends AbstractQueryBuilder<GroupsDeleteLinkQuery, OkResponse>
{
    public GroupsDeleteLinkQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer linkId) {
        super(client, "groups.deleteLink", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.linkId(linkId);
    }
    
    public GroupsDeleteLinkQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.deleteLink", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsDeleteLinkQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsDeleteLinkQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("link_id")
    public GroupsDeleteLinkQuery linkId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsDeleteLinkQuery, R>)this).unsafeParam("link_id", (int)value);
    }
    
    @Override
    protected GroupsDeleteLinkQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "link_id", "access_token");
    }
}
