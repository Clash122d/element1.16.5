// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetTestingGroupsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetTestingGroupsQuery extends AbstractQueryBuilder<AppsGetTestingGroupsQuery, List<GetTestingGroupsResponse>>
{
    public AppsGetTestingGroupsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.getTestingGroups", Utils.buildParametrizedType(List.class, GetTestingGroupsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("group_id")
    public AppsGetTestingGroupsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<AppsGetTestingGroupsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected AppsGetTestingGroupsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
