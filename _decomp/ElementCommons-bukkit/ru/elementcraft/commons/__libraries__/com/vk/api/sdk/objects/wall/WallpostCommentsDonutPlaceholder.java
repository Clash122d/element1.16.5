// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WallpostCommentsDonutPlaceholder implements Validable
{
    @SerializedName("text")
    @Required
    private String text;
    
    public String getText() {
        return this.text;
    }
    
    public WallpostCommentsDonutPlaceholder setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallpostCommentsDonutPlaceholder wallpostCommentsDonutPlaceholder = (WallpostCommentsDonutPlaceholder)o;
        return Objects.equals(this.text, wallpostCommentsDonutPlaceholder.text);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallpostCommentsDonutPlaceholder{");
        sb.append("text='").append(this.text).append("'");
        sb.append('}');
        return sb.toString();
    }
}
