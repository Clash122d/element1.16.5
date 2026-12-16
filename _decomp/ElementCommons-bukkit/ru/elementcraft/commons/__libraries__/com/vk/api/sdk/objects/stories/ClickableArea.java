// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ClickableArea implements Validable
{
    @SerializedName("x")
    @Required
    private Integer x;
    @SerializedName("y")
    @Required
    private Integer y;
    
    public Integer getX() {
        return this.x;
    }
    
    public ClickableArea setX(final Integer x) {
        this.x = x;
        return this;
    }
    
    public Integer getY() {
        return this.y;
    }
    
    public ClickableArea setY(final Integer y) {
        this.y = y;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClickableArea clickableArea = (ClickableArea)o;
        return Objects.equals(this.x, clickableArea.x) && Objects.equals(this.y, clickableArea.y);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ClickableArea{");
        sb.append("x=").append(this.x);
        sb.append(", y=").append(this.y);
        sb.append('}');
        return sb.toString();
    }
}
