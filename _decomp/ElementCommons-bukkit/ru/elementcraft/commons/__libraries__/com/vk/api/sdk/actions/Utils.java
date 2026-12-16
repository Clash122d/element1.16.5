// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils.UtilsResolveScreenNameQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils.UtilsGetShortLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils.UtilsGetServerTimeQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils.UtilsGetLinkStatsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils.UtilsGetLinkStatsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils.UtilsGetLastShortenedLinksQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils.UtilsDeleteFromLastShortenedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils.UtilsCheckLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Utils extends AbstractAction
{
    public Utils(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("utils.checkLink")
    public UtilsCheckLinkQuery checkLink(final UserActor actor, final String url) {
        return new UtilsCheckLinkQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("utils.checkLink")
    public UtilsCheckLinkQuery checkLink(final UserActor actor) {
        return new UtilsCheckLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.checkLink")
    public UtilsCheckLinkQuery checkLink(final GroupActor actor, final String url) {
        return new UtilsCheckLinkQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("utils.checkLink")
    public UtilsCheckLinkQuery checkLink(final GroupActor actor) {
        return new UtilsCheckLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.checkLink")
    public UtilsCheckLinkQuery checkLink(final ServiceActor actor, final String url) {
        return new UtilsCheckLinkQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("utils.checkLink")
    public UtilsCheckLinkQuery checkLink(final ServiceActor actor) {
        return new UtilsCheckLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.deleteFromLastShortened")
    public UtilsDeleteFromLastShortenedQuery deleteFromLastShortened(final UserActor actor, final String key) {
        return new UtilsDeleteFromLastShortenedQuery(this.getClient(), actor, key);
    }
    
    @ApiMethod("utils.deleteFromLastShortened")
    public UtilsDeleteFromLastShortenedQuery deleteFromLastShortened(final UserActor actor) {
        return new UtilsDeleteFromLastShortenedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getLastShortenedLinks")
    public UtilsGetLastShortenedLinksQuery getLastShortenedLinks(final UserActor actor) {
        return new UtilsGetLastShortenedLinksQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQueryWithExtended getLinkStatsExtended(final UserActor actor, final String key) {
        return new UtilsGetLinkStatsQueryWithExtended(this.getClient(), actor, key);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQueryWithExtended getLinkStatsExtended(final GroupActor actor, final String key) {
        return new UtilsGetLinkStatsQueryWithExtended(this.getClient(), actor, key);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQueryWithExtended getLinkStatsExtended(final ServiceActor actor, final String key) {
        return new UtilsGetLinkStatsQueryWithExtended(this.getClient(), actor, key);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQuery getLinkStats(final UserActor actor, final String key) {
        return new UtilsGetLinkStatsQuery(this.getClient(), actor, key);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQuery getLinkStats(final UserActor actor) {
        return new UtilsGetLinkStatsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQuery getLinkStats(final GroupActor actor, final String key) {
        return new UtilsGetLinkStatsQuery(this.getClient(), actor, key);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQuery getLinkStats(final GroupActor actor) {
        return new UtilsGetLinkStatsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQuery getLinkStats(final ServiceActor actor, final String key) {
        return new UtilsGetLinkStatsQuery(this.getClient(), actor, key);
    }
    
    @ApiMethod("utils.getLinkStats")
    public UtilsGetLinkStatsQuery getLinkStats(final ServiceActor actor) {
        return new UtilsGetLinkStatsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getServerTime")
    public UtilsGetServerTimeQuery getServerTime(final UserActor actor) {
        return new UtilsGetServerTimeQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getServerTime")
    public UtilsGetServerTimeQuery getServerTime(final GroupActor actor) {
        return new UtilsGetServerTimeQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getServerTime")
    public UtilsGetServerTimeQuery getServerTime(final ServiceActor actor) {
        return new UtilsGetServerTimeQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getShortLink")
    public UtilsGetShortLinkQuery getShortLink(final UserActor actor, final String url) {
        return new UtilsGetShortLinkQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("utils.getShortLink")
    public UtilsGetShortLinkQuery getShortLink(final UserActor actor) {
        return new UtilsGetShortLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getShortLink")
    public UtilsGetShortLinkQuery getShortLink(final GroupActor actor, final String url) {
        return new UtilsGetShortLinkQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("utils.getShortLink")
    public UtilsGetShortLinkQuery getShortLink(final GroupActor actor) {
        return new UtilsGetShortLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.getShortLink")
    public UtilsGetShortLinkQuery getShortLink(final ServiceActor actor, final String url) {
        return new UtilsGetShortLinkQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("utils.getShortLink")
    public UtilsGetShortLinkQuery getShortLink(final ServiceActor actor) {
        return new UtilsGetShortLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.resolveScreenName")
    public UtilsResolveScreenNameQuery resolveScreenName(final UserActor actor, final String screenName) {
        return new UtilsResolveScreenNameQuery(this.getClient(), actor, screenName);
    }
    
    @ApiMethod("utils.resolveScreenName")
    public UtilsResolveScreenNameQuery resolveScreenName(final UserActor actor) {
        return new UtilsResolveScreenNameQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.resolveScreenName")
    public UtilsResolveScreenNameQuery resolveScreenName(final GroupActor actor, final String screenName) {
        return new UtilsResolveScreenNameQuery(this.getClient(), actor, screenName);
    }
    
    @ApiMethod("utils.resolveScreenName")
    public UtilsResolveScreenNameQuery resolveScreenName(final GroupActor actor) {
        return new UtilsResolveScreenNameQuery(this.getClient(), actor);
    }
    
    @ApiMethod("utils.resolveScreenName")
    public UtilsResolveScreenNameQuery resolveScreenName(final ServiceActor actor, final String screenName) {
        return new UtilsResolveScreenNameQuery(this.getClient(), actor, screenName);
    }
    
    @ApiMethod("utils.resolveScreenName")
    public UtilsResolveScreenNameQuery resolveScreenName(final ServiceActor actor) {
        return new UtilsResolveScreenNameQuery(this.getClient(), actor);
    }
}
