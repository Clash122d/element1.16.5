// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.Poll;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Link;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.AppMin;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ClickableSticker implements Validable
{
    @SerializedName("app")
    private AppMin app;
    @SerializedName("app_context")
    private String appContext;
    @SerializedName("audio")
    private Audio audio;
    @SerializedName("audio_start_time")
    private Integer audioStartTime;
    @SerializedName("clickable_area")
    @Required
    private List<ClickableArea> clickableArea;
    @SerializedName("clip_id")
    private Integer clipId;
    @SerializedName("color")
    private String color;
    @SerializedName("has_new_interactions")
    private Boolean hasNewInteractions;
    @SerializedName("hashtag")
    private String hashtag;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_broadcast_notify_allowed")
    private Boolean isBroadcastNotifyAllowed;
    @SerializedName("link_object")
    private Link linkObject;
    @SerializedName("market_item")
    private MarketItem marketItem;
    @SerializedName("mention")
    private String mention;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("place_id")
    private Integer placeId;
    @SerializedName("poll")
    private Poll poll;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("post_owner_id")
    private Long postOwnerId;
    @SerializedName("question")
    private String question;
    @SerializedName("question_button")
    private String questionButton;
    @SerializedName("situational_app_url")
    private String situationalAppUrl;
    @SerializedName("situational_theme_id")
    private Integer situationalThemeId;
    @SerializedName("sticker_id")
    private Integer stickerId;
    @SerializedName("sticker_pack_id")
    private Integer stickerPackId;
    @SerializedName("story_id")
    private Integer storyId;
    @SerializedName("style")
    private ClickableStickerStyle style;
    @SerializedName("subtype")
    private ClickableStickerSubtype subtype;
    @SerializedName("tooltip_text")
    private String tooltipText;
    @SerializedName("type")
    @Required
    private ClickableStickerType type;
    
    public AppMin getApp() {
        return this.app;
    }
    
    public ClickableSticker setApp(final AppMin app) {
        this.app = app;
        return this;
    }
    
    public String getAppContext() {
        return this.appContext;
    }
    
    public ClickableSticker setAppContext(final String appContext) {
        this.appContext = appContext;
        return this;
    }
    
    public Audio getAudio() {
        return this.audio;
    }
    
    public ClickableSticker setAudio(final Audio audio) {
        this.audio = audio;
        return this;
    }
    
    public Integer getAudioStartTime() {
        return this.audioStartTime;
    }
    
    public ClickableSticker setAudioStartTime(final Integer audioStartTime) {
        this.audioStartTime = audioStartTime;
        return this;
    }
    
    public List<ClickableArea> getClickableArea() {
        return this.clickableArea;
    }
    
    public ClickableSticker setClickableArea(final List<ClickableArea> clickableArea) {
        this.clickableArea = clickableArea;
        return this;
    }
    
    public Integer getClipId() {
        return this.clipId;
    }
    
    public ClickableSticker setClipId(final Integer clipId) {
        this.clipId = clipId;
        return this;
    }
    
    public String getColor() {
        return this.color;
    }
    
    public ClickableSticker setColor(final String color) {
        this.color = color;
        return this;
    }
    
    public Boolean getHasNewInteractions() {
        return this.hasNewInteractions;
    }
    
    public ClickableSticker setHasNewInteractions(final Boolean hasNewInteractions) {
        this.hasNewInteractions = hasNewInteractions;
        return this;
    }
    
    public String getHashtag() {
        return this.hashtag;
    }
    
    public ClickableSticker setHashtag(final String hashtag) {
        this.hashtag = hashtag;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public ClickableSticker setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsBroadcastNotifyAllowed() {
        return this.isBroadcastNotifyAllowed;
    }
    
    public ClickableSticker setIsBroadcastNotifyAllowed(final Boolean isBroadcastNotifyAllowed) {
        this.isBroadcastNotifyAllowed = isBroadcastNotifyAllowed;
        return this;
    }
    
    public Link getLinkObject() {
        return this.linkObject;
    }
    
    public ClickableSticker setLinkObject(final Link linkObject) {
        this.linkObject = linkObject;
        return this;
    }
    
    public MarketItem getMarketItem() {
        return this.marketItem;
    }
    
    public ClickableSticker setMarketItem(final MarketItem marketItem) {
        this.marketItem = marketItem;
        return this;
    }
    
    public String getMention() {
        return this.mention;
    }
    
    public ClickableSticker setMention(final String mention) {
        this.mention = mention;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public ClickableSticker setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getPlaceId() {
        return this.placeId;
    }
    
    public ClickableSticker setPlaceId(final Integer placeId) {
        this.placeId = placeId;
        return this;
    }
    
    public Poll getPoll() {
        return this.poll;
    }
    
    public ClickableSticker setPoll(final Poll poll) {
        this.poll = poll;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public ClickableSticker setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Long getPostOwnerId() {
        return this.postOwnerId;
    }
    
    public ClickableSticker setPostOwnerId(final Long postOwnerId) {
        this.postOwnerId = postOwnerId;
        return this;
    }
    
    public String getQuestion() {
        return this.question;
    }
    
    public ClickableSticker setQuestion(final String question) {
        this.question = question;
        return this;
    }
    
    public String getQuestionButton() {
        return this.questionButton;
    }
    
    public ClickableSticker setQuestionButton(final String questionButton) {
        this.questionButton = questionButton;
        return this;
    }
    
    public String getSituationalAppUrl() {
        return this.situationalAppUrl;
    }
    
    public ClickableSticker setSituationalAppUrl(final String situationalAppUrl) {
        this.situationalAppUrl = situationalAppUrl;
        return this;
    }
    
    public Integer getSituationalThemeId() {
        return this.situationalThemeId;
    }
    
    public ClickableSticker setSituationalThemeId(final Integer situationalThemeId) {
        this.situationalThemeId = situationalThemeId;
        return this;
    }
    
    public Integer getStickerId() {
        return this.stickerId;
    }
    
    public ClickableSticker setStickerId(final Integer stickerId) {
        this.stickerId = stickerId;
        return this;
    }
    
    public Integer getStickerPackId() {
        return this.stickerPackId;
    }
    
    public ClickableSticker setStickerPackId(final Integer stickerPackId) {
        this.stickerPackId = stickerPackId;
        return this;
    }
    
    public Integer getStoryId() {
        return this.storyId;
    }
    
    public ClickableSticker setStoryId(final Integer storyId) {
        this.storyId = storyId;
        return this;
    }
    
    public ClickableStickerStyle getStyle() {
        return this.style;
    }
    
    public ClickableSticker setStyle(final ClickableStickerStyle style) {
        this.style = style;
        return this;
    }
    
    public ClickableStickerSubtype getSubtype() {
        return this.subtype;
    }
    
    public ClickableSticker setSubtype(final ClickableStickerSubtype subtype) {
        this.subtype = subtype;
        return this;
    }
    
    public String getTooltipText() {
        return this.tooltipText;
    }
    
    public ClickableSticker setTooltipText(final String tooltipText) {
        this.tooltipText = tooltipText;
        return this;
    }
    
    public ClickableStickerType getType() {
        return this.type;
    }
    
    public ClickableSticker setType(final ClickableStickerType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.storyId, this.hasNewInteractions, this.color, this.placeId, this.poll, this.ownerId, this.type, this.situationalAppUrl, this.mention, this.stickerId, this.subtype, this.clickableArea, this.clipId, this.audio, this.id, this.hashtag, this.situationalThemeId, this.app, this.isBroadcastNotifyAllowed, this.question, this.tooltipText, this.audioStartTime, this.postOwnerId, this.postId, this.questionButton, this.linkObject, this.appContext, this.style, this.marketItem, this.stickerPackId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClickableSticker clickableSticker = (ClickableSticker)o;
        return Objects.equals(this.stickerPackId, clickableSticker.stickerPackId) && Objects.equals(this.isBroadcastNotifyAllowed, clickableSticker.isBroadcastNotifyAllowed) && Objects.equals(this.color, clickableSticker.color) && Objects.equals(this.postOwnerId, clickableSticker.postOwnerId) && Objects.equals(this.ownerId, clickableSticker.ownerId) && Objects.equals(this.storyId, clickableSticker.storyId) && Objects.equals(this.marketItem, clickableSticker.marketItem) && Objects.equals(this.poll, clickableSticker.poll) && Objects.equals(this.tooltipText, clickableSticker.tooltipText) && Objects.equals(this.type, clickableSticker.type) && Objects.equals(this.mention, clickableSticker.mention) && Objects.equals(this.appContext, clickableSticker.appContext) && Objects.equals(this.subtype, clickableSticker.subtype) && Objects.equals(this.situationalAppUrl, clickableSticker.situationalAppUrl) && Objects.equals(this.clickableArea, clickableSticker.clickableArea) && Objects.equals(this.audio, clickableSticker.audio) && Objects.equals(this.id, clickableSticker.id) && Objects.equals(this.audioStartTime, clickableSticker.audioStartTime) && Objects.equals(this.placeId, clickableSticker.placeId) && Objects.equals(this.questionButton, clickableSticker.questionButton) && Objects.equals(this.hashtag, clickableSticker.hashtag) && Objects.equals(this.app, clickableSticker.app) && Objects.equals(this.hasNewInteractions, clickableSticker.hasNewInteractions) && Objects.equals(this.stickerId, clickableSticker.stickerId) && Objects.equals(this.question, clickableSticker.question) && Objects.equals(this.situationalThemeId, clickableSticker.situationalThemeId) && Objects.equals(this.linkObject, clickableSticker.linkObject) && Objects.equals(this.postId, clickableSticker.postId) && Objects.equals(this.clipId, clickableSticker.clipId) && Objects.equals(this.style, clickableSticker.style);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ClickableSticker{");
        sb.append("stickerPackId=").append(this.stickerPackId);
        sb.append(", isBroadcastNotifyAllowed=").append(this.isBroadcastNotifyAllowed);
        sb.append(", color='").append(this.color).append("'");
        sb.append(", postOwnerId=").append(this.postOwnerId);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", storyId=").append(this.storyId);
        sb.append(", marketItem=").append(this.marketItem);
        sb.append(", poll=").append(this.poll);
        sb.append(", tooltipText='").append(this.tooltipText).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", mention='").append(this.mention).append("'");
        sb.append(", appContext='").append(this.appContext).append("'");
        sb.append(", subtype='").append(this.subtype).append("'");
        sb.append(", situationalAppUrl='").append(this.situationalAppUrl).append("'");
        sb.append(", clickableArea=").append(this.clickableArea);
        sb.append(", audio=").append(this.audio);
        sb.append(", id=").append(this.id);
        sb.append(", audioStartTime=").append(this.audioStartTime);
        sb.append(", placeId=").append(this.placeId);
        sb.append(", questionButton='").append(this.questionButton).append("'");
        sb.append(", hashtag='").append(this.hashtag).append("'");
        sb.append(", app=").append(this.app);
        sb.append(", hasNewInteractions=").append(this.hasNewInteractions);
        sb.append(", stickerId=").append(this.stickerId);
        sb.append(", question='").append(this.question).append("'");
        sb.append(", situationalThemeId=").append(this.situationalThemeId);
        sb.append(", linkObject=").append(this.linkObject);
        sb.append(", postId=").append(this.postId);
        sb.append(", clipId=").append(this.clipId);
        sb.append(", style='").append(this.style).append("'");
        sb.append('}');
        return sb.toString();
    }
}
