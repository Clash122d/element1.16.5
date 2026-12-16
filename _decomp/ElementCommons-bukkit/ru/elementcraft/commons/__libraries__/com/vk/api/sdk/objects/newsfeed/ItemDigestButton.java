// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemDigestButton implements Validable
{
    @SerializedName("style")
    private ItemDigestButtonStyle style;
    @SerializedName("title")
    @Required
    private String title;
    
    public ItemDigestButtonStyle getStyle() {
        return this.style;
    }
    
    public ItemDigestButton setStyle(final ItemDigestButtonStyle style) {
        this.style = style;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public ItemDigestButton setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.style, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemDigestButton itemDigestButton = (ItemDigestButton)o;
        return Objects.equals(this.style, itemDigestButton.style) && Objects.equals(this.title, itemDigestButton.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemDigestButton{");
        sb.append("style='").append(this.style).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
