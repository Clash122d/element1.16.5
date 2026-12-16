// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemDigestFooter implements Validable
{
    @SerializedName("button")
    private ItemDigestButton button;
    @SerializedName("feed_id")
    private String feedId;
    @SerializedName("style")
    @Required
    private ItemDigestFooterStyle style;
    @SerializedName("text")
    @Required
    private String text;
    
    public ItemDigestButton getButton() {
        return this.button;
    }
    
    public ItemDigestFooter setButton(final ItemDigestButton button) {
        this.button = button;
        return this;
    }
    
    public String getFeedId() {
        return this.feedId;
    }
    
    public ItemDigestFooter setFeedId(final String feedId) {
        this.feedId = feedId;
        return this;
    }
    
    public ItemDigestFooterStyle getStyle() {
        return this.style;
    }
    
    public ItemDigestFooter setStyle(final ItemDigestFooterStyle style) {
        this.style = style;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public ItemDigestFooter setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.button, this.feedId, this.style, this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemDigestFooter itemDigestFooter = (ItemDigestFooter)o;
        return Objects.equals(this.button, itemDigestFooter.button) && Objects.equals(this.style, itemDigestFooter.style) && Objects.equals(this.text, itemDigestFooter.text) && Objects.equals(this.feedId, itemDigestFooter.feedId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemDigestFooter{");
        sb.append("button=").append(this.button);
        sb.append(", style='").append(this.style).append("'");
        sb.append(", text='").append(this.text).append("'");
        sb.append(", feedId='").append(this.feedId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
