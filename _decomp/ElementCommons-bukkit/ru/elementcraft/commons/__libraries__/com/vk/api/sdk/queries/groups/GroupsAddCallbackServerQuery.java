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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.AddCallbackServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsAddCallbackServerQuery extends AbstractQueryBuilder<GroupsAddCallbackServerQuery, AddCallbackServerResponse>
{
    public GroupsAddCallbackServerQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final String url, final String title) {
        super(client, "groups.addCallbackServer", AddCallbackServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.url(url);
        this.title(title);
    }
    
    public GroupsAddCallbackServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.addCallbackServer", AddCallbackServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsAddCallbackServerQuery(final VkApiClient client, final UserActor actor, final Long groupId, final String url, final String title) {
        super(client, "groups.addCallbackServer", AddCallbackServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.url(url);
        this.title(title);
    }
    
    public GroupsAddCallbackServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.addCallbackServer", AddCallbackServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsAddCallbackServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsAddCallbackServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("url")
    public GroupsAddCallbackServerQuery url(final String value) {
        return ((AbstractQueryBuilder<GroupsAddCallbackServerQuery, R>)this).unsafeParam("url", value);
    }
    
    @ApiParam("title")
    public GroupsAddCallbackServerQuery title(final String value) {
        return ((AbstractQueryBuilder<GroupsAddCallbackServerQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("secret_key")
    public GroupsAddCallbackServerQuery secretKey(final String value) {
        return ((AbstractQueryBuilder<GroupsAddCallbackServerQuery, R>)this).unsafeParam("secret_key", value);
    }
    
    @Override
    protected GroupsAddCallbackServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("url", "group_id", "title", "access_token");
    }
}
