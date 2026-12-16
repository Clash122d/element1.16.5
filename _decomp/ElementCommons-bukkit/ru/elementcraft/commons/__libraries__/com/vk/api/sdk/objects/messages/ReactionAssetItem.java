// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ReactionAssetItem implements Validable
{
    @SerializedName("links")
    @Required
    private ReactionAssetItemLinks links;
    @SerializedName("reaction_id")
    @Required
    private Integer reactionId;
    
    public ReactionAssetItemLinks getLinks() {
        return this.links;
    }
    
    public ReactionAssetItem setLinks(final ReactionAssetItemLinks links) {
        this.links = links;
        return this;
    }
    
    public Integer getReactionId() {
        return this.reactionId;
    }
    
    public ReactionAssetItem setReactionId(final Integer reactionId) {
        this.reactionId = reactionId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.reactionId, this.links);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ReactionAssetItem reactionAssetItem = (ReactionAssetItem)o;
        return Objects.equals(this.reactionId, reactionAssetItem.reactionId) && Objects.equals(this.links, reactionAssetItem.links);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ReactionAssetItem{");
        sb.append("reactionId=").append(this.reactionId);
        sb.append(", links=").append(this.links);
        sb.append('}');
        return sb.toString();
    }
}
