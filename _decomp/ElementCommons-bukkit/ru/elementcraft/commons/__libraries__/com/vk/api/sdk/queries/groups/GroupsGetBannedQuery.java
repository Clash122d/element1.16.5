// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetBannedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetBannedQuery extends AbstractQueryBuilder<GroupsGetBannedQuery, GetBannedResponse>
{
    public GroupsGetBannedQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.getBanned", GetBannedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsGetBannedQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.getBanned", GetBannedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsGetBannedQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.getBanned", GetBannedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetBannedQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getBanned", GetBannedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetBannedQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetBannedQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("offset")
    public GroupsGetBannedQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetBannedQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetBannedQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetBannedQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("owner_id")
    public GroupsGetBannedQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetBannedQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("fields")
    public GroupsGetBannedQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<GroupsGetBannedQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetBannedQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<GroupsGetBannedQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetBannedQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
