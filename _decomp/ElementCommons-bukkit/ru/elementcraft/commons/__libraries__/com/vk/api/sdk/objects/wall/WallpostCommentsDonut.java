// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WallpostCommentsDonut implements Validable
{
    @SerializedName("placeholder")
    private WallpostCommentsDonutPlaceholder placeholder;
    
    public WallpostCommentsDonutPlaceholder getPlaceholder() {
        return this.placeholder;
    }
    
    public WallpostCommentsDonut setPlaceholder(final WallpostCommentsDonutPlaceholder placeholder) {
        this.placeholder = placeholder;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.placeholder);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallpostCommentsDonut wallpostCommentsDonut = (WallpostCommentsDonut)o;
        return Objects.equals(this.placeholder, wallpostCommentsDonut.placeholder);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallpostCommentsDonut{");
        sb.append("placeholder=").append(this.placeholder);
        sb.append('}');
        return sb.toString();
    }
}
