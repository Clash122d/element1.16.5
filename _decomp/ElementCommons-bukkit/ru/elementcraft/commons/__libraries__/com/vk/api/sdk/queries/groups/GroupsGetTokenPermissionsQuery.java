// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetTokenPermissionsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetTokenPermissionsQuery extends AbstractQueryBuilder<GroupsGetTokenPermissionsQuery, GetTokenPermissionsResponse>
{
    public GroupsGetTokenPermissionsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.getTokenPermissions", GetTokenPermissionsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected GroupsGetTokenPermissionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
