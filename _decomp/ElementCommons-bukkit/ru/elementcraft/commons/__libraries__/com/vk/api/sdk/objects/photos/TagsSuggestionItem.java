// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TagsSuggestionItem implements Validable
{
    @SerializedName("buttons")
    private List<TagsSuggestionItemButton> buttons;
    @SerializedName("caption")
    private String caption;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("tags")
    private List<PhotoTag> tags;
    @SerializedName("title")
    private String title;
    @SerializedName("track_code")
    private String trackCode;
    @SerializedName("type")
    private String type;
    
    public List<TagsSuggestionItemButton> getButtons() {
        return this.buttons;
    }
    
    public TagsSuggestionItem setButtons(final List<TagsSuggestionItemButton> buttons) {
        this.buttons = buttons;
        return this;
    }
    
    public String getCaption() {
        return this.caption;
    }
    
    public TagsSuggestionItem setCaption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public TagsSuggestionItem setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public List<PhotoTag> getTags() {
        return this.tags;
    }
    
    public TagsSuggestionItem setTags(final List<PhotoTag> tags) {
        this.tags = tags;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public TagsSuggestionItem setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getTrackCode() {
        return this.trackCode;
    }
    
    public TagsSuggestionItem setTrackCode(final String trackCode) {
        this.trackCode = trackCode;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public TagsSuggestionItem setType(final String type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.trackCode, this.buttons, this.caption, this.photo, this.title, this.type, this.tags);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TagsSuggestionItem tagsSuggestionItem = (TagsSuggestionItem)o;
        return Objects.equals(this.buttons, tagsSuggestionItem.buttons) && Objects.equals(this.caption, tagsSuggestionItem.caption) && Objects.equals(this.photo, tagsSuggestionItem.photo) && Objects.equals(this.trackCode, tagsSuggestionItem.trackCode) && Objects.equals(this.title, tagsSuggestionItem.title) && Objects.equals(this.type, tagsSuggestionItem.type) && Objects.equals(this.tags, tagsSuggestionItem.tags);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TagsSuggestionItem{");
        sb.append("buttons=").append(this.buttons);
        sb.append(", caption='").append(this.caption).append("'");
        sb.append(", photo=").append(this.photo);
        sb.append(", trackCode='").append(this.trackCode).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", tags=").append(this.tags);
        sb.append('}');
        return sb.toString();
    }
}
