// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PagesClearCacheQuery extends AbstractQueryBuilder<PagesClearCacheQuery, OkResponse>
{
    public PagesClearCacheQuery(final VkApiClient client, final ServiceActor actor, final String url) {
        super(client, "pages.clearCache", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.url(url);
    }
    
    public PagesClearCacheQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "pages.clearCache", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public PagesClearCacheQuery(final VkApiClient client, final UserActor actor, final String url) {
        super(client, "pages.clearCache", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.url(url);
    }
    
    public PagesClearCacheQuery(final VkApiClient client, final UserActor actor) {
        super(client, "pages.clearCache", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("url")
    public PagesClearCacheQuery url(final String value) {
        return ((AbstractQueryBuilder<PagesClearCacheQuery, R>)this).unsafeParam("url", value);
    }
    
    @Override
    protected PagesClearCacheQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("url", "access_token");
    }
}
