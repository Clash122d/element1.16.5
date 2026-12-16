// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GetMembersSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GetMembersFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetMembersFilterResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetMembersQueryWithFilter extends AbstractQueryBuilder<GroupsGetMembersQueryWithFilter, GetMembersFilterResponse>
{
    public GroupsGetMembersQueryWithFilter(final VkApiClient client, final GroupActor actor, final GetMembersFilter filter) {
        super(client, "groups.getMembers", GetMembersFilterResponse.class);
        this.accessToken(actor.getAccessToken());
        this.filter(filter);
    }
    
    public GroupsGetMembersQueryWithFilter(final VkApiClient client, final ServiceActor actor, final GetMembersFilter filter) {
        super(client, "groups.getMembers", GetMembersFilterResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.filter(filter);
    }
    
    public GroupsGetMembersQueryWithFilter(final VkApiClient client, final UserActor actor, final GetMembersFilter filter) {
        super(client, "groups.getMembers", GetMembersFilterResponse.class);
        this.accessToken(actor.getAccessToken());
        this.filter(filter);
    }
    
    @ApiParam("group_id")
    public GroupsGetMembersQueryWithFilter groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFilter, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("sort")
    public GroupsGetMembersQueryWithFilter sort(final GetMembersSort value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFilter, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public GroupsGetMembersQueryWithFilter offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFilter, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetMembersQueryWithFilter count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFilter, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("filter")
    protected GroupsGetMembersQueryWithFilter filter(final GetMembersFilter value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFilter, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("fields")
    public GroupsGetMembersQueryWithFilter fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFilter, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetMembersQueryWithFilter fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFilter, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetMembersQueryWithFilter getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
