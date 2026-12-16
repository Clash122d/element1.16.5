// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketComment implements Validable, CallbackEvent
{
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("from_id")
    @Required
    private Long fromId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("market_owner_id")
    private Long marketOwnerId;
    @SerializedName("photo_id")
    private Integer photoId;
    @SerializedName("text")
    private String text;
    
    public Integer getDate() {
        return this.date;
    }
    
    public MarketComment setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public MarketComment setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public MarketComment setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getMarketOwnerId() {
        return this.marketOwnerId;
    }
    
    public MarketComment setMarketOwnerId(final Long marketOwnerId) {
        this.marketOwnerId = marketOwnerId;
        return this;
    }
    
    public Integer getPhotoId() {
        return this.photoId;
    }
    
    public MarketComment setPhotoId(final Integer photoId) {
        this.photoId = photoId;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public MarketComment setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.marketOwnerId, this.photoId, this.id, this.text, this.fromId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketComment marketComment = (MarketComment)o;
        return Objects.equals(this.date, marketComment.date) && Objects.equals(this.fromId, marketComment.fromId) && Objects.equals(this.photoId, marketComment.photoId) && Objects.equals(this.id, marketComment.id) && Objects.equals(this.text, marketComment.text) && Objects.equals(this.marketOwnerId, marketComment.marketOwnerId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketComment{");
        sb.append("date=").append(this.date);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", photoId=").append(this.photoId);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", marketOwnerId=").append(this.marketOwnerId);
        sb.append('}');
        return sb.toString();
    }
}
