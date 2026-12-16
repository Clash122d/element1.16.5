// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.IsMemberExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsIsMemberQueryWithExtended extends AbstractQueryBuilder<GroupsIsMemberQueryWithExtended, IsMemberExtendedResponse>
{
    public GroupsIsMemberQueryWithExtended(final VkApiClient client, final GroupActor actor, final String groupId) {
        super(client, "groups.isMember", IsMemberExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.extended(true);
    }
    
    public GroupsIsMemberQueryWithExtended(final VkApiClient client, final ServiceActor actor, final String groupId) {
        super(client, "groups.isMember", IsMemberExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.extended(true);
    }
    
    public GroupsIsMemberQueryWithExtended(final VkApiClient client, final UserActor actor, final String groupId) {
        super(client, "groups.isMember", IsMemberExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.extended(true);
    }
    
    @ApiParam("group_id")
    public GroupsIsMemberQueryWithExtended groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsIsMemberQueryWithExtended userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithExtended, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("extended")
    protected GroupsIsMemberQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("user_ids")
    public GroupsIsMemberQueryWithExtended userIds(final Long... value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithExtended, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public GroupsIsMemberQueryWithExtended userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithExtended, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected GroupsIsMemberQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
