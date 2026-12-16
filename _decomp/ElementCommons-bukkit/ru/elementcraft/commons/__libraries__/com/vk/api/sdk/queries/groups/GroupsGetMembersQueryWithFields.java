// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GetMembersFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GetMembersSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetMembersFieldsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetMembersQueryWithFields extends AbstractQueryBuilder<GroupsGetMembersQueryWithFields, GetMembersFieldsResponse>
{
    public GroupsGetMembersQueryWithFields(final VkApiClient client, final GroupActor actor, final Fields... fields) {
        super(client, "groups.getMembers", GetMembersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    public GroupsGetMembersQueryWithFields(final VkApiClient client, final GroupActor actor, final List<Fields> fields) {
        super(client, "groups.getMembers", GetMembersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    public GroupsGetMembersQueryWithFields(final VkApiClient client, final ServiceActor actor, final Fields... fields) {
        super(client, "groups.getMembers", GetMembersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.fields(fields);
    }
    
    public GroupsGetMembersQueryWithFields(final VkApiClient client, final ServiceActor actor, final List<Fields> fields) {
        super(client, "groups.getMembers", GetMembersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.fields(fields);
    }
    
    public GroupsGetMembersQueryWithFields(final VkApiClient client, final UserActor actor, final Fields... fields) {
        super(client, "groups.getMembers", GetMembersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    public GroupsGetMembersQueryWithFields(final VkApiClient client, final UserActor actor, final List<Fields> fields) {
        super(client, "groups.getMembers", GetMembersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    @ApiParam("group_id")
    public GroupsGetMembersQueryWithFields groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFields, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("sort")
    public GroupsGetMembersQueryWithFields sort(final GetMembersSort value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFields, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public GroupsGetMembersQueryWithFields offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFields, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetMembersQueryWithFields count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFields, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("filter")
    public GroupsGetMembersQueryWithFields filter(final GetMembersFilter value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFields, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("fields")
    protected GroupsGetMembersQueryWithFields fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFields, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    protected GroupsGetMembersQueryWithFields fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetMembersQueryWithFields, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetMembersQueryWithFields getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
