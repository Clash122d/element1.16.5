// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoTag implements Validable
{
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("description")
    private String description;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("placer_id")
    @Required
    private Integer placerId;
    @SerializedName("tagged_name")
    @Required
    private String taggedName;
    @SerializedName("user_id")
    @Required
    private Long userId;
    @SerializedName("viewed")
    @Required
    private BoolInt viewed;
    @SerializedName("x")
    @Required
    private Number x;
    @SerializedName("x2")
    @Required
    private Number x2;
    @SerializedName("y")
    @Required
    private Number y;
    @SerializedName("y2")
    @Required
    private Number y2;
    
    public Integer getDate() {
        return this.date;
    }
    
    public PhotoTag setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public PhotoTag setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public PhotoTag setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getPlacerId() {
        return this.placerId;
    }
    
    public PhotoTag setPlacerId(final Integer placerId) {
        this.placerId = placerId;
        return this;
    }
    
    public String getTaggedName() {
        return this.taggedName;
    }
    
    public PhotoTag setTaggedName(final String taggedName) {
        this.taggedName = taggedName;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public PhotoTag setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    public boolean isViewed() {
        return this.viewed == BoolInt.YES;
    }
    
    public BoolInt getViewed() {
        return this.viewed;
    }
    
    public Number getX() {
        return this.x;
    }
    
    public PhotoTag setX(final Number x) {
        this.x = x;
        return this;
    }
    
    public Number getX2() {
        return this.x2;
    }
    
    public PhotoTag setX2(final Number x2) {
        this.x2 = x2;
        return this;
    }
    
    public Number getY() {
        return this.y;
    }
    
    public PhotoTag setY(final Number y) {
        this.y = y;
        return this;
    }
    
    public Number getY2() {
        return this.y2;
    }
    
    public PhotoTag setY2(final Number y2) {
        this.y2 = y2;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.viewed, this.taggedName, this.x, this.description, this.y, this.y2, this.x2, this.id, this.placerId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoTag photoTag = (PhotoTag)o;
        return Objects.equals(this.date, photoTag.date) && Objects.equals(this.taggedName, photoTag.taggedName) && Objects.equals(this.userId, photoTag.userId) && Objects.equals(this.viewed, photoTag.viewed) && Objects.equals(this.x, photoTag.x) && Objects.equals(this.description, photoTag.description) && Objects.equals(this.y, photoTag.y) && Objects.equals(this.y2, photoTag.y2) && Objects.equals(this.x2, photoTag.x2) && Objects.equals(this.id, photoTag.id) && Objects.equals(this.placerId, photoTag.placerId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoTag{");
        sb.append("date=").append(this.date);
        sb.append(", taggedName='").append(this.taggedName).append("'");
        sb.append(", userId=").append(this.userId);
        sb.append(", viewed=").append(this.viewed);
        sb.append(", x=").append(this.x);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", y=").append(this.y);
        sb.append(", y2=").append(this.y2);
        sb.append(", x2=").append(this.x2);
        sb.append(", id=").append(this.id);
        sb.append(", placerId=").append(this.placerId);
        sb.append('}');
        return sb.toString();
    }
}
