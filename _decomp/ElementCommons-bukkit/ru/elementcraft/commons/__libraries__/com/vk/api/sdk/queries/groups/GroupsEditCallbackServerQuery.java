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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsEditCallbackServerQuery extends AbstractQueryBuilder<GroupsEditCallbackServerQuery, OkResponse>
{
    public GroupsEditCallbackServerQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Integer serverId, final String url, final String title) {
        super(client, "groups.editCallbackServer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.serverId(serverId);
        this.url(url);
        this.title(title);
    }
    
    public GroupsEditCallbackServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.editCallbackServer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsEditCallbackServerQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer serverId, final String url, final String title) {
        super(client, "groups.editCallbackServer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.serverId(serverId);
        this.url(url);
        this.title(title);
    }
    
    public GroupsEditCallbackServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.editCallbackServer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsEditCallbackServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsEditCallbackServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("server_id")
    public GroupsEditCallbackServerQuery serverId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditCallbackServerQuery, R>)this).unsafeParam("server_id", (int)value);
    }
    
    @ApiParam("url")
    public GroupsEditCallbackServerQuery url(final String value) {
        return ((AbstractQueryBuilder<GroupsEditCallbackServerQuery, R>)this).unsafeParam("url", value);
    }
    
    @ApiParam("title")
    public GroupsEditCallbackServerQuery title(final String value) {
        return ((AbstractQueryBuilder<GroupsEditCallbackServerQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("secret_key")
    public GroupsEditCallbackServerQuery secretKey(final String value) {
        return ((AbstractQueryBuilder<GroupsEditCallbackServerQuery, R>)this).unsafeParam("secret_key", value);
    }
    
    @Override
    protected GroupsEditCallbackServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("server_id", "url", "group_id", "title", "access_token");
    }
}
