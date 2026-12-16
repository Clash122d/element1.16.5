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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.AddLinkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsAddLinkQuery extends AbstractQueryBuilder<GroupsAddLinkQuery, AddLinkResponse>
{
    public GroupsAddLinkQuery(final VkApiClient client, final UserActor actor, final Long groupId, final String link) {
        super(client, "groups.addLink", AddLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.link(link);
    }
    
    public GroupsAddLinkQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.addLink", AddLinkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsAddLinkQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsAddLinkQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("link")
    public GroupsAddLinkQuery link(final String value) {
        return ((AbstractQueryBuilder<GroupsAddLinkQuery, R>)this).unsafeParam("link", value);
    }
    
    @ApiParam("text")
    public GroupsAddLinkQuery text(final String value) {
        return ((AbstractQueryBuilder<GroupsAddLinkQuery, R>)this).unsafeParam("text", value);
    }
    
    @Override
    protected GroupsAddLinkQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "link", "access_token");
    }
}
