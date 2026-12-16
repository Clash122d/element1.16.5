// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class RemoveTargetContactsResponse implements Validable
{
    @SerializedName("result")
    @Required
    private RemoveTargetContactsResponseResult result;
    
    public RemoveTargetContactsResponseResult getResult() {
        return this.result;
    }
    
    public RemoveTargetContactsResponse setResult(final RemoveTargetContactsResponseResult result) {
        this.result = result;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.result);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RemoveTargetContactsResponse removeTargetContactsResponse = (RemoveTargetContactsResponse)o;
        return Objects.equals(this.result, removeTargetContactsResponse.result);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("RemoveTargetContactsResponse{");
        sb.append("result=").append(this.result);
        sb.append('}');
        return sb.toString();
    }
}
