// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.VideoAlbumFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.Poll;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages.WikipageFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notes.Note;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketAlbum;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Link;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupAttach;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.events.EventAttach;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.Doc;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.VideoFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.PhotoAlbum;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WallpostAttachment implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("album")
    private PhotoAlbum album;
    @SerializedName("app")
    private AppPost app;
    @SerializedName("audio")
    private Audio audio;
    @SerializedName("clip")
    private VideoFull clip;
    @SerializedName("doc")
    private Doc doc;
    @SerializedName("event")
    private EventAttach event;
    @SerializedName("graffiti")
    private Graffiti graffiti;
    @SerializedName("group")
    private GroupAttach group;
    @SerializedName("link")
    private Link link;
    @SerializedName("market")
    private MarketItem market;
    @SerializedName("market_album")
    private MarketAlbum marketAlbum;
    @SerializedName("note")
    private Note note;
    @SerializedName("page")
    private WikipageFull page;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("poll")
    private Poll poll;
    @SerializedName("posted_photo")
    private PostedPhoto postedPhoto;
    @SerializedName("type")
    @Required
    private WallpostAttachmentType type;
    @SerializedName("video")
    private VideoFull video;
    @SerializedName("video_playlist")
    private VideoAlbumFull videoPlaylist;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public WallpostAttachment setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public PhotoAlbum getAlbum() {
        return this.album;
    }
    
    public WallpostAttachment setAlbum(final PhotoAlbum album) {
        this.album = album;
        return this;
    }
    
    public AppPost getApp() {
        return this.app;
    }
    
    public WallpostAttachment setApp(final AppPost app) {
        this.app = app;
        return this;
    }
    
    public Audio getAudio() {
        return this.audio;
    }
    
    public WallpostAttachment setAudio(final Audio audio) {
        this.audio = audio;
        return this;
    }
    
    public VideoFull getClip() {
        return this.clip;
    }
    
    public WallpostAttachment setClip(final VideoFull clip) {
        this.clip = clip;
        return this;
    }
    
    public Doc getDoc() {
        return this.doc;
    }
    
    public WallpostAttachment setDoc(final Doc doc) {
        this.doc = doc;
        return this;
    }
    
    public EventAttach getEvent() {
        return this.event;
    }
    
    public WallpostAttachment setEvent(final EventAttach event) {
        this.event = event;
        return this;
    }
    
    public Graffiti getGraffiti() {
        return this.graffiti;
    }
    
    public WallpostAttachment setGraffiti(final Graffiti graffiti) {
        this.graffiti = graffiti;
        return this;
    }
    
    public GroupAttach getGroup() {
        return this.group;
    }
    
    public WallpostAttachment setGroup(final GroupAttach group) {
        this.group = group;
        return this;
    }
    
    public Link getLink() {
        return this.link;
    }
    
    public WallpostAttachment setLink(final Link link) {
        this.link = link;
        return this;
    }
    
    public MarketItem getMarket() {
        return this.market;
    }
    
    public WallpostAttachment setMarket(final MarketItem market) {
        this.market = market;
        return this;
    }
    
    public MarketAlbum getMarketAlbum() {
        return this.marketAlbum;
    }
    
    public WallpostAttachment setMarketAlbum(final MarketAlbum marketAlbum) {
        this.marketAlbum = marketAlbum;
        return this;
    }
    
    public Note getNote() {
        return this.note;
    }
    
    public WallpostAttachment setNote(final Note note) {
        this.note = note;
        return this;
    }
    
    public WikipageFull getPage() {
        return this.page;
    }
    
    public WallpostAttachment setPage(final WikipageFull page) {
        this.page = page;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public WallpostAttachment setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public Poll getPoll() {
        return this.poll;
    }
    
    public WallpostAttachment setPoll(final Poll poll) {
        this.poll = poll;
        return this;
    }
    
    public PostedPhoto getPostedPhoto() {
        return this.postedPhoto;
    }
    
    public WallpostAttachment setPostedPhoto(final PostedPhoto postedPhoto) {
        this.postedPhoto = postedPhoto;
        return this;
    }
    
    public WallpostAttachmentType getType() {
        return this.type;
    }
    
    public WallpostAttachment setType(final WallpostAttachmentType type) {
        this.type = type;
        return this;
    }
    
    public VideoFull getVideo() {
        return this.video;
    }
    
    public WallpostAttachment setVideo(final VideoFull video) {
        this.video = video;
        return this;
    }
    
    public VideoAlbumFull getVideoPlaylist() {
        return this.videoPlaylist;
    }
    
    public WallpostAttachment setVideoPlaylist(final VideoAlbumFull videoPlaylist) {
        this.videoPlaylist = videoPlaylist;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.app, this.note, this.album, this.link, this.photo, this.marketAlbum, this.poll, this.video, this.type, this.postedPhoto, this.market, this.videoPlaylist, this.accessKey, this.doc, this.graffiti, this.audio, this.page, this.event, this.clip, this.group);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallpostAttachment wallpostAttachment = (WallpostAttachment)o;
        return Objects.equals(this.app, wallpostAttachment.app) && Objects.equals(this.note, wallpostAttachment.note) && Objects.equals(this.marketAlbum, wallpostAttachment.marketAlbum) && Objects.equals(this.album, wallpostAttachment.album) && Objects.equals(this.link, wallpostAttachment.link) && Objects.equals(this.photo, wallpostAttachment.photo) && Objects.equals(this.poll, wallpostAttachment.poll) && Objects.equals(this.video, wallpostAttachment.video) && Objects.equals(this.type, wallpostAttachment.type) && Objects.equals(this.postedPhoto, wallpostAttachment.postedPhoto) && Objects.equals(this.videoPlaylist, wallpostAttachment.videoPlaylist) && Objects.equals(this.market, wallpostAttachment.market) && Objects.equals(this.accessKey, wallpostAttachment.accessKey) && Objects.equals(this.doc, wallpostAttachment.doc) && Objects.equals(this.graffiti, wallpostAttachment.graffiti) && Objects.equals(this.audio, wallpostAttachment.audio) && Objects.equals(this.page, wallpostAttachment.page) && Objects.equals(this.event, wallpostAttachment.event) && Objects.equals(this.clip, wallpostAttachment.clip) && Objects.equals(this.group, wallpostAttachment.group);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallpostAttachment{");
        sb.append("app=").append(this.app);
        sb.append(", note=").append(this.note);
        sb.append(", marketAlbum=").append(this.marketAlbum);
        sb.append(", album=").append(this.album);
        sb.append(", link=").append(this.link);
        sb.append(", photo=").append(this.photo);
        sb.append(", poll=").append(this.poll);
        sb.append(", video=").append(this.video);
        sb.append(", type=").append(this.type);
        sb.append(", postedPhoto=").append(this.postedPhoto);
        sb.append(", videoPlaylist=").append(this.videoPlaylist);
        sb.append(", market=").append(this.market);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", doc=").append(this.doc);
        sb.append(", graffiti=").append(this.graffiti);
        sb.append(", audio=").append(this.audio);
        sb.append(", page=").append(this.page);
        sb.append(", event=").append(this.event);
        sb.append(", clip=").append(this.clip);
        sb.append(", group=").append(this.group);
        sb.append('}');
        return sb.toString();
    }
}
