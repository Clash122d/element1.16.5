// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StoryLink implements Validable
{
    @SerializedName("link_url_target")
    private String linkUrlTarget;
    @SerializedName("text")
    @Required
    private String text;
    @SerializedName("url")
    @Required
    private String url;
    
    public String getLinkUrlTarget() {
        return this.linkUrlTarget;
    }
    
    public StoryLink setLinkUrlTarget(final String linkUrlTarget) {
        this.linkUrlTarget = linkUrlTarget;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public StoryLink setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public StoryLink setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.linkUrlTarget, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StoryLink storyLink = (StoryLink)o;
        return Objects.equals(this.text, storyLink.text) && Objects.equals(this.linkUrlTarget, storyLink.linkUrlTarget) && Objects.equals(this.url, storyLink.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StoryLink{");
        sb.append("text='").append(this.text).append("'");
        sb.append(", linkUrlTarget='").append(this.linkUrlTarget).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append('}');
        return sb.toString();
    }
}
