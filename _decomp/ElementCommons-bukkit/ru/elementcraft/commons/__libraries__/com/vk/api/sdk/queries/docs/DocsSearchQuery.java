// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DocsSearchQuery extends AbstractQueryBuilder<DocsSearchQuery, SearchResponse>
{
    public DocsSearchQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "docs.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public DocsSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "docs.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public DocsSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<DocsSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("search_own")
    public DocsSearchQuery searchOwn(final Boolean value) {
        return ((AbstractQueryBuilder<DocsSearchQuery, R>)this).unsafeParam("search_own", (boolean)value);
    }
    
    @ApiParam("count")
    public DocsSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DocsSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public DocsSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DocsSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("return_tags")
    public DocsSearchQuery returnTags(final Boolean value) {
        return ((AbstractQueryBuilder<DocsSearchQuery, R>)this).unsafeParam("return_tags", (boolean)value);
    }
    
    @Override
    protected DocsSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
