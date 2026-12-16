// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PagesSaveQuery extends AbstractQueryBuilder<PagesSaveQuery, Integer>
{
    public PagesSaveQuery(final VkApiClient client, final UserActor actor) {
        super(client, "pages.save", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("text")
    public PagesSaveQuery text(final String value) {
        return ((AbstractQueryBuilder<PagesSaveQuery, R>)this).unsafeParam("text", value);
    }
    
    @ApiParam("page_id")
    public PagesSaveQuery pageId(final Integer value) {
        return ((AbstractQueryBuilder<PagesSaveQuery, R>)this).unsafeParam("page_id", (int)value);
    }
    
    @ApiParam("group_id")
    public PagesSaveQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PagesSaveQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public PagesSaveQuery userId(final Long value) {
        return ((AbstractQueryBuilder<PagesSaveQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("title")
    public PagesSaveQuery title(final String value) {
        return ((AbstractQueryBuilder<PagesSaveQuery, R>)this).unsafeParam("title", value);
    }
    
    @Override
    protected PagesSaveQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
