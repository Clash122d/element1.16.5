// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreateResponse implements Validable
{
    @SerializedName("card_id")
    @Required
    private String cardId;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    
    public String getCardId() {
        return this.cardId;
    }
    
    public CreateResponse setCardId(final String cardId) {
        this.cardId = cardId;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public CreateResponse setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.cardId, this.ownerId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CreateResponse createResponse = (CreateResponse)o;
        return Objects.equals(this.ownerId, createResponse.ownerId) && Objects.equals(this.cardId, createResponse.cardId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreateResponse{");
        sb.append("ownerId=").append(this.ownerId);
        sb.append(", cardId='").append(this.cardId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
