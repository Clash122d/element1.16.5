// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.Category;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCategoriesResponse implements Validable
{
    @SerializedName("v1")
    private List<Category> v1;
    @SerializedName("v2")
    private List<Category> v2;
    
    public List<Category> getV1() {
        return this.v1;
    }
    
    public GetCategoriesResponse setV1(final List<Category> v1) {
        this.v1 = v1;
        return this;
    }
    
    public List<Category> getV2() {
        return this.v2;
    }
    
    public GetCategoriesResponse setV2(final List<Category> v2) {
        this.v2 = v2;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.v1, this.v2);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCategoriesResponse getCategoriesResponse = (GetCategoriesResponse)o;
        return Objects.equals(this.v1, getCategoriesResponse.v1) && Objects.equals(this.v2, getCategoriesResponse.v2);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCategoriesResponse{");
        sb.append("v1=").append(this.v1);
        sb.append(", v2=").append(this.v2);
        sb.append('}');
        return sb.toString();
    }
}
