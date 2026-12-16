// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import java.net.URI;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AdLayout implements Validable
{
    @SerializedName("ad_format")
    @Required
    private Integer adFormat;
    @SerializedName("age_restriction")
    private Integer ageRestriction;
    @SerializedName("campaign_id")
    @Required
    private Integer campaignId;
    @SerializedName("clips_list")
    private List<ClipItem> clipsList;
    @SerializedName("cost_type")
    @Required
    private AdCostType costType;
    @SerializedName("description")
    @Required
    private String description;
    @SerializedName("goal_type")
    private Integer goalType;
    @SerializedName("icon_src")
    private String iconSrc;
    @SerializedName("icon_src_2x")
    private String iconSrc2x;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("image_src")
    @Required
    private URI imageSrc;
    @SerializedName("image_src_2x")
    private URI imageSrc2x;
    @SerializedName("link_button")
    private String linkButton;
    @SerializedName("link_domain")
    private String linkDomain;
    @SerializedName("link_title")
    private String linkTitle;
    @SerializedName("link_type")
    @Required
    private Integer linkType;
    @SerializedName("link_url")
    @Required
    private URI linkUrl;
    @SerializedName("okved")
    private String okved;
    @SerializedName("post")
    private Post post;
    @SerializedName("preview_link")
    private String previewLink;
    @SerializedName("repeat_video")
    private Integer repeatVideo;
    @SerializedName("social")
    private Boolean social;
    @SerializedName("stories_data")
    private Stories storiesData;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("video")
    private BoolInt video;
    @SerializedName("video_duration")
    private Integer videoDuration;
    @SerializedName("video_image_src")
    private String videoImageSrc;
    @SerializedName("video_image_src_2x")
    private String videoImageSrc2x;
    @SerializedName("video_src_1080")
    private String videoSrc1080;
    @SerializedName("video_src_1440")
    private String videoSrc1440;
    @SerializedName("video_src_2160")
    private String videoSrc2160;
    @SerializedName("video_src_240")
    private String videoSrc240;
    @SerializedName("video_src_360")
    private String videoSrc360;
    @SerializedName("video_src_480")
    private String videoSrc480;
    @SerializedName("video_src_720")
    private String videoSrc720;
    
    public Integer getAdFormat() {
        return this.adFormat;
    }
    
    public AdLayout setAdFormat(final Integer adFormat) {
        this.adFormat = adFormat;
        return this;
    }
    
    public Integer getAgeRestriction() {
        return this.ageRestriction;
    }
    
    public AdLayout setAgeRestriction(final Integer ageRestriction) {
        this.ageRestriction = ageRestriction;
        return this;
    }
    
    public Integer getCampaignId() {
        return this.campaignId;
    }
    
    public AdLayout setCampaignId(final Integer campaignId) {
        this.campaignId = campaignId;
        return this;
    }
    
    public List<ClipItem> getClipsList() {
        return this.clipsList;
    }
    
    public AdLayout setClipsList(final List<ClipItem> clipsList) {
        this.clipsList = clipsList;
        return this;
    }
    
    public AdCostType getCostType() {
        return this.costType;
    }
    
    public AdLayout setCostType(final AdCostType costType) {
        this.costType = costType;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public AdLayout setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getGoalType() {
        return this.goalType;
    }
    
    public AdLayout setGoalType(final Integer goalType) {
        this.goalType = goalType;
        return this;
    }
    
    public String getIconSrc() {
        return this.iconSrc;
    }
    
    public AdLayout setIconSrc(final String iconSrc) {
        this.iconSrc = iconSrc;
        return this;
    }
    
    public String getIconSrc2x() {
        return this.iconSrc2x;
    }
    
    public AdLayout setIconSrc2x(final String iconSrc2x) {
        this.iconSrc2x = iconSrc2x;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public AdLayout setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public URI getImageSrc() {
        return this.imageSrc;
    }
    
    public AdLayout setImageSrc(final URI imageSrc) {
        this.imageSrc = imageSrc;
        return this;
    }
    
    public URI getImageSrc2x() {
        return this.imageSrc2x;
    }
    
    public AdLayout setImageSrc2x(final URI imageSrc2x) {
        this.imageSrc2x = imageSrc2x;
        return this;
    }
    
    public String getLinkButton() {
        return this.linkButton;
    }
    
    public AdLayout setLinkButton(final String linkButton) {
        this.linkButton = linkButton;
        return this;
    }
    
    public String getLinkDomain() {
        return this.linkDomain;
    }
    
    public AdLayout setLinkDomain(final String linkDomain) {
        this.linkDomain = linkDomain;
        return this;
    }
    
    public String getLinkTitle() {
        return this.linkTitle;
    }
    
    public AdLayout setLinkTitle(final String linkTitle) {
        this.linkTitle = linkTitle;
        return this;
    }
    
    public Integer getLinkType() {
        return this.linkType;
    }
    
    public AdLayout setLinkType(final Integer linkType) {
        this.linkType = linkType;
        return this;
    }
    
    public URI getLinkUrl() {
        return this.linkUrl;
    }
    
    public AdLayout setLinkUrl(final URI linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }
    
    public String getOkved() {
        return this.okved;
    }
    
    public AdLayout setOkved(final String okved) {
        this.okved = okved;
        return this;
    }
    
    public Post getPost() {
        return this.post;
    }
    
    public AdLayout setPost(final Post post) {
        this.post = post;
        return this;
    }
    
    public String getPreviewLink() {
        return this.previewLink;
    }
    
    public AdLayout setPreviewLink(final String previewLink) {
        this.previewLink = previewLink;
        return this;
    }
    
    public Integer getRepeatVideo() {
        return this.repeatVideo;
    }
    
    public AdLayout setRepeatVideo(final Integer repeatVideo) {
        this.repeatVideo = repeatVideo;
        return this;
    }
    
    public Boolean getSocial() {
        return this.social;
    }
    
    public AdLayout setSocial(final Boolean social) {
        this.social = social;
        return this;
    }
    
    public Stories getStoriesData() {
        return this.storiesData;
    }
    
    public AdLayout setStoriesData(final Stories storiesData) {
        this.storiesData = storiesData;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public AdLayout setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public boolean isVideo() {
        return this.video == BoolInt.YES;
    }
    
    public BoolInt getVideo() {
        return this.video;
    }
    
    public Integer getVideoDuration() {
        return this.videoDuration;
    }
    
    public AdLayout setVideoDuration(final Integer videoDuration) {
        this.videoDuration = videoDuration;
        return this;
    }
    
    public String getVideoImageSrc() {
        return this.videoImageSrc;
    }
    
    public AdLayout setVideoImageSrc(final String videoImageSrc) {
        this.videoImageSrc = videoImageSrc;
        return this;
    }
    
    public String getVideoImageSrc2x() {
        return this.videoImageSrc2x;
    }
    
    public AdLayout setVideoImageSrc2x(final String videoImageSrc2x) {
        this.videoImageSrc2x = videoImageSrc2x;
        return this;
    }
    
    public String getVideoSrc1080() {
        return this.videoSrc1080;
    }
    
    public AdLayout setVideoSrc1080(final String videoSrc1080) {
        this.videoSrc1080 = videoSrc1080;
        return this;
    }
    
    public String getVideoSrc1440() {
        return this.videoSrc1440;
    }
    
    public AdLayout setVideoSrc1440(final String videoSrc1440) {
        this.videoSrc1440 = videoSrc1440;
        return this;
    }
    
    public String getVideoSrc2160() {
        return this.videoSrc2160;
    }
    
    public AdLayout setVideoSrc2160(final String videoSrc2160) {
        this.videoSrc2160 = videoSrc2160;
        return this;
    }
    
    public String getVideoSrc240() {
        return this.videoSrc240;
    }
    
    public AdLayout setVideoSrc240(final String videoSrc240) {
        this.videoSrc240 = videoSrc240;
        return this;
    }
    
    public String getVideoSrc360() {
        return this.videoSrc360;
    }
    
    public AdLayout setVideoSrc360(final String videoSrc360) {
        this.videoSrc360 = videoSrc360;
        return this;
    }
    
    public String getVideoSrc480() {
        return this.videoSrc480;
    }
    
    public AdLayout setVideoSrc480(final String videoSrc480) {
        this.videoSrc480 = videoSrc480;
        return this;
    }
    
    public String getVideoSrc720() {
        return this.videoSrc720;
    }
    
    public AdLayout setVideoSrc720(final String videoSrc720) {
        this.videoSrc720 = videoSrc720;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.iconSrc2x, this.iconSrc, this.description, this.imageSrc, this.video, this.title, this.post, this.repeatVideo, this.costType, this.linkUrl, this.videoSrc2160, this.imageSrc2x, this.clipsList, this.id, this.videoImageSrc2x, this.linkButton, this.goalType, this.videoSrc360, this.videoSrc240, this.social, this.videoSrc480, this.campaignId, this.previewLink, this.videoSrc720, this.storiesData, this.videoSrc1440, this.linkTitle, this.videoDuration, this.okved, this.videoSrc1080, this.ageRestriction, this.linkType, this.adFormat, this.linkDomain, this.videoImageSrc);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AdLayout adLayout = (AdLayout)o;
        return Objects.equals(this.storiesData, adLayout.storiesData) && Objects.equals(this.videoDuration, adLayout.videoDuration) && Objects.equals(this.goalType, adLayout.goalType) && Objects.equals(this.iconSrc2x, adLayout.iconSrc2x) && Objects.equals(this.costType, adLayout.costType) && Objects.equals(this.description, adLayout.description) && Objects.equals(this.video, adLayout.video) && Objects.equals(this.videoImageSrc, adLayout.videoImageSrc) && Objects.equals(this.title, adLayout.title) && Objects.equals(this.previewLink, adLayout.previewLink) && Objects.equals(this.videoSrc1080, adLayout.videoSrc1080) && Objects.equals(this.post, adLayout.post) && Objects.equals(this.iconSrc, adLayout.iconSrc) && Objects.equals(this.linkUrl, adLayout.linkUrl) && Objects.equals(this.videoSrc1440, adLayout.videoSrc1440) && Objects.equals(this.id, adLayout.id) && Objects.equals(this.campaignId, adLayout.campaignId) && Objects.equals(this.adFormat, adLayout.adFormat) && Objects.equals(this.linkButton, adLayout.linkButton) && Objects.equals(this.social, adLayout.social) && Objects.equals(this.linkTitle, adLayout.linkTitle) && Objects.equals(this.videoSrc480, adLayout.videoSrc480) && Objects.equals(this.imageSrc, adLayout.imageSrc) && Objects.equals(this.linkDomain, adLayout.linkDomain) && Objects.equals(this.videoSrc240, adLayout.videoSrc240) && Objects.equals(this.videoSrc360, adLayout.videoSrc360) && Objects.equals(this.linkType, adLayout.linkType) && Objects.equals(this.imageSrc2x, adLayout.imageSrc2x) && Objects.equals(this.okved, adLayout.okved) && Objects.equals(this.videoSrc720, adLayout.videoSrc720) && Objects.equals(this.videoImageSrc2x, adLayout.videoImageSrc2x) && Objects.equals(this.videoSrc2160, adLayout.videoSrc2160) && Objects.equals(this.ageRestriction, adLayout.ageRestriction) && Objects.equals(this.clipsList, adLayout.clipsList) && Objects.equals(this.repeatVideo, adLayout.repeatVideo);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AdLayout{");
        sb.append("storiesData=").append(this.storiesData);
        sb.append(", videoDuration=").append(this.videoDuration);
        sb.append(", goalType=").append(this.goalType);
        sb.append(", iconSrc2x='").append(this.iconSrc2x).append("'");
        sb.append(", costType=").append(this.costType);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", video=").append(this.video);
        sb.append(", videoImageSrc='").append(this.videoImageSrc).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", previewLink='").append(this.previewLink).append("'");
        sb.append(", videoSrc1080='").append(this.videoSrc1080).append("'");
        sb.append(", post=").append(this.post);
        sb.append(", iconSrc='").append(this.iconSrc).append("'");
        sb.append(", linkUrl=").append(this.linkUrl);
        sb.append(", videoSrc1440='").append(this.videoSrc1440).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", campaignId=").append(this.campaignId);
        sb.append(", adFormat=").append(this.adFormat);
        sb.append(", linkButton='").append(this.linkButton).append("'");
        sb.append(", social=").append(this.social);
        sb.append(", linkTitle='").append(this.linkTitle).append("'");
        sb.append(", videoSrc480='").append(this.videoSrc480).append("'");
        sb.append(", imageSrc=").append(this.imageSrc);
        sb.append(", linkDomain='").append(this.linkDomain).append("'");
        sb.append(", videoSrc240='").append(this.videoSrc240).append("'");
        sb.append(", videoSrc360='").append(this.videoSrc360).append("'");
        sb.append(", linkType=").append(this.linkType);
        sb.append(", imageSrc2x=").append(this.imageSrc2x);
        sb.append(", okved='").append(this.okved).append("'");
        sb.append(", videoSrc720='").append(this.videoSrc720).append("'");
        sb.append(", videoImageSrc2x='").append(this.videoImageSrc2x).append("'");
        sb.append(", videoSrc2160='").append(this.videoSrc2160).append("'");
        sb.append(", ageRestriction=").append(this.ageRestriction);
        sb.append(", clipsList=").append(this.clipsList);
        sb.append(", repeatVideo=").append(this.repeatVideo);
        sb.append('}');
        return sb.toString();
    }
}
