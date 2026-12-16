// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsAddUsersToTestingGroupQuery extends AbstractQueryBuilder<AppsAddUsersToTestingGroupQuery, BoolResponse>
{
    public AppsAddUsersToTestingGroupQuery(final VkApiClient client, final ServiceActor actor, final Long groupId, final Long... userIds) {
        super(client, "apps.addUsersToTestingGroup", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.userIds(userIds);
    }
    
    public AppsAddUsersToTestingGroupQuery(final VkApiClient client, final ServiceActor actor, final Long groupId, final List<Long> userIds) {
        super(client, "apps.addUsersToTestingGroup", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.userIds(userIds);
    }
    
    public AppsAddUsersToTestingGroupQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.addUsersToTestingGroup", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("group_id")
    public AppsAddUsersToTestingGroupQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<AppsAddUsersToTestingGroupQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_ids")
    public AppsAddUsersToTestingGroupQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<AppsAddUsersToTestingGroupQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public AppsAddUsersToTestingGroupQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<AppsAddUsersToTestingGroupQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected AppsAddUsersToTestingGroupQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "user_ids", "access_token");
    }
}
