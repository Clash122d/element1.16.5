// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Criteria implements Validable
{
    @SerializedName("ab_test")
    private String abTest;
    @SerializedName("age_from")
    private String ageFrom;
    @SerializedName("age_to")
    private String ageTo;
    @SerializedName("apps")
    private String apps;
    @SerializedName("apps_not")
    private String appsNot;
    @SerializedName("birthday")
    private String birthday;
    @SerializedName("browsers")
    private String browsers;
    @SerializedName("cities")
    private String cities;
    @SerializedName("cities_not")
    private String citiesNot;
    @SerializedName("count")
    private String count;
    @SerializedName("districts")
    private String districts;
    @SerializedName("geo_near")
    private String geoNear;
    @SerializedName("geo_point_type")
    private String geoPointType;
    @SerializedName("group_types")
    private String groupTypes;
    @SerializedName("groups")
    private String groups;
    @SerializedName("groups_active")
    private String groupsActive;
    @SerializedName("groups_active_formula")
    private String groupsActiveFormula;
    @SerializedName("groups_active_recommended")
    private String groupsActiveRecommended;
    @SerializedName("groups_formula")
    private String groupsFormula;
    @SerializedName("groups_not")
    private String groupsNot;
    @SerializedName("groups_recommended")
    private String groupsRecommended;
    @SerializedName("interest_categories")
    private String interestCategories;
    @SerializedName("interest_categories_formula")
    private String interestCategoriesFormula;
    @SerializedName("interests")
    private String interests;
    @SerializedName("key_phrases")
    private String keyPhrases;
    @SerializedName("key_phrases_days")
    private String keyPhrasesDays;
    @SerializedName("mobile_apps_events_formula")
    private String mobileAppsEventsFormula;
    @SerializedName("mobile_manufacturers")
    private String mobileManufacturers;
    @SerializedName("mobile_os_max_version")
    private String mobileOsMaxVersion;
    @SerializedName("mobile_os_min_version")
    private String mobileOsMinVersion;
    @SerializedName("music_artists_formula")
    private String musicArtistsFormula;
    @SerializedName("operators")
    private String operators;
    @SerializedName("paying")
    private String paying;
    @SerializedName("positions")
    private String positions;
    @SerializedName("price_list_audience_type")
    private String priceListAudienceType;
    @SerializedName("price_list_id")
    private String priceListId;
    @SerializedName("price_list_retargeting_formula")
    private String priceListRetargetingFormula;
    @SerializedName("religions")
    private String religions;
    @SerializedName("retargeting_groups")
    private String retargetingGroups;
    @SerializedName("retargeting_groups_not")
    private String retargetingGroupsNot;
    @SerializedName("school_from")
    private String schoolFrom;
    @SerializedName("school_to")
    private String schoolTo;
    @SerializedName("schools")
    private String schools;
    @SerializedName("sex")
    private CriteriaSex sex;
    @SerializedName("stations")
    private String stations;
    @SerializedName("statuses")
    private String statuses;
    @SerializedName("streets")
    private String streets;
    @SerializedName("suggested_criteria")
    private String suggestedCriteria;
    @SerializedName("tags")
    private String tags;
    @SerializedName("travellers")
    private String travellers;
    @SerializedName("uni_from")
    private String uniFrom;
    @SerializedName("uni_to")
    private String uniTo;
    @SerializedName("user_browsers")
    private String userBrowsers;
    @SerializedName("user_devices")
    private String userDevices;
    @SerializedName("user_os")
    private String userOs;
    @SerializedName("wifi_only")
    private String wifiOnly;
    
    public String getAbTest() {
        return this.abTest;
    }
    
    public Criteria setAbTest(final String abTest) {
        this.abTest = abTest;
        return this;
    }
    
    public String getAgeFrom() {
        return this.ageFrom;
    }
    
    public Criteria setAgeFrom(final String ageFrom) {
        this.ageFrom = ageFrom;
        return this;
    }
    
    public String getAgeTo() {
        return this.ageTo;
    }
    
    public Criteria setAgeTo(final String ageTo) {
        this.ageTo = ageTo;
        return this;
    }
    
    public String getApps() {
        return this.apps;
    }
    
    public Criteria setApps(final String apps) {
        this.apps = apps;
        return this;
    }
    
    public String getAppsNot() {
        return this.appsNot;
    }
    
    public Criteria setAppsNot(final String appsNot) {
        this.appsNot = appsNot;
        return this;
    }
    
    public String getBirthday() {
        return this.birthday;
    }
    
    public Criteria setBirthday(final String birthday) {
        this.birthday = birthday;
        return this;
    }
    
    public String getBrowsers() {
        return this.browsers;
    }
    
    public Criteria setBrowsers(final String browsers) {
        this.browsers = browsers;
        return this;
    }
    
    public String getCities() {
        return this.cities;
    }
    
    public Criteria setCities(final String cities) {
        this.cities = cities;
        return this;
    }
    
    public String getCitiesNot() {
        return this.citiesNot;
    }
    
    public Criteria setCitiesNot(final String citiesNot) {
        this.citiesNot = citiesNot;
        return this;
    }
    
    public String getCount() {
        return this.count;
    }
    
    public Criteria setCount(final String count) {
        this.count = count;
        return this;
    }
    
    public String getDistricts() {
        return this.districts;
    }
    
    public Criteria setDistricts(final String districts) {
        this.districts = districts;
        return this;
    }
    
    public String getGeoNear() {
        return this.geoNear;
    }
    
    public Criteria setGeoNear(final String geoNear) {
        this.geoNear = geoNear;
        return this;
    }
    
    public String getGeoPointType() {
        return this.geoPointType;
    }
    
    public Criteria setGeoPointType(final String geoPointType) {
        this.geoPointType = geoPointType;
        return this;
    }
    
    public String getGroupTypes() {
        return this.groupTypes;
    }
    
    public Criteria setGroupTypes(final String groupTypes) {
        this.groupTypes = groupTypes;
        return this;
    }
    
    public String getGroups() {
        return this.groups;
    }
    
    public Criteria setGroups(final String groups) {
        this.groups = groups;
        return this;
    }
    
    public String getGroupsActive() {
        return this.groupsActive;
    }
    
    public Criteria setGroupsActive(final String groupsActive) {
        this.groupsActive = groupsActive;
        return this;
    }
    
    public String getGroupsActiveFormula() {
        return this.groupsActiveFormula;
    }
    
    public Criteria setGroupsActiveFormula(final String groupsActiveFormula) {
        this.groupsActiveFormula = groupsActiveFormula;
        return this;
    }
    
    public String getGroupsActiveRecommended() {
        return this.groupsActiveRecommended;
    }
    
    public Criteria setGroupsActiveRecommended(final String groupsActiveRecommended) {
        this.groupsActiveRecommended = groupsActiveRecommended;
        return this;
    }
    
    public String getGroupsFormula() {
        return this.groupsFormula;
    }
    
    public Criteria setGroupsFormula(final String groupsFormula) {
        this.groupsFormula = groupsFormula;
        return this;
    }
    
    public String getGroupsNot() {
        return this.groupsNot;
    }
    
    public Criteria setGroupsNot(final String groupsNot) {
        this.groupsNot = groupsNot;
        return this;
    }
    
    public String getGroupsRecommended() {
        return this.groupsRecommended;
    }
    
    public Criteria setGroupsRecommended(final String groupsRecommended) {
        this.groupsRecommended = groupsRecommended;
        return this;
    }
    
    public String getInterestCategories() {
        return this.interestCategories;
    }
    
    public Criteria setInterestCategories(final String interestCategories) {
        this.interestCategories = interestCategories;
        return this;
    }
    
    public String getInterestCategoriesFormula() {
        return this.interestCategoriesFormula;
    }
    
    public Criteria setInterestCategoriesFormula(final String interestCategoriesFormula) {
        this.interestCategoriesFormula = interestCategoriesFormula;
        return this;
    }
    
    public String getInterests() {
        return this.interests;
    }
    
    public Criteria setInterests(final String interests) {
        this.interests = interests;
        return this;
    }
    
    public String getKeyPhrases() {
        return this.keyPhrases;
    }
    
    public Criteria setKeyPhrases(final String keyPhrases) {
        this.keyPhrases = keyPhrases;
        return this;
    }
    
    public String getKeyPhrasesDays() {
        return this.keyPhrasesDays;
    }
    
    public Criteria setKeyPhrasesDays(final String keyPhrasesDays) {
        this.keyPhrasesDays = keyPhrasesDays;
        return this;
    }
    
    public String getMobileAppsEventsFormula() {
        return this.mobileAppsEventsFormula;
    }
    
    public Criteria setMobileAppsEventsFormula(final String mobileAppsEventsFormula) {
        this.mobileAppsEventsFormula = mobileAppsEventsFormula;
        return this;
    }
    
    public String getMobileManufacturers() {
        return this.mobileManufacturers;
    }
    
    public Criteria setMobileManufacturers(final String mobileManufacturers) {
        this.mobileManufacturers = mobileManufacturers;
        return this;
    }
    
    public String getMobileOsMaxVersion() {
        return this.mobileOsMaxVersion;
    }
    
    public Criteria setMobileOsMaxVersion(final String mobileOsMaxVersion) {
        this.mobileOsMaxVersion = mobileOsMaxVersion;
        return this;
    }
    
    public String getMobileOsMinVersion() {
        return this.mobileOsMinVersion;
    }
    
    public Criteria setMobileOsMinVersion(final String mobileOsMinVersion) {
        this.mobileOsMinVersion = mobileOsMinVersion;
        return this;
    }
    
    public String getMusicArtistsFormula() {
        return this.musicArtistsFormula;
    }
    
    public Criteria setMusicArtistsFormula(final String musicArtistsFormula) {
        this.musicArtistsFormula = musicArtistsFormula;
        return this;
    }
    
    public String getOperators() {
        return this.operators;
    }
    
    public Criteria setOperators(final String operators) {
        this.operators = operators;
        return this;
    }
    
    public String getPaying() {
        return this.paying;
    }
    
    public Criteria setPaying(final String paying) {
        this.paying = paying;
        return this;
    }
    
    public String getPositions() {
        return this.positions;
    }
    
    public Criteria setPositions(final String positions) {
        this.positions = positions;
        return this;
    }
    
    public String getPriceListAudienceType() {
        return this.priceListAudienceType;
    }
    
    public Criteria setPriceListAudienceType(final String priceListAudienceType) {
        this.priceListAudienceType = priceListAudienceType;
        return this;
    }
    
    public String getPriceListId() {
        return this.priceListId;
    }
    
    public Criteria setPriceListId(final String priceListId) {
        this.priceListId = priceListId;
        return this;
    }
    
    public String getPriceListRetargetingFormula() {
        return this.priceListRetargetingFormula;
    }
    
    public Criteria setPriceListRetargetingFormula(final String priceListRetargetingFormula) {
        this.priceListRetargetingFormula = priceListRetargetingFormula;
        return this;
    }
    
    public String getReligions() {
        return this.religions;
    }
    
    public Criteria setReligions(final String religions) {
        this.religions = religions;
        return this;
    }
    
    public String getRetargetingGroups() {
        return this.retargetingGroups;
    }
    
    public Criteria setRetargetingGroups(final String retargetingGroups) {
        this.retargetingGroups = retargetingGroups;
        return this;
    }
    
    public String getRetargetingGroupsNot() {
        return this.retargetingGroupsNot;
    }
    
    public Criteria setRetargetingGroupsNot(final String retargetingGroupsNot) {
        this.retargetingGroupsNot = retargetingGroupsNot;
        return this;
    }
    
    public String getSchoolFrom() {
        return this.schoolFrom;
    }
    
    public Criteria setSchoolFrom(final String schoolFrom) {
        this.schoolFrom = schoolFrom;
        return this;
    }
    
    public String getSchoolTo() {
        return this.schoolTo;
    }
    
    public Criteria setSchoolTo(final String schoolTo) {
        this.schoolTo = schoolTo;
        return this;
    }
    
    public String getSchools() {
        return this.schools;
    }
    
    public Criteria setSchools(final String schools) {
        this.schools = schools;
        return this;
    }
    
    public CriteriaSex getSex() {
        return this.sex;
    }
    
    public Criteria setSex(final CriteriaSex sex) {
        this.sex = sex;
        return this;
    }
    
    public String getStations() {
        return this.stations;
    }
    
    public Criteria setStations(final String stations) {
        this.stations = stations;
        return this;
    }
    
    public String getStatuses() {
        return this.statuses;
    }
    
    public Criteria setStatuses(final String statuses) {
        this.statuses = statuses;
        return this;
    }
    
    public String getStreets() {
        return this.streets;
    }
    
    public Criteria setStreets(final String streets) {
        this.streets = streets;
        return this;
    }
    
    public String getSuggestedCriteria() {
        return this.suggestedCriteria;
    }
    
    public Criteria setSuggestedCriteria(final String suggestedCriteria) {
        this.suggestedCriteria = suggestedCriteria;
        return this;
    }
    
    public String getTags() {
        return this.tags;
    }
    
    public Criteria setTags(final String tags) {
        this.tags = tags;
        return this;
    }
    
    public String getTravellers() {
        return this.travellers;
    }
    
    public Criteria setTravellers(final String travellers) {
        this.travellers = travellers;
        return this;
    }
    
    public String getUniFrom() {
        return this.uniFrom;
    }
    
    public Criteria setUniFrom(final String uniFrom) {
        this.uniFrom = uniFrom;
        return this;
    }
    
    public String getUniTo() {
        return this.uniTo;
    }
    
    public Criteria setUniTo(final String uniTo) {
        this.uniTo = uniTo;
        return this;
    }
    
    public String getUserBrowsers() {
        return this.userBrowsers;
    }
    
    public Criteria setUserBrowsers(final String userBrowsers) {
        this.userBrowsers = userBrowsers;
        return this;
    }
    
    public String getUserDevices() {
        return this.userDevices;
    }
    
    public Criteria setUserDevices(final String userDevices) {
        this.userDevices = userDevices;
        return this;
    }
    
    public String getUserOs() {
        return this.userOs;
    }
    
    public Criteria setUserOs(final String userOs) {
        this.userOs = userOs;
        return this;
    }
    
    public String getWifiOnly() {
        return this.wifiOnly;
    }
    
    public Criteria setWifiOnly(final String wifiOnly) {
        this.wifiOnly = wifiOnly;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.streets, this.keyPhrases, this.retargetingGroupsNot, this.interestCategoriesFormula, this.groupsActive, this.groupsFormula, this.paying, this.musicArtistsFormula, this.userBrowsers, this.religions, this.interestCategories, this.cities, this.travellers, this.suggestedCriteria, this.userOs, this.geoNear, this.geoPointType, this.count, this.positions, this.stations, this.browsers, this.tags, this.uniTo, this.mobileOsMaxVersion, this.mobileAppsEventsFormula, this.schools, this.priceListRetargetingFormula, this.statuses, this.appsNot, this.mobileManufacturers, this.birthday, this.retargetingGroups, this.abTest, this.keyPhrasesDays, this.districts, this.operators, this.citiesNot, this.ageTo, this.apps, this.groupTypes, this.groupsActiveRecommended, this.sex, this.userDevices, this.groups, this.priceListId, this.groupsActiveFormula, this.groupsRecommended, this.priceListAudienceType, this.uniFrom, this.mobileOsMinVersion, this.wifiOnly, this.groupsNot, this.schoolTo, this.ageFrom, this.interests, this.schoolFrom);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Criteria criteria = (Criteria)o;
        return Objects.equals(this.userDevices, criteria.userDevices) && Objects.equals(this.streets, criteria.streets) && Objects.equals(this.groupTypes, criteria.groupTypes) && Objects.equals(this.schoolFrom, criteria.schoolFrom) && Objects.equals(this.groupsActiveFormula, criteria.groupsActiveFormula) && Objects.equals(this.geoNear, criteria.geoNear) && Objects.equals(this.mobileOsMinVersion, criteria.mobileOsMinVersion) && Objects.equals(this.groupsRecommended, criteria.groupsRecommended) && Objects.equals(this.citiesNot, criteria.citiesNot) && Objects.equals(this.paying, criteria.paying) && Objects.equals(this.wifiOnly, criteria.wifiOnly) && Objects.equals(this.groupsActive, criteria.groupsActive) && Objects.equals(this.abTest, criteria.abTest) && Objects.equals(this.religions, criteria.religions) && Objects.equals(this.interestCategories, criteria.interestCategories) && Objects.equals(this.keyPhrasesDays, criteria.keyPhrasesDays) && Objects.equals(this.cities, criteria.cities) && Objects.equals(this.travellers, criteria.travellers) && Objects.equals(this.count, criteria.count) && Objects.equals(this.appsNot, criteria.appsNot) && Objects.equals(this.positions, criteria.positions) && Objects.equals(this.priceListRetargetingFormula, criteria.priceListRetargetingFormula) && Objects.equals(this.stations, criteria.stations) && Objects.equals(this.browsers, criteria.browsers) && Objects.equals(this.tags, criteria.tags) && Objects.equals(this.schoolTo, criteria.schoolTo) && Objects.equals(this.schools, criteria.schools) && Objects.equals(this.statuses, criteria.statuses) && Objects.equals(this.mobileManufacturers, criteria.mobileManufacturers) && Objects.equals(this.birthday, criteria.birthday) && Objects.equals(this.musicArtistsFormula, criteria.musicArtistsFormula) && Objects.equals(this.retargetingGroupsNot, criteria.retargetingGroupsNot) && Objects.equals(this.mobileAppsEventsFormula, criteria.mobileAppsEventsFormula) && Objects.equals(this.districts, criteria.districts) && Objects.equals(this.uniTo, criteria.uniTo) && Objects.equals(this.ageFrom, criteria.ageFrom) && Objects.equals(this.suggestedCriteria, criteria.suggestedCriteria) && Objects.equals(this.groupsFormula, criteria.groupsFormula) && Objects.equals(this.operators, criteria.operators) && Objects.equals(this.userBrowsers, criteria.userBrowsers) && Objects.equals(this.groupsActiveRecommended, criteria.groupsActiveRecommended) && Objects.equals(this.ageTo, criteria.ageTo) && Objects.equals(this.priceListAudienceType, criteria.priceListAudienceType) && Objects.equals(this.apps, criteria.apps) && Objects.equals(this.mobileOsMaxVersion, criteria.mobileOsMaxVersion) && Objects.equals(this.retargetingGroups, criteria.retargetingGroups) && Objects.equals(this.userOs, criteria.userOs) && Objects.equals(this.keyPhrases, criteria.keyPhrases) && Objects.equals(this.sex, criteria.sex) && Objects.equals(this.groups, criteria.groups) && Objects.equals(this.groupsNot, criteria.groupsNot) && Objects.equals(this.priceListId, criteria.priceListId) && Objects.equals(this.interestCategoriesFormula, criteria.interestCategoriesFormula) && Objects.equals(this.uniFrom, criteria.uniFrom) && Objects.equals(this.geoPointType, criteria.geoPointType) && Objects.equals(this.interests, criteria.interests);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Criteria{");
        sb.append("userDevices='").append(this.userDevices).append("'");
        sb.append(", streets='").append(this.streets).append("'");
        sb.append(", groupTypes='").append(this.groupTypes).append("'");
        sb.append(", schoolFrom='").append(this.schoolFrom).append("'");
        sb.append(", groupsActiveFormula='").append(this.groupsActiveFormula).append("'");
        sb.append(", geoNear='").append(this.geoNear).append("'");
        sb.append(", mobileOsMinVersion='").append(this.mobileOsMinVersion).append("'");
        sb.append(", groupsRecommended='").append(this.groupsRecommended).append("'");
        sb.append(", citiesNot='").append(this.citiesNot).append("'");
        sb.append(", paying='").append(this.paying).append("'");
        sb.append(", wifiOnly='").append(this.wifiOnly).append("'");
        sb.append(", groupsActive='").append(this.groupsActive).append("'");
        sb.append(", abTest='").append(this.abTest).append("'");
        sb.append(", religions='").append(this.religions).append("'");
        sb.append(", interestCategories='").append(this.interestCategories).append("'");
        sb.append(", keyPhrasesDays='").append(this.keyPhrasesDays).append("'");
        sb.append(", cities='").append(this.cities).append("'");
        sb.append(", travellers='").append(this.travellers).append("'");
        sb.append(", count='").append(this.count).append("'");
        sb.append(", appsNot='").append(this.appsNot).append("'");
        sb.append(", positions='").append(this.positions).append("'");
        sb.append(", priceListRetargetingFormula='").append(this.priceListRetargetingFormula).append("'");
        sb.append(", stations='").append(this.stations).append("'");
        sb.append(", browsers='").append(this.browsers).append("'");
        sb.append(", tags='").append(this.tags).append("'");
        sb.append(", schoolTo='").append(this.schoolTo).append("'");
        sb.append(", schools='").append(this.schools).append("'");
        sb.append(", statuses='").append(this.statuses).append("'");
        sb.append(", mobileManufacturers='").append(this.mobileManufacturers).append("'");
        sb.append(", birthday='").append(this.birthday).append("'");
        sb.append(", musicArtistsFormula='").append(this.musicArtistsFormula).append("'");
        sb.append(", retargetingGroupsNot='").append(this.retargetingGroupsNot).append("'");
        sb.append(", mobileAppsEventsFormula='").append(this.mobileAppsEventsFormula).append("'");
        sb.append(", districts='").append(this.districts).append("'");
        sb.append(", uniTo='").append(this.uniTo).append("'");
        sb.append(", ageFrom='").append(this.ageFrom).append("'");
        sb.append(", suggestedCriteria='").append(this.suggestedCriteria).append("'");
        sb.append(", groupsFormula='").append(this.groupsFormula).append("'");
        sb.append(", operators='").append(this.operators).append("'");
        sb.append(", userBrowsers='").append(this.userBrowsers).append("'");
        sb.append(", groupsActiveRecommended='").append(this.groupsActiveRecommended).append("'");
        sb.append(", ageTo='").append(this.ageTo).append("'");
        sb.append(", priceListAudienceType='").append(this.priceListAudienceType).append("'");
        sb.append(", apps='").append(this.apps).append("'");
        sb.append(", mobileOsMaxVersion='").append(this.mobileOsMaxVersion).append("'");
        sb.append(", retargetingGroups='").append(this.retargetingGroups).append("'");
        sb.append(", userOs='").append(this.userOs).append("'");
        sb.append(", keyPhrases='").append(this.keyPhrases).append("'");
        sb.append(", sex=").append(this.sex);
        sb.append(", groups='").append(this.groups).append("'");
        sb.append(", groupsNot='").append(this.groupsNot).append("'");
        sb.append(", priceListId='").append(this.priceListId).append("'");
        sb.append(", interestCategoriesFormula='").append(this.interestCategoriesFormula).append("'");
        sb.append(", uniFrom='").append(this.uniFrom).append("'");
        sb.append(", geoPointType='").append(this.geoPointType).append("'");
        sb.append(", interests='").append(this.interests).append("'");
        sb.append('}');
        return sb.toString();
    }
}
