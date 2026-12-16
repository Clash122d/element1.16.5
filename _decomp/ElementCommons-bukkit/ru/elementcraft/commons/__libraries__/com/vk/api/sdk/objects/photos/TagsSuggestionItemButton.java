// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TagsSuggestionItemButton implements Validable
{
    @SerializedName("action")
    private TagsSuggestionItemButtonAction action;
    @SerializedName("style")
    private TagsSuggestionItemButtonStyle style;
    @SerializedName("title")
    private String title;
    
    public TagsSuggestionItemButtonAction getAction() {
        return this.action;
    }
    
    public TagsSuggestionItemButton setAction(final TagsSuggestionItemButtonAction action) {
        this.action = action;
        return this;
    }
    
    public TagsSuggestionItemButtonStyle getStyle() {
        return this.style;
    }
    
    public TagsSuggestionItemButton setStyle(final TagsSuggestionItemButtonStyle style) {
        this.style = style;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public TagsSuggestionItemButton setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.action, this.style, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TagsSuggestionItemButton tagsSuggestionItemButton = (TagsSuggestionItemButton)o;
        return Objects.equals(this.action, tagsSuggestionItemButton.action) && Objects.equals(this.style, tagsSuggestionItemButton.style) && Objects.equals(this.title, tagsSuggestionItemButton.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TagsSuggestionItemButton{");
        sb.append("action='").append(this.action).append("'");
        sb.append(", style='").append(this.style).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
