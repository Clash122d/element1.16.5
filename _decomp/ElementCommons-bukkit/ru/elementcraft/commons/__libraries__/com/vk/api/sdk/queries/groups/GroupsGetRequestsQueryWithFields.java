// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetRequestsFieldsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetRequestsQueryWithFields extends AbstractQueryBuilder<GroupsGetRequestsQueryWithFields, GetRequestsFieldsResponse>
{
    public GroupsGetRequestsQueryWithFields(final VkApiClient client, final UserActor actor, final Long groupId, final Fields... fields) {
        super(client, "groups.getRequests", GetRequestsFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.fields(fields);
    }
    
    public GroupsGetRequestsQueryWithFields(final VkApiClient client, final UserActor actor, final Long groupId, final List<Fields> fields) {
        super(client, "groups.getRequests", GetRequestsFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.fields(fields);
    }
    
    @ApiParam("group_id")
    public GroupsGetRequestsQueryWithFields groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQueryWithFields, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("offset")
    public GroupsGetRequestsQueryWithFields offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQueryWithFields, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetRequestsQueryWithFields count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQueryWithFields, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    protected GroupsGetRequestsQueryWithFields fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQueryWithFields, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    protected GroupsGetRequestsQueryWithFields fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQueryWithFields, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetRequestsQueryWithFields getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
