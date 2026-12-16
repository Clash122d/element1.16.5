// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemDigestHeader implements Validable
{
    @SerializedName("badge_text")
    private String badgeText;
    @SerializedName("button")
    private ItemDigestButton button;
    @SerializedName("style")
    @Required
    private ItemDigestHeaderStyle style;
    @SerializedName("subtitle")
    private String subtitle;
    @SerializedName("title")
    @Required
    private String title;
    
    public String getBadgeText() {
        return this.badgeText;
    }
    
    public ItemDigestHeader setBadgeText(final String badgeText) {
        this.badgeText = badgeText;
        return this;
    }
    
    public ItemDigestButton getButton() {
        return this.button;
    }
    
    public ItemDigestHeader setButton(final ItemDigestButton button) {
        this.button = button;
        return this;
    }
    
    public ItemDigestHeaderStyle getStyle() {
        return this.style;
    }
    
    public ItemDigestHeader setStyle(final ItemDigestHeaderStyle style) {
        this.style = style;
        return this;
    }
    
    public String getSubtitle() {
        return this.subtitle;
    }
    
    public ItemDigestHeader setSubtitle(final String subtitle) {
        this.subtitle = subtitle;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public ItemDigestHeader setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.button, this.subtitle, this.style, this.title, this.badgeText);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemDigestHeader itemDigestHeader = (ItemDigestHeader)o;
        return Objects.equals(this.button, itemDigestHeader.button) && Objects.equals(this.badgeText, itemDigestHeader.badgeText) && Objects.equals(this.subtitle, itemDigestHeader.subtitle) && Objects.equals(this.style, itemDigestHeader.style) && Objects.equals(this.title, itemDigestHeader.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemDigestHeader{");
        sb.append("button=").append(this.button);
        sb.append(", badgeText='").append(this.badgeText).append("'");
        sb.append(", subtitle='").append(this.subtitle).append("'");
        sb.append(", style='").append(this.style).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
