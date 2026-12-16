// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DeleteConversationResponse implements Validable
{
    @SerializedName("last_deleted_id")
    @Required
    private Integer lastDeletedId;
    
    public Integer getLastDeletedId() {
        return this.lastDeletedId;
    }
    
    public DeleteConversationResponse setLastDeletedId(final Integer lastDeletedId) {
        this.lastDeletedId = lastDeletedId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.lastDeletedId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DeleteConversationResponse deleteConversationResponse = (DeleteConversationResponse)o;
        return Objects.equals(this.lastDeletedId, deleteConversationResponse.lastDeletedId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DeleteConversationResponse{");
        sb.append("lastDeletedId=").append(this.lastDeletedId);
        sb.append('}');
        return sb.toString();
    }
}
