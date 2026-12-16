// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LinkButtonAction;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemHolidayRecommendationsBlockHeader implements Validable
{
    @SerializedName("action")
    private LinkButtonAction action;
    @SerializedName("image")
    private List<Image> image;
    @SerializedName("subtitle")
    private String subtitle;
    @SerializedName("title")
    private String title;
    
    public LinkButtonAction getAction() {
        return this.action;
    }
    
    public ItemHolidayRecommendationsBlockHeader setAction(final LinkButtonAction action) {
        this.action = action;
        return this;
    }
    
    public List<Image> getImage() {
        return this.image;
    }
    
    public ItemHolidayRecommendationsBlockHeader setImage(final List<Image> image) {
        this.image = image;
        return this;
    }
    
    public String getSubtitle() {
        return this.subtitle;
    }
    
    public ItemHolidayRecommendationsBlockHeader setSubtitle(final String subtitle) {
        this.subtitle = subtitle;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public ItemHolidayRecommendationsBlockHeader setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.image, this.subtitle, this.action, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemHolidayRecommendationsBlockHeader itemHolidayRecommendationsBlockHeader = (ItemHolidayRecommendationsBlockHeader)o;
        return Objects.equals(this.image, itemHolidayRecommendationsBlockHeader.image) && Objects.equals(this.subtitle, itemHolidayRecommendationsBlockHeader.subtitle) && Objects.equals(this.action, itemHolidayRecommendationsBlockHeader.action) && Objects.equals(this.title, itemHolidayRecommendationsBlockHeader.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemHolidayRecommendationsBlockHeader{");
        sb.append("image=").append(this.image);
        sb.append(", subtitle='").append(this.subtitle).append("'");
        sb.append(", action=").append(this.action);
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
