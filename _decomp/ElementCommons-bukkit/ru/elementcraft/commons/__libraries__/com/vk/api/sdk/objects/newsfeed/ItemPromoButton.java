// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemPromoButton extends ItemBase implements NewsfeedItem, Validable
{
    @SerializedName("action")
    private ItemPromoButtonAction action;
    @SerializedName("images")
    private List<ItemPromoButtonImage> images;
    @SerializedName("text")
    private String text;
    @SerializedName("title")
    private String title;
    
    public ItemPromoButtonAction getAction() {
        return this.action;
    }
    
    public ItemPromoButton setAction(final ItemPromoButtonAction action) {
        this.action = action;
        return this;
    }
    
    public List<ItemPromoButtonImage> getImages() {
        return this.images;
    }
    
    public ItemPromoButton setImages(final List<ItemPromoButtonImage> images) {
        this.images = images;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public ItemPromoButton setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public ItemPromoButton setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.images, this.action, this.text, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemPromoButton itemPromoButton = (ItemPromoButton)o;
        return Objects.equals(this.images, itemPromoButton.images) && Objects.equals(this.action, itemPromoButton.action) && Objects.equals(this.text, itemPromoButton.text) && Objects.equals(this.title, itemPromoButton.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemPromoButton{");
        sb.append("images=").append(this.images);
        sb.append(", action=").append(this.action);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
