// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.Story;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Sticker;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.Poll;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketAlbum;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.gifts.Layout;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.Doc;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.calls.Call;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MessageAttachment implements Validable
{
    @SerializedName("audio")
    private Audio audio;
    @SerializedName("audio_message")
    private AudioMessage audioMessage;
    @SerializedName("call")
    private Call call;
    @SerializedName("doc")
    private Doc doc;
    @SerializedName("gift")
    private Layout gift;
    @SerializedName("graffiti")
    private Graffiti graffiti;
    @SerializedName("market")
    private MarketItem market;
    @SerializedName("market_market_album")
    private MarketAlbum marketMarketAlbum;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("poll")
    private Poll poll;
    @SerializedName("sticker")
    private Sticker sticker;
    @SerializedName("story")
    private Story story;
    @SerializedName("type")
    @Required
    private MessageAttachmentType type;
    @SerializedName("wall_reply")
    private WallComment wallReply;
    
    public Audio getAudio() {
        return this.audio;
    }
    
    public MessageAttachment setAudio(final Audio audio) {
        this.audio = audio;
        return this;
    }
    
    public AudioMessage getAudioMessage() {
        return this.audioMessage;
    }
    
    public MessageAttachment setAudioMessage(final AudioMessage audioMessage) {
        this.audioMessage = audioMessage;
        return this;
    }
    
    public Call getCall() {
        return this.call;
    }
    
    public MessageAttachment setCall(final Call call) {
        this.call = call;
        return this;
    }
    
    public Doc getDoc() {
        return this.doc;
    }
    
    public MessageAttachment setDoc(final Doc doc) {
        this.doc = doc;
        return this;
    }
    
    public Layout getGift() {
        return this.gift;
    }
    
    public MessageAttachment setGift(final Layout gift) {
        this.gift = gift;
        return this;
    }
    
    public Graffiti getGraffiti() {
        return this.graffiti;
    }
    
    public MessageAttachment setGraffiti(final Graffiti graffiti) {
        this.graffiti = graffiti;
        return this;
    }
    
    public MarketItem getMarket() {
        return this.market;
    }
    
    public MessageAttachment setMarket(final MarketItem market) {
        this.market = market;
        return this;
    }
    
    public MarketAlbum getMarketMarketAlbum() {
        return this.marketMarketAlbum;
    }
    
    public MessageAttachment setMarketMarketAlbum(final MarketAlbum marketMarketAlbum) {
        this.marketMarketAlbum = marketMarketAlbum;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public MessageAttachment setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public Poll getPoll() {
        return this.poll;
    }
    
    public MessageAttachment setPoll(final Poll poll) {
        this.poll = poll;
        return this;
    }
    
    public Sticker getSticker() {
        return this.sticker;
    }
    
    public MessageAttachment setSticker(final Sticker sticker) {
        this.sticker = sticker;
        return this;
    }
    
    public Story getStory() {
        return this.story;
    }
    
    public MessageAttachment setStory(final Story story) {
        this.story = story;
        return this;
    }
    
    public MessageAttachmentType getType() {
        return this.type;
    }
    
    public MessageAttachment setType(final MessageAttachmentType type) {
        this.type = type;
        return this;
    }
    
    public WallComment getWallReply() {
        return this.wallReply;
    }
    
    public MessageAttachment setWallReply(final WallComment wallReply) {
        this.wallReply = wallReply;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.gift, this.wallReply, this.marketMarketAlbum, this.sticker, this.photo, this.poll, this.audioMessage, this.type, this.call, this.market, this.doc, this.graffiti, this.audio, this.story);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageAttachment messageAttachment = (MessageAttachment)o;
        return Objects.equals(this.gift, messageAttachment.gift) && Objects.equals(this.marketMarketAlbum, messageAttachment.marketMarketAlbum) && Objects.equals(this.sticker, messageAttachment.sticker) && Objects.equals(this.photo, messageAttachment.photo) && Objects.equals(this.poll, messageAttachment.poll) && Objects.equals(this.audioMessage, messageAttachment.audioMessage) && Objects.equals(this.type, messageAttachment.type) && Objects.equals(this.call, messageAttachment.call) && Objects.equals(this.market, messageAttachment.market) && Objects.equals(this.wallReply, messageAttachment.wallReply) && Objects.equals(this.doc, messageAttachment.doc) && Objects.equals(this.graffiti, messageAttachment.graffiti) && Objects.equals(this.audio, messageAttachment.audio) && Objects.equals(this.story, messageAttachment.story);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MessageAttachment{");
        sb.append("gift=").append(this.gift);
        sb.append(", marketMarketAlbum=").append(this.marketMarketAlbum);
        sb.append(", sticker=").append(this.sticker);
        sb.append(", photo=").append(this.photo);
        sb.append(", poll=").append(this.poll);
        sb.append(", audioMessage=").append(this.audioMessage);
        sb.append(", type=").append(this.type);
        sb.append(", call=").append(this.call);
        sb.append(", market=").append(this.market);
        sb.append(", wallReply=").append(this.wallReply);
        sb.append(", doc=").append(this.doc);
        sb.append(", graffiti=").append(this.graffiti);
        sb.append(", audio=").append(this.audio);
        sb.append(", story=").append(this.story);
        sb.append('}');
        return sb.toString();
    }
}
