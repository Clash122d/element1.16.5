// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetRequestsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetRequestsQuery extends AbstractQueryBuilder<GroupsGetRequestsQuery, GetRequestsResponse>
{
    public GroupsGetRequestsQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.getRequests", GetRequestsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetRequestsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getRequests", GetRequestsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetRequestsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("offset")
    public GroupsGetRequestsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetRequestsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    public GroupsGetRequestsQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetRequestsQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetRequestsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetRequestsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
