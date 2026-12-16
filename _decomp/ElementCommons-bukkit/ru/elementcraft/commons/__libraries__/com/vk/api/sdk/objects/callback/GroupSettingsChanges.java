// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.groups.CallbackGroupSettingsChange;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupSettingsChanges implements Validable, CallbackEvent
{
    @SerializedName("access")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> access;
    @SerializedName("address")
    private CallbackGroupSettingsChange<GroupSettingsChangesStringValues> address;
    @SerializedName("age_limits")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> ageLimits;
    @SerializedName("audio")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> audio;
    @SerializedName("board")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> board;
    @SerializedName("can_post_albums")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> canPostAlbums;
    @SerializedName("can_post_topics")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> canPostTopics;
    @SerializedName("can_post_video")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> canPostVideo;
    @SerializedName("category_v2")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> categoryV2;
    @SerializedName("city_id")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> cityId;
    @SerializedName("country_id")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> countryId;
    @SerializedName("description")
    private CallbackGroupSettingsChange<GroupSettingsChangesStringValues> description;
    @SerializedName("disable_market_comments")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> disableMarketComments;
    @SerializedName("docs")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> docs;
    @SerializedName("donations")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> donations;
    @SerializedName("email")
    private CallbackGroupSettingsChange<GroupSettingsChangesStringValues> email;
    @SerializedName("event_finish_date")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> eventFinishDate;
    @SerializedName("event_group_id")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> eventGroupId;
    @SerializedName("event_start_date")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> eventStartDate;
    @SerializedName("links")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> links;
    @SerializedName("market")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> market;
    @SerializedName("market_wiki")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> marketWiki;
    @SerializedName("messages")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> messages;
    @SerializedName("phone")
    private CallbackGroupSettingsChange<GroupSettingsChangesStringValues> phone;
    @SerializedName("photos")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> photos;
    @SerializedName("public_category")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> publicCategory;
    @SerializedName("public_subcategory")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> publicSubcategory;
    @SerializedName("replies")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> replies;
    @SerializedName("screen_name")
    private CallbackGroupSettingsChange<GroupSettingsChangesStringValues> screenName;
    @SerializedName("status_default")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> statusDefault;
    @SerializedName("title")
    private CallbackGroupSettingsChange<GroupSettingsChangesStringValues> title;
    @SerializedName("topics")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> topics;
    @SerializedName("video")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> video;
    @SerializedName("wall")
    private CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> wall;
    @SerializedName("website")
    private CallbackGroupSettingsChange<GroupSettingsChangesStringValues> website;
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getAccess() {
        return this.access;
    }
    
    public GroupSettingsChanges setAccess(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> access) {
        this.access = access;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesStringValues> getAddress() {
        return this.address;
    }
    
    public GroupSettingsChanges setAddress(final CallbackGroupSettingsChange<GroupSettingsChangesStringValues> address) {
        this.address = address;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getAgeLimits() {
        return this.ageLimits;
    }
    
    public GroupSettingsChanges setAgeLimits(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> ageLimits) {
        this.ageLimits = ageLimits;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getAudio() {
        return this.audio;
    }
    
    public GroupSettingsChanges setAudio(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> audio) {
        this.audio = audio;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getBoard() {
        return this.board;
    }
    
    public GroupSettingsChanges setBoard(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> board) {
        this.board = board;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getCanPostAlbums() {
        return this.canPostAlbums;
    }
    
    public GroupSettingsChanges setCanPostAlbums(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> canPostAlbums) {
        this.canPostAlbums = canPostAlbums;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getCanPostTopics() {
        return this.canPostTopics;
    }
    
    public GroupSettingsChanges setCanPostTopics(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> canPostTopics) {
        this.canPostTopics = canPostTopics;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getCanPostVideo() {
        return this.canPostVideo;
    }
    
    public GroupSettingsChanges setCanPostVideo(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> canPostVideo) {
        this.canPostVideo = canPostVideo;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getCategoryV2() {
        return this.categoryV2;
    }
    
    public GroupSettingsChanges setCategoryV2(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> categoryV2) {
        this.categoryV2 = categoryV2;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getCityId() {
        return this.cityId;
    }
    
    public GroupSettingsChanges setCityId(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> cityId) {
        this.cityId = cityId;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getCountryId() {
        return this.countryId;
    }
    
    public GroupSettingsChanges setCountryId(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> countryId) {
        this.countryId = countryId;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesStringValues> getDescription() {
        return this.description;
    }
    
    public GroupSettingsChanges setDescription(final CallbackGroupSettingsChange<GroupSettingsChangesStringValues> description) {
        this.description = description;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getDisableMarketComments() {
        return this.disableMarketComments;
    }
    
    public GroupSettingsChanges setDisableMarketComments(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> disableMarketComments) {
        this.disableMarketComments = disableMarketComments;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getDocs() {
        return this.docs;
    }
    
    public GroupSettingsChanges setDocs(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> docs) {
        this.docs = docs;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getDonations() {
        return this.donations;
    }
    
    public GroupSettingsChanges setDonations(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> donations) {
        this.donations = donations;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesStringValues> getEmail() {
        return this.email;
    }
    
    public GroupSettingsChanges setEmail(final CallbackGroupSettingsChange<GroupSettingsChangesStringValues> email) {
        this.email = email;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getEventFinishDate() {
        return this.eventFinishDate;
    }
    
    public GroupSettingsChanges setEventFinishDate(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> eventFinishDate) {
        this.eventFinishDate = eventFinishDate;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getEventGroupId() {
        return this.eventGroupId;
    }
    
    public GroupSettingsChanges setEventGroupId(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> eventGroupId) {
        this.eventGroupId = eventGroupId;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getEventStartDate() {
        return this.eventStartDate;
    }
    
    public GroupSettingsChanges setEventStartDate(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> eventStartDate) {
        this.eventStartDate = eventStartDate;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getLinks() {
        return this.links;
    }
    
    public GroupSettingsChanges setLinks(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> links) {
        this.links = links;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getMarket() {
        return this.market;
    }
    
    public GroupSettingsChanges setMarket(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> market) {
        this.market = market;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getMarketWiki() {
        return this.marketWiki;
    }
    
    public GroupSettingsChanges setMarketWiki(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> marketWiki) {
        this.marketWiki = marketWiki;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getMessages() {
        return this.messages;
    }
    
    public GroupSettingsChanges setMessages(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> messages) {
        this.messages = messages;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesStringValues> getPhone() {
        return this.phone;
    }
    
    public GroupSettingsChanges setPhone(final CallbackGroupSettingsChange<GroupSettingsChangesStringValues> phone) {
        this.phone = phone;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getPhotos() {
        return this.photos;
    }
    
    public GroupSettingsChanges setPhotos(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> photos) {
        this.photos = photos;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getPublicCategory() {
        return this.publicCategory;
    }
    
    public GroupSettingsChanges setPublicCategory(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> publicCategory) {
        this.publicCategory = publicCategory;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getPublicSubcategory() {
        return this.publicSubcategory;
    }
    
    public GroupSettingsChanges setPublicSubcategory(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> publicSubcategory) {
        this.publicSubcategory = publicSubcategory;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getReplies() {
        return this.replies;
    }
    
    public GroupSettingsChanges setReplies(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> replies) {
        this.replies = replies;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesStringValues> getScreenName() {
        return this.screenName;
    }
    
    public GroupSettingsChanges setScreenName(final CallbackGroupSettingsChange<GroupSettingsChangesStringValues> screenName) {
        this.screenName = screenName;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getStatusDefault() {
        return this.statusDefault;
    }
    
    public GroupSettingsChanges setStatusDefault(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> statusDefault) {
        this.statusDefault = statusDefault;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesStringValues> getTitle() {
        return this.title;
    }
    
    public GroupSettingsChanges setTitle(final CallbackGroupSettingsChange<GroupSettingsChangesStringValues> title) {
        this.title = title;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getTopics() {
        return this.topics;
    }
    
    public GroupSettingsChanges setTopics(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> topics) {
        this.topics = topics;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getVideo() {
        return this.video;
    }
    
    public GroupSettingsChanges setVideo(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> video) {
        this.video = video;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> getWall() {
        return this.wall;
    }
    
    public GroupSettingsChanges setWall(final CallbackGroupSettingsChange<GroupSettingsChangesIntegerValues> wall) {
        this.wall = wall;
        return this;
    }
    
    public CallbackGroupSettingsChange<GroupSettingsChangesStringValues> getWebsite() {
        return this.website;
    }
    
    public GroupSettingsChanges setWebsite(final CallbackGroupSettingsChange<GroupSettingsChangesStringValues> website) {
        this.website = website;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.access, this.donations, this.description, this.video, this.screenName, this.cityId, this.title, this.photos, this.countryId, this.docs, this.canPostTopics, this.marketWiki, this.disableMarketComments, this.links, this.audio, this.publicCategory, this.categoryV2, this.email, this.eventGroupId, this.website, this.address, this.topics, this.statusDefault, this.canPostAlbums, this.market, this.ageLimits, this.canPostVideo, this.publicSubcategory, this.replies, this.phone, this.messages, this.eventFinishDate, this.wall, this.board, this.eventStartDate);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupSettingsChanges groupSettingsChanges = (GroupSettingsChanges)o;
        return Objects.equals(this.access, groupSettingsChanges.access) && Objects.equals(this.donations, groupSettingsChanges.donations) && Objects.equals(this.publicCategory, groupSettingsChanges.publicCategory) && Objects.equals(this.publicSubcategory, groupSettingsChanges.publicSubcategory) && Objects.equals(this.description, groupSettingsChanges.description) && Objects.equals(this.video, groupSettingsChanges.video) && Objects.equals(this.eventFinishDate, groupSettingsChanges.eventFinishDate) && Objects.equals(this.title, groupSettingsChanges.title) && Objects.equals(this.photos, groupSettingsChanges.photos) && Objects.equals(this.canPostTopics, groupSettingsChanges.canPostTopics) && Objects.equals(this.docs, groupSettingsChanges.docs) && Objects.equals(this.screenName, groupSettingsChanges.screenName) && Objects.equals(this.marketWiki, groupSettingsChanges.marketWiki) && Objects.equals(this.statusDefault, groupSettingsChanges.statusDefault) && Objects.equals(this.canPostVideo, groupSettingsChanges.canPostVideo) && Objects.equals(this.links, groupSettingsChanges.links) && Objects.equals(this.audio, groupSettingsChanges.audio) && Objects.equals(this.email, groupSettingsChanges.email) && Objects.equals(this.website, groupSettingsChanges.website) && Objects.equals(this.address, groupSettingsChanges.address) && Objects.equals(this.topics, groupSettingsChanges.topics) && Objects.equals(this.canPostAlbums, groupSettingsChanges.canPostAlbums) && Objects.equals(this.market, groupSettingsChanges.market) && Objects.equals(this.ageLimits, groupSettingsChanges.ageLimits) && Objects.equals(this.replies, groupSettingsChanges.replies) && Objects.equals(this.categoryV2, groupSettingsChanges.categoryV2) && Objects.equals(this.phone, groupSettingsChanges.phone) && Objects.equals(this.messages, groupSettingsChanges.messages) && Objects.equals(this.disableMarketComments, groupSettingsChanges.disableMarketComments) && Objects.equals(this.eventGroupId, groupSettingsChanges.eventGroupId) && Objects.equals(this.wall, groupSettingsChanges.wall) && Objects.equals(this.board, groupSettingsChanges.board) && Objects.equals(this.countryId, groupSettingsChanges.countryId) && Objects.equals(this.eventStartDate, groupSettingsChanges.eventStartDate) && Objects.equals(this.cityId, groupSettingsChanges.cityId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupSettingsChanges{");
        sb.append("access=").append(this.access);
        sb.append(", donations=").append(this.donations);
        sb.append(", publicCategory=").append(this.publicCategory);
        sb.append(", publicSubcategory=").append(this.publicSubcategory);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", video=").append(this.video);
        sb.append(", eventFinishDate=").append(this.eventFinishDate);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", photos=").append(this.photos);
        sb.append(", canPostTopics=").append(this.canPostTopics);
        sb.append(", docs=").append(this.docs);
        sb.append(", screenName='").append(this.screenName).append("'");
        sb.append(", marketWiki=").append(this.marketWiki);
        sb.append(", statusDefault=").append(this.statusDefault);
        sb.append(", canPostVideo=").append(this.canPostVideo);
        sb.append(", links=").append(this.links);
        sb.append(", audio=").append(this.audio);
        sb.append(", email='").append(this.email).append("'");
        sb.append(", website='").append(this.website).append("'");
        sb.append(", address='").append(this.address).append("'");
        sb.append(", topics=").append(this.topics);
        sb.append(", canPostAlbums=").append(this.canPostAlbums);
        sb.append(", market=").append(this.market);
        sb.append(", ageLimits=").append(this.ageLimits);
        sb.append(", replies=").append(this.replies);
        sb.append(", categoryV2=").append(this.categoryV2);
        sb.append(", phone='").append(this.phone).append("'");
        sb.append(", messages=").append(this.messages);
        sb.append(", disableMarketComments=").append(this.disableMarketComments);
        sb.append(", eventGroupId=").append(this.eventGroupId);
        sb.append(", wall=").append(this.wall);
        sb.append(", board=").append(this.board);
        sb.append(", countryId=").append(this.countryId);
        sb.append(", eventStartDate=").append(this.eventStartDate);
        sb.append(", cityId=").append(this.cityId);
        sb.append('}');
        return sb.toString();
    }
}
