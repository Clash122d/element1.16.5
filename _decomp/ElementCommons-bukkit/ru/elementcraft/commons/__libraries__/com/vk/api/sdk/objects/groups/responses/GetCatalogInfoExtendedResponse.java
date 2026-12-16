// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupCategoryFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCatalogInfoExtendedResponse implements Validable
{
    @SerializedName("categories")
    private List<GroupCategoryFull> categories;
    @SerializedName("enabled")
    @Required
    private BoolInt enabled;
    
    public List<GroupCategoryFull> getCategories() {
        return this.categories;
    }
    
    public GetCatalogInfoExtendedResponse setCategories(final List<GroupCategoryFull> categories) {
        this.categories = categories;
        return this;
    }
    
    public boolean isEnabled() {
        return this.enabled == BoolInt.YES;
    }
    
    public BoolInt getEnabled() {
        return this.enabled;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.categories, this.enabled);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCatalogInfoExtendedResponse getCatalogInfoExtendedResponse = (GetCatalogInfoExtendedResponse)o;
        return Objects.equals(this.categories, getCatalogInfoExtendedResponse.categories) && Objects.equals(this.enabled, getCatalogInfoExtendedResponse.enabled);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCatalogInfoExtendedResponse{");
        sb.append("categories=").append(this.categories);
        sb.append(", enabled=").append(this.enabled);
        sb.append('}');
        return sb.toString();
    }
}
