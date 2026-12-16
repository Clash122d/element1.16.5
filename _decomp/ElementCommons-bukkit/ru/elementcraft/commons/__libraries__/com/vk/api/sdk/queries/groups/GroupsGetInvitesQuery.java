// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetInvitesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetInvitesQuery extends AbstractQueryBuilder<GroupsGetInvitesQuery, GetInvitesResponse>
{
    public GroupsGetInvitesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getInvites", GetInvitesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public GroupsGetInvitesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetInvitesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetInvitesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetInvitesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public GroupsGetInvitesQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsGetInvitesQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected GroupsGetInvitesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
