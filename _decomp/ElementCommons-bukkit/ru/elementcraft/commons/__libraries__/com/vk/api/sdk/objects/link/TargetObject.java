// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.link;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargetObject implements Validable
{
    @SerializedName("item_id")
    private Integer itemId;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("type")
    private String type;
    
    public Integer getItemId() {
        return this.itemId;
    }
    
    public TargetObject setItemId(final Integer itemId) {
        this.itemId = itemId;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public TargetObject setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public TargetObject setType(final String type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.itemId, this.ownerId, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargetObject targetObject = (TargetObject)o;
        return Objects.equals(this.itemId, targetObject.itemId) && Objects.equals(this.ownerId, targetObject.ownerId) && Objects.equals(this.type, targetObject.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargetObject{");
        sb.append("itemId=").append(this.itemId);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
