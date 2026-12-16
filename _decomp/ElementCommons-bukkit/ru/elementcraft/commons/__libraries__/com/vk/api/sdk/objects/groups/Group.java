// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.LiveInfo;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Group implements Validable
{
    @SerializedName("admin_level")
    private GroupAdminLevel adminLevel;
    @SerializedName("deactivated")
    private String deactivated;
    @SerializedName("est_date")
    private String estDate;
    @SerializedName("finish_date")
    private Integer finishDate;
    @SerializedName("id")
    @Required
    private Long id;
    @SerializedName("is_admin")
    private BoolInt isAdmin;
    @SerializedName("is_advertiser")
    private BoolInt isAdvertiser;
    @SerializedName("is_closed")
    private GroupIsClosed isClosed;
    @SerializedName("is_member")
    private BoolInt isMember;
    @SerializedName("is_video_live_notifications_blocked")
    private BoolInt isVideoLiveNotificationsBlocked;
    @SerializedName("name")
    private String name;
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
    @SerializedName("screen_name")
    private String screenName;
    @SerializedName("start_date")
    private Integer startDate;
    @SerializedName("type")
    private GroupType type;
    @SerializedName("verified")
    private BoolInt verified;
    @SerializedName("video_live")
    private LiveInfo videoLive;
    
    public GroupAdminLevel getAdminLevel() {
        return this.adminLevel;
    }
    
    public Group setAdminLevel(final GroupAdminLevel adminLevel) {
        this.adminLevel = adminLevel;
        return this;
    }
    
    public String getDeactivated() {
        return this.deactivated;
    }
    
    public Group setDeactivated(final String deactivated) {
        this.deactivated = deactivated;
        return this;
    }
    
    public String getEstDate() {
        return this.estDate;
    }
    
    public Group setEstDate(final String estDate) {
        this.estDate = estDate;
        return this;
    }
    
    public Integer getFinishDate() {
        return this.finishDate;
    }
    
    public Group setFinishDate(final Integer finishDate) {
        this.finishDate = finishDate;
        return this;
    }
    
    public Long getId() {
        return this.id;
    }
    
    public Group setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public boolean isAdmin() {
        return this.isAdmin == BoolInt.YES;
    }
    
    public BoolInt getIsAdmin() {
        return this.isAdmin;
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
    
    public Group setIsClosed(final GroupIsClosed isClosed) {
        this.isClosed = isClosed;
        return this;
    }
    
    public boolean isMember() {
        return this.isMember == BoolInt.YES;
    }
    
    public BoolInt getIsMember() {
        return this.isMember;
    }
    
    public boolean isVideoLiveNotificationsBlocked() {
        return this.isVideoLiveNotificationsBlocked == BoolInt.YES;
    }
    
    public BoolInt getIsVideoLiveNotificationsBlocked() {
        return this.isVideoLiveNotificationsBlocked;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Group setName(final String name) {
        this.name = name;
        return this;
    }
    
    public URI getPhoto100() {
        return this.photo100;
    }
    
    public Group setPhoto100(final URI photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public URI getPhoto200() {
        return this.photo200;
    }
    
    public Group setPhoto200(final URI photo200) {
        this.photo200 = photo200;
        return this;
    }
    
    public URI getPhoto200Orig() {
        return this.photo200Orig;
    }
    
    public Group setPhoto200Orig(final URI photo200Orig) {
        this.photo200Orig = photo200Orig;
        return this;
    }
    
    public URI getPhoto400() {
        return this.photo400;
    }
    
    public Group setPhoto400(final URI photo400) {
        this.photo400 = photo400;
        return this;
    }
    
    public URI getPhoto400Orig() {
        return this.photo400Orig;
    }
    
    public Group setPhoto400Orig(final URI photo400Orig) {
        this.photo400Orig = photo400Orig;
        return this;
    }
    
    public URI getPhoto50() {
        return this.photo50;
    }
    
    public Group setPhoto50(final URI photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    public URI getPhotoMax() {
        return this.photoMax;
    }
    
    public Group setPhotoMax(final URI photoMax) {
        this.photoMax = photoMax;
        return this;
    }
    
    public URI getPhotoMaxOrig() {
        return this.photoMaxOrig;
    }
    
    public Group setPhotoMaxOrig(final URI photoMaxOrig) {
        this.photoMaxOrig = photoMaxOrig;
        return this;
    }
    
    public PhotoSize getPhotoMaxSize() {
        return this.photoMaxSize;
    }
    
    public Group setPhotoMaxSize(final PhotoSize photoMaxSize) {
        this.photoMaxSize = photoMaxSize;
        return this;
    }
    
    public String getPublicDateLabel() {
        return this.publicDateLabel;
    }
    
    public Group setPublicDateLabel(final String publicDateLabel) {
        this.publicDateLabel = publicDateLabel;
        return this;
    }
    
    public String getScreenName() {
        return this.screenName;
    }
    
    public Group setScreenName(final String screenName) {
        this.screenName = screenName;
        return this;
    }
    
    public Integer getStartDate() {
        return this.startDate;
    }
    
    public Group setStartDate(final Integer startDate) {
        this.startDate = startDate;
        return this;
    }
    
    public GroupType getType() {
        return this.type;
    }
    
    public Group setType(final GroupType type) {
        this.type = type;
        return this;
    }
    
    public boolean isVerified() {
        return this.verified == BoolInt.YES;
    }
    
    public BoolInt getVerified() {
        return this.verified;
    }
    
    public LiveInfo getVideoLive() {
        return this.videoLive;
    }
    
    public Group setVideoLive(final LiveInfo videoLive) {
        this.videoLive = videoLive;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.estDate, this.isAdvertiser, this.adminLevel, this.photo50, this.photo400, this.screenName, this.photo200, this.isMember, this.type, this.deactivated, this.publicDateLabel, this.photoMaxSize, this.photoMaxOrig, this.photoMax, this.id, this.isVideoLiveNotificationsBlocked, this.verified, this.videoLive, this.photo200Orig, this.isAdmin, this.photo100, this.isClosed, this.photo400Orig, this.name, this.finishDate, this.startDate);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Group group = (Group)o;
        return Objects.equals(this.photo50, group.photo50) && Objects.equals(this.type, group.type) && Objects.equals(this.deactivated, group.deactivated) && Objects.equals(this.isAdmin, group.isAdmin) && Objects.equals(this.photoMaxOrig, group.photoMaxOrig) && Objects.equals(this.photoMaxSize, group.photoMaxSize) && Objects.equals(this.finishDate, group.finishDate) && Objects.equals(this.isAdvertiser, group.isAdvertiser) && Objects.equals(this.screenName, group.screenName) && Objects.equals(this.adminLevel, group.adminLevel) && Objects.equals(this.estDate, group.estDate) && Objects.equals(this.id, group.id) && Objects.equals(this.photo100, group.photo100) && Objects.equals(this.photo200, group.photo200) && Objects.equals(this.isClosed, group.isClosed) && Objects.equals(this.photo400, group.photo400) && Objects.equals(this.startDate, group.startDate) && Objects.equals(this.isVideoLiveNotificationsBlocked, group.isVideoLiveNotificationsBlocked) && Objects.equals(this.isMember, group.isMember) && Objects.equals(this.verified, group.verified) && Objects.equals(this.publicDateLabel, group.publicDateLabel) && Objects.equals(this.photoMax, group.photoMax) && Objects.equals(this.name, group.name) && Objects.equals(this.videoLive, group.videoLive) && Objects.equals(this.photo200Orig, group.photo200Orig) && Objects.equals(this.photo400Orig, group.photo400Orig);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Group{");
        sb.append("photo50=").append(this.photo50);
        sb.append(", type=").append(this.type);
        sb.append(", deactivated='").append(this.deactivated).append("'");
        sb.append(", isAdmin=").append(this.isAdmin);
        sb.append(", photoMaxOrig=").append(this.photoMaxOrig);
        sb.append(", photoMaxSize=").append(this.photoMaxSize);
        sb.append(", finishDate=").append(this.finishDate);
        sb.append(", isAdvertiser=").append(this.isAdvertiser);
        sb.append(", screenName='").append(this.screenName).append("'");
        sb.append(", adminLevel=").append(this.adminLevel);
        sb.append(", estDate='").append(this.estDate).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", photo100=").append(this.photo100);
        sb.append(", photo200=").append(this.photo200);
        sb.append(", isClosed=").append(this.isClosed);
        sb.append(", photo400=").append(this.photo400);
        sb.append(", startDate=").append(this.startDate);
        sb.append(", isVideoLiveNotificationsBlocked=").append(this.isVideoLiveNotificationsBlocked);
        sb.append(", isMember=").append(this.isMember);
        sb.append(", verified=").append(this.verified);
        sb.append(", publicDateLabel='").append(this.publicDateLabel).append("'");
        sb.append(", photoMax=").append(this.photoMax);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", videoLive=").append(this.videoLive);
        sb.append(", photo200Orig=").append(this.photo200Orig);
        sb.append(", photo400Orig=").append(this.photo400Orig);
        sb.append('}');
        return sb.toString();
    }
}
