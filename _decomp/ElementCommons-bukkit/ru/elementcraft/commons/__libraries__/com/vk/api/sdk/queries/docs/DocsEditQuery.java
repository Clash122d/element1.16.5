// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DocsEditQuery extends AbstractQueryBuilder<DocsEditQuery, OkResponse>
{
    public DocsEditQuery(final VkApiClient client, final UserActor actor, final Integer docId, final String title) {
        super(client, "docs.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.docId(docId);
        this.title(title);
    }
    
    public DocsEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "docs.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public DocsEditQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<DocsEditQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("doc_id")
    public DocsEditQuery docId(final Integer value) {
        return ((AbstractQueryBuilder<DocsEditQuery, R>)this).unsafeParam("doc_id", (int)value);
    }
    
    @ApiParam("title")
    public DocsEditQuery title(final String value) {
        return ((AbstractQueryBuilder<DocsEditQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("tags")
    public DocsEditQuery tags(final String... value) {
        return ((AbstractQueryBuilder<DocsEditQuery, R>)this).unsafeParam("tags", value);
    }
    
    @ApiParam("tags")
    public DocsEditQuery tags(final List<String> value) {
        return ((AbstractQueryBuilder<DocsEditQuery, R>)this).unsafeParam("tags", value);
    }
    
    @Override
    protected DocsEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("title", "doc_id", "access_token");
    }
}
