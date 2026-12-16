// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DeleteResponse implements Validable
{
    @SerializedName("friend_deleted")
    private DeleteResponseFriendDeleted friendDeleted;
    @SerializedName("in_request_deleted")
    private DeleteResponseInRequestDeleted inRequestDeleted;
    @SerializedName("out_request_deleted")
    private DeleteResponseOutRequestDeleted outRequestDeleted;
    @SerializedName("success")
    @Required
    private Integer success;
    @SerializedName("suggestion_deleted")
    private DeleteResponseSuggestionDeleted suggestionDeleted;
    
    public DeleteResponseFriendDeleted getFriendDeleted() {
        return this.friendDeleted;
    }
    
    public DeleteResponse setFriendDeleted(final DeleteResponseFriendDeleted friendDeleted) {
        this.friendDeleted = friendDeleted;
        return this;
    }
    
    public DeleteResponseInRequestDeleted getInRequestDeleted() {
        return this.inRequestDeleted;
    }
    
    public DeleteResponse setInRequestDeleted(final DeleteResponseInRequestDeleted inRequestDeleted) {
        this.inRequestDeleted = inRequestDeleted;
        return this;
    }
    
    public DeleteResponseOutRequestDeleted getOutRequestDeleted() {
        return this.outRequestDeleted;
    }
    
    public DeleteResponse setOutRequestDeleted(final DeleteResponseOutRequestDeleted outRequestDeleted) {
        this.outRequestDeleted = outRequestDeleted;
        return this;
    }
    
    public Integer getSuccess() {
        return this.success;
    }
    
    public DeleteResponse setSuccess(final Integer success) {
        this.success = success;
        return this;
    }
    
    public DeleteResponseSuggestionDeleted getSuggestionDeleted() {
        return this.suggestionDeleted;
    }
    
    public DeleteResponse setSuggestionDeleted(final DeleteResponseSuggestionDeleted suggestionDeleted) {
        this.suggestionDeleted = suggestionDeleted;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.outRequestDeleted, this.inRequestDeleted, this.success, this.suggestionDeleted, this.friendDeleted);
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
        return Objects.equals(this.success, deleteResponse.success) && Objects.equals(this.friendDeleted, deleteResponse.friendDeleted) && Objects.equals(this.inRequestDeleted, deleteResponse.inRequestDeleted) && Objects.equals(this.suggestionDeleted, deleteResponse.suggestionDeleted) && Objects.equals(this.outRequestDeleted, deleteResponse.outRequestDeleted);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DeleteResponse{");
        sb.append("success=").append(this.success);
        sb.append(", friendDeleted=").append(this.friendDeleted);
        sb.append(", inRequestDeleted=").append(this.inRequestDeleted);
        sb.append(", suggestionDeleted=").append(this.suggestionDeleted);
        sb.append(", outRequestDeleted=").append(this.outRequestDeleted);
        sb.append('}');
        return sb.toString();
    }
}
