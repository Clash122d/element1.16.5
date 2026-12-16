// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsRemoveTestingGroupQuery extends AbstractQueryBuilder<AppsRemoveTestingGroupQuery, BoolResponse>
{
    public AppsRemoveTestingGroupQuery(final VkApiClient client, final ServiceActor actor, final Long groupId) {
        super(client, "apps.removeTestingGroup", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
    }
    
    public AppsRemoveTestingGroupQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.removeTestingGroup", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("group_id")
    public AppsRemoveTestingGroupQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<AppsRemoveTestingGroupQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected AppsRemoveTestingGroupQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
