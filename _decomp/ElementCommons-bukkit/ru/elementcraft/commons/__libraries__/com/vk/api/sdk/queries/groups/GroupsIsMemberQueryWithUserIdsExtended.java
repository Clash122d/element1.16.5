// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.IsMemberUserIdsExtendedResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsIsMemberQueryWithUserIdsExtended extends AbstractQueryBuilder<GroupsIsMemberQueryWithUserIdsExtended, List<IsMemberUserIdsExtendedResponse>>
{
    public GroupsIsMemberQueryWithUserIdsExtended(final VkApiClient client, final GroupActor actor, final String groupId) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsExtendedResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.extended(true);
    }
    
    public GroupsIsMemberQueryWithUserIdsExtended(final VkApiClient client, final ServiceActor actor, final String groupId) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsExtendedResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.extended(true);
    }
    
    public GroupsIsMemberQueryWithUserIdsExtended(final VkApiClient client, final UserActor actor, final String groupId) {
        super(client, "groups.isMember", Utils.buildParametrizedType(List.class, IsMemberUserIdsExtendedResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.extended(true);
    }
    
    @ApiParam("group_id")
    public GroupsIsMemberQueryWithUserIdsExtended groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIdsExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public GroupsIsMemberQueryWithUserIdsExtended userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIdsExtended, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("extended")
    public GroupsIsMemberQueryWithUserIdsExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIdsExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("user_ids")
    public GroupsIsMemberQueryWithUserIdsExtended userIds(final Long... value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIdsExtended, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public GroupsIsMemberQueryWithUserIdsExtended userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<GroupsIsMemberQueryWithUserIdsExtended, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected GroupsIsMemberQueryWithUserIdsExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
