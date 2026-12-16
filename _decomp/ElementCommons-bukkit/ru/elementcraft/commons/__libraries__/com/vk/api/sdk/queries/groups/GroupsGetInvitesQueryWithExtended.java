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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetInvitesExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetInvitesQueryWithExtended extends AbstractQueryBuilder<GroupsGetInvitesQueryWithExtended, GetInvitesExtendedResponse>
{
    public GroupsGetInvitesQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getInvites", GetInvitesExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("offset")
    public GroupsGetInvitesQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetInvitesQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetInvitesQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetInvitesQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected GroupsGetInvitesQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsGetInvitesQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected GroupsGetInvitesQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
