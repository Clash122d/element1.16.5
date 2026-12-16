// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.LiveInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.AppMin;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.owner.State;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.CropPhoto;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.City;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserFull extends User implements SubscriptionsItem, Validable
{
    @SerializedName("about")
    private String about;
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("activities")
    private String activities;
    @SerializedName("activity")
    private String activity;
    @SerializedName("bdate")
    private String bdate;
    @SerializedName("blacklisted")
    private BoolInt blacklisted;
    @SerializedName("blacklisted_by_me")
    private BoolInt blacklistedByMe;
    @SerializedName("books")
    private String books;
    @SerializedName("can_ban")
    private Boolean canBan;
    @SerializedName("can_be_invited_group")
    private Boolean canBeInvitedGroup;
    @SerializedName("can_call")
    private Boolean canCall;
    @SerializedName("can_call_from_group")
    private Boolean canCallFromGroup;
    @SerializedName("can_invite_as_voicerooms_speaker")
    private Boolean canInviteAsVoiceroomsSpeaker;
    @SerializedName("can_post")
    private BoolInt canPost;
    @SerializedName("can_see_all_posts")
    private BoolInt canSeeAllPosts;
    @SerializedName("can_see_audio")
    private BoolInt canSeeAudio;
    @SerializedName("can_see_gifts")
    private BoolInt canSeeGifts;
    @SerializedName("can_see_wishes")
    private Boolean canSeeWishes;
    @SerializedName("can_send_friend_request")
    private BoolInt canSendFriendRequest;
    @SerializedName("can_subscribe_podcasts")
    private Boolean canSubscribePodcasts;
    @SerializedName("can_subscribe_posts")
    private Boolean canSubscribePosts;
    @SerializedName("can_upload_doc")
    private BoolInt canUploadDoc;
    @SerializedName("can_write_private_message")
    private BoolInt canWritePrivateMessage;
    @SerializedName("career")
    private List<Career> career;
    @SerializedName("city")
    private City city;
    @SerializedName("clips_count")
    private Integer clipsCount;
    @SerializedName("common_count")
    private Integer commonCount;
    @SerializedName("contact_id")
    private Integer contactId;
    @SerializedName("contact_name")
    private String contactName;
    @SerializedName("counters")
    private UserCounters counters;
    @SerializedName("crop_photo")
    private CropPhoto cropPhoto;
    @SerializedName("descriptions")
    private List<String> descriptions;
    @SerializedName("domain")
    private String domain;
    @SerializedName("education_form")
    private String educationForm;
    @SerializedName("education_status")
    private String educationStatus;
    @SerializedName("email")
    private String email;
    @SerializedName("exports")
    private Exports exports;
    @SerializedName("facebook")
    private String facebook;
    @SerializedName("facebook_name")
    private String facebookName;
    @SerializedName("faculty")
    private Integer faculty;
    @SerializedName("faculty_name")
    private String facultyName;
    @SerializedName("first_name_abl")
    private String firstNameAbl;
    @SerializedName("first_name_acc")
    private String firstNameAcc;
    @SerializedName("first_name_dat")
    private String firstNameDat;
    @SerializedName("first_name_gen")
    private String firstNameGen;
    @SerializedName("first_name_ins")
    private String firstNameIns;
    @SerializedName("first_name_nom")
    private String firstNameNom;
    @SerializedName("followers_count")
    private Integer followersCount;
    @SerializedName("games")
    private String games;
    @SerializedName("graduation")
    private Integer graduation;
    @SerializedName("has_mobile")
    private BoolInt hasMobile;
    @SerializedName("has_photo")
    private BoolInt hasPhoto;
    @SerializedName("has_unseen_stories")
    private Boolean hasUnseenStories;
    @SerializedName("hash")
    private String hash;
    @SerializedName("home_phone")
    private String homePhone;
    @SerializedName("home_town")
    private String homeTown;
    @SerializedName("instagram")
    private String instagram;
    @SerializedName("interests")
    private String interests;
    @SerializedName("is_best_friend")
    private Boolean isBestFriend;
    @SerializedName("is_favorite")
    private BoolInt isFavorite;
    @SerializedName("is_friend")
    private BoolInt isFriend;
    @SerializedName("is_hidden_from_feed")
    private BoolInt isHiddenFromFeed;
    @SerializedName("is_message_request")
    private Boolean isMessageRequest;
    @SerializedName("is_no_index")
    private Boolean isNoIndex;
    @SerializedName("is_service")
    private Boolean isService;
    @SerializedName("is_subscribed_podcasts")
    private Boolean isSubscribedPodcasts;
    @SerializedName("is_video_live_notifications_blocked")
    private BoolInt isVideoLiveNotificationsBlocked;
    @SerializedName("language")
    private String language;
    @SerializedName("last_name_abl")
    private String lastNameAbl;
    @SerializedName("last_name_acc")
    private String lastNameAcc;
    @SerializedName("last_name_dat")
    private String lastNameDat;
    @SerializedName("last_name_gen")
    private String lastNameGen;
    @SerializedName("last_name_ins")
    private String lastNameIns;
    @SerializedName("last_name_nom")
    private String lastNameNom;
    @SerializedName("last_seen")
    private LastSeen lastSeen;
    @SerializedName("lists")
    private List<Integer> lists;
    @SerializedName("livejournal")
    private String livejournal;
    @SerializedName("maiden_name")
    private String maidenName;
    @SerializedName("military")
    private List<Military> military;
    @SerializedName("mobile_phone")
    private String mobilePhone;
    @SerializedName("movies")
    private String movies;
    @SerializedName("music")
    private String music;
    @SerializedName("nickname")
    private String nickname;
    @SerializedName("occupation")
    private Occupation occupation;
    @SerializedName("owner_state")
    private State ownerState;
    @SerializedName("personal")
    private Personal personal;
    @SerializedName("photo")
    private String photo;
    @SerializedName("photo_200")
    private URI photo200;
    @SerializedName("photo_200_orig")
    private URI photo200Orig;
    @SerializedName("photo_400")
    private String photo400;
    @SerializedName("photo_400_orig")
    private URI photo400Orig;
    @SerializedName("photo_big")
    private String photoBig;
    @SerializedName("photo_id")
    private String photoId;
    @SerializedName("photo_max")
    private URI photoMax;
    @SerializedName("photo_max_orig")
    private URI photoMaxOrig;
    @SerializedName("photo_max_size")
    private Photo photoMaxSize;
    @SerializedName("photo_medium")
    private JsonPrimitive photoMedium;
    @SerializedName("photo_medium_rec")
    private JsonPrimitive photoMediumRec;
    @SerializedName("photo_rec")
    private JsonPrimitive photoRec;
    @SerializedName("quotes")
    private String quotes;
    @SerializedName("relation")
    private UserRelation relation;
    @SerializedName("relation_partner")
    private UserMin relationPartner;
    @SerializedName("relatives")
    private List<Relative> relatives;
    @SerializedName("schools")
    private List<School> schools;
    @SerializedName("service_description")
    private String serviceDescription;
    @SerializedName("site")
    private String site;
    @SerializedName("skype")
    private String skype;
    @SerializedName("status")
    private String status;
    @SerializedName("status_app")
    private AppMin statusApp;
    @SerializedName("status_audio")
    private Audio statusAudio;
    @SerializedName("stories_archive_count")
    private Integer storiesArchiveCount;
    @SerializedName("test")
    private BoolInt test;
    @SerializedName("timezone")
    private Number timezone;
    @SerializedName("tv")
    private String tv;
    @SerializedName("twitter")
    private String twitter;
    @SerializedName("type")
    private UserType type;
    @SerializedName("universities")
    private List<University> universities;
    @SerializedName("university")
    private Integer university;
    @SerializedName("university_group_id")
    private Integer universityGroupId;
    @SerializedName("university_name")
    private String universityName;
    @SerializedName("video_live")
    private LiveInfo videoLive;
    @SerializedName("video_live_count")
    private Integer videoLiveCount;
    @SerializedName("video_live_level")
    private Integer videoLiveLevel;
    @SerializedName("wall_comments")
    private BoolInt wallComments;
    @SerializedName("wall_default")
    private UserFullWallDefault wallDefault;
    
    public String getAbout() {
        return this.about;
    }
    
    public UserFull setAbout(final String about) {
        this.about = about;
        return this;
    }
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public UserFull setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public String getActivities() {
        return this.activities;
    }
    
    public UserFull setActivities(final String activities) {
        this.activities = activities;
        return this;
    }
    
    public String getActivity() {
        return this.activity;
    }
    
    public UserFull setActivity(final String activity) {
        this.activity = activity;
        return this;
    }
    
    public String getBdate() {
        return this.bdate;
    }
    
    public UserFull setBdate(final String bdate) {
        this.bdate = bdate;
        return this;
    }
    
    public boolean isBlacklisted() {
        return this.blacklisted == BoolInt.YES;
    }
    
    public BoolInt getBlacklisted() {
        return this.blacklisted;
    }
    
    public boolean isBlacklistedByMe() {
        return this.blacklistedByMe == BoolInt.YES;
    }
    
    public BoolInt getBlacklistedByMe() {
        return this.blacklistedByMe;
    }
    
    public String getBooks() {
        return this.books;
    }
    
    public UserFull setBooks(final String books) {
        this.books = books;
        return this;
    }
    
    public Boolean getCanBan() {
        return this.canBan;
    }
    
    public UserFull setCanBan(final Boolean canBan) {
        this.canBan = canBan;
        return this;
    }
    
    public Boolean getCanBeInvitedGroup() {
        return this.canBeInvitedGroup;
    }
    
    public UserFull setCanBeInvitedGroup(final Boolean canBeInvitedGroup) {
        this.canBeInvitedGroup = canBeInvitedGroup;
        return this;
    }
    
    public Boolean getCanCall() {
        return this.canCall;
    }
    
    public UserFull setCanCall(final Boolean canCall) {
        this.canCall = canCall;
        return this;
    }
    
    public Boolean getCanCallFromGroup() {
        return this.canCallFromGroup;
    }
    
    public UserFull setCanCallFromGroup(final Boolean canCallFromGroup) {
        this.canCallFromGroup = canCallFromGroup;
        return this;
    }
    
    public Boolean getCanInviteAsVoiceroomsSpeaker() {
        return this.canInviteAsVoiceroomsSpeaker;
    }
    
    public UserFull setCanInviteAsVoiceroomsSpeaker(final Boolean canInviteAsVoiceroomsSpeaker) {
        this.canInviteAsVoiceroomsSpeaker = canInviteAsVoiceroomsSpeaker;
        return this;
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
    
    public boolean canSeeAudio() {
        return this.canSeeAudio == BoolInt.YES;
    }
    
    public BoolInt getCanSeeAudio() {
        return this.canSeeAudio;
    }
    
    public boolean canSeeGifts() {
        return this.canSeeGifts == BoolInt.YES;
    }
    
    public BoolInt getCanSeeGifts() {
        return this.canSeeGifts;
    }
    
    public Boolean getCanSeeWishes() {
        return this.canSeeWishes;
    }
    
    public UserFull setCanSeeWishes(final Boolean canSeeWishes) {
        this.canSeeWishes = canSeeWishes;
        return this;
    }
    
    public boolean canSendFriendRequest() {
        return this.canSendFriendRequest == BoolInt.YES;
    }
    
    public BoolInt getCanSendFriendRequest() {
        return this.canSendFriendRequest;
    }
    
    public Boolean getCanSubscribePodcasts() {
        return this.canSubscribePodcasts;
    }
    
    public UserFull setCanSubscribePodcasts(final Boolean canSubscribePodcasts) {
        this.canSubscribePodcasts = canSubscribePodcasts;
        return this;
    }
    
    public Boolean getCanSubscribePosts() {
        return this.canSubscribePosts;
    }
    
    public UserFull setCanSubscribePosts(final Boolean canSubscribePosts) {
        this.canSubscribePosts = canSubscribePosts;
        return this;
    }
    
    public boolean canUploadDoc() {
        return this.canUploadDoc == BoolInt.YES;
    }
    
    public BoolInt getCanUploadDoc() {
        return this.canUploadDoc;
    }
    
    public boolean canWritePrivateMessage() {
        return this.canWritePrivateMessage == BoolInt.YES;
    }
    
    public BoolInt getCanWritePrivateMessage() {
        return this.canWritePrivateMessage;
    }
    
    public List<Career> getCareer() {
        return this.career;
    }
    
    public UserFull setCareer(final List<Career> career) {
        this.career = career;
        return this;
    }
    
    public City getCity() {
        return this.city;
    }
    
    public UserFull setCity(final City city) {
        this.city = city;
        return this;
    }
    
    public Integer getClipsCount() {
        return this.clipsCount;
    }
    
    public UserFull setClipsCount(final Integer clipsCount) {
        this.clipsCount = clipsCount;
        return this;
    }
    
    public Integer getCommonCount() {
        return this.commonCount;
    }
    
    public UserFull setCommonCount(final Integer commonCount) {
        this.commonCount = commonCount;
        return this;
    }
    
    public Integer getContactId() {
        return this.contactId;
    }
    
    public UserFull setContactId(final Integer contactId) {
        this.contactId = contactId;
        return this;
    }
    
    public String getContactName() {
        return this.contactName;
    }
    
    public UserFull setContactName(final String contactName) {
        this.contactName = contactName;
        return this;
    }
    
    public UserCounters getCounters() {
        return this.counters;
    }
    
    public UserFull setCounters(final UserCounters counters) {
        this.counters = counters;
        return this;
    }
    
    public CropPhoto getCropPhoto() {
        return this.cropPhoto;
    }
    
    public UserFull setCropPhoto(final CropPhoto cropPhoto) {
        this.cropPhoto = cropPhoto;
        return this;
    }
    
    public List<String> getDescriptions() {
        return this.descriptions;
    }
    
    public UserFull setDescriptions(final List<String> descriptions) {
        this.descriptions = descriptions;
        return this;
    }
    
    public String getDomain() {
        return this.domain;
    }
    
    public UserFull setDomain(final String domain) {
        this.domain = domain;
        return this;
    }
    
    public String getEducationForm() {
        return this.educationForm;
    }
    
    public UserFull setEducationForm(final String educationForm) {
        this.educationForm = educationForm;
        return this;
    }
    
    public String getEducationStatus() {
        return this.educationStatus;
    }
    
    public UserFull setEducationStatus(final String educationStatus) {
        this.educationStatus = educationStatus;
        return this;
    }
    
    public String getEmail() {
        return this.email;
    }
    
    public UserFull setEmail(final String email) {
        this.email = email;
        return this;
    }
    
    public Exports getExports() {
        return this.exports;
    }
    
    public UserFull setExports(final Exports exports) {
        this.exports = exports;
        return this;
    }
    
    public String getFacebook() {
        return this.facebook;
    }
    
    public UserFull setFacebook(final String facebook) {
        this.facebook = facebook;
        return this;
    }
    
    public String getFacebookName() {
        return this.facebookName;
    }
    
    public UserFull setFacebookName(final String facebookName) {
        this.facebookName = facebookName;
        return this;
    }
    
    public Integer getFaculty() {
        return this.faculty;
    }
    
    public UserFull setFaculty(final Integer faculty) {
        this.faculty = faculty;
        return this;
    }
    
    public String getFacultyName() {
        return this.facultyName;
    }
    
    public UserFull setFacultyName(final String facultyName) {
        this.facultyName = facultyName;
        return this;
    }
    
    public String getFirstNameAbl() {
        return this.firstNameAbl;
    }
    
    public UserFull setFirstNameAbl(final String firstNameAbl) {
        this.firstNameAbl = firstNameAbl;
        return this;
    }
    
    public String getFirstNameAcc() {
        return this.firstNameAcc;
    }
    
    public UserFull setFirstNameAcc(final String firstNameAcc) {
        this.firstNameAcc = firstNameAcc;
        return this;
    }
    
    public String getFirstNameDat() {
        return this.firstNameDat;
    }
    
    public UserFull setFirstNameDat(final String firstNameDat) {
        this.firstNameDat = firstNameDat;
        return this;
    }
    
    public String getFirstNameGen() {
        return this.firstNameGen;
    }
    
    public UserFull setFirstNameGen(final String firstNameGen) {
        this.firstNameGen = firstNameGen;
        return this;
    }
    
    public String getFirstNameIns() {
        return this.firstNameIns;
    }
    
    public UserFull setFirstNameIns(final String firstNameIns) {
        this.firstNameIns = firstNameIns;
        return this;
    }
    
    public String getFirstNameNom() {
        return this.firstNameNom;
    }
    
    public UserFull setFirstNameNom(final String firstNameNom) {
        this.firstNameNom = firstNameNom;
        return this;
    }
    
    public Integer getFollowersCount() {
        return this.followersCount;
    }
    
    public UserFull setFollowersCount(final Integer followersCount) {
        this.followersCount = followersCount;
        return this;
    }
    
    public String getGames() {
        return this.games;
    }
    
    public UserFull setGames(final String games) {
        this.games = games;
        return this;
    }
    
    public Integer getGraduation() {
        return this.graduation;
    }
    
    public UserFull setGraduation(final Integer graduation) {
        this.graduation = graduation;
        return this;
    }
    
    public boolean isHasMobile() {
        return this.hasMobile == BoolInt.YES;
    }
    
    public BoolInt getHasMobile() {
        return this.hasMobile;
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
    
    public UserFull setHasUnseenStories(final Boolean hasUnseenStories) {
        this.hasUnseenStories = hasUnseenStories;
        return this;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public UserFull setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public String getHomePhone() {
        return this.homePhone;
    }
    
    public UserFull setHomePhone(final String homePhone) {
        this.homePhone = homePhone;
        return this;
    }
    
    public String getHomeTown() {
        return this.homeTown;
    }
    
    public UserFull setHomeTown(final String homeTown) {
        this.homeTown = homeTown;
        return this;
    }
    
    public String getInstagram() {
        return this.instagram;
    }
    
    public UserFull setInstagram(final String instagram) {
        this.instagram = instagram;
        return this;
    }
    
    public String getInterests() {
        return this.interests;
    }
    
    public UserFull setInterests(final String interests) {
        this.interests = interests;
        return this;
    }
    
    public Boolean getIsBestFriend() {
        return this.isBestFriend;
    }
    
    public UserFull setIsBestFriend(final Boolean isBestFriend) {
        this.isBestFriend = isBestFriend;
        return this;
    }
    
    public boolean isFavorite() {
        return this.isFavorite == BoolInt.YES;
    }
    
    public BoolInt getIsFavorite() {
        return this.isFavorite;
    }
    
    public boolean isFriend() {
        return this.isFriend == BoolInt.YES;
    }
    
    public BoolInt getIsFriend() {
        return this.isFriend;
    }
    
    public boolean isHiddenFromFeed() {
        return this.isHiddenFromFeed == BoolInt.YES;
    }
    
    public BoolInt getIsHiddenFromFeed() {
        return this.isHiddenFromFeed;
    }
    
    public Boolean getIsMessageRequest() {
        return this.isMessageRequest;
    }
    
    public UserFull setIsMessageRequest(final Boolean isMessageRequest) {
        this.isMessageRequest = isMessageRequest;
        return this;
    }
    
    public Boolean getIsNoIndex() {
        return this.isNoIndex;
    }
    
    public UserFull setIsNoIndex(final Boolean isNoIndex) {
        this.isNoIndex = isNoIndex;
        return this;
    }
    
    public Boolean getIsService() {
        return this.isService;
    }
    
    public UserFull setIsService(final Boolean isService) {
        this.isService = isService;
        return this;
    }
    
    public Boolean getIsSubscribedPodcasts() {
        return this.isSubscribedPodcasts;
    }
    
    public UserFull setIsSubscribedPodcasts(final Boolean isSubscribedPodcasts) {
        this.isSubscribedPodcasts = isSubscribedPodcasts;
        return this;
    }
    
    public boolean isVideoLiveNotificationsBlocked() {
        return this.isVideoLiveNotificationsBlocked == BoolInt.YES;
    }
    
    public BoolInt getIsVideoLiveNotificationsBlocked() {
        return this.isVideoLiveNotificationsBlocked;
    }
    
    public String getLanguage() {
        return this.language;
    }
    
    public UserFull setLanguage(final String language) {
        this.language = language;
        return this;
    }
    
    public String getLastNameAbl() {
        return this.lastNameAbl;
    }
    
    public UserFull setLastNameAbl(final String lastNameAbl) {
        this.lastNameAbl = lastNameAbl;
        return this;
    }
    
    public String getLastNameAcc() {
        return this.lastNameAcc;
    }
    
    public UserFull setLastNameAcc(final String lastNameAcc) {
        this.lastNameAcc = lastNameAcc;
        return this;
    }
    
    public String getLastNameDat() {
        return this.lastNameDat;
    }
    
    public UserFull setLastNameDat(final String lastNameDat) {
        this.lastNameDat = lastNameDat;
        return this;
    }
    
    public String getLastNameGen() {
        return this.lastNameGen;
    }
    
    public UserFull setLastNameGen(final String lastNameGen) {
        this.lastNameGen = lastNameGen;
        return this;
    }
    
    public String getLastNameIns() {
        return this.lastNameIns;
    }
    
    public UserFull setLastNameIns(final String lastNameIns) {
        this.lastNameIns = lastNameIns;
        return this;
    }
    
    public String getLastNameNom() {
        return this.lastNameNom;
    }
    
    public UserFull setLastNameNom(final String lastNameNom) {
        this.lastNameNom = lastNameNom;
        return this;
    }
    
    public LastSeen getLastSeen() {
        return this.lastSeen;
    }
    
    public UserFull setLastSeen(final LastSeen lastSeen) {
        this.lastSeen = lastSeen;
        return this;
    }
    
    public List<Integer> getLists() {
        return this.lists;
    }
    
    public UserFull setLists(final List<Integer> lists) {
        this.lists = lists;
        return this;
    }
    
    public String getLivejournal() {
        return this.livejournal;
    }
    
    public UserFull setLivejournal(final String livejournal) {
        this.livejournal = livejournal;
        return this;
    }
    
    public String getMaidenName() {
        return this.maidenName;
    }
    
    public UserFull setMaidenName(final String maidenName) {
        this.maidenName = maidenName;
        return this;
    }
    
    public List<Military> getMilitary() {
        return this.military;
    }
    
    public UserFull setMilitary(final List<Military> military) {
        this.military = military;
        return this;
    }
    
    public String getMobilePhone() {
        return this.mobilePhone;
    }
    
    public UserFull setMobilePhone(final String mobilePhone) {
        this.mobilePhone = mobilePhone;
        return this;
    }
    
    public String getMovies() {
        return this.movies;
    }
    
    public UserFull setMovies(final String movies) {
        this.movies = movies;
        return this;
    }
    
    public String getMusic() {
        return this.music;
    }
    
    public UserFull setMusic(final String music) {
        this.music = music;
        return this;
    }
    
    public String getNickname() {
        return this.nickname;
    }
    
    public UserFull setNickname(final String nickname) {
        this.nickname = nickname;
        return this;
    }
    
    public Occupation getOccupation() {
        return this.occupation;
    }
    
    public UserFull setOccupation(final Occupation occupation) {
        this.occupation = occupation;
        return this;
    }
    
    public State getOwnerState() {
        return this.ownerState;
    }
    
    public UserFull setOwnerState(final State ownerState) {
        this.ownerState = ownerState;
        return this;
    }
    
    public Personal getPersonal() {
        return this.personal;
    }
    
    public UserFull setPersonal(final Personal personal) {
        this.personal = personal;
        return this;
    }
    
    public String getPhoto() {
        return this.photo;
    }
    
    public UserFull setPhoto(final String photo) {
        this.photo = photo;
        return this;
    }
    
    public URI getPhoto200() {
        return this.photo200;
    }
    
    public UserFull setPhoto200(final URI photo200) {
        this.photo200 = photo200;
        return this;
    }
    
    public URI getPhoto200Orig() {
        return this.photo200Orig;
    }
    
    public UserFull setPhoto200Orig(final URI photo200Orig) {
        this.photo200Orig = photo200Orig;
        return this;
    }
    
    public String getPhoto400() {
        return this.photo400;
    }
    
    public UserFull setPhoto400(final String photo400) {
        this.photo400 = photo400;
        return this;
    }
    
    public URI getPhoto400Orig() {
        return this.photo400Orig;
    }
    
    public UserFull setPhoto400Orig(final URI photo400Orig) {
        this.photo400Orig = photo400Orig;
        return this;
    }
    
    public String getPhotoBig() {
        return this.photoBig;
    }
    
    public UserFull setPhotoBig(final String photoBig) {
        this.photoBig = photoBig;
        return this;
    }
    
    public String getPhotoId() {
        return this.photoId;
    }
    
    public UserFull setPhotoId(final String photoId) {
        this.photoId = photoId;
        return this;
    }
    
    public URI getPhotoMax() {
        return this.photoMax;
    }
    
    public UserFull setPhotoMax(final URI photoMax) {
        this.photoMax = photoMax;
        return this;
    }
    
    public URI getPhotoMaxOrig() {
        return this.photoMaxOrig;
    }
    
    public UserFull setPhotoMaxOrig(final URI photoMaxOrig) {
        this.photoMaxOrig = photoMaxOrig;
        return this;
    }
    
    public Photo getPhotoMaxSize() {
        return this.photoMaxSize;
    }
    
    public UserFull setPhotoMaxSize(final Photo photoMaxSize) {
        this.photoMaxSize = photoMaxSize;
        return this;
    }
    
    public JsonPrimitive getPhotoMedium() {
        return this.photoMedium;
    }
    
    public UserFull setPhotoMedium(final JsonPrimitive photoMedium) {
        this.photoMedium = photoMedium;
        return this;
    }
    
    public JsonPrimitive getPhotoMediumRec() {
        return this.photoMediumRec;
    }
    
    public UserFull setPhotoMediumRec(final JsonPrimitive photoMediumRec) {
        this.photoMediumRec = photoMediumRec;
        return this;
    }
    
    public JsonPrimitive getPhotoRec() {
        return this.photoRec;
    }
    
    public UserFull setPhotoRec(final JsonPrimitive photoRec) {
        this.photoRec = photoRec;
        return this;
    }
    
    public String getQuotes() {
        return this.quotes;
    }
    
    public UserFull setQuotes(final String quotes) {
        this.quotes = quotes;
        return this;
    }
    
    public UserRelation getRelation() {
        return this.relation;
    }
    
    public UserFull setRelation(final UserRelation relation) {
        this.relation = relation;
        return this;
    }
    
    public UserMin getRelationPartner() {
        return this.relationPartner;
    }
    
    public UserFull setRelationPartner(final UserMin relationPartner) {
        this.relationPartner = relationPartner;
        return this;
    }
    
    public List<Relative> getRelatives() {
        return this.relatives;
    }
    
    public UserFull setRelatives(final List<Relative> relatives) {
        this.relatives = relatives;
        return this;
    }
    
    public List<School> getSchools() {
        return this.schools;
    }
    
    public UserFull setSchools(final List<School> schools) {
        this.schools = schools;
        return this;
    }
    
    public String getServiceDescription() {
        return this.serviceDescription;
    }
    
    public UserFull setServiceDescription(final String serviceDescription) {
        this.serviceDescription = serviceDescription;
        return this;
    }
    
    public String getSite() {
        return this.site;
    }
    
    public UserFull setSite(final String site) {
        this.site = site;
        return this;
    }
    
    public String getSkype() {
        return this.skype;
    }
    
    public UserFull setSkype(final String skype) {
        this.skype = skype;
        return this;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public UserFull setStatus(final String status) {
        this.status = status;
        return this;
    }
    
    public AppMin getStatusApp() {
        return this.statusApp;
    }
    
    public UserFull setStatusApp(final AppMin statusApp) {
        this.statusApp = statusApp;
        return this;
    }
    
    public Audio getStatusAudio() {
        return this.statusAudio;
    }
    
    public UserFull setStatusAudio(final Audio statusAudio) {
        this.statusAudio = statusAudio;
        return this;
    }
    
    public Integer getStoriesArchiveCount() {
        return this.storiesArchiveCount;
    }
    
    public UserFull setStoriesArchiveCount(final Integer storiesArchiveCount) {
        this.storiesArchiveCount = storiesArchiveCount;
        return this;
    }
    
    public boolean isTest() {
        return this.test == BoolInt.YES;
    }
    
    public BoolInt getTest() {
        return this.test;
    }
    
    public Number getTimezone() {
        return this.timezone;
    }
    
    public UserFull setTimezone(final Number timezone) {
        this.timezone = timezone;
        return this;
    }
    
    public String getTv() {
        return this.tv;
    }
    
    public UserFull setTv(final String tv) {
        this.tv = tv;
        return this;
    }
    
    public String getTwitter() {
        return this.twitter;
    }
    
    public UserFull setTwitter(final String twitter) {
        this.twitter = twitter;
        return this;
    }
    
    public UserType getType() {
        return this.type;
    }
    
    public UserFull setType(final UserType type) {
        this.type = type;
        return this;
    }
    
    public List<University> getUniversities() {
        return this.universities;
    }
    
    public UserFull setUniversities(final List<University> universities) {
        this.universities = universities;
        return this;
    }
    
    public Integer getUniversity() {
        return this.university;
    }
    
    public UserFull setUniversity(final Integer university) {
        this.university = university;
        return this;
    }
    
    public Integer getUniversityGroupId() {
        return this.universityGroupId;
    }
    
    public UserFull setUniversityGroupId(final Integer universityGroupId) {
        this.universityGroupId = universityGroupId;
        return this;
    }
    
    public String getUniversityName() {
        return this.universityName;
    }
    
    public UserFull setUniversityName(final String universityName) {
        this.universityName = universityName;
        return this;
    }
    
    public LiveInfo getVideoLive() {
        return this.videoLive;
    }
    
    public UserFull setVideoLive(final LiveInfo videoLive) {
        this.videoLive = videoLive;
        return this;
    }
    
    public Integer getVideoLiveCount() {
        return this.videoLiveCount;
    }
    
    public UserFull setVideoLiveCount(final Integer videoLiveCount) {
        this.videoLiveCount = videoLiveCount;
        return this;
    }
    
    public Integer getVideoLiveLevel() {
        return this.videoLiveLevel;
    }
    
    public UserFull setVideoLiveLevel(final Integer videoLiveLevel) {
        this.videoLiveLevel = videoLiveLevel;
        return this;
    }
    
    public boolean isWallComments() {
        return this.wallComments == BoolInt.YES;
    }
    
    public BoolInt getWallComments() {
        return this.wallComments;
    }
    
    public UserFullWallDefault getWallDefault() {
        return this.wallDefault;
    }
    
    public UserFull setWallDefault(final UserFullWallDefault wallDefault) {
        this.wallDefault = wallDefault;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canBeInvitedGroup, this.career, this.occupation, this.isNoIndex, this.about, this.instagram, this.type, this.quotes, this.relation, this.movies, this.ownerState, this.twitter, this.music, this.universities, this.homeTown, this.graduation, this.games, this.storiesArchiveCount, this.lastNameIns, this.firstNameGen, this.counters, this.contactId, this.canSeeAllPosts, this.photoMediumRec, this.personal, this.educationStatus, this.videoLiveCount, this.books, this.lastSeen, this.canSubscribePodcasts, this.hasPhoto, this.mobilePhone, this.schools, this.domain, this.lastNameNom, this.facultyName, this.followersCount, this.hash, this.facebookName, this.statusAudio, this.status, this.isMessageRequest, this.activity, this.city, this.maidenName, this.photo200, this.videoLiveLevel, this.skype, this.canPost, this.photoMaxSize, this.statusApp, this.canSeeGifts, this.nickname, this.wallDefault, this.commonCount, this.email, this.isVideoLiveNotificationsBlocked, this.photoBig, this.lastNameDat, this.canBan, this.facebook, this.videoLive, this.photoId, this.photo, this.photo200Orig, this.lastNameAcc, this.blacklisted, this.site, this.firstNameIns, this.interests, this.canSendFriendRequest, this.universityName, this.isBestFriend, this.canSubscribePosts, this.tv, this.bdate, this.language, this.educationForm, this.descriptions, this.faculty, this.canSeeAudio, this.photoMaxOrig, this.hasUnseenStories, this.military, this.firstNameNom, this.lastNameAbl, this.isService, this.canCallFromGroup, this.test, this.contactName, this.homePhone, this.livejournal, this.relatives, this.canUploadDoc, this.accessKey, this.lists, this.photo400Orig, this.isHiddenFromFeed, this.lastNameGen, this.isFavorite, this.relationPartner, this.cropPhoto, this.exports, this.timezone, this.university, this.isSubscribedPodcasts, this.photoMedium, this.photo400, this.firstNameAcc, this.clipsCount, this.universityGroupId, this.firstNameDat, this.wallComments, this.photoMax, this.isFriend, this.canSeeWishes, this.hasMobile, this.blacklistedByMe, this.canCall, this.photoRec, this.canInviteAsVoiceroomsSpeaker, this.activities, this.firstNameAbl, this.serviceDescription, this.canWritePrivateMessage);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserFull userFull = (UserFull)o;
        return Objects.equals(this.canCall, userFull.canCall) && Objects.equals(this.career, userFull.career) && Objects.equals(this.universityGroupId, userFull.universityGroupId) && Objects.equals(this.occupation, userFull.occupation) && Objects.equals(this.about, userFull.about) && Objects.equals(this.hasUnseenStories, userFull.hasUnseenStories) && Objects.equals(this.photoBig, userFull.photoBig) && Objects.equals(this.instagram, userFull.instagram) && Objects.equals(this.type, userFull.type) && Objects.equals(this.statusAudio, userFull.statusAudio) && Objects.equals(this.quotes, userFull.quotes) && Objects.equals(this.relation, userFull.relation) && Objects.equals(this.isService, userFull.isService) && Objects.equals(this.movies, userFull.movies) && Objects.equals(this.firstNameGen, userFull.firstNameGen) && Objects.equals(this.relationPartner, userFull.relationPartner) && Objects.equals(this.storiesArchiveCount, userFull.storiesArchiveCount) && Objects.equals(this.twitter, userFull.twitter) && Objects.equals(this.music, userFull.music) && Objects.equals(this.photoMaxSize, userFull.photoMaxSize) && Objects.equals(this.universities, userFull.universities) && Objects.equals(this.graduation, userFull.graduation) && Objects.equals(this.games, userFull.games) && Objects.equals(this.lastNameNom, userFull.lastNameNom) && Objects.equals(this.canCallFromGroup, userFull.canCallFromGroup) && Objects.equals(this.canSeeAllPosts, userFull.canSeeAllPosts) && Objects.equals(this.canSeeWishes, userFull.canSeeWishes) && Objects.equals(this.commonCount, userFull.commonCount) && Objects.equals(this.counters, userFull.counters) && Objects.equals(this.firstNameAcc, userFull.firstNameAcc) && Objects.equals(this.personal, userFull.personal) && Objects.equals(this.photoMediumRec, userFull.photoMediumRec) && Objects.equals(this.books, userFull.books) && Objects.equals(this.isSubscribedPodcasts, userFull.isSubscribedPodcasts) && Objects.equals(this.schools, userFull.schools) && Objects.equals(this.domain, userFull.domain) && Objects.equals(this.firstNameAbl, userFull.firstNameAbl) && Objects.equals(this.hash, userFull.hash) && Objects.equals(this.status, userFull.status) && Objects.equals(this.hasMobile, userFull.hasMobile) && Objects.equals(this.activity, userFull.activity) && Objects.equals(this.photoId, userFull.photoId) && Objects.equals(this.city, userFull.city) && Objects.equals(this.canSeeGifts, userFull.canSeeGifts) && Objects.equals(this.hasPhoto, userFull.hasPhoto) && Objects.equals(this.skype, userFull.skype) && Objects.equals(this.nickname, userFull.nickname) && Objects.equals(this.photo200, userFull.photo200) && Objects.equals(this.email, userFull.email) && Objects.equals(this.contactName, userFull.contactName) && Objects.equals(this.isVideoLiveNotificationsBlocked, userFull.isVideoLiveNotificationsBlocked) && Objects.equals(this.facebook, userFull.facebook) && Objects.equals(this.photo, userFull.photo) && Objects.equals(this.educationStatus, userFull.educationStatus) && Objects.equals(this.photoMedium, userFull.photoMedium) && Objects.equals(this.blacklisted, userFull.blacklisted) && Objects.equals(this.site, userFull.site) && Objects.equals(this.wallDefault, userFull.wallDefault) && Objects.equals(this.cropPhoto, userFull.cropPhoto) && Objects.equals(this.lastNameIns, userFull.lastNameIns) && Objects.equals(this.photoRec, userFull.photoRec) && Objects.equals(this.interests, userFull.interests) && Objects.equals(this.isFriend, userFull.isFriend) && Objects.equals(this.tv, userFull.tv) && Objects.equals(this.bdate, userFull.bdate) && Objects.equals(this.canSendFriendRequest, userFull.canSendFriendRequest) && Objects.equals(this.lastSeen, userFull.lastSeen) && Objects.equals(this.blacklistedByMe, userFull.blacklistedByMe) && Objects.equals(this.language, userFull.language) && Objects.equals(this.descriptions, userFull.descriptions) && Objects.equals(this.educationForm, userFull.educationForm) && Objects.equals(this.faculty, userFull.faculty) && Objects.equals(this.canSubscribePodcasts, userFull.canSubscribePodcasts) && Objects.equals(this.isNoIndex, userFull.isNoIndex) && Objects.equals(this.statusApp, userFull.statusApp) && Objects.equals(this.military, userFull.military) && Objects.equals(this.lastNameGen, userFull.lastNameGen) && Objects.equals(this.firstNameNom, userFull.firstNameNom) && Objects.equals(this.homePhone, userFull.homePhone) && Objects.equals(this.test, userFull.test) && Objects.equals(this.videoLiveCount, userFull.videoLiveCount) && Objects.equals(this.livejournal, userFull.livejournal) && Objects.equals(this.isMessageRequest, userFull.isMessageRequest) && Objects.equals(this.relatives, userFull.relatives) && Objects.equals(this.photoMax, userFull.photoMax) && Objects.equals(this.canSeeAudio, userFull.canSeeAudio) && Objects.equals(this.firstNameIns, userFull.firstNameIns) && Objects.equals(this.homeTown, userFull.homeTown) && Objects.equals(this.lists, userFull.lists) && Objects.equals(this.canBeInvitedGroup, userFull.canBeInvitedGroup) && Objects.equals(this.ownerState, userFull.ownerState) && Objects.equals(this.videoLive, userFull.videoLive) && Objects.equals(this.photo200Orig, userFull.photo200Orig) && Objects.equals(this.photo400Orig, userFull.photo400Orig) && Objects.equals(this.clipsCount, userFull.clipsCount) && Objects.equals(this.isFavorite, userFull.isFavorite) && Objects.equals(this.exports, userFull.exports) && Objects.equals(this.isBestFriend, userFull.isBestFriend) && Objects.equals(this.timezone, userFull.timezone) && Objects.equals(this.university, userFull.university) && Objects.equals(this.canSubscribePosts, userFull.canSubscribePosts) && Objects.equals(this.firstNameDat, userFull.firstNameDat) && Objects.equals(this.contactId, userFull.contactId) && Objects.equals(this.canInviteAsVoiceroomsSpeaker, userFull.canInviteAsVoiceroomsSpeaker) && Objects.equals(this.facultyName, userFull.facultyName) && Objects.equals(this.photoMaxOrig, userFull.photoMaxOrig) && Objects.equals(this.lastNameDat, userFull.lastNameDat) && Objects.equals(this.mobilePhone, userFull.mobilePhone) && Objects.equals(this.isHiddenFromFeed, userFull.isHiddenFromFeed) && Objects.equals(this.canPost, userFull.canPost) && Objects.equals(this.photo400, userFull.photo400) && Objects.equals(this.maidenName, userFull.maidenName) && Objects.equals(this.serviceDescription, userFull.serviceDescription) && Objects.equals(this.wallComments, userFull.wallComments) && Objects.equals(this.canBan, userFull.canBan) && Objects.equals(this.videoLiveLevel, userFull.videoLiveLevel) && Objects.equals(this.universityName, userFull.universityName) && Objects.equals(this.canUploadDoc, userFull.canUploadDoc) && Objects.equals(this.lastNameAcc, userFull.lastNameAcc) && Objects.equals(this.canWritePrivateMessage, userFull.canWritePrivateMessage) && Objects.equals(this.activities, userFull.activities) && Objects.equals(this.accessKey, userFull.accessKey) && Objects.equals(this.followersCount, userFull.followersCount) && Objects.equals(this.facebookName, userFull.facebookName) && Objects.equals(this.lastNameAbl, userFull.lastNameAbl);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserFull{");
        sb.append("canCall=").append(this.canCall);
        sb.append(", career=").append(this.career);
        sb.append(", universityGroupId=").append(this.universityGroupId);
        sb.append(", occupation=").append(this.occupation);
        sb.append(", about='").append(this.about).append("'");
        sb.append(", hasUnseenStories=").append(this.hasUnseenStories);
        sb.append(", photoBig='").append(this.photoBig).append("'");
        sb.append(", instagram='").append(this.instagram).append("'");
        sb.append(", type=").append(this.type);
        sb.append(", statusAudio=").append(this.statusAudio);
        sb.append(", quotes='").append(this.quotes).append("'");
        sb.append(", relation=").append(this.relation);
        sb.append(", isService=").append(this.isService);
        sb.append(", movies='").append(this.movies).append("'");
        sb.append(", firstNameGen='").append(this.firstNameGen).append("'");
        sb.append(", relationPartner=").append(this.relationPartner);
        sb.append(", storiesArchiveCount=").append(this.storiesArchiveCount);
        sb.append(", twitter='").append(this.twitter).append("'");
        sb.append(", music='").append(this.music).append("'");
        sb.append(", photoMaxSize=").append(this.photoMaxSize);
        sb.append(", universities=").append(this.universities);
        sb.append(", graduation=").append(this.graduation);
        sb.append(", games='").append(this.games).append("'");
        sb.append(", lastNameNom='").append(this.lastNameNom).append("'");
        sb.append(", canCallFromGroup=").append(this.canCallFromGroup);
        sb.append(", canSeeAllPosts=").append(this.canSeeAllPosts);
        sb.append(", canSeeWishes=").append(this.canSeeWishes);
        sb.append(", commonCount=").append(this.commonCount);
        sb.append(", counters=").append(this.counters);
        sb.append(", firstNameAcc='").append(this.firstNameAcc).append("'");
        sb.append(", personal=").append(this.personal);
        sb.append(", photoMediumRec=").append(this.photoMediumRec);
        sb.append(", books='").append(this.books).append("'");
        sb.append(", isSubscribedPodcasts=").append(this.isSubscribedPodcasts);
        sb.append(", schools=").append(this.schools);
        sb.append(", domain='").append(this.domain).append("'");
        sb.append(", firstNameAbl='").append(this.firstNameAbl).append("'");
        sb.append(", hash='").append(this.hash).append("'");
        sb.append(", status='").append(this.status).append("'");
        sb.append(", hasMobile=").append(this.hasMobile);
        sb.append(", activity='").append(this.activity).append("'");
        sb.append(", photoId='").append(this.photoId).append("'");
        sb.append(", city=").append(this.city);
        sb.append(", canSeeGifts=").append(this.canSeeGifts);
        sb.append(", hasPhoto=").append(this.hasPhoto);
        sb.append(", skype='").append(this.skype).append("'");
        sb.append(", nickname='").append(this.nickname).append("'");
        sb.append(", photo200=").append(this.photo200);
        sb.append(", email='").append(this.email).append("'");
        sb.append(", contactName='").append(this.contactName).append("'");
        sb.append(", isVideoLiveNotificationsBlocked=").append(this.isVideoLiveNotificationsBlocked);
        sb.append(", facebook='").append(this.facebook).append("'");
        sb.append(", photo='").append(this.photo).append("'");
        sb.append(", educationStatus='").append(this.educationStatus).append("'");
        sb.append(", photoMedium=").append(this.photoMedium);
        sb.append(", blacklisted=").append(this.blacklisted);
        sb.append(", site='").append(this.site).append("'");
        sb.append(", wallDefault='").append(this.wallDefault).append("'");
        sb.append(", cropPhoto=").append(this.cropPhoto);
        sb.append(", lastNameIns='").append(this.lastNameIns).append("'");
        sb.append(", photoRec=").append(this.photoRec);
        sb.append(", interests='").append(this.interests).append("'");
        sb.append(", isFriend=").append(this.isFriend);
        sb.append(", tv='").append(this.tv).append("'");
        sb.append(", bdate='").append(this.bdate).append("'");
        sb.append(", canSendFriendRequest=").append(this.canSendFriendRequest);
        sb.append(", lastSeen=").append(this.lastSeen);
        sb.append(", blacklistedByMe=").append(this.blacklistedByMe);
        sb.append(", language='").append(this.language).append("'");
        sb.append(", descriptions='").append(this.descriptions).append("'");
        sb.append(", educationForm='").append(this.educationForm).append("'");
        sb.append(", faculty=").append(this.faculty);
        sb.append(", canSubscribePodcasts=").append(this.canSubscribePodcasts);
        sb.append(", isNoIndex=").append(this.isNoIndex);
        sb.append(", statusApp=").append(this.statusApp);
        sb.append(", military=").append(this.military);
        sb.append(", lastNameGen='").append(this.lastNameGen).append("'");
        sb.append(", firstNameNom='").append(this.firstNameNom).append("'");
        sb.append(", homePhone='").append(this.homePhone).append("'");
        sb.append(", test=").append(this.test);
        sb.append(", videoLiveCount=").append(this.videoLiveCount);
        sb.append(", livejournal='").append(this.livejournal).append("'");
        sb.append(", isMessageRequest=").append(this.isMessageRequest);
        sb.append(", relatives=").append(this.relatives);
        sb.append(", photoMax=").append(this.photoMax);
        sb.append(", canSeeAudio=").append(this.canSeeAudio);
        sb.append(", firstNameIns='").append(this.firstNameIns).append("'");
        sb.append(", homeTown='").append(this.homeTown).append("'");
        sb.append(", lists=").append(this.lists);
        sb.append(", canBeInvitedGroup=").append(this.canBeInvitedGroup);
        sb.append(", ownerState=").append(this.ownerState);
        sb.append(", videoLive=").append(this.videoLive);
        sb.append(", photo200Orig=").append(this.photo200Orig);
        sb.append(", photo400Orig=").append(this.photo400Orig);
        sb.append(", clipsCount=").append(this.clipsCount);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", exports=").append(this.exports);
        sb.append(", isBestFriend=").append(this.isBestFriend);
        sb.append(", timezone=").append(this.timezone);
        sb.append(", university=").append(this.university);
        sb.append(", canSubscribePosts=").append(this.canSubscribePosts);
        sb.append(", firstNameDat='").append(this.firstNameDat).append("'");
        sb.append(", contactId=").append(this.contactId);
        sb.append(", canInviteAsVoiceroomsSpeaker=").append(this.canInviteAsVoiceroomsSpeaker);
        sb.append(", facultyName='").append(this.facultyName).append("'");
        sb.append(", photoMaxOrig=").append(this.photoMaxOrig);
        sb.append(", lastNameDat='").append(this.lastNameDat).append("'");
        sb.append(", mobilePhone='").append(this.mobilePhone).append("'");
        sb.append(", isHiddenFromFeed=").append(this.isHiddenFromFeed);
        sb.append(", canPost=").append(this.canPost);
        sb.append(", photo400='").append(this.photo400).append("'");
        sb.append(", maidenName='").append(this.maidenName).append("'");
        sb.append(", serviceDescription='").append(this.serviceDescription).append("'");
        sb.append(", wallComments=").append(this.wallComments);
        sb.append(", canBan=").append(this.canBan);
        sb.append(", videoLiveLevel=").append(this.videoLiveLevel);
        sb.append(", universityName='").append(this.universityName).append("'");
        sb.append(", canUploadDoc=").append(this.canUploadDoc);
        sb.append(", lastNameAcc='").append(this.lastNameAcc).append("'");
        sb.append(", canWritePrivateMessage=").append(this.canWritePrivateMessage);
        sb.append(", activities='").append(this.activities).append("'");
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", followersCount=").append(this.followersCount);
        sb.append(", facebookName='").append(this.facebookName).append("'");
        sb.append(", lastNameAbl='").append(this.lastNameAbl).append("'");
        sb.append('}');
        return sb.toString();
    }
}
