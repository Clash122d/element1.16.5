// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsUpdateTargetPixelQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsUpdateTargetGroupQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsUpdateOfficeUsersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.UserSpecification;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsUpdateClientsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsUpdateCampaignsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsUpdateAdsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsShareTargetGroupQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsSaveLookalikeRequestResultQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsRemoveTargetContactsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsRemoveOfficeUsersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsImportTargetContactsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetVideoUploadURLQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetUploadURLQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetUploadURLAdFormat;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetTargetingStatsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetTargetPixelsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetTargetGroupsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetSuggestionsQueryWithCities;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetSuggestionsQueryWithSchools;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetSuggestionsQueryWithRegions;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetSuggestionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetSuggestionsSection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetStatisticsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetStatisticsPeriod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetStatisticsIdsType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetRejectionReasonQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetPostsReachQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetPostsReachIdsType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetOfficeUsersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetMusiciansByIdsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetMusiciansQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetLookalikeRequestsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetFloodStatsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetDemographicsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetDemographicsPeriod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetDemographicsIdsType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetClientsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetCategoriesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetCampaignsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetBudgetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetAdsTargetingQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetAdsLayoutQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetAdsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsGetAccountsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsDeleteTargetPixelQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsDeleteTargetGroupQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsDeleteClientsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsDeleteCampaignsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsDeleteAdsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsCreateTargetPixelQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsCreateTargetGroupQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsCreateLookalikeRequestQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsCreateClientsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsCreateCampaignsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsCreateAdsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsCheckLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.CheckLinkLinkType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads.AdsAddOfficeUsersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.UserSpecificationCutted;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Ads extends AbstractAction
{
    public Ads(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("ads.addOfficeUsers")
    public AdsAddOfficeUsersQuery addOfficeUsers(final UserActor actor, final Integer accountId, final UserSpecificationCutted... data) {
        return new AdsAddOfficeUsersQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.addOfficeUsers")
    public AdsAddOfficeUsersQuery addOfficeUsers(final UserActor actor, final Integer accountId, final List<UserSpecificationCutted> data) {
        return new AdsAddOfficeUsersQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.addOfficeUsers")
    public AdsAddOfficeUsersQuery addOfficeUsers(final UserActor actor) {
        return new AdsAddOfficeUsersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.checkLink")
    public AdsCheckLinkQuery checkLink(final UserActor actor, final Integer accountId, final CheckLinkLinkType linkType, final String linkUrl) {
        return new AdsCheckLinkQuery(this.getClient(), actor, accountId, linkType, linkUrl);
    }
    
    @ApiMethod("ads.checkLink")
    public AdsCheckLinkQuery checkLink(final UserActor actor) {
        return new AdsCheckLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.createAds")
    public AdsCreateAdsQuery createAds(final UserActor actor, final Integer accountId, final String data) {
        return new AdsCreateAdsQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.createAds")
    public AdsCreateAdsQuery createAds(final UserActor actor) {
        return new AdsCreateAdsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.createCampaigns")
    public AdsCreateCampaignsQuery createCampaigns(final UserActor actor, final Integer accountId, final String data) {
        return new AdsCreateCampaignsQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.createCampaigns")
    public AdsCreateCampaignsQuery createCampaigns(final UserActor actor) {
        return new AdsCreateCampaignsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.createClients")
    public AdsCreateClientsQuery createClients(final UserActor actor, final Integer accountId, final String data) {
        return new AdsCreateClientsQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.createClients")
    public AdsCreateClientsQuery createClients(final UserActor actor) {
        return new AdsCreateClientsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.createLookalikeRequest")
    public AdsCreateLookalikeRequestQuery createLookalikeRequest(final UserActor actor, final Integer accountId, final String sourceType) {
        return new AdsCreateLookalikeRequestQuery(this.getClient(), actor, accountId, sourceType);
    }
    
    @ApiMethod("ads.createLookalikeRequest")
    public AdsCreateLookalikeRequestQuery createLookalikeRequest(final UserActor actor) {
        return new AdsCreateLookalikeRequestQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.createTargetGroup")
    public AdsCreateTargetGroupQuery createTargetGroup(final UserActor actor, final Integer accountId, final String name, final Integer lifetime) {
        return new AdsCreateTargetGroupQuery(this.getClient(), actor, accountId, name, lifetime);
    }
    
    @ApiMethod("ads.createTargetGroup")
    public AdsCreateTargetGroupQuery createTargetGroup(final UserActor actor) {
        return new AdsCreateTargetGroupQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.createTargetPixel")
    public AdsCreateTargetPixelQuery createTargetPixel(final UserActor actor, final Integer accountId, final String name, final Integer categoryId) {
        return new AdsCreateTargetPixelQuery(this.getClient(), actor, accountId, name, categoryId);
    }
    
    @ApiMethod("ads.createTargetPixel")
    public AdsCreateTargetPixelQuery createTargetPixel(final UserActor actor) {
        return new AdsCreateTargetPixelQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.deleteAds")
    public AdsDeleteAdsQuery deleteAds(final UserActor actor, final Integer accountId, final String ids) {
        return new AdsDeleteAdsQuery(this.getClient(), actor, accountId, ids);
    }
    
    @ApiMethod("ads.deleteAds")
    public AdsDeleteAdsQuery deleteAds(final UserActor actor) {
        return new AdsDeleteAdsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.deleteCampaigns")
    public AdsDeleteCampaignsQuery deleteCampaigns(final UserActor actor, final Integer accountId, final String ids) {
        return new AdsDeleteCampaignsQuery(this.getClient(), actor, accountId, ids);
    }
    
    @ApiMethod("ads.deleteCampaigns")
    public AdsDeleteCampaignsQuery deleteCampaigns(final UserActor actor) {
        return new AdsDeleteCampaignsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.deleteClients")
    public AdsDeleteClientsQuery deleteClients(final UserActor actor, final Integer accountId, final String ids) {
        return new AdsDeleteClientsQuery(this.getClient(), actor, accountId, ids);
    }
    
    @ApiMethod("ads.deleteClients")
    public AdsDeleteClientsQuery deleteClients(final UserActor actor) {
        return new AdsDeleteClientsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.deleteTargetGroup")
    public AdsDeleteTargetGroupQuery deleteTargetGroup(final UserActor actor, final Integer accountId, final Integer targetGroupId) {
        return new AdsDeleteTargetGroupQuery(this.getClient(), actor, accountId, targetGroupId);
    }
    
    @ApiMethod("ads.deleteTargetGroup")
    public AdsDeleteTargetGroupQuery deleteTargetGroup(final UserActor actor) {
        return new AdsDeleteTargetGroupQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.deleteTargetPixel")
    public AdsDeleteTargetPixelQuery deleteTargetPixel(final UserActor actor, final Integer accountId, final Integer targetPixelId) {
        return new AdsDeleteTargetPixelQuery(this.getClient(), actor, accountId, targetPixelId);
    }
    
    @ApiMethod("ads.deleteTargetPixel")
    public AdsDeleteTargetPixelQuery deleteTargetPixel(final UserActor actor) {
        return new AdsDeleteTargetPixelQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getAccounts")
    public AdsGetAccountsQuery getAccounts(final UserActor actor) {
        return new AdsGetAccountsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getAds")
    public AdsGetAdsQuery getAds(final UserActor actor, final Integer accountId) {
        return new AdsGetAdsQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getAds")
    public AdsGetAdsQuery getAds(final UserActor actor) {
        return new AdsGetAdsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getAdsLayout")
    public AdsGetAdsLayoutQuery getAdsLayout(final UserActor actor, final Integer accountId) {
        return new AdsGetAdsLayoutQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getAdsLayout")
    public AdsGetAdsLayoutQuery getAdsLayout(final UserActor actor) {
        return new AdsGetAdsLayoutQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getAdsTargeting")
    public AdsGetAdsTargetingQuery getAdsTargeting(final UserActor actor, final Integer accountId) {
        return new AdsGetAdsTargetingQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getAdsTargeting")
    public AdsGetAdsTargetingQuery getAdsTargeting(final UserActor actor) {
        return new AdsGetAdsTargetingQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getBudget")
    public AdsGetBudgetQuery getBudget(final UserActor actor, final Integer accountId) {
        return new AdsGetBudgetQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getBudget")
    public AdsGetBudgetQuery getBudget(final UserActor actor) {
        return new AdsGetBudgetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getCampaigns")
    public AdsGetCampaignsQuery getCampaigns(final UserActor actor, final Integer accountId) {
        return new AdsGetCampaignsQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getCampaigns")
    public AdsGetCampaignsQuery getCampaigns(final UserActor actor) {
        return new AdsGetCampaignsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getCategories")
    public AdsGetCategoriesQuery getCategories(final UserActor actor) {
        return new AdsGetCategoriesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getClients")
    public AdsGetClientsQuery getClients(final UserActor actor, final Integer accountId) {
        return new AdsGetClientsQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getClients")
    public AdsGetClientsQuery getClients(final UserActor actor) {
        return new AdsGetClientsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getDemographics")
    public AdsGetDemographicsQuery getDemographics(final UserActor actor, final Integer accountId, final GetDemographicsIdsType idsType, final String ids, final GetDemographicsPeriod period, final String dateFrom, final String dateTo) {
        return new AdsGetDemographicsQuery(this.getClient(), actor, accountId, idsType, ids, period, dateFrom, dateTo);
    }
    
    @ApiMethod("ads.getDemographics")
    public AdsGetDemographicsQuery getDemographics(final UserActor actor) {
        return new AdsGetDemographicsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getFloodStats")
    public AdsGetFloodStatsQuery getFloodStats(final UserActor actor, final Integer accountId) {
        return new AdsGetFloodStatsQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getFloodStats")
    public AdsGetFloodStatsQuery getFloodStats(final UserActor actor) {
        return new AdsGetFloodStatsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getLookalikeRequests")
    public AdsGetLookalikeRequestsQuery getLookalikeRequests(final UserActor actor, final Integer accountId) {
        return new AdsGetLookalikeRequestsQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getLookalikeRequests")
    public AdsGetLookalikeRequestsQuery getLookalikeRequests(final UserActor actor) {
        return new AdsGetLookalikeRequestsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getMusicians")
    public AdsGetMusiciansQuery getMusicians(final UserActor actor, final String artistName) {
        return new AdsGetMusiciansQuery(this.getClient(), actor, artistName);
    }
    
    @ApiMethod("ads.getMusicians")
    public AdsGetMusiciansQuery getMusicians(final UserActor actor) {
        return new AdsGetMusiciansQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getMusiciansByIds")
    public AdsGetMusiciansByIdsQuery getMusiciansByIds(final UserActor actor, final Long... ids) {
        return new AdsGetMusiciansByIdsQuery(this.getClient(), actor, ids);
    }
    
    @ApiMethod("ads.getMusiciansByIds")
    public AdsGetMusiciansByIdsQuery getMusiciansByIds(final UserActor actor, final List<Long> ids) {
        return new AdsGetMusiciansByIdsQuery(this.getClient(), actor, ids);
    }
    
    @ApiMethod("ads.getMusiciansByIds")
    public AdsGetMusiciansByIdsQuery getMusiciansByIds(final UserActor actor) {
        return new AdsGetMusiciansByIdsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getOfficeUsers")
    public AdsGetOfficeUsersQuery getOfficeUsers(final UserActor actor, final Integer accountId) {
        return new AdsGetOfficeUsersQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getOfficeUsers")
    public AdsGetOfficeUsersQuery getOfficeUsers(final UserActor actor) {
        return new AdsGetOfficeUsersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getPostsReach")
    public AdsGetPostsReachQuery getPostsReach(final UserActor actor, final Integer accountId, final GetPostsReachIdsType idsType, final String ids) {
        return new AdsGetPostsReachQuery(this.getClient(), actor, accountId, idsType, ids);
    }
    
    @ApiMethod("ads.getPostsReach")
    public AdsGetPostsReachQuery getPostsReach(final UserActor actor) {
        return new AdsGetPostsReachQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getRejectionReason")
    public AdsGetRejectionReasonQuery getRejectionReason(final UserActor actor, final Integer accountId, final Integer adId) {
        return new AdsGetRejectionReasonQuery(this.getClient(), actor, accountId, adId);
    }
    
    @ApiMethod("ads.getRejectionReason")
    public AdsGetRejectionReasonQuery getRejectionReason(final UserActor actor) {
        return new AdsGetRejectionReasonQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getStatistics")
    public AdsGetStatisticsQuery getStatistics(final UserActor actor, final Integer accountId, final GetStatisticsIdsType idsType, final String ids, final GetStatisticsPeriod period, final String dateFrom, final String dateTo) {
        return new AdsGetStatisticsQuery(this.getClient(), actor, accountId, idsType, ids, period, dateFrom, dateTo);
    }
    
    @ApiMethod("ads.getStatistics")
    public AdsGetStatisticsQuery getStatistics(final UserActor actor) {
        return new AdsGetStatisticsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getSuggestions")
    public AdsGetSuggestionsQuery getSuggestions(final UserActor actor, final GetSuggestionsSection section) {
        return new AdsGetSuggestionsQuery(this.getClient(), actor, section);
    }
    
    @ApiMethod("ads.getSuggestions")
    public AdsGetSuggestionsQuery getSuggestions(final UserActor actor) {
        return new AdsGetSuggestionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getSuggestions")
    public AdsGetSuggestionsQueryWithRegions getSuggestionsRegions(final UserActor actor, final GetSuggestionsSection section) {
        return new AdsGetSuggestionsQueryWithRegions(this.getClient(), actor, section);
    }
    
    @ApiMethod("ads.getSuggestions")
    public AdsGetSuggestionsQueryWithSchools getSuggestionsSchools(final UserActor actor, final GetSuggestionsSection section) {
        return new AdsGetSuggestionsQueryWithSchools(this.getClient(), actor, section);
    }
    
    @ApiMethod("ads.getSuggestions")
    public AdsGetSuggestionsQueryWithCities getSuggestionsWithCities(final UserActor actor, final GetSuggestionsSection section, final String cities) {
        return new AdsGetSuggestionsQueryWithCities(this.getClient(), actor, section, cities);
    }
    
    @ApiMethod("ads.getTargetGroups")
    public AdsGetTargetGroupsQuery getTargetGroups(final UserActor actor, final Integer accountId) {
        return new AdsGetTargetGroupsQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getTargetGroups")
    public AdsGetTargetGroupsQuery getTargetGroups(final UserActor actor) {
        return new AdsGetTargetGroupsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getTargetPixels")
    public AdsGetTargetPixelsQuery getTargetPixels(final UserActor actor, final Integer accountId) {
        return new AdsGetTargetPixelsQuery(this.getClient(), actor, accountId);
    }
    
    @ApiMethod("ads.getTargetPixels")
    public AdsGetTargetPixelsQuery getTargetPixels(final UserActor actor) {
        return new AdsGetTargetPixelsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getTargetingStats")
    public AdsGetTargetingStatsQuery getTargetingStats(final UserActor actor, final Integer accountId, final String linkUrl) {
        return new AdsGetTargetingStatsQuery(this.getClient(), actor, accountId, linkUrl);
    }
    
    @ApiMethod("ads.getTargetingStats")
    public AdsGetTargetingStatsQuery getTargetingStats(final UserActor actor) {
        return new AdsGetTargetingStatsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getUploadURL")
    public AdsGetUploadURLQuery getUploadURL(final UserActor actor, final GetUploadURLAdFormat adFormat) {
        return new AdsGetUploadURLQuery(this.getClient(), actor, adFormat);
    }
    
    @ApiMethod("ads.getUploadURL")
    public AdsGetUploadURLQuery getUploadURL(final UserActor actor) {
        return new AdsGetUploadURLQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.getVideoUploadURL")
    public AdsGetVideoUploadURLQuery getVideoUploadURL(final UserActor actor) {
        return new AdsGetVideoUploadURLQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.importTargetContacts")
    public AdsImportTargetContactsQuery importTargetContacts(final UserActor actor, final Integer accountId, final Integer targetGroupId, final String contacts) {
        return new AdsImportTargetContactsQuery(this.getClient(), actor, accountId, targetGroupId, contacts);
    }
    
    @ApiMethod("ads.importTargetContacts")
    public AdsImportTargetContactsQuery importTargetContacts(final UserActor actor) {
        return new AdsImportTargetContactsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.removeOfficeUsers")
    public AdsRemoveOfficeUsersQuery removeOfficeUsers(final UserActor actor, final Integer accountId, final String ids) {
        return new AdsRemoveOfficeUsersQuery(this.getClient(), actor, accountId, ids);
    }
    
    @ApiMethod("ads.removeOfficeUsers")
    public AdsRemoveOfficeUsersQuery removeOfficeUsers(final UserActor actor) {
        return new AdsRemoveOfficeUsersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.removeTargetContacts")
    public AdsRemoveTargetContactsQuery removeTargetContacts(final UserActor actor, final Integer accountId, final Integer targetGroupId, final String contacts) {
        return new AdsRemoveTargetContactsQuery(this.getClient(), actor, accountId, targetGroupId, contacts);
    }
    
    @ApiMethod("ads.removeTargetContacts")
    public AdsRemoveTargetContactsQuery removeTargetContacts(final UserActor actor) {
        return new AdsRemoveTargetContactsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.saveLookalikeRequestResult")
    public AdsSaveLookalikeRequestResultQuery saveLookalikeRequestResult(final UserActor actor, final Integer accountId, final Integer requestId, final Integer level) {
        return new AdsSaveLookalikeRequestResultQuery(this.getClient(), actor, accountId, requestId, level);
    }
    
    @ApiMethod("ads.saveLookalikeRequestResult")
    public AdsSaveLookalikeRequestResultQuery saveLookalikeRequestResult(final UserActor actor) {
        return new AdsSaveLookalikeRequestResultQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.shareTargetGroup")
    public AdsShareTargetGroupQuery shareTargetGroup(final UserActor actor, final Integer accountId, final Integer targetGroupId) {
        return new AdsShareTargetGroupQuery(this.getClient(), actor, accountId, targetGroupId);
    }
    
    @ApiMethod("ads.shareTargetGroup")
    public AdsShareTargetGroupQuery shareTargetGroup(final UserActor actor) {
        return new AdsShareTargetGroupQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.updateAds")
    public AdsUpdateAdsQuery updateAds(final UserActor actor, final Integer accountId, final String data) {
        return new AdsUpdateAdsQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.updateAds")
    public AdsUpdateAdsQuery updateAds(final UserActor actor) {
        return new AdsUpdateAdsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.updateCampaigns")
    public AdsUpdateCampaignsQuery updateCampaigns(final UserActor actor, final Integer accountId, final String data) {
        return new AdsUpdateCampaignsQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.updateCampaigns")
    public AdsUpdateCampaignsQuery updateCampaigns(final UserActor actor) {
        return new AdsUpdateCampaignsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.updateClients")
    public AdsUpdateClientsQuery updateClients(final UserActor actor, final Integer accountId, final String data) {
        return new AdsUpdateClientsQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.updateClients")
    public AdsUpdateClientsQuery updateClients(final UserActor actor) {
        return new AdsUpdateClientsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.updateOfficeUsers")
    public AdsUpdateOfficeUsersQuery updateOfficeUsers(final UserActor actor, final Integer accountId, final UserSpecification... data) {
        return new AdsUpdateOfficeUsersQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.updateOfficeUsers")
    public AdsUpdateOfficeUsersQuery updateOfficeUsers(final UserActor actor, final Integer accountId, final List<UserSpecification> data) {
        return new AdsUpdateOfficeUsersQuery(this.getClient(), actor, accountId, data);
    }
    
    @ApiMethod("ads.updateOfficeUsers")
    public AdsUpdateOfficeUsersQuery updateOfficeUsers(final UserActor actor) {
        return new AdsUpdateOfficeUsersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.updateTargetGroup")
    public AdsUpdateTargetGroupQuery updateTargetGroup(final UserActor actor, final Integer accountId, final Integer targetGroupId, final String name, final Integer lifetime) {
        return new AdsUpdateTargetGroupQuery(this.getClient(), actor, accountId, targetGroupId, name, lifetime);
    }
    
    @ApiMethod("ads.updateTargetGroup")
    public AdsUpdateTargetGroupQuery updateTargetGroup(final UserActor actor) {
        return new AdsUpdateTargetGroupQuery(this.getClient(), actor);
    }
    
    @ApiMethod("ads.updateTargetPixel")
    public AdsUpdateTargetPixelQuery updateTargetPixel(final UserActor actor, final Integer accountId, final Integer targetPixelId, final String name, final Integer categoryId) {
        return new AdsUpdateTargetPixelQuery(this.getClient(), actor, accountId, targetPixelId, name, categoryId);
    }
    
    @ApiMethod("ads.updateTargetPixel")
    public AdsUpdateTargetPixelQuery updateTargetPixel(final UserActor actor) {
        return new AdsUpdateTargetPixelQuery(this.getClient(), actor);
    }
}
