// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DeleteResponse implements Validable
{
    @SerializedName("likes")
    @Required
    private Integer likes;
    
    public Integer getLikes() {
        return this.likes;
    }
    
    public DeleteResponse setLikes(final Integer likes) {
        this.likes = likes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DeleteResponse deleteResponse = (DeleteResponse)o;
        return Objects.equals(this.likes, deleteResponse.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DeleteResponse{");
        sb.append("likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
