// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses.GetTypesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DocsGetTypesQuery extends AbstractQueryBuilder<DocsGetTypesQuery, GetTypesResponse>
{
    public DocsGetTypesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "docs.getTypes", GetTypesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public DocsGetTypesQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<DocsGetTypesQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected DocsGetTypesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
