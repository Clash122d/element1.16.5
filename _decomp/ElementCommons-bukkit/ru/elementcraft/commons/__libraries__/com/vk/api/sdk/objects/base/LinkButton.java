// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.ButtonOneOf;

public class LinkButton implements ButtonOneOf, Validable
{
    @SerializedName("action")
    private LinkButtonAction action;
    @SerializedName("album_id")
    private Integer albumId;
    @SerializedName("artist_id")
    private String artistId;
    @SerializedName("audio_id")
    private Integer audioId;
    @SerializedName("block_id")
    private String blockId;
    @SerializedName("curator_id")
    private Integer curatorId;
    @SerializedName("hashtag")
    private String hashtag;
    @SerializedName("icon")
    private String icon;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("section_id")
    private String sectionId;
    @SerializedName("style")
    private LinkButtonStyle style;
    @SerializedName("title")
    private String title;
    
    public LinkButtonAction getAction() {
        return this.action;
    }
    
    public LinkButton setAction(final LinkButtonAction action) {
        this.action = action;
        return this;
    }
    
    public Integer getAlbumId() {
        return this.albumId;
    }
    
    public LinkButton setAlbumId(final Integer albumId) {
        this.albumId = albumId;
        return this;
    }
    
    public String getArtistId() {
        return this.artistId;
    }
    
    public LinkButton setArtistId(final String artistId) {
        this.artistId = artistId;
        return this;
    }
    
    public Integer getAudioId() {
        return this.audioId;
    }
    
    public LinkButton setAudioId(final Integer audioId) {
        this.audioId = audioId;
        return this;
    }
    
    public String getBlockId() {
        return this.blockId;
    }
    
    public LinkButton setBlockId(final String blockId) {
        this.blockId = blockId;
        return this;
    }
    
    public Integer getCuratorId() {
        return this.curatorId;
    }
    
    public LinkButton setCuratorId(final Integer curatorId) {
        this.curatorId = curatorId;
        return this;
    }
    
    public String getHashtag() {
        return this.hashtag;
    }
    
    public LinkButton setHashtag(final String hashtag) {
        this.hashtag = hashtag;
        return this;
    }
    
    public String getIcon() {
        return this.icon;
    }
    
    public LinkButton setIcon(final String icon) {
        this.icon = icon;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public LinkButton setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getSectionId() {
        return this.sectionId;
    }
    
    public LinkButton setSectionId(final String sectionId) {
        this.sectionId = sectionId;
        return this;
    }
    
    public LinkButtonStyle getStyle() {
        return this.style;
    }
    
    public LinkButton setStyle(final LinkButtonStyle style) {
        this.style = style;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public LinkButton setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.blockId, this.curatorId, this.audioId, this.icon, this.action, this.albumId, this.style, this.artistId, this.sectionId, this.ownerId, this.title, this.hashtag);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkButton linkButton = (LinkButton)o;
        return Objects.equals(this.sectionId, linkButton.sectionId) && Objects.equals(this.ownerId, linkButton.ownerId) && Objects.equals(this.curatorId, linkButton.curatorId) && Objects.equals(this.icon, linkButton.icon) && Objects.equals(this.action, linkButton.action) && Objects.equals(this.albumId, linkButton.albumId) && Objects.equals(this.style, linkButton.style) && Objects.equals(this.title, linkButton.title) && Objects.equals(this.artistId, linkButton.artistId) && Objects.equals(this.blockId, linkButton.blockId) && Objects.equals(this.audioId, linkButton.audioId) && Objects.equals(this.hashtag, linkButton.hashtag);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkButton{");
        sb.append("sectionId='").append(this.sectionId).append("'");
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", curatorId=").append(this.curatorId);
        sb.append(", icon='").append(this.icon).append("'");
        sb.append(", action=").append(this.action);
        sb.append(", albumId=").append(this.albumId);
        sb.append(", style=").append(this.style);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", artistId='").append(this.artistId).append("'");
        sb.append(", blockId='").append(this.blockId).append("'");
        sb.append(", audioId=").append(this.audioId);
        sb.append(", hashtag='").append(this.hashtag).append("'");
        sb.append('}');
        return sb.toString();
    }
}
