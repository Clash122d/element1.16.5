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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetSettingsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetSettingsQuery extends AbstractQueryBuilder<GroupsGetSettingsQuery, GetSettingsResponse>
{
    public GroupsGetSettingsQuery(final VkApiClient client, final UserActor actor, final String groupId) {
        super(client, "groups.getSettings", GetSettingsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetSettingsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getSettings", GetSettingsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetSettingsQuery groupId(final String value) {
        return ((AbstractQueryBuilder<GroupsGetSettingsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected GroupsGetSettingsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
