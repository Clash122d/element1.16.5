// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddListResponse implements Validable
{
    @SerializedName("list_id")
    @Required
    private Integer listId;
    
    public Integer getListId() {
        return this.listId;
    }
    
    public AddListResponse setListId(final Integer listId) {
        this.listId = listId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.listId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddListResponse addListResponse = (AddListResponse)o;
        return Objects.equals(this.listId, addListResponse.listId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddListResponse{");
        sb.append("listId=").append(this.listId);
        sb.append('}');
        return sb.toString();
    }
}
