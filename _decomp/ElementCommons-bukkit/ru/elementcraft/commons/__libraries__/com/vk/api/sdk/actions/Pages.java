// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages.PagesSaveAccessQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages.PagesSaveQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages.PagesParseWikiQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages.PagesGetVersionQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages.PagesGetTitlesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages.PagesGetHistoryQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages.PagesGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages.PagesClearCacheQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Pages extends AbstractAction
{
    public Pages(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("pages.clearCache")
    public PagesClearCacheQuery clearCache(final UserActor actor, final String url) {
        return new PagesClearCacheQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("pages.clearCache")
    public PagesClearCacheQuery clearCache(final UserActor actor) {
        return new PagesClearCacheQuery(this.getClient(), actor);
    }
    
    @ApiMethod("pages.clearCache")
    public PagesClearCacheQuery clearCache(final ServiceActor actor, final String url) {
        return new PagesClearCacheQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("pages.clearCache")
    public PagesClearCacheQuery clearCache(final ServiceActor actor) {
        return new PagesClearCacheQuery(this.getClient(), actor);
    }
    
    @ApiMethod("pages.get")
    public PagesGetQuery get(final UserActor actor) {
        return new PagesGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("pages.getHistory")
    public PagesGetHistoryQuery getHistory(final UserActor actor, final Integer pageId) {
        return new PagesGetHistoryQuery(this.getClient(), actor, pageId);
    }
    
    @ApiMethod("pages.getHistory")
    public PagesGetHistoryQuery getHistory(final UserActor actor) {
        return new PagesGetHistoryQuery(this.getClient(), actor);
    }
    
    @ApiMethod("pages.getTitles")
    public PagesGetTitlesQuery getTitles(final UserActor actor) {
        return new PagesGetTitlesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("pages.getVersion")
    public PagesGetVersionQuery getVersion(final UserActor actor, final Integer versionId) {
        return new PagesGetVersionQuery(this.getClient(), actor, versionId);
    }
    
    @ApiMethod("pages.getVersion")
    public PagesGetVersionQuery getVersion(final UserActor actor) {
        return new PagesGetVersionQuery(this.getClient(), actor);
    }
    
    @ApiMethod("pages.parseWiki")
    public PagesParseWikiQuery parseWiki(final UserActor actor, final String text) {
        return new PagesParseWikiQuery(this.getClient(), actor, text);
    }
    
    @ApiMethod("pages.parseWiki")
    public PagesParseWikiQuery parseWiki(final UserActor actor) {
        return new PagesParseWikiQuery(this.getClient(), actor);
    }
    
    @ApiMethod("pages.save")
    public PagesSaveQuery save(final UserActor actor) {
        return new PagesSaveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("pages.saveAccess")
    public PagesSaveAccessQuery saveAccess(final UserActor actor, final Integer pageId) {
        return new PagesSaveAccessQuery(this.getClient(), actor, pageId);
    }
    
    @ApiMethod("pages.saveAccess")
    public PagesSaveAccessQuery saveAccess(final UserActor actor) {
        return new PagesSaveAccessQuery(this.getClient(), actor);
    }
}
