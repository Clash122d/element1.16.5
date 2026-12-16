// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GetMembersFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GetMembersSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetMembersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetMembersQuery extends AbstractQueryBuilder<GroupsGetMembersQuery, GetMembersResponse>
{
    public GroupsGetMembersQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.getMembers", GetMembersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public GroupsGetMembersQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "groups.getMembers", GetMembersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public GroupsGetMembersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getMembers", GetMembersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetMembersQuery groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("sort")
    public GroupsGetMembersQuery sort(final GetMembersSort value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public GroupsGetMembersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetMembersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("filter")
    public GroupsGetMembersQuery filter(final GetMembersFilter value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQuery, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("fields")
    public GroupsGetMembersQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetMembersQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetMembersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
