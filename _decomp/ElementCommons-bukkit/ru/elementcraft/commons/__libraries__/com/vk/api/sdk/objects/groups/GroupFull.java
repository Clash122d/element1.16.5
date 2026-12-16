// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.LiveInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.CropPhoto;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.OwnerCover;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BaseObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.SubscriptionsItem;

public class GroupFull extends MarketProperties implements SubscriptionsItem, Validable
{
    @SerializedName("activity")
    private String activity;
    @SerializedName("addresses")
    private AddressesInfo addresses;
    @SerializedName("admin_level")
    private GroupAdminLevel adminLevel;
    @SerializedName("age_limits")
    private GroupFullAgeLimits ageLimits;
    @SerializedName("ban_info")
    private GroupBanInfo banInfo;
    @SerializedName("can_call_to_community")
    private Boolean canCallToCommunity;
    @SerializedName("can_create_topic")
    private BoolInt canCreateTopic;
    @SerializedName("can_message")
    private BoolInt canMessage;
    @SerializedName("can_post")
    private BoolInt canPost;
    @SerializedName("can_see_all_posts")
    private BoolInt canSeeAllPosts;
    @SerializedName("can_send_notify")
    private BoolInt canSendNotify;
    @SerializedName("can_subscribe_podcasts")
    private Boolean canSubscribePodcasts;
    @SerializedName("can_subscribe_posts")
    private Boolean canSubscribePosts;
    @SerializedName("can_suggest")
    private BoolInt canSuggest;
    @SerializedName("can_upload_clip")
    private BoolInt canUploadClip;
    @SerializedName("can_upload_doc")
    private BoolInt canUploadDoc;
    @SerializedName("can_upload_story")
    private BoolInt canUploadStory;
    @SerializedName("can_upload_video")
    private BoolInt canUploadVideo;
    @SerializedName("city")
    private BaseObject city;
    @SerializedName("clips_count")
    private Integer clipsCount;
    @SerializedName("contacts")
    private List<ContactsItem> contacts;
    @SerializedName("counters")
    private CountersGroup counters;
    @SerializedName("cover")
    private OwnerCover cover;
    @SerializedName("crop_photo")
    private CropPhoto cropPhoto;
    @SerializedName("deactivated")
    private String deactivated;
    @SerializedName("description")
    private String description;
    @SerializedName("est_date")
    private String estDate;
    @SerializedName("finish_date")
    private Integer finishDate;
    @SerializedName("fixed_post")
    private Integer fixedPost;
    @SerializedName("has_group_channel")
    private Boolean hasGroupChannel;
    @SerializedName("has_photo")
    private BoolInt hasPhoto;
    @SerializedName("has_unseen_stories")
    private Boolean hasUnseenStories;
    @SerializedName("id")
    @Required
    private Long id;
    @SerializedName("invited_by")
    private Integer invitedBy;
    @SerializedName("is_admin")
    private BoolInt isAdmin;
    @SerializedName("is_adult")
    private BoolInt isAdult;
    @SerializedName("is_advertiser")
    private BoolInt isAdvertiser;
    @SerializedName("is_closed")
    private GroupIsClosed isClosed;
    @SerializedName("is_favorite")
    private BoolInt isFavorite;
    @SerializedName("is_hidden_from_feed")
    private BoolInt isHiddenFromFeed;
    @SerializedName("is_member")
    private BoolInt isMember;
    @SerializedName("is_messages_blocked")
    private BoolInt isMessagesBlocked;
    @SerializedName("is_subscribed")
    private BoolInt isSubscribed;
    @SerializedName("is_subscribed_podcasts")
    private Boolean isSubscribedPodcasts;
    @SerializedName("is_video_live_notifications_blocked")
    private BoolInt isVideoLiveNotificationsBlocked;
    @SerializedName("links")
    private List<LinksItem> links;
    @SerializedName("live_covers")
    private LiveCovers liveCovers;
    @SerializedName("main_album_id")
    private Integer mainAlbumId;
    @SerializedName("main_section")
    private GroupFullSection mainSection;
    @SerializedName("member_status")
    private GroupFullMemberStatus memberStatus;
    @SerializedName("members_count")
    private Integer membersCount;
    @SerializedName("members_count_text")
    private String membersCountText;
    @SerializedName("name")
    private String name;
    @SerializedName("online_status")
    private OnlineStatus onlineStatus;
    @SerializedName("photo_100")
    private URI photo100;
    @SerializedName("photo_200")
    private URI photo200;
    @SerializedName("photo_200_orig")
    private URI photo200Orig;
    @SerializedName("photo_400")
    private URI photo400;
    @SerializedName("photo_400_orig")
    private URI photo400Orig;
    @SerializedName("photo_50")
    private URI photo50;
    @SerializedName("photo_max")
    private URI photoMax;
    @SerializedName("photo_max_orig")
    private URI photoMaxOrig;
    @SerializedName("photo_max_size")
    private PhotoSize photoMaxSize;
    @SerializedName("public_date_label")
    private String publicDateLabel;
    @SerializedName("requests_count")
    private Integer requestsCount;
    @SerializedName("screen_name")
    private String screenName;
    @SerializedName("secondary_section")
    private GroupFullSection secondarySection;
    @SerializedName("site")
    private String site;
    @SerializedName("start_date")
    private Integer startDate;
    @SerializedName("status")
    private String status;
    @SerializedName("status_audio")
    private Audio statusAudio;
    @SerializedName("stories_archive_count")
    private Integer storiesArchiveCount;
    @SerializedName("textlives_count")
    private Integer textlivesCount;
    @SerializedName("trending")
    private BoolInt trending;
    @SerializedName("type")
    private GroupType type;
    @SerializedName("verified")
    private BoolInt verified;
    @SerializedName("video_cover")
    private OwnerCover videoCover;
    @SerializedName("video_live")
    private LiveInfo videoLive;
    @SerializedName("video_live_count")
    private Integer videoLiveCount;
    @SerializedName("video_live_level")
    private Integer videoLiveLevel;
    @SerializedName("video_notifications_status")
    private GroupFullVideoNotificationsStatus videoNotificationsStatus;
    @SerializedName("wall")
    private GroupFullWall wall;
    @SerializedName("wiki_page")
    private String wikiPage;
    
    public String getActivity() {
        return this.activity;
    }
    
    public GroupFull setActivity(final String activity) {
        this.activity = activity;
        return this;
    }
    
    public AddressesInfo getAddresses() {
        return this.addresses;
    }
    
    public GroupFull setAddresses(final AddressesInfo addresses) {
        this.addresses = addresses;
        return this;
    }
    
    public GroupAdminLevel getAdminLevel() {
        return this.adminLevel;
    }
    
    public GroupFull setAdminLevel(final GroupAdminLevel adminLevel) {
        this.adminLevel = adminLevel;
        return this;
    }
    
    public GroupFullAgeLimits getAgeLimits() {
        return this.ageLimits;
    }
    
    public GroupFull setAgeLimits(final GroupFullAgeLimits ageLimits) {
        this.ageLimits = ageLimits;
        return this;
    }
    
    public GroupBanInfo getBanInfo() {
        return this.banInfo;
    }
    
    public GroupFull setBanInfo(final GroupBanInfo banInfo) {
        this.banInfo = banInfo;
        return this;
    }
    
    public Boolean getCanCallToCommunity() {
        return this.canCallToCommunity;
    }
    
    public GroupFull setCanCallToCommunity(final Boolean canCallToCommunity) {
        this.canCallToCommunity = canCallToCommunity;
        return this;
    }
    
    public boolean canCreateTopic() {
        return this.canCreateTopic == BoolInt.YES;
    }
    
    public BoolInt getCanCreateTopic() {
        return this.canCreateTopic;
    }
    
    public boolean canMessage() {
        return this.canMessage == BoolInt.YES;
    }
    
    public BoolInt getCanMessage() {
        return this.canMessage;
    }
    
    public boolean canPost() {
        return this.canPost == BoolInt.YES;
    }
    
    public BoolInt getCanPost() {
        return this.canPost;
    }
    
    public boolean canSeeAllPosts() {
        return this.canSeeAllPosts == BoolInt.YES;
    }
    
    public BoolInt getCanSeeAllPosts() {
        return this.canSeeAllPosts;
    }
    
    public boolean canSendNotify() {
        return this.canSendNotify == BoolInt.YES;
    }
    
    public BoolInt getCanSendNotify() {
        return this.canSendNotify;
    }
    
    public Boolean getCanSubscribePodcasts() {
        return this.canSubscribePodcasts;
    }
    
    public GroupFull setCanSubscribePodcasts(final Boolean canSubscribePodcasts) {
        this.canSubscribePodcasts = canSubscribePodcasts;
        return this;
    }
    
    public Boolean getCanSubscribePosts() {
        return this.canSubscribePosts;
    }
    
    public GroupFull setCanSubscribePosts(final Boolean canSubscribePosts) {
        this.canSubscribePosts = canSubscribePosts;
        return this;
    }
    
    public boolean canSuggest() {
        return this.canSuggest == BoolInt.YES;
    }
    
    public BoolInt getCanSuggest() {
        return this.canSuggest;
    }
    
    public boolean canUploadClip() {
        return this.canUploadClip == BoolInt.YES;
    }
    
    public BoolInt getCanUploadClip() {
        return this.canUploadClip;
    }
    
    public boolean canUploadDoc() {
        return this.canUploadDoc == BoolInt.YES;
    }
    
    public BoolInt getCanUploadDoc() {
        return this.canUploadDoc;
    }
    
    public boolean canUploadStory() {
        return this.canUploadStory == BoolInt.YES;
    }
    
    public BoolInt getCanUploadStory() {
        return this.canUploadStory;
    }
    
    public boolean canUploadVideo() {
        return this.canUploadVideo == BoolInt.YES;
    }
    
    public BoolInt getCanUploadVideo() {
        return this.canUploadVideo;
    }
    
    public BaseObject getCity() {
        return this.city;
    }
    
    public GroupFull setCity(final BaseObject city) {
        this.city = city;
        return this;
    }
    
    public Integer getClipsCount() {
        return this.clipsCount;
    }
    
    public GroupFull setClipsCount(final Integer clipsCount) {
        this.clipsCount = clipsCount;
        return this;
    }
    
    public List<ContactsItem> getContacts() {
        return this.contacts;
    }
    
    public GroupFull setContacts(final List<ContactsItem> contacts) {
        this.contacts = contacts;
        return this;
    }
    
    public CountersGroup getCounters() {
        return this.counters;
    }
    
    public GroupFull setCounters(final CountersGroup counters) {
        this.counters = counters;
        return this;
    }
    
    public OwnerCover getCover() {
        return this.cover;
    }
    
    public GroupFull setCover(final OwnerCover cover) {
        this.cover = cover;
        return this;
    }
    
    public CropPhoto getCropPhoto() {
        return this.cropPhoto;
    }
    
    public GroupFull setCropPhoto(final CropPhoto cropPhoto) {
        this.cropPhoto = cropPhoto;
        return this;
    }
    
    public String getDeactivated() {
        return this.deactivated;
    }
    
    public GroupFull setDeactivated(final String deactivated) {
        this.deactivated = deactivated;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public GroupFull setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public String getEstDate() {
        return this.estDate;
    }
    
    public GroupFull setEstDate(final String estDate) {
        this.estDate = estDate;
        return this;
    }
    
    public Integer getFinishDate() {
        return this.finishDate;
    }
    
    public GroupFull setFinishDate(final Integer finishDate) {
        this.finishDate = finishDate;
        return this;
    }
    
    public Integer getFixedPost() {
        return this.fixedPost;
    }
    
    public GroupFull setFixedPost(final Integer fixedPost) {
        this.fixedPost = fixedPost;
        return this;
    }
    
    public Boolean getHasGroupChannel() {
        return this.hasGroupChannel;
    }
    
    public GroupFull setHasGroupChannel(final Boolean hasGroupChannel) {
        this.hasGroupChannel = hasGroupChannel;
        return this;
    }
    
    public boolean isHasPhoto() {
        return this.hasPhoto == BoolInt.YES;
    }
    
    public BoolInt getHasPhoto() {
        return this.hasPhoto;
    }
    
    public Boolean getHasUnseenStories() {
        return this.hasUnseenStories;
    }
    
    public GroupFull setHasUnseenStories(final Boolean hasUnseenStories) {
        this.hasUnseenStories = hasUnseenStories;
        return this;
    }
    
    public Long getId() {
        return this.id;
    }
    
    public GroupFull setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public Integer getInvitedBy() {
        return this.invitedBy;
    }
    
    public GroupFull setInvitedBy(final Integer invitedBy) {
        this.invitedBy = invitedBy;
        return this;
    }
    
    public boolean isAdmin() {
        return this.isAdmin == BoolInt.YES;
    }
    
    public BoolInt getIsAdmin() {
        return this.isAdmin;
    }
    
    public boolean isAdult() {
        return this.isAdult == BoolInt.YES;
    }
    
    public BoolInt getIsAdult() {
        return this.isAdult;
    }
    
    public boolean isAdvertiser() {
        return this.isAdvertiser == BoolInt.YES;
    }
    
    public BoolInt getIsAdvertiser() {
        return this.isAdvertiser;
    }
    
    public GroupIsClosed getIsClosed() {
        return this.isClosed;
    }
    
    public GroupFull setIsClosed(final GroupIsClosed isClosed) {
        this.isClosed = isClosed;
        return this;
    }
    
    public boolean isFavorite() {
        return this.isFavorite == BoolInt.YES;
    }
    
    public BoolInt getIsFavorite() {
        return this.isFavorite;
    }
    
    public boolean isHiddenFromFeed() {
        return this.isHiddenFromFeed == BoolInt.YES;
    }
    
    public BoolInt getIsHiddenFromFeed() {
        return this.isHiddenFromFeed;
    }
    
    public boolean isMember() {
        return this.isMember == BoolInt.YES;
    }
    
    public BoolInt getIsMember() {
        return this.isMember;
    }
    
    public boolean isMessagesBlocked() {
        return this.isMessagesBlocked == BoolInt.YES;
    }
    
    public BoolInt getIsMessagesBlocked() {
        return this.isMessagesBlocked;
    }
    
    public boolean isSubscribed() {
        return this.isSubscribed == BoolInt.YES;
    }
    
    public BoolInt getIsSubscribed() {
        return this.isSubscribed;
    }
    
    public Boolean getIsSubscribedPodcasts() {
        return this.isSubscribedPodcasts;
    }
    
    public GroupFull setIsSubscribedPodcasts(final Boolean isSubscribedPodcasts) {
        this.isSubscribedPodcasts = isSubscribedPodcasts;
        return this;
    }
    
    public boolean isVideoLiveNotificationsBlocked() {
        return this.isVideoLiveNotificationsBlocked == BoolInt.YES;
    }
    
    public BoolInt getIsVideoLiveNotificationsBlocked() {
        return this.isVideoLiveNotificationsBlocked;
    }
    
    public List<LinksItem> getLinks() {
        return this.links;
    }
    
    public GroupFull setLinks(final List<LinksItem> links) {
        this.links = links;
        return this;
    }
    
    public LiveCovers getLiveCovers() {
        return this.liveCovers;
    }
    
    public GroupFull setLiveCovers(final LiveCovers liveCovers) {
        this.liveCovers = liveCovers;
        return this;
    }
    
    public Integer getMainAlbumId() {
        return this.mainAlbumId;
    }
    
    public GroupFull setMainAlbumId(final Integer mainAlbumId) {
        this.mainAlbumId = mainAlbumId;
        return this;
    }
    
    public GroupFullSection getMainSection() {
        return this.mainSection;
    }
    
    public GroupFull setMainSection(final GroupFullSection mainSection) {
        this.mainSection = mainSection;
        return this;
    }
    
    public GroupFullMemberStatus getMemberStatus() {
        return this.memberStatus;
    }
    
    public GroupFull setMemberStatus(final GroupFullMemberStatus memberStatus) {
        this.memberStatus = memberStatus;
        return this;
    }
    
    public Integer getMembersCount() {
        return this.membersCount;
    }
    
    public GroupFull setMembersCount(final Integer membersCount) {
        this.membersCount = membersCount;
        return this;
    }
    
    public String getMembersCountText() {
        return this.membersCountText;
    }
    
    public GroupFull setMembersCountText(final String membersCountText) {
        this.membersCountText = membersCountText;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public GroupFull setName(final String name) {
        this.name = name;
        return this;
    }
    
    public OnlineStatus getOnlineStatus() {
        return this.onlineStatus;
    }
    
    public GroupFull setOnlineStatus(final OnlineStatus onlineStatus) {
        this.onlineStatus = onlineStatus;
        return this;
    }
    
    public URI getPhoto100() {
        return this.photo100;
    }
    
    public GroupFull setPhoto100(final URI photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public URI getPhoto200() {
        return this.photo200;
    }
    
    public GroupFull setPhoto200(final URI photo200) {
        this.photo200 = photo200;
        return this;
    }
    
    public URI getPhoto200Orig() {
        return this.photo200Orig;
    }
    
    public GroupFull setPhoto200Orig(final URI photo200Orig) {
        this.photo200Orig = photo200Orig;
        return this;
    }
    
    public URI getPhoto400() {
        return this.photo400;
    }
    
    public GroupFull setPhoto400(final URI photo400) {
        this.photo400 = photo400;
        return this;
    }
    
    public URI getPhoto400Orig() {
        return this.photo400Orig;
    }
    
    public GroupFull setPhoto400Orig(final URI photo400Orig) {
        this.photo400Orig = photo400Orig;
        return this;
    }
    
    public URI getPhoto50() {
        return this.photo50;
    }
    
    public GroupFull setPhoto50(final URI photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    public URI getPhotoMax() {
        return this.photoMax;
    }
    
    public GroupFull setPhotoMax(final URI photoMax) {
        this.photoMax = photoMax;
        return this;
    }
    
    public URI getPhotoMaxOrig() {
        return this.photoMaxOrig;
    }
    
    public GroupFull setPhotoMaxOrig(final URI photoMaxOrig) {
        this.photoMaxOrig = photoMaxOrig;
        return this;
    }
    
    public PhotoSize getPhotoMaxSize() {
        return this.photoMaxSize;
    }
    
    public GroupFull setPhotoMaxSize(final PhotoSize photoMaxSize) {
        this.photoMaxSize = photoMaxSize;
        return this;
    }
    
    public String getPublicDateLabel() {
        return this.publicDateLabel;
    }
    
    public GroupFull setPublicDateLabel(final String publicDateLabel) {
        this.publicDateLabel = publicDateLabel;
        return this;
    }
    
    public Integer getRequestsCount() {
        return this.requestsCount;
    }
    
    public GroupFull setRequestsCount(final Integer requestsCount) {
        this.requestsCount = requestsCount;
        return this;
    }
    
    public String getScreenName() {
        return this.screenName;
    }
    
    public GroupFull setScreenName(final String screenName) {
        this.screenName = screenName;
        return this;
    }
    
    public GroupFullSection getSecondarySection() {
        return this.secondarySection;
    }
    
    public GroupFull setSecondarySection(final GroupFullSection secondarySection) {
        this.secondarySection = secondarySection;
        return this;
    }
    
    public String getSite() {
        return this.site;
    }
    
    public GroupFull setSite(final String site) {
        this.site = site;
        return this;
    }
    
    public Integer getStartDate() {
        return this.startDate;
    }
    
    public GroupFull setStartDate(final Integer startDate) {
        this.startDate = startDate;
        return this;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public GroupFull setStatus(final String status) {
        this.status = status;
        return this;
    }
    
    public Audio getStatusAudio() {
        return this.statusAudio;
    }
    
    public GroupFull setStatusAudio(final Audio statusAudio) {
        this.statusAudio = statusAudio;
        return this;
    }
    
    public Integer getStoriesArchiveCount() {
        return this.storiesArchiveCount;
    }
    
    public GroupFull setStoriesArchiveCount(final Integer storiesArchiveCount) {
        this.storiesArchiveCount = storiesArchiveCount;
        return this;
    }
    
    public Integer getTextlivesCount() {
        return this.textlivesCount;
    }
    
    public GroupFull setTextlivesCount(final Integer textlivesCount) {
        this.textlivesCount = textlivesCount;
        return this;
    }
    
    public boolean isTrending() {
        return this.trending == BoolInt.YES;
    }
    
    public BoolInt getTrending() {
        return this.trending;
    }
    
    public GroupType getType() {
        return this.type;
    }
    
    public GroupFull setType(final GroupType type) {
        this.type = type;
        return this;
    }
    
    public boolean isVerified() {
        return this.verified == BoolInt.YES;
    }
    
    public BoolInt getVerified() {
        return this.verified;
    }
    
    public OwnerCover getVideoCover() {
        return this.videoCover;
    }
    
    public GroupFull setVideoCover(final OwnerCover videoCover) {
        this.videoCover = videoCover;
        return this;
    }
    
    public LiveInfo getVideoLive() {
        return this.videoLive;
    }
    
    public GroupFull setVideoLive(final LiveInfo videoLive) {
        this.videoLive = videoLive;
        return this;
    }
    
    public Integer getVideoLiveCount() {
        return this.videoLiveCount;
    }
    
    public GroupFull setVideoLiveCount(final Integer videoLiveCount) {
        this.videoLiveCount = videoLiveCount;
        return this;
    }
    
    public Integer getVideoLiveLevel() {
        return this.videoLiveLevel;
    }
    
    public GroupFull setVideoLiveLevel(final Integer videoLiveLevel) {
        this.videoLiveLevel = videoLiveLevel;
        return this;
    }
    
    public GroupFullVideoNotificationsStatus getVideoNotificationsStatus() {
        return this.videoNotificationsStatus;
    }
    
    public GroupFull setVideoNotificationsStatus(final GroupFullVideoNotificationsStatus videoNotificationsStatus) {
        this.videoNotificationsStatus = videoNotificationsStatus;
        return this;
    }
    
    public GroupFullWall getWall() {
        return this.wall;
    }
    
    public GroupFull setWall(final GroupFullWall wall) {
        this.wall = wall;
        return this;
    }
    
    public String getWikiPage() {
        return this.wikiPage;
    }
    
    public GroupFull setWikiPage(final String wikiPage) {
        this.wikiPage = wikiPage;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.trending, this.canSubscribePosts, this.addresses, this.canCreateTopic, this.invitedBy, this.adminLevel, this.banInfo, this.onlineStatus, this.videoNotificationsStatus, this.screenName, this.isMember, this.type, this.deactivated, this.cover, this.mainAlbumId, this.isSubscribed, this.canUploadVideo, this.photoMaxOrig, this.hasUnseenStories, this.storiesArchiveCount, this.links, this.id, this.membersCount, this.counters, this.requestsCount, this.canSeeAllPosts, this.canSuggest, this.isAdmin, this.canMessage, this.videoLiveCount, this.canUploadDoc, this.canSubscribePodcasts, this.hasPhoto, this.hasGroupChannel, this.photo400Orig, this.name, this.fixedPost, this.canCallToCommunity, this.isHiddenFromFeed, this.startDate, this.statusAudio, this.status, this.isFavorite, this.wikiPage, this.estDate, this.mainSection, this.isAdvertiser, this.activity, this.city, this.cropPhoto, this.isSubscribedPodcasts, this.photo50, this.description, this.memberStatus, this.photo400, this.photo200, this.canSendNotify, this.videoLiveLevel, this.publicDateLabel, this.clipsCount, this.textlivesCount, this.canPost, this.photoMaxSize, this.photoMax, this.isAdult, this.isMessagesBlocked, this.isVideoLiveNotificationsBlocked, this.videoLive, this.verified, this.photo200Orig, this.secondarySection, this.canUploadClip, this.ageLimits, this.membersCountText, this.site, this.photo100, this.isClosed, this.videoCover, this.finishDate, this.liveCovers, this.wall, this.canUploadStory, this.contacts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupFull groupFull = (GroupFull)o;
        return Objects.equals(this.canCallToCommunity, groupFull.canCallToCommunity) && Objects.equals(this.trending, groupFull.trending) && Objects.equals(this.canUploadStory, groupFull.canUploadStory) && Objects.equals(this.requestsCount, groupFull.requestsCount) && Objects.equals(this.addresses, groupFull.addresses) && Objects.equals(this.textlivesCount, groupFull.textlivesCount) && Objects.equals(this.hasUnseenStories, groupFull.hasUnseenStories) && Objects.equals(this.type, groupFull.type) && Objects.equals(this.statusAudio, groupFull.statusAudio) && Objects.equals(this.deactivated, groupFull.deactivated) && Objects.equals(this.mainSection, groupFull.mainSection) && Objects.equals(this.isAdult, groupFull.isAdult) && Objects.equals(this.cover, groupFull.cover) && Objects.equals(this.isAdmin, groupFull.isAdmin) && Objects.equals(this.storiesArchiveCount, groupFull.storiesArchiveCount) && Objects.equals(this.photoMaxSize, groupFull.photoMaxSize) && Objects.equals(this.canSubscribePodcasts, groupFull.canSubscribePodcasts) && Objects.equals(this.finishDate, groupFull.finishDate) && Objects.equals(this.screenName, groupFull.screenName) && Objects.equals(this.adminLevel, groupFull.adminLevel) && Objects.equals(this.links, groupFull.links) && Objects.equals(this.canSeeAllPosts, groupFull.canSeeAllPosts) && Objects.equals(this.id, groupFull.id) && Objects.equals(this.photo100, groupFull.photo100) && Objects.equals(this.mainAlbumId, groupFull.mainAlbumId) && Objects.equals(this.isClosed, groupFull.isClosed) && Objects.equals(this.isMessagesBlocked, groupFull.isMessagesBlocked) && Objects.equals(this.canUploadVideo, groupFull.canUploadVideo) && Objects.equals(this.counters, groupFull.counters) && Objects.equals(this.isMember, groupFull.isMember) && Objects.equals(this.videoLiveCount, groupFull.videoLiveCount) && Objects.equals(this.publicDateLabel, groupFull.publicDateLabel) && Objects.equals(this.photoMax, groupFull.photoMax) && Objects.equals(this.ageLimits, groupFull.ageLimits) && Objects.equals(this.isSubscribedPodcasts, groupFull.isSubscribedPodcasts) && Objects.equals(this.name, groupFull.name) && Objects.equals(this.isSubscribed, groupFull.isSubscribed) && Objects.equals(this.membersCount, groupFull.membersCount) && Objects.equals(this.videoLive, groupFull.videoLive) && Objects.equals(this.canSuggest, groupFull.canSuggest) && Objects.equals(this.photo200Orig, groupFull.photo200Orig) && Objects.equals(this.photo400Orig, groupFull.photo400Orig) && Objects.equals(this.canMessage, groupFull.canMessage) && Objects.equals(this.status, groupFull.status) && Objects.equals(this.wikiPage, groupFull.wikiPage) && Objects.equals(this.canCreateTopic, groupFull.canCreateTopic) && Objects.equals(this.videoCover, groupFull.videoCover) && Objects.equals(this.clipsCount, groupFull.clipsCount) && Objects.equals(this.fixedPost, groupFull.fixedPost) && Objects.equals(this.isFavorite, groupFull.isFavorite) && Objects.equals(this.activity, groupFull.activity) && Objects.equals(this.photo50, groupFull.photo50) && Objects.equals(this.city, groupFull.city) && Objects.equals(this.canSubscribePosts, groupFull.canSubscribePosts) && Objects.equals(this.description, groupFull.description) && Objects.equals(this.membersCountText, groupFull.membersCountText) && Objects.equals(this.banInfo, groupFull.banInfo) && Objects.equals(this.hasPhoto, groupFull.hasPhoto) && Objects.equals(this.canUploadClip, groupFull.canUploadClip) && Objects.equals(this.photoMaxOrig, groupFull.photoMaxOrig) && Objects.equals(this.isAdvertiser, groupFull.isAdvertiser) && Objects.equals(this.canSendNotify, groupFull.canSendNotify) && Objects.equals(this.memberStatus, groupFull.memberStatus) && Objects.equals(this.estDate, groupFull.estDate) && Objects.equals(this.isHiddenFromFeed, groupFull.isHiddenFromFeed) && Objects.equals(this.canPost, groupFull.canPost) && Objects.equals(this.photo200, groupFull.photo200) && Objects.equals(this.secondarySection, groupFull.secondarySection) && Objects.equals(this.photo400, groupFull.photo400) && Objects.equals(this.startDate, groupFull.startDate) && Objects.equals(this.hasGroupChannel, groupFull.hasGroupChannel) && Objects.equals(this.liveCovers, groupFull.liveCovers) && Objects.equals(this.isVideoLiveNotificationsBlocked, groupFull.isVideoLiveNotificationsBlocked) && Objects.equals(this.onlineStatus, groupFull.onlineStatus) && Objects.equals(this.verified, groupFull.verified) && Objects.equals(this.videoLiveLevel, groupFull.videoLiveLevel) && Objects.equals(this.invitedBy, groupFull.invitedBy) && Objects.equals(this.canUploadDoc, groupFull.canUploadDoc) && Objects.equals(this.site, groupFull.site) && Objects.equals(this.cropPhoto, groupFull.cropPhoto) && Objects.equals(this.videoNotificationsStatus, groupFull.videoNotificationsStatus) && Objects.equals(this.wall, groupFull.wall) && Objects.equals(this.contacts, groupFull.contacts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupFull{");
        sb.append("canCallToCommunity=").append(this.canCallToCommunity);
        sb.append(", trending=").append(this.trending);
        sb.append(", canUploadStory=").append(this.canUploadStory);
        sb.append(", requestsCount=").append(this.requestsCount);
        sb.append(", addresses=").append(this.addresses);
        sb.append(", textlivesCount=").append(this.textlivesCount);
        sb.append(", hasUnseenStories=").append(this.hasUnseenStories);
        sb.append(", type=").append(this.type);
        sb.append(", statusAudio=").append(this.statusAudio);
        sb.append(", deactivated='").append(this.deactivated).append("'");
        sb.append(", mainSection=").append(this.mainSection);
        sb.append(", isAdult=").append(this.isAdult);
        sb.append(", cover=").append(this.cover);
        sb.append(", isAdmin=").append(this.isAdmin);
        sb.append(", storiesArchiveCount=").append(this.storiesArchiveCount);
        sb.append(", photoMaxSize=").append(this.photoMaxSize);
        sb.append(", canSubscribePodcasts=").append(this.canSubscribePodcasts);
        sb.append(", finishDate=").append(this.finishDate);
        sb.append(", screenName='").append(this.screenName).append("'");
        sb.append(", adminLevel=").append(this.adminLevel);
        sb.append(", links=").append(this.links);
        sb.append(", canSeeAllPosts=").append(this.canSeeAllPosts);
        sb.append(", id=").append(this.id);
        sb.append(", photo100=").append(this.photo100);
        sb.append(", mainAlbumId=").append(this.mainAlbumId);
        sb.append(", isClosed=").append(this.isClosed);
        sb.append(", isMessagesBlocked=").append(this.isMessagesBlocked);
        sb.append(", canUploadVideo=").append(this.canUploadVideo);
        sb.append(", counters=").append(this.counters);
        sb.append(", isMember=").append(this.isMember);
        sb.append(", videoLiveCount=").append(this.videoLiveCount);
        sb.append(", publicDateLabel='").append(this.publicDateLabel).append("'");
        sb.append(", photoMax=").append(this.photoMax);
        sb.append(", ageLimits=").append(this.ageLimits);
        sb.append(", isSubscribedPodcasts=").append(this.isSubscribedPodcasts);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", isSubscribed=").append(this.isSubscribed);
        sb.append(", membersCount=").append(this.membersCount);
        sb.append(", videoLive=").append(this.videoLive);
        sb.append(", canSuggest=").append(this.canSuggest);
        sb.append(", photo200Orig=").append(this.photo200Orig);
        sb.append(", photo400Orig=").append(this.photo400Orig);
        sb.append(", canMessage=").append(this.canMessage);
        sb.append(", status='").append(this.status).append("'");
        sb.append(", wikiPage='").append(this.wikiPage).append("'");
        sb.append(", canCreateTopic=").append(this.canCreateTopic);
        sb.append(", videoCover=").append(this.videoCover);
        sb.append(", clipsCount=").append(this.clipsCount);
        sb.append(", fixedPost=").append(this.fixedPost);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", activity='").append(this.activity).append("'");
        sb.append(", photo50=").append(this.photo50);
        sb.append(", city=").append(this.city);
        sb.append(", canSubscribePosts=").append(this.canSubscribePosts);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", membersCountText='").append(this.membersCountText).append("'");
        sb.append(", banInfo=").append(this.banInfo);
        sb.append(", hasPhoto=").append(this.hasPhoto);
        sb.append(", canUploadClip=").append(this.canUploadClip);
        sb.append(", photoMaxOrig=").append(this.photoMaxOrig);
        sb.append(", isAdvertiser=").append(this.isAdvertiser);
        sb.append(", canSendNotify=").append(this.canSendNotify);
        sb.append(", memberStatus=").append(this.memberStatus);
        sb.append(", estDate='").append(this.estDate).append("'");
        sb.append(", isHiddenFromFeed=").append(this.isHiddenFromFeed);
        sb.append(", canPost=").append(this.canPost);
        sb.append(", photo200=").append(this.photo200);
        sb.append(", secondarySection=").append(this.secondarySection);
        sb.append(", photo400=").append(this.photo400);
        sb.append(", startDate=").append(this.startDate);
        sb.append(", hasGroupChannel=").append(this.hasGroupChannel);
        sb.append(", liveCovers=").append(this.liveCovers);
        sb.append(", isVideoLiveNotificationsBlocked=").append(this.isVideoLiveNotificationsBlocked);
        sb.append(", onlineStatus=").append(this.onlineStatus);
        sb.append(", verified=").append(this.verified);
        sb.append(", videoLiveLevel=").append(this.videoLiveLevel);
        sb.append(", invitedBy=").append(this.invitedBy);
        sb.append(", canUploadDoc=").append(this.canUploadDoc);
        sb.append(", site='").append(this.site).append("'");
        sb.append(", cropPhoto=").append(this.cropPhoto);
        sb.append(", videoNotificationsStatus='").append(this.videoNotificationsStatus).append("'");
        sb.append(", wall=").append(this.wall);
        sb.append(", contacts=").append(this.contacts);
        sb.append('}');
        return sb.toString();
    }
}
