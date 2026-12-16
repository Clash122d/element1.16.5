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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses.SaveResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DocsSaveQuery extends AbstractQueryBuilder<DocsSaveQuery, SaveResponse>
{
    public DocsSaveQuery(final VkApiClient client, final GroupActor actor, final String file) {
        super(client, "docs.save", SaveResponse.class);
        this.accessToken(actor.getAccessToken());
        this.file(file);
    }
    
    public DocsSaveQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "docs.save", SaveResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public DocsSaveQuery(final VkApiClient client, final UserActor actor, final String file) {
        super(client, "docs.save", SaveResponse.class);
        this.accessToken(actor.getAccessToken());
        this.file(file);
    }
    
    public DocsSaveQuery(final VkApiClient client, final UserActor actor) {
        super(client, "docs.save", SaveResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("file")
    public DocsSaveQuery file(final String value) {
        return ((AbstractQueryBuilder<DocsSaveQuery, R>)this).unsafeParam("file", value);
    }
    
    @ApiParam("title")
    public DocsSaveQuery title(final String value) {
        return ((AbstractQueryBuilder<DocsSaveQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("tags")
    public DocsSaveQuery tags(final String value) {
        return ((AbstractQueryBuilder<DocsSaveQuery, R>)this).unsafeParam("tags", value);
    }
    
    @ApiParam("return_tags")
    public DocsSaveQuery returnTags(final Boolean value) {
        return ((AbstractQueryBuilder<DocsSaveQuery, R>)this).unsafeParam("return_tags", (boolean)value);
    }
    
    @Override
    protected DocsSaveQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("file", "access_token");
    }
}
