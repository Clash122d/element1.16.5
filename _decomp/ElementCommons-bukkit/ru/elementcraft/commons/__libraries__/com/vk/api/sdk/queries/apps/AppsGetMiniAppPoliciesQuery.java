// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetMiniAppPoliciesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetMiniAppPoliciesQuery extends AbstractQueryBuilder<AppsGetMiniAppPoliciesQuery, GetMiniAppPoliciesResponse>
{
    public AppsGetMiniAppPoliciesQuery(final VkApiClient client, final UserActor actor, final Integer appId) {
        super(client, "apps.getMiniAppPolicies", GetMiniAppPoliciesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.appId(appId);
    }
    
    public AppsGetMiniAppPoliciesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.getMiniAppPolicies", GetMiniAppPoliciesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("app_id")
    public AppsGetMiniAppPoliciesQuery appId(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetMiniAppPoliciesQuery, R>)this).unsafeParam("app_id", (int)value);
    }
    
    @Override
    protected AppsGetMiniAppPoliciesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("app_id", "access_token");
    }
}
