// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.Fields;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetByIdObjectResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetByIdQueryWithObject extends AbstractQueryBuilder<GroupsGetByIdQueryWithObject, GetByIdObjectResponse>
{
    public GroupsGetByIdQueryWithObject(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.getById", GetByIdObjectResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public GroupsGetByIdQueryWithObject(final VkApiClient client, final ServiceActor actor) {
        super(client, "groups.getById", GetByIdObjectResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public GroupsGetByIdQueryWithObject(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getById", GetByIdObjectResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetByIdQueryWithObject groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsGetByIdQueryWithObject, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("group_ids")
    public GroupsGetByIdQueryWithObject groupIds(final String... value) {
        return ((AbstractQueryBuilder<GroupsGetByIdQueryWithObject, R>)this).unsafeParam("group_ids", value);
    }
    
    @ApiParam("group_ids")
    public GroupsGetByIdQueryWithObject groupIds(final List<String> value) {
        return ((AbstractQueryBuilder<GroupsGetByIdQueryWithObject, R>)this).unsafeParam("group_ids", value);
    }
    
    @ApiParam("fields")
    public GroupsGetByIdQueryWithObject fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetByIdQueryWithObject, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetByIdQueryWithObject fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetByIdQueryWithObject, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetByIdQueryWithObject getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
