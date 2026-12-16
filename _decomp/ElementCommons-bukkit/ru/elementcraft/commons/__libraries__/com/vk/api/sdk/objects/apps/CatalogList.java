// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserMin;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CatalogList implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<App> items;
    @SerializedName("profiles")
    private List<UserMin> profiles;
    
    public Integer getCount() {
        return this.count;
    }
    
    public CatalogList setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<App> getItems() {
        return this.items;
    }
    
    public CatalogList setItems(final List<App> items) {
        this.items = items;
        return this;
    }
    
    public List<UserMin> getProfiles() {
        return this.profiles;
    }
    
    public CatalogList setProfiles(final List<UserMin> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.profiles, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CatalogList catalogList = (CatalogList)o;
        return Objects.equals(this.count, catalogList.count) && Objects.equals(this.profiles, catalogList.profiles) && Objects.equals(this.items, catalogList.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CatalogList{");
        sb.append("count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
