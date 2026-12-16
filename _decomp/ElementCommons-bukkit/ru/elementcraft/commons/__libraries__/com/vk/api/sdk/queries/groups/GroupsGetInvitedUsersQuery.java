// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetInvitedUsersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetInvitedUsersQuery extends AbstractQueryBuilder<GroupsGetInvitedUsersQuery, GetInvitedUsersResponse>
{
    public GroupsGetInvitedUsersQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.getInvitedUsers", GetInvitedUsersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetInvitedUsersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getInvitedUsers", GetInvitedUsersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetInvitedUsersQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetInvitedUsersQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("offset")
    public GroupsGetInvitedUsersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetInvitedUsersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetInvitedUsersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetInvitedUsersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("name_case")
    public GroupsGetInvitedUsersQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<GroupsGetInvitedUsersQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("fields")
    public GroupsGetInvitedUsersQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetInvitedUsersQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetInvitedUsersQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetInvitedUsersQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetInvitedUsersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
