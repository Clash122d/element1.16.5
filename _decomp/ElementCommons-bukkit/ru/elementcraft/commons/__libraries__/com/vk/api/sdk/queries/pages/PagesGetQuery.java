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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PagesGetQuery extends AbstractQueryBuilder<PagesGetQuery, GetResponse>
{
    public PagesGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "pages.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PagesGetQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PagesGetQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("page_id")
    public PagesGetQuery pageId(final Integer value) {
        return ((AbstractQueryBuilder<PagesGetQuery, R>)this).unsafeParam("page_id", (int)value);
    }
    
    @ApiParam("global")
    public PagesGetQuery global(final Boolean value) {
        return ((AbstractQueryBuilder<PagesGetQuery, R>)this).unsafeParam("global", (boolean)value);
    }
    
    @ApiParam("site_preview")
    public PagesGetQuery sitePreview(final Boolean value) {
        return ((AbstractQueryBuilder<PagesGetQuery, R>)this).unsafeParam("site_preview", (boolean)value);
    }
    
    @ApiParam("title")
    public PagesGetQuery title(final String value) {
        return ((AbstractQueryBuilder<PagesGetQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("need_source")
    public PagesGetQuery needSource(final Boolean value) {
        return ((AbstractQueryBuilder<PagesGetQuery, R>)this).unsafeParam("need_source", (boolean)value);
    }
    
    @ApiParam("need_html")
    public PagesGetQuery needHtml(final Boolean value) {
        return ((AbstractQueryBuilder<PagesGetQuery, R>)this).unsafeParam("need_html", (boolean)value);
    }
    
    @Override
    protected PagesGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
