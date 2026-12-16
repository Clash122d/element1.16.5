// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemBase implements Validable
{
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("feedback")
    private ItemWallpostFeedback feedback;
    @SerializedName("short_text_rate")
    private Number shortTextRate;
    @SerializedName("source_id")
    @Required
    private Long sourceId;
    @SerializedName("type")
    @Required
    private NewsfeedItemType type;
    
    public Integer getDate() {
        return this.date;
    }
    
    public ItemBase setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public ItemWallpostFeedback getFeedback() {
        return this.feedback;
    }
    
    public ItemBase setFeedback(final ItemWallpostFeedback feedback) {
        this.feedback = feedback;
        return this;
    }
    
    public Number getShortTextRate() {
        return this.shortTextRate;
    }
    
    public ItemBase setShortTextRate(final Number shortTextRate) {
        this.shortTextRate = shortTextRate;
        return this;
    }
    
    public Long getSourceId() {
        return this.sourceId;
    }
    
    public ItemBase setSourceId(final Long sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    
    public NewsfeedItemType getType() {
        return this.type;
    }
    
    public ItemBase setType(final NewsfeedItemType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.feedback, this.sourceId, this.shortTextRate, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemBase itemBase = (ItemBase)o;
        return Objects.equals(this.date, itemBase.date) && Objects.equals(this.feedback, itemBase.feedback) && Objects.equals(this.shortTextRate, itemBase.shortTextRate) && Objects.equals(this.sourceId, itemBase.sourceId) && Objects.equals(this.type, itemBase.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemBase{");
        sb.append("date=").append(this.date);
        sb.append(", feedback=").append(this.feedback);
        sb.append(", shortTextRate=").append(this.shortTextRate);
        sb.append(", sourceId=").append(this.sourceId);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
