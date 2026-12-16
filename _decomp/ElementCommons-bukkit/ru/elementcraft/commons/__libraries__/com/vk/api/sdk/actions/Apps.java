// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsUpdateMetaForTestingGroupQueryWithGroup;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsSendRequestQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsRemoveUsersFromTestingGroupsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsRemoveTestingGroupQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsPromoUseGiftQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsPromoHasActiveGiftQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsIsNotificationsAllowedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetTestingGroupsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetSnippetsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetScoreQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetScopesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetMiniAppPoliciesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetLeaderboardQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetLeaderboardQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.GetLeaderboardType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetFriendsListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetFriendsListQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetCatalogQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsDeleteSnippetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsDeleteAppRequestsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsAddUsersToTestingGroupQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps.AppsAddSnippetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Apps extends AbstractAction
{
    public Apps(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("apps.addSnippet")
    public AppsAddSnippetQuery addSnippet(final ServiceActor actor) {
        return new AppsAddSnippetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.addUsersToTestingGroup")
    public AppsAddUsersToTestingGroupQuery addUsersToTestingGroup(final ServiceActor actor, final Long groupId, final Long... userIds) {
        return new AppsAddUsersToTestingGroupQuery(this.getClient(), actor, groupId, userIds);
    }
    
    @ApiMethod("apps.addUsersToTestingGroup")
    public AppsAddUsersToTestingGroupQuery addUsersToTestingGroup(final ServiceActor actor, final Long groupId, final List<Long> userIds) {
        return new AppsAddUsersToTestingGroupQuery(this.getClient(), actor, groupId, userIds);
    }
    
    @ApiMethod("apps.addUsersToTestingGroup")
    public AppsAddUsersToTestingGroupQuery addUsersToTestingGroup(final ServiceActor actor) {
        return new AppsAddUsersToTestingGroupQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.deleteAppRequests")
    public AppsDeleteAppRequestsQuery deleteAppRequests(final UserActor actor) {
        return new AppsDeleteAppRequestsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.deleteSnippet")
    public AppsDeleteSnippetQuery deleteSnippet(final ServiceActor actor) {
        return new AppsDeleteSnippetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.get")
    public AppsGetQuery get(final UserActor actor) {
        return new AppsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.get")
    public AppsGetQuery get(final ServiceActor actor) {
        return new AppsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getCatalog")
    public AppsGetCatalogQuery getCatalog(final UserActor actor) {
        return new AppsGetCatalogQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getCatalog")
    public AppsGetCatalogQuery getCatalog(final ServiceActor actor) {
        return new AppsGetCatalogQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getFriendsList")
    public AppsGetFriendsListQueryWithExtended getFriendsListExtended(final UserActor actor) {
        return new AppsGetFriendsListQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getFriendsList")
    public AppsGetFriendsListQuery getFriendsList(final UserActor actor) {
        return new AppsGetFriendsListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getLeaderboard")
    public AppsGetLeaderboardQuery getLeaderboard(final UserActor actor, final GetLeaderboardType type) {
        return new AppsGetLeaderboardQuery(this.getClient(), actor, type);
    }
    
    @ApiMethod("apps.getLeaderboard")
    public AppsGetLeaderboardQuery getLeaderboard(final UserActor actor) {
        return new AppsGetLeaderboardQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getLeaderboard")
    public AppsGetLeaderboardQueryWithExtended getLeaderboardExtended(final UserActor actor, final GetLeaderboardType type) {
        return new AppsGetLeaderboardQueryWithExtended(this.getClient(), actor, type);
    }
    
    @ApiMethod("apps.getMiniAppPolicies")
    public AppsGetMiniAppPoliciesQuery getMiniAppPolicies(final UserActor actor, final Integer appId) {
        return new AppsGetMiniAppPoliciesQuery(this.getClient(), actor, appId);
    }
    
    @ApiMethod("apps.getMiniAppPolicies")
    public AppsGetMiniAppPoliciesQuery getMiniAppPolicies(final UserActor actor) {
        return new AppsGetMiniAppPoliciesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getScopes")
    public AppsGetScopesQuery getScopes(final UserActor actor) {
        return new AppsGetScopesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getScore")
    public AppsGetScoreQuery getScore(final UserActor actor) {
        return new AppsGetScoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getSnippets")
    public AppsGetSnippetsQuery getSnippets(final ServiceActor actor) {
        return new AppsGetSnippetsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.getTestingGroups")
    public AppsGetTestingGroupsQuery getTestingGroups(final ServiceActor actor) {
        return new AppsGetTestingGroupsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.isNotificationsAllowed")
    public AppsIsNotificationsAllowedQuery isNotificationsAllowed(final UserActor actor) {
        return new AppsIsNotificationsAllowedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.isNotificationsAllowed")
    public AppsIsNotificationsAllowedQuery isNotificationsAllowed(final ServiceActor actor) {
        return new AppsIsNotificationsAllowedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.promoHasActiveGift")
    public AppsPromoHasActiveGiftQuery promoHasActiveGift(final UserActor actor, final Integer promoId) {
        return new AppsPromoHasActiveGiftQuery(this.getClient(), actor, promoId);
    }
    
    @ApiMethod("apps.promoHasActiveGift")
    public AppsPromoHasActiveGiftQuery promoHasActiveGift(final UserActor actor) {
        return new AppsPromoHasActiveGiftQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.promoHasActiveGift")
    public AppsPromoHasActiveGiftQuery promoHasActiveGift(final ServiceActor actor, final Integer promoId) {
        return new AppsPromoHasActiveGiftQuery(this.getClient(), actor, promoId);
    }
    
    @ApiMethod("apps.promoHasActiveGift")
    public AppsPromoHasActiveGiftQuery promoHasActiveGift(final ServiceActor actor) {
        return new AppsPromoHasActiveGiftQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.promoUseGift")
    public AppsPromoUseGiftQuery promoUseGift(final UserActor actor, final Integer promoId) {
        return new AppsPromoUseGiftQuery(this.getClient(), actor, promoId);
    }
    
    @ApiMethod("apps.promoUseGift")
    public AppsPromoUseGiftQuery promoUseGift(final UserActor actor) {
        return new AppsPromoUseGiftQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.promoUseGift")
    public AppsPromoUseGiftQuery promoUseGift(final ServiceActor actor, final Integer promoId) {
        return new AppsPromoUseGiftQuery(this.getClient(), actor, promoId);
    }
    
    @ApiMethod("apps.promoUseGift")
    public AppsPromoUseGiftQuery promoUseGift(final ServiceActor actor) {
        return new AppsPromoUseGiftQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.removeTestingGroup")
    public AppsRemoveTestingGroupQuery removeTestingGroup(final ServiceActor actor, final Long groupId) {
        return new AppsRemoveTestingGroupQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("apps.removeTestingGroup")
    public AppsRemoveTestingGroupQuery removeTestingGroup(final ServiceActor actor) {
        return new AppsRemoveTestingGroupQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.removeUsersFromTestingGroups")
    public AppsRemoveUsersFromTestingGroupsQuery removeUsersFromTestingGroups(final ServiceActor actor, final Long... userIds) {
        return new AppsRemoveUsersFromTestingGroupsQuery(this.getClient(), actor, userIds);
    }
    
    @ApiMethod("apps.removeUsersFromTestingGroups")
    public AppsRemoveUsersFromTestingGroupsQuery removeUsersFromTestingGroups(final ServiceActor actor, final List<Long> userIds) {
        return new AppsRemoveUsersFromTestingGroupsQuery(this.getClient(), actor, userIds);
    }
    
    @ApiMethod("apps.removeUsersFromTestingGroups")
    public AppsRemoveUsersFromTestingGroupsQuery removeUsersFromTestingGroups(final ServiceActor actor) {
        return new AppsRemoveUsersFromTestingGroupsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.sendRequest")
    public AppsSendRequestQuery sendRequest(final UserActor actor, final Long userId) {
        return new AppsSendRequestQuery(this.getClient(), actor, userId);
    }
    
    @ApiMethod("apps.sendRequest")
    public AppsSendRequestQuery sendRequest(final UserActor actor) {
        return new AppsSendRequestQuery(this.getClient(), actor);
    }
    
    @ApiMethod("apps.updateMetaForTestingGroup")
    public AppsUpdateMetaForTestingGroupQueryWithGroup updateMetaForTestingGroupGroup(final ServiceActor actor, final String webview, final String name, final String... platforms) {
        return new AppsUpdateMetaForTestingGroupQueryWithGroup(this.getClient(), actor, webview, name, platforms);
    }
    
    @ApiMethod("apps.updateMetaForTestingGroup")
    public AppsUpdateMetaForTestingGroupQueryWithGroup updateMetaForTestingGroupGroup(final ServiceActor actor, final String webview, final String name, final List<String> platforms) {
        return new AppsUpdateMetaForTestingGroupQueryWithGroup(this.getClient(), actor, webview, name, platforms);
    }
}
