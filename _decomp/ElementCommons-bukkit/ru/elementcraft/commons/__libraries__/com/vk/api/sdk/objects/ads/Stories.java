// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Stories implements Validable
{
    @SerializedName("owner")
    private StoriesOwner owner;
    @SerializedName("stories")
    private List<StoryItem> stories;
    @SerializedName("stories_disclaimers_text")
    private String storiesDisclaimersText;
    
    public StoriesOwner getOwner() {
        return this.owner;
    }
    
    public Stories setOwner(final StoriesOwner owner) {
        this.owner = owner;
        return this;
    }
    
    public List<StoryItem> getStories() {
        return this.stories;
    }
    
    public Stories setStories(final List<StoryItem> stories) {
        this.stories = stories;
        return this;
    }
    
    public String getStoriesDisclaimersText() {
        return this.storiesDisclaimersText;
    }
    
    public Stories setStoriesDisclaimersText(final String storiesDisclaimersText) {
        this.storiesDisclaimersText = storiesDisclaimersText;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.owner, this.stories, this.storiesDisclaimersText);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Stories stories = (Stories)o;
        return Objects.equals(this.owner, stories.owner) && Objects.equals(stories, stories.stories) && Objects.equals(this.storiesDisclaimersText, stories.storiesDisclaimersText);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Stories{");
        sb.append("owner=").append(this.owner);
        sb.append(", stories=").append(this.stories);
        sb.append(", storiesDisclaimersText='").append(this.storiesDisclaimersText).append("'");
        sb.append('}');
        return sb.toString();
    }
}
