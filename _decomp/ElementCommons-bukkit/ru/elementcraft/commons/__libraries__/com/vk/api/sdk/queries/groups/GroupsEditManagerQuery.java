// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupRole;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsEditManagerQuery extends AbstractQueryBuilder<GroupsEditManagerQuery, OkResponse>
{
    public GroupsEditManagerQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Long userId) {
        super(client, "groups.editManager", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userId(userId);
    }
    
    public GroupsEditManagerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.editManager", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsEditManagerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsEditManagerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsEditManagerQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsEditManagerQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("role")
    public GroupsEditManagerQuery role(final GroupRole value) {
        return ((AbstractQueryBuilder<GroupsEditManagerQuery, R>)this).unsafeParam("role", (EnumParam)value);
    }
    
    @ApiParam("is_call_operator")
    public GroupsEditManagerQuery isCallOperator(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditManagerQuery, R>)this).unsafeParam("is_call_operator", (boolean)value);
    }
    
    @ApiParam("is_contact")
    public GroupsEditManagerQuery isContact(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditManagerQuery, R>)this).unsafeParam("is_contact", (boolean)value);
    }
    
    @ApiParam("contact_position")
    public GroupsEditManagerQuery contactPosition(final String value) {
        return ((AbstractQueryBuilder<GroupsEditManagerQuery, R>)this).unsafeParam("contact_position", value);
    }
    
    @ApiParam("contact_phone")
    public GroupsEditManagerQuery contactPhone(final String value) {
        return ((AbstractQueryBuilder<GroupsEditManagerQuery, R>)this).unsafeParam("contact_phone", value);
    }
    
    @ApiParam("contact_email")
    public GroupsEditManagerQuery contactEmail(final String value) {
        return ((AbstractQueryBuilder<GroupsEditManagerQuery, R>)this).unsafeParam("contact_email", value);
    }
    
    @Override
    protected GroupsEditManagerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "user_id", "access_token");
    }
}
