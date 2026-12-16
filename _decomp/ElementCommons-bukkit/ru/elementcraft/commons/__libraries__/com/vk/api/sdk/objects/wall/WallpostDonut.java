// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WallpostDonut implements Validable
{
    @SerializedName("can_publish_free_copy")
    private Boolean canPublishFreeCopy;
    @SerializedName("edit_mode")
    private WallpostDonutEditMode editMode;
    @SerializedName("is_donut")
    @Required
    private Boolean isDonut;
    @SerializedName("paid_duration")
    private Integer paidDuration;
    @SerializedName("placeholder")
    private WallpostDonutPlaceholder placeholder;
    
    public Boolean getCanPublishFreeCopy() {
        return this.canPublishFreeCopy;
    }
    
    public WallpostDonut setCanPublishFreeCopy(final Boolean canPublishFreeCopy) {
        this.canPublishFreeCopy = canPublishFreeCopy;
        return this;
    }
    
    public WallpostDonutEditMode getEditMode() {
        return this.editMode;
    }
    
    public WallpostDonut setEditMode(final WallpostDonutEditMode editMode) {
        this.editMode = editMode;
        return this;
    }
    
    public Boolean getIsDonut() {
        return this.isDonut;
    }
    
    public WallpostDonut setIsDonut(final Boolean isDonut) {
        this.isDonut = isDonut;
        return this;
    }
    
    public Integer getPaidDuration() {
        return this.paidDuration;
    }
    
    public WallpostDonut setPaidDuration(final Integer paidDuration) {
        this.paidDuration = paidDuration;
        return this;
    }
    
    public WallpostDonutPlaceholder getPlaceholder() {
        return this.placeholder;
    }
    
    public WallpostDonut setPlaceholder(final WallpostDonutPlaceholder placeholder) {
        this.placeholder = placeholder;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isDonut, this.editMode, this.canPublishFreeCopy, this.paidDuration, this.placeholder);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallpostDonut wallpostDonut = (WallpostDonut)o;
        return Objects.equals(this.isDonut, wallpostDonut.isDonut) && Objects.equals(this.editMode, wallpostDonut.editMode) && Objects.equals(this.placeholder, wallpostDonut.placeholder) && Objects.equals(this.canPublishFreeCopy, wallpostDonut.canPublishFreeCopy) && Objects.equals(this.paidDuration, wallpostDonut.paidDuration);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallpostDonut{");
        sb.append("isDonut=").append(this.isDonut);
        sb.append(", editMode='").append(this.editMode).append("'");
        sb.append(", placeholder=").append(this.placeholder);
        sb.append(", canPublishFreeCopy=").append(this.canPublishFreeCopy);
        sb.append(", paidDuration=").append(this.paidDuration);
        sb.append('}');
        return sb.toString();
    }
}
