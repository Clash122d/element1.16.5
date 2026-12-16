// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.GetAdCategoriesResponseCategoriesCategory;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetAdCategoriesResponse implements Validable
{
    @SerializedName("categories")
    @Required
    private List<GetAdCategoriesResponseCategoriesCategory> categories;
    
    public List<GetAdCategoriesResponseCategoriesCategory> getCategories() {
        return this.categories;
    }
    
    public GetAdCategoriesResponse setCategories(final List<GetAdCategoriesResponseCategoriesCategory> categories) {
        this.categories = categories;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.categories);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetAdCategoriesResponse getAdCategoriesResponse = (GetAdCategoriesResponse)o;
        return Objects.equals(this.categories, getAdCategoriesResponse.categories);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetAdCategoriesResponse{");
        sb.append("categories=").append(this.categories);
        sb.append('}');
        return sb.toString();
    }
}
