// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.AppMin;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class FeedItem implements Validable
{
    @SerializedName("app")
    private AppMin app;
    @SerializedName("grouped")
    private List<FeedItem> grouped;
    @SerializedName("has_unseen")
    private Boolean hasUnseen;
    @SerializedName("id")
    private String id;
    @SerializedName("name")
    private String name;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("promo_data")
    private PromoBlock promoData;
    @SerializedName("stories")
    private List<Story> stories;
    @SerializedName("track_code")
    private String trackCode;
    @SerializedName("type")
    @Required
    private FeedItemType type;
    
    public AppMin getApp() {
        return this.app;
    }
    
    public FeedItem setApp(final AppMin app) {
        this.app = app;
        return this;
    }
    
    public List<FeedItem> getGrouped() {
        return this.grouped;
    }
    
    public FeedItem setGrouped(final List<FeedItem> grouped) {
        this.grouped = grouped;
        return this;
    }
    
    public Boolean getHasUnseen() {
        return this.hasUnseen;
    }
    
    public FeedItem setHasUnseen(final Boolean hasUnseen) {
        this.hasUnseen = hasUnseen;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public FeedItem setId(final String id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public FeedItem setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public FeedItem setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public PromoBlock getPromoData() {
        return this.promoData;
    }
    
    public FeedItem setPromoData(final PromoBlock promoData) {
        this.promoData = promoData;
        return this;
    }
    
    public List<Story> getStories() {
        return this.stories;
    }
    
    public FeedItem setStories(final List<Story> stories) {
        this.stories = stories;
        return this;
    }
    
    public String getTrackCode() {
        return this.trackCode;
    }
    
    public FeedItem setTrackCode(final String trackCode) {
        this.trackCode = trackCode;
        return this;
    }
    
    public FeedItemType getType() {
        return this.type;
    }
    
    public FeedItem setType(final FeedItemType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.app, this.trackCode, this.grouped, this.stories, this.hasUnseen, this.name, this.id, this.ownerId, this.type, this.promoData);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FeedItem feedItem = (FeedItem)o;
        return Objects.equals(this.app, feedItem.app) && Objects.equals(this.promoData, feedItem.promoData) && Objects.equals(this.grouped, feedItem.grouped) && Objects.equals(this.stories, feedItem.stories) && Objects.equals(this.ownerId, feedItem.ownerId) && Objects.equals(this.name, feedItem.name) && Objects.equals(this.trackCode, feedItem.trackCode) && Objects.equals(this.id, feedItem.id) && Objects.equals(this.type, feedItem.type) && Objects.equals(this.hasUnseen, feedItem.hasUnseen);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("FeedItem{");
        sb.append("app=").append(this.app);
        sb.append(", promoData=").append(this.promoData);
        sb.append(", grouped=").append(this.grouped);
        sb.append(", stories=").append(this.stories);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", trackCode='").append(this.trackCode).append("'");
        sb.append(", id='").append(this.id).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", hasUnseen=").append(this.hasUnseen);
        sb.append('}');
        return sb.toString();
    }
}
