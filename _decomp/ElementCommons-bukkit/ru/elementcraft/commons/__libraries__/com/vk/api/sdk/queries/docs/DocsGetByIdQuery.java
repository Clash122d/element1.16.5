// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses.GetByIdResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DocsGetByIdQuery extends AbstractQueryBuilder<DocsGetByIdQuery, List<GetByIdResponse>>
{
    public DocsGetByIdQuery(final VkApiClient client, final GroupActor actor, final String... docs) {
        super(client, "docs.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.docs(docs);
    }
    
    public DocsGetByIdQuery(final VkApiClient client, final GroupActor actor, final List<String> docs) {
        super(client, "docs.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.docs(docs);
    }
    
    public DocsGetByIdQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "docs.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    public DocsGetByIdQuery(final VkApiClient client, final UserActor actor, final String... docs) {
        super(client, "docs.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.docs(docs);
    }
    
    public DocsGetByIdQuery(final VkApiClient client, final UserActor actor, final List<String> docs) {
        super(client, "docs.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.docs(docs);
    }
    
    public DocsGetByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "docs.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("return_tags")
    public DocsGetByIdQuery returnTags(final Boolean value) {
        return ((AbstractQueryBuilder<DocsGetByIdQuery, R>)this).unsafeParam("return_tags", (boolean)value);
    }
    
    @ApiParam("docs")
    public DocsGetByIdQuery docs(final String... value) {
        return ((AbstractQueryBuilder<DocsGetByIdQuery, R>)this).unsafeParam("docs", value);
    }
    
    @ApiParam("docs")
    public DocsGetByIdQuery docs(final List<String> value) {
        return ((AbstractQueryBuilder<DocsGetByIdQuery, R>)this).unsafeParam("docs", value);
    }
    
    @Override
    protected DocsGetByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("docs", "access_token");
    }
}
