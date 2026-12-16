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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsDeleteSnippetQuery extends AbstractQueryBuilder<AppsDeleteSnippetQuery, OkResponse>
{
    public AppsDeleteSnippetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.deleteSnippet", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("id")
    public AppsDeleteSnippetQuery id(final Integer value) {
        return ((AbstractQueryBuilder<AppsDeleteSnippetQuery, R>)this).unsafeParam("id", (int)value);
    }
    
    @Override
    protected AppsDeleteSnippetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
