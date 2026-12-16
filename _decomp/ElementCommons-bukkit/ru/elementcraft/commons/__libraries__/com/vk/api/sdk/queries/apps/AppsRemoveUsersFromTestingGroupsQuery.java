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

public class AppsRemoveUsersFromTestingGroupsQuery extends AbstractQueryBuilder<AppsRemoveUsersFromTestingGroupsQuery, BoolResponse>
{
    public AppsRemoveUsersFromTestingGroupsQuery(final VkApiClient client, final ServiceActor actor, final Long... userIds) {
        super(client, "apps.removeUsersFromTestingGroups", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.userIds(userIds);
    }
    
    public AppsRemoveUsersFromTestingGroupsQuery(final VkApiClient client, final ServiceActor actor, final List<Long> userIds) {
        super(client, "apps.removeUsersFromTestingGroups", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.userIds(userIds);
    }
    
    public AppsRemoveUsersFromTestingGroupsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.removeUsersFromTestingGroups", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_ids")
    public AppsRemoveUsersFromTestingGroupsQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<AppsRemoveUsersFromTestingGroupsQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public AppsRemoveUsersFromTestingGroupsQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<AppsRemoveUsersFromTestingGroupsQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected AppsRemoveUsersFromTestingGroupsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_ids", "access_token");
    }
}
