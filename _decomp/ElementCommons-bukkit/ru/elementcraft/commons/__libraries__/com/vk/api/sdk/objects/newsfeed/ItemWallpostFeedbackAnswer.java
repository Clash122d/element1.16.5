// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemWallpostFeedbackAnswer implements Validable
{
    @SerializedName("id")
    @Required
    private String id;
    @SerializedName("title")
    @Required
    private String title;
    
    public String getId() {
        return this.id;
    }
    
    public ItemWallpostFeedbackAnswer setId(final String id) {
        this.id = id;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public ItemWallpostFeedbackAnswer setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemWallpostFeedbackAnswer itemWallpostFeedbackAnswer = (ItemWallpostFeedbackAnswer)o;
        return Objects.equals(this.id, itemWallpostFeedbackAnswer.id) && Objects.equals(this.title, itemWallpostFeedbackAnswer.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemWallpostFeedbackAnswer{");
        sb.append("id='").append(this.id).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
