// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.Video;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Sticker;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages.WikipageFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketAlbum;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Link;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.Doc;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentAttachment implements Validable
{
    @SerializedName("audio")
    private Audio audio;
    @SerializedName("doc")
    private Doc doc;
    @SerializedName("graffiti")
    private Graffiti graffiti;
    @SerializedName("link")
    private Link link;
    @SerializedName("market")
    private MarketItem market;
    @SerializedName("market_market_album")
    private MarketAlbum marketMarketAlbum;
    @SerializedName("note")
    private AttachedNote note;
    @SerializedName("page")
    private WikipageFull page;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("sticker")
    private Sticker sticker;
    @SerializedName("type")
    @Required
    private CommentAttachmentType type;
    @SerializedName("video")
    private Video video;
    
    public Audio getAudio() {
        return this.audio;
    }
    
    public CommentAttachment setAudio(final Audio audio) {
        this.audio = audio;
        return this;
    }
    
    public Doc getDoc() {
        return this.doc;
    }
    
    public CommentAttachment setDoc(final Doc doc) {
        this.doc = doc;
        return this;
    }
    
    public Graffiti getGraffiti() {
        return this.graffiti;
    }
    
    public CommentAttachment setGraffiti(final Graffiti graffiti) {
        this.graffiti = graffiti;
        return this;
    }
    
    public Link getLink() {
        return this.link;
    }
    
    public CommentAttachment setLink(final Link link) {
        this.link = link;
        return this;
    }
    
    public MarketItem getMarket() {
        return this.market;
    }
    
    public CommentAttachment setMarket(final MarketItem market) {
        this.market = market;
        return this;
    }
    
    public MarketAlbum getMarketMarketAlbum() {
        return this.marketMarketAlbum;
    }
    
    public CommentAttachment setMarketMarketAlbum(final MarketAlbum marketMarketAlbum) {
        this.marketMarketAlbum = marketMarketAlbum;
        return this;
    }
    
    public AttachedNote getNote() {
        return this.note;
    }
    
    public CommentAttachment setNote(final AttachedNote note) {
        this.note = note;
        return this;
    }
    
    public WikipageFull getPage() {
        return this.page;
    }
    
    public CommentAttachment setPage(final WikipageFull page) {
        this.page = page;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public CommentAttachment setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public Sticker getSticker() {
        return this.sticker;
    }
    
    public CommentAttachment setSticker(final Sticker sticker) {
        this.sticker = sticker;
        return this;
    }
    
    public CommentAttachmentType getType() {
        return this.type;
    }
    
    public CommentAttachment setType(final CommentAttachmentType type) {
        this.type = type;
        return this;
    }
    
    public Video getVideo() {
        return this.video;
    }
    
    public CommentAttachment setVideo(final Video video) {
        this.video = video;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.market, this.note, this.marketMarketAlbum, this.link, this.sticker, this.doc, this.photo, this.graffiti, this.audio, this.page, this.video, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentAttachment commentAttachment = (CommentAttachment)o;
        return Objects.equals(this.market, commentAttachment.market) && Objects.equals(this.note, commentAttachment.note) && Objects.equals(this.link, commentAttachment.link) && Objects.equals(this.marketMarketAlbum, commentAttachment.marketMarketAlbum) && Objects.equals(this.sticker, commentAttachment.sticker) && Objects.equals(this.doc, commentAttachment.doc) && Objects.equals(this.photo, commentAttachment.photo) && Objects.equals(this.graffiti, commentAttachment.graffiti) && Objects.equals(this.audio, commentAttachment.audio) && Objects.equals(this.page, commentAttachment.page) && Objects.equals(this.video, commentAttachment.video) && Objects.equals(this.type, commentAttachment.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentAttachment{");
        sb.append("market=").append(this.market);
        sb.append(", note=").append(this.note);
        sb.append(", link=").append(this.link);
        sb.append(", marketMarketAlbum=").append(this.marketMarketAlbum);
        sb.append(", sticker=").append(this.sticker);
        sb.append(", doc=").append(this.doc);
        sb.append(", photo=").append(this.photo);
        sb.append(", graffiti=").append(this.graffiti);
        sb.append(", audio=").append(this.audio);
        sb.append(", page=").append(this.page);
        sb.append(", video=").append(this.video);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
