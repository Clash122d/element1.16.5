// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.GetScopesType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetScopesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetScopesQuery extends AbstractQueryBuilder<AppsGetScopesQuery, GetScopesResponse>
{
    public AppsGetScopesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.getScopes", GetScopesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public AppsGetScopesQuery type(final GetScopesType value) {
        return ((AbstractQueryBuilder<AppsGetScopesQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @Override
    protected AppsGetScopesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
