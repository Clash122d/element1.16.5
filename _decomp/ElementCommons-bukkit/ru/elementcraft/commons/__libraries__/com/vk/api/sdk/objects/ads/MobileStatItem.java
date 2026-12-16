// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MobileStatItem implements Validable
{
    @SerializedName("key")
    private String key;
    @SerializedName("value")
    private Number value;
    
    public String getKey() {
        return this.key;
    }
    
    public MobileStatItem setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public Number getValue() {
        return this.value;
    }
    
    public MobileStatItem setValue(final Number value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value, this.key);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MobileStatItem mobileStatItem = (MobileStatItem)o;
        return Objects.equals(this.value, mobileStatItem.value) && Objects.equals(this.key, mobileStatItem.key);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MobileStatItem{");
        sb.append("value=").append(this.value);
        sb.append(", key='").append(this.key).append("'");
        sb.append('}');
        return sb.toString();
    }
}
