// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.VideoFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Link;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Bookmark implements Validable
{
    @SerializedName("added_date")
    @Required
    private Integer addedDate;
    @SerializedName("link")
    private Link link;
    @SerializedName("post")
    private WallpostFull post;
    @SerializedName("product")
    private MarketItem product;
    @SerializedName("seen")
    @Required
    private Boolean seen;
    @SerializedName("tags")
    @Required
    private List<Tag> tags;
    @SerializedName("type")
    @Required
    private BookmarkType type;
    @SerializedName("video")
    private VideoFull video;
    
    public Integer getAddedDate() {
        return this.addedDate;
    }
    
    public Bookmark setAddedDate(final Integer addedDate) {
        this.addedDate = addedDate;
        return this;
    }
    
    public Link getLink() {
        return this.link;
    }
    
    public Bookmark setLink(final Link link) {
        this.link = link;
        return this;
    }
    
    public WallpostFull getPost() {
        return this.post;
    }
    
    public Bookmark setPost(final WallpostFull post) {
        this.post = post;
        return this;
    }
    
    public MarketItem getProduct() {
        return this.product;
    }
    
    public Bookmark setProduct(final MarketItem product) {
        this.product = product;
        return this;
    }
    
    public Boolean getSeen() {
        return this.seen;
    }
    
    public Bookmark setSeen(final Boolean seen) {
        this.seen = seen;
        return this;
    }
    
    public List<Tag> getTags() {
        return this.tags;
    }
    
    public Bookmark setTags(final List<Tag> tags) {
        this.tags = tags;
        return this;
    }
    
    public BookmarkType getType() {
        return this.type;
    }
    
    public Bookmark setType(final BookmarkType type) {
        this.type = type;
        return this;
    }
    
    public VideoFull getVideo() {
        return this.video;
    }
    
    public Bookmark setVideo(final VideoFull video) {
        this.video = video;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.product, this.addedDate, this.post, this.link, this.video, this.type, this.seen, this.tags);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Bookmark bookmark = (Bookmark)o;
        return Objects.equals(this.product, bookmark.product) && Objects.equals(this.post, bookmark.post) && Objects.equals(this.addedDate, bookmark.addedDate) && Objects.equals(this.link, bookmark.link) && Objects.equals(this.video, bookmark.video) && Objects.equals(this.type, bookmark.type) && Objects.equals(this.seen, bookmark.seen) && Objects.equals(this.tags, bookmark.tags);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Bookmark{");
        sb.append("product=").append(this.product);
        sb.append(", post=").append(this.post);
        sb.append(", addedDate=").append(this.addedDate);
        sb.append(", link=").append(this.link);
        sb.append(", video=").append(this.video);
        sb.append(", type=").append(this.type);
        sb.append(", seen=").append(this.seen);
        sb.append(", tags=").append(this.tags);
        sb.append('}');
        return sb.toString();
    }
}
