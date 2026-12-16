// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.GetType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DocsGetQuery extends AbstractQueryBuilder<DocsGetQuery, GetResponse>
{
    public DocsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "docs.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("count")
    public DocsGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DocsGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public DocsGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DocsGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("type")
    public DocsGetQuery type(final GetType value) {
        return ((AbstractQueryBuilder<DocsGetQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public DocsGetQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<DocsGetQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("return_tags")
    public DocsGetQuery returnTags(final Boolean value) {
        return ((AbstractQueryBuilder<DocsGetQuery, R>)this).unsafeParam("return_tags", (boolean)value);
    }
    
    @Override
    protected DocsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
