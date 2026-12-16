// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupWiki;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupWall;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupVideo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.SettingsTwitter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupTopics;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupSuggestedPrivacy;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.SubjectItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.SectionsListItem;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupPublicCategoryList;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupPhotos;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFullSection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupDocs;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupAudio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupAgeLimits;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupAccess;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetSettingsResponse implements Validable
{
    @SerializedName("access")
    private GroupAccess access;
    @SerializedName("address")
    private String address;
    @SerializedName("addresses")
    private Boolean addresses;
    @SerializedName("age_limits")
    private GroupAgeLimits ageLimits;
    @SerializedName("articles")
    @Required
    private Integer articles;
    @SerializedName("audio")
    @Required
    private GroupAudio audio;
    @SerializedName("bots_add_to_chat")
    private BoolInt botsAddToChat;
    @SerializedName("bots_capabilities")
    private BoolInt botsCapabilities;
    @SerializedName("bots_start_button")
    private BoolInt botsStartButton;
    @SerializedName("city_id")
    @Required
    private Integer cityId;
    @SerializedName("city_name")
    @Required
    private String cityName;
    @SerializedName("contacts")
    private BoolInt contacts;
    @SerializedName("description")
    @Required
    private String description;
    @SerializedName("disable_replies_from_groups")
    @Required
    private BoolInt disableRepliesFromGroups;
    @SerializedName("docs")
    @Required
    private GroupDocs docs;
    @SerializedName("email")
    private String email;
    @SerializedName("event_group_id")
    private Integer eventGroupId;
    @SerializedName("events")
    private BoolInt events;
    @SerializedName("finish_date")
    private Integer finishDate;
    @SerializedName("links")
    private BoolInt links;
    @SerializedName("main_section")
    private GroupFullSection mainSection;
    @SerializedName("obscene_filter")
    @Required
    private BoolInt obsceneFilter;
    @SerializedName("obscene_stopwords")
    @Required
    private BoolInt obsceneStopwords;
    @SerializedName("obscene_words")
    @Required
    private List<String> obsceneWords;
    @SerializedName("phone")
    private String phone;
    @SerializedName("photos")
    @Required
    private GroupPhotos photos;
    @SerializedName("public_category")
    private Integer publicCategory;
    @SerializedName("public_category_list")
    private List<GroupPublicCategoryList> publicCategoryList;
    @SerializedName("public_date")
    private String publicDate;
    @SerializedName("public_date_label")
    private String publicDateLabel;
    @SerializedName("public_subcategory")
    private Integer publicSubcategory;
    @SerializedName("recognize_photo")
    private Integer recognizePhoto;
    @SerializedName("rss")
    private URI rss;
    @SerializedName("secondary_section")
    private GroupFullSection secondarySection;
    @SerializedName("sections_list")
    private List<SectionsListItem> sectionsList;
    @SerializedName("start_date")
    private Integer startDate;
    @SerializedName("subject")
    private Integer subject;
    @SerializedName("subject_list")
    private List<SubjectItem> subjectList;
    @SerializedName("suggested_privacy")
    private GroupSuggestedPrivacy suggestedPrivacy;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("topics")
    @Required
    private GroupTopics topics;
    @SerializedName("toxic_filter")
    @Required
    private BoolInt toxicFilter;
    @SerializedName("twitter")
    private SettingsTwitter twitter;
    @SerializedName("video")
    @Required
    private GroupVideo video;
    @SerializedName("wall")
    @Required
    private GroupWall wall;
    @SerializedName("website")
    private String website;
    @SerializedName("wiki")
    @Required
    private GroupWiki wiki;
    
    public GroupAccess getAccess() {
        return this.access;
    }
    
    public GetSettingsResponse setAccess(final GroupAccess access) {
        this.access = access;
        return this;
    }
    
    public String getAddress() {
        return this.address;
    }
    
    public GetSettingsResponse setAddress(final String address) {
        this.address = address;
        return this;
    }
    
    public Boolean getAddresses() {
        return this.addresses;
    }
    
    public GetSettingsResponse setAddresses(final Boolean addresses) {
        this.addresses = addresses;
        return this;
    }
    
    public GroupAgeLimits getAgeLimits() {
        return this.ageLimits;
    }
    
    public GetSettingsResponse setAgeLimits(final GroupAgeLimits ageLimits) {
        this.ageLimits = ageLimits;
        return this;
    }
    
    public Integer getArticles() {
        return this.articles;
    }
    
    public GetSettingsResponse setArticles(final Integer articles) {
        this.articles = articles;
        return this;
    }
    
    public GroupAudio getAudio() {
        return this.audio;
    }
    
    public GetSettingsResponse setAudio(final GroupAudio audio) {
        this.audio = audio;
        return this;
    }
    
    public boolean isBotsAddToChat() {
        return this.botsAddToChat == BoolInt.YES;
    }
    
    public BoolInt getBotsAddToChat() {
        return this.botsAddToChat;
    }
    
    public boolean isBotsCapabilities() {
        return this.botsCapabilities == BoolInt.YES;
    }
    
    public BoolInt getBotsCapabilities() {
        return this.botsCapabilities;
    }
    
    public boolean isBotsStartButton() {
        return this.botsStartButton == BoolInt.YES;
    }
    
    public BoolInt getBotsStartButton() {
        return this.botsStartButton;
    }
    
    public Integer getCityId() {
        return this.cityId;
    }
    
    public GetSettingsResponse setCityId(final Integer cityId) {
        this.cityId = cityId;
        return this;
    }
    
    public String getCityName() {
        return this.cityName;
    }
    
    public GetSettingsResponse setCityName(final String cityName) {
        this.cityName = cityName;
        return this;
    }
    
    public boolean isContacts() {
        return this.contacts == BoolInt.YES;
    }
    
    public BoolInt getContacts() {
        return this.contacts;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public GetSettingsResponse setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public boolean isDisableRepliesFromGroups() {
        return this.disableRepliesFromGroups == BoolInt.YES;
    }
    
    public BoolInt getDisableRepliesFromGroups() {
        return this.disableRepliesFromGroups;
    }
    
    public GroupDocs getDocs() {
        return this.docs;
    }
    
    public GetSettingsResponse setDocs(final GroupDocs docs) {
        this.docs = docs;
        return this;
    }
    
    public String getEmail() {
        return this.email;
    }
    
    public GetSettingsResponse setEmail(final String email) {
        this.email = email;
        return this;
    }
    
    public Integer getEventGroupId() {
        return this.eventGroupId;
    }
    
    public GetSettingsResponse setEventGroupId(final Integer eventGroupId) {
        this.eventGroupId = eventGroupId;
        return this;
    }
    
    public boolean isEvents() {
        return this.events == BoolInt.YES;
    }
    
    public BoolInt getEvents() {
        return this.events;
    }
    
    public Integer getFinishDate() {
        return this.finishDate;
    }
    
    public GetSettingsResponse setFinishDate(final Integer finishDate) {
        this.finishDate = finishDate;
        return this;
    }
    
    public boolean isLinks() {
        return this.links == BoolInt.YES;
    }
    
    public BoolInt getLinks() {
        return this.links;
    }
    
    public GroupFullSection getMainSection() {
        return this.mainSection;
    }
    
    public GetSettingsResponse setMainSection(final GroupFullSection mainSection) {
        this.mainSection = mainSection;
        return this;
    }
    
    public boolean isObsceneFilter() {
        return this.obsceneFilter == BoolInt.YES;
    }
    
    public BoolInt getObsceneFilter() {
        return this.obsceneFilter;
    }
    
    public boolean isObsceneStopwords() {
        return this.obsceneStopwords == BoolInt.YES;
    }
    
    public BoolInt getObsceneStopwords() {
        return this.obsceneStopwords;
    }
    
    public List<String> getObsceneWords() {
        return this.obsceneWords;
    }
    
    public GetSettingsResponse setObsceneWords(final List<String> obsceneWords) {
        this.obsceneWords = obsceneWords;
        return this;
    }
    
    public String getPhone() {
        return this.phone;
    }
    
    public GetSettingsResponse setPhone(final String phone) {
        this.phone = phone;
        return this;
    }
    
    public GroupPhotos getPhotos() {
        return this.photos;
    }
    
    public GetSettingsResponse setPhotos(final GroupPhotos photos) {
        this.photos = photos;
        return this;
    }
    
    public Integer getPublicCategory() {
        return this.publicCategory;
    }
    
    public GetSettingsResponse setPublicCategory(final Integer publicCategory) {
        this.publicCategory = publicCategory;
        return this;
    }
    
    public List<GroupPublicCategoryList> getPublicCategoryList() {
        return this.publicCategoryList;
    }
    
    public GetSettingsResponse setPublicCategoryList(final List<GroupPublicCategoryList> publicCategoryList) {
        this.publicCategoryList = publicCategoryList;
        return this;
    }
    
    public String getPublicDate() {
        return this.publicDate;
    }
    
    public GetSettingsResponse setPublicDate(final String publicDate) {
        this.publicDate = publicDate;
        return this;
    }
    
    public String getPublicDateLabel() {
        return this.publicDateLabel;
    }
    
    public GetSettingsResponse setPublicDateLabel(final String publicDateLabel) {
        this.publicDateLabel = publicDateLabel;
        return this;
    }
    
    public Integer getPublicSubcategory() {
        return this.publicSubcategory;
    }
    
    public GetSettingsResponse setPublicSubcategory(final Integer publicSubcategory) {
        this.publicSubcategory = publicSubcategory;
        return this;
    }
    
    public Integer getRecognizePhoto() {
        return this.recognizePhoto;
    }
    
    public GetSettingsResponse setRecognizePhoto(final Integer recognizePhoto) {
        this.recognizePhoto = recognizePhoto;
        return this;
    }
    
    public URI getRss() {
        return this.rss;
    }
    
    public GetSettingsResponse setRss(final URI rss) {
        this.rss = rss;
        return this;
    }
    
    public GroupFullSection getSecondarySection() {
        return this.secondarySection;
    }
    
    public GetSettingsResponse setSecondarySection(final GroupFullSection secondarySection) {
        this.secondarySection = secondarySection;
        return this;
    }
    
    public List<SectionsListItem> getSectionsList() {
        return this.sectionsList;
    }
    
    public GetSettingsResponse setSectionsList(final List<SectionsListItem> sectionsList) {
        this.sectionsList = sectionsList;
        return this;
    }
    
    public Integer getStartDate() {
        return this.startDate;
    }
    
    public GetSettingsResponse setStartDate(final Integer startDate) {
        this.startDate = startDate;
        return this;
    }
    
    public Integer getSubject() {
        return this.subject;
    }
    
    public GetSettingsResponse setSubject(final Integer subject) {
        this.subject = subject;
        return this;
    }
    
    public List<SubjectItem> getSubjectList() {
        return this.subjectList;
    }
    
    public GetSettingsResponse setSubjectList(final List<SubjectItem> subjectList) {
        this.subjectList = subjectList;
        return this;
    }
    
    public GroupSuggestedPrivacy getSuggestedPrivacy() {
        return this.suggestedPrivacy;
    }
    
    public GetSettingsResponse setSuggestedPrivacy(final GroupSuggestedPrivacy suggestedPrivacy) {
        this.suggestedPrivacy = suggestedPrivacy;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public GetSettingsResponse setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public GroupTopics getTopics() {
        return this.topics;
    }
    
    public GetSettingsResponse setTopics(final GroupTopics topics) {
        this.topics = topics;
        return this;
    }
    
    public boolean isToxicFilter() {
        return this.toxicFilter == BoolInt.YES;
    }
    
    public BoolInt getToxicFilter() {
        return this.toxicFilter;
    }
    
    public SettingsTwitter getTwitter() {
        return this.twitter;
    }
    
    public GetSettingsResponse setTwitter(final SettingsTwitter twitter) {
        this.twitter = twitter;
        return this;
    }
    
    public GroupVideo getVideo() {
        return this.video;
    }
    
    public GetSettingsResponse setVideo(final GroupVideo video) {
        this.video = video;
        return this;
    }
    
    public GroupWall getWall() {
        return this.wall;
    }
    
    public GetSettingsResponse setWall(final GroupWall wall) {
        this.wall = wall;
        return this;
    }
    
    public String getWebsite() {
        return this.website;
    }
    
    public GetSettingsResponse setWebsite(final String website) {
        this.website = website;
        return this;
    }
    
    public GroupWiki getWiki() {
        return this.wiki;
    }
    
    public GetSettingsResponse setWiki(final GroupWiki wiki) {
        this.wiki = wiki;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.addresses, this.mainSection, this.access, this.obsceneStopwords, this.subject, this.wiki, this.description, this.obsceneFilter, this.video, this.publicDate, this.cityId, this.title, this.photos, this.recognizePhoto, this.publicDateLabel, this.toxicFilter, this.twitter, this.rss, this.cityName, this.docs, this.botsCapabilities, this.botsStartButton, this.links, this.audio, this.publicCategory, this.email, this.events, this.eventGroupId, this.sectionsList, this.subjectList, this.website, this.address, this.topics, this.publicCategoryList, this.secondarySection, this.botsAddToChat, this.suggestedPrivacy, this.ageLimits, this.disableRepliesFromGroups, this.publicSubcategory, this.obsceneWords, this.phone, this.finishDate, this.articles, this.wall, this.startDate, this.contacts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetSettingsResponse getSettingsResponse = (GetSettingsResponse)o;
        return Objects.equals(this.botsAddToChat, getSettingsResponse.botsAddToChat) && Objects.equals(this.botsCapabilities, getSettingsResponse.botsCapabilities) && Objects.equals(this.addresses, getSettingsResponse.addresses) && Objects.equals(this.access, getSettingsResponse.access) && Objects.equals(this.publicCategory, getSettingsResponse.publicCategory) && Objects.equals(this.publicSubcategory, getSettingsResponse.publicSubcategory) && Objects.equals(this.subject, getSettingsResponse.subject) && Objects.equals(this.wiki, getSettingsResponse.wiki) && Objects.equals(this.description, getSettingsResponse.description) && Objects.equals(this.botsStartButton, getSettingsResponse.botsStartButton) && Objects.equals(this.video, getSettingsResponse.video) && Objects.equals(this.title, getSettingsResponse.title) && Objects.equals(this.photos, getSettingsResponse.photos) && Objects.equals(this.mainSection, getSettingsResponse.mainSection) && Objects.equals(this.obsceneStopwords, getSettingsResponse.obsceneStopwords) && Objects.equals(this.suggestedPrivacy, getSettingsResponse.suggestedPrivacy) && Objects.equals(this.cityName, getSettingsResponse.cityName) && Objects.equals(this.twitter, getSettingsResponse.twitter) && Objects.equals(this.rss, getSettingsResponse.rss) && Objects.equals(this.docs, getSettingsResponse.docs) && Objects.equals(this.subjectList, getSettingsResponse.subjectList) && Objects.equals(this.finishDate, getSettingsResponse.finishDate) && Objects.equals(this.links, getSettingsResponse.links) && Objects.equals(this.audio, getSettingsResponse.audio) && Objects.equals(this.obsceneFilter, getSettingsResponse.obsceneFilter) && Objects.equals(this.publicDate, getSettingsResponse.publicDate) && Objects.equals(this.email, getSettingsResponse.email) && Objects.equals(this.events, getSettingsResponse.events) && Objects.equals(this.secondarySection, getSettingsResponse.secondarySection) && Objects.equals(this.startDate, getSettingsResponse.startDate) && Objects.equals(this.website, getSettingsResponse.website) && Objects.equals(this.address, getSettingsResponse.address) && Objects.equals(this.topics, getSettingsResponse.topics) && Objects.equals(this.recognizePhoto, getSettingsResponse.recognizePhoto) && Objects.equals(this.obsceneWords, getSettingsResponse.obsceneWords) && Objects.equals(this.publicDateLabel, getSettingsResponse.publicDateLabel) && Objects.equals(this.publicCategoryList, getSettingsResponse.publicCategoryList) && Objects.equals(this.ageLimits, getSettingsResponse.ageLimits) && Objects.equals(this.toxicFilter, getSettingsResponse.toxicFilter) && Objects.equals(this.phone, getSettingsResponse.phone) && Objects.equals(this.disableRepliesFromGroups, getSettingsResponse.disableRepliesFromGroups) && Objects.equals(this.sectionsList, getSettingsResponse.sectionsList) && Objects.equals(this.eventGroupId, getSettingsResponse.eventGroupId) && Objects.equals(this.articles, getSettingsResponse.articles) && Objects.equals(this.wall, getSettingsResponse.wall) && Objects.equals(this.contacts, getSettingsResponse.contacts) && Objects.equals(this.cityId, getSettingsResponse.cityId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetSettingsResponse{");
        sb.append("botsAddToChat=").append(this.botsAddToChat);
        sb.append(", botsCapabilities=").append(this.botsCapabilities);
        sb.append(", addresses=").append(this.addresses);
        sb.append(", access=").append(this.access);
        sb.append(", publicCategory=").append(this.publicCategory);
        sb.append(", publicSubcategory=").append(this.publicSubcategory);
        sb.append(", subject=").append(this.subject);
        sb.append(", wiki=").append(this.wiki);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", botsStartButton=").append(this.botsStartButton);
        sb.append(", video=").append(this.video);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", photos=").append(this.photos);
        sb.append(", mainSection=").append(this.mainSection);
        sb.append(", obsceneStopwords=").append(this.obsceneStopwords);
        sb.append(", suggestedPrivacy=").append(this.suggestedPrivacy);
        sb.append(", cityName='").append(this.cityName).append("'");
        sb.append(", twitter=").append(this.twitter);
        sb.append(", rss=").append(this.rss);
        sb.append(", docs=").append(this.docs);
        sb.append(", subjectList=").append(this.subjectList);
        sb.append(", finishDate=").append(this.finishDate);
        sb.append(", links=").append(this.links);
        sb.append(", audio=").append(this.audio);
        sb.append(", obsceneFilter=").append(this.obsceneFilter);
        sb.append(", publicDate='").append(this.publicDate).append("'");
        sb.append(", email='").append(this.email).append("'");
        sb.append(", events=").append(this.events);
        sb.append(", secondarySection=").append(this.secondarySection);
        sb.append(", startDate=").append(this.startDate);
        sb.append(", website='").append(this.website).append("'");
        sb.append(", address='").append(this.address).append("'");
        sb.append(", topics=").append(this.topics);
        sb.append(", recognizePhoto=").append(this.recognizePhoto);
        sb.append(", obsceneWords='").append(this.obsceneWords).append("'");
        sb.append(", publicDateLabel='").append(this.publicDateLabel).append("'");
        sb.append(", publicCategoryList=").append(this.publicCategoryList);
        sb.append(", ageLimits=").append(this.ageLimits);
        sb.append(", toxicFilter=").append(this.toxicFilter);
        sb.append(", phone='").append(this.phone).append("'");
        sb.append(", disableRepliesFromGroups=").append(this.disableRepliesFromGroups);
        sb.append(", sectionsList=").append(this.sectionsList);
        sb.append(", eventGroupId=").append(this.eventGroupId);
        sb.append(", articles=").append(this.articles);
        sb.append(", wall=").append(this.wall);
        sb.append(", contacts=").append(this.contacts);
        sb.append(", cityId=").append(this.cityId);
        sb.append('}');
        return sb.toString();
    }
}
