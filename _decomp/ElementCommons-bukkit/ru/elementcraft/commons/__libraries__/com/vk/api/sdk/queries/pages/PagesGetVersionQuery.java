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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages.responses.GetVersionResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PagesGetVersionQuery extends AbstractQueryBuilder<PagesGetVersionQuery, GetVersionResponse>
{
    public PagesGetVersionQuery(final VkApiClient client, final UserActor actor, final Integer versionId) {
        super(client, "pages.getVersion", GetVersionResponse.class);
        this.accessToken(actor.getAccessToken());
        this.versionId(versionId);
    }
    
    public PagesGetVersionQuery(final VkApiClient client, final UserActor actor) {
        super(client, "pages.getVersion", GetVersionResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("version_id")
    public PagesGetVersionQuery versionId(final Integer value) {
        return ((AbstractQueryBuilder<PagesGetVersionQuery, R>)this).unsafeParam("version_id", (int)value);
    }
    
    @ApiParam("group_id")
    public PagesGetVersionQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PagesGetVersionQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public PagesGetVersionQuery userId(final Long value) {
        return ((AbstractQueryBuilder<PagesGetVersionQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("need_html")
    public PagesGetVersionQuery needHtml(final Boolean value) {
        return ((AbstractQueryBuilder<PagesGetVersionQuery, R>)this).unsafeParam("need_html", (boolean)value);
    }
    
    @Override
    protected PagesGetVersionQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("version_id", "access_token");
    }
}
