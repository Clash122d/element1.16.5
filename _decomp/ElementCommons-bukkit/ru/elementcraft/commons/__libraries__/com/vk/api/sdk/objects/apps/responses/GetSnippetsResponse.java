// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.CustomSnippet;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetSnippetsResponse implements Validable
{
    @SerializedName("items")
    private List<CustomSnippet> items;
    
    public List<CustomSnippet> getItems() {
        return this.items;
    }
    
    public GetSnippetsResponse setItems(final List<CustomSnippet> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetSnippetsResponse getSnippetsResponse = (GetSnippetsResponse)o;
        return Objects.equals(this.items, getSnippetsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetSnippetsResponse{");
        sb.append("items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
