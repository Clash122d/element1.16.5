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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DocsAddQuery extends AbstractQueryBuilder<DocsAddQuery, Integer>
{
    public DocsAddQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer docId) {
        super(client, "docs.add", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.docId(docId);
    }
    
    public DocsAddQuery(final VkApiClient client, final UserActor actor) {
        super(client, "docs.add", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public DocsAddQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<DocsAddQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("doc_id")
    public DocsAddQuery docId(final Integer value) {
        return ((AbstractQueryBuilder<DocsAddQuery, R>)this).unsafeParam("doc_id", (int)value);
    }
    
    @ApiParam("access_key")
    public DocsAddQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<DocsAddQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @Override
    protected DocsAddQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "doc_id", "access_token");
    }
}
