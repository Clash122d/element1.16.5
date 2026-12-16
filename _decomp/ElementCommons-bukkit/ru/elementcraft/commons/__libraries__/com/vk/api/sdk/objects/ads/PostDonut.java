// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostDonut implements Validable
{
    @SerializedName("is_donut")
    private Boolean isDonut;
    
    public Boolean getIsDonut() {
        return this.isDonut;
    }
    
    public PostDonut setIsDonut(final Boolean isDonut) {
        this.isDonut = isDonut;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isDonut);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostDonut postDonut = (PostDonut)o;
        return Objects.equals(this.isDonut, postDonut.isDonut);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostDonut{");
        sb.append("isDonut=").append(this.isDonut);
        sb.append('}');
        return sb.toString();
    }
}
