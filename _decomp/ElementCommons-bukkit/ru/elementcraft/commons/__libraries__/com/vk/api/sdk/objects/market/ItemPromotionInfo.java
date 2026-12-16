// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemPromotionInfo implements Validable
{
    @SerializedName("is_available")
    private Boolean isAvailable;
    
    public Boolean getIsAvailable() {
        return this.isAvailable;
    }
    
    public ItemPromotionInfo setIsAvailable(final Boolean isAvailable) {
        this.isAvailable = isAvailable;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isAvailable);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemPromotionInfo itemPromotionInfo = (ItemPromotionInfo)o;
        return Objects.equals(this.isAvailable, itemPromotionInfo.isAvailable);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemPromotionInfo{");
        sb.append("isAvailable=").append(this.isAvailable);
        sb.append('}');
        return sb.toString();
    }
}
