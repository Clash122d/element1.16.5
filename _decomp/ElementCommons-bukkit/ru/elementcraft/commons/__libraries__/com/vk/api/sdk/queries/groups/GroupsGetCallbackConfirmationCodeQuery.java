// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetCallbackConfirmationCodeResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetCallbackConfirmationCodeQuery extends AbstractQueryBuilder<GroupsGetCallbackConfirmationCodeQuery, GetCallbackConfirmationCodeResponse>
{
    public GroupsGetCallbackConfirmationCodeQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.getCallbackConfirmationCode", GetCallbackConfirmationCodeResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsGetCallbackConfirmationCodeQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.getCallbackConfirmationCode", GetCallbackConfirmationCodeResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsGetCallbackConfirmationCodeQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.getCallbackConfirmationCode", GetCallbackConfirmationCodeResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetCallbackConfirmationCodeQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getCallbackConfirmationCode", GetCallbackConfirmationCodeResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetCallbackConfirmationCodeQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetCallbackConfirmationCodeQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected GroupsGetCallbackConfirmationCodeQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
