// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemAudio extends ItemBase implements NewsfeedItem, Validable
{
    @SerializedName("audio")
    private ItemAudioAudio audio;
    @SerializedName("post_id")
    private Integer postId;
    
    public ItemAudioAudio getAudio() {
        return this.audio;
    }
    
    public ItemAudio setAudio(final ItemAudioAudio audio) {
        this.audio = audio;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public ItemAudio setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.postId, this.audio);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemAudio itemAudio = (ItemAudio)o;
        return Objects.equals(this.postId, itemAudio.postId) && Objects.equals(this.audio, itemAudio.audio);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemAudio{");
        sb.append("postId=").append(this.postId);
        sb.append(", audio=").append(this.audio);
        sb.append('}');
        return sb.toString();
    }
}
