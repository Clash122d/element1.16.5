// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WallCommentDonut implements Validable
{
    @SerializedName("is_don")
    private Boolean isDon;
    @SerializedName("placeholder")
    private WallCommentDonutPlaceholder placeholder;
    
    public Boolean getIsDon() {
        return this.isDon;
    }
    
    public WallCommentDonut setIsDon(final Boolean isDon) {
        this.isDon = isDon;
        return this;
    }
    
    public WallCommentDonutPlaceholder getPlaceholder() {
        return this.placeholder;
    }
    
    public WallCommentDonut setPlaceholder(final WallCommentDonutPlaceholder placeholder) {
        this.placeholder = placeholder;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isDon, this.placeholder);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallCommentDonut wallCommentDonut = (WallCommentDonut)o;
        return Objects.equals(this.isDon, wallCommentDonut.isDon) && Objects.equals(this.placeholder, wallCommentDonut.placeholder);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallCommentDonut{");
        sb.append("isDon=").append(this.isDon);
        sb.append(", placeholder=").append(this.placeholder);
        sb.append('}');
        return sb.toString();
    }
}
