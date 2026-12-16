// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Category implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("subcategories")
    private List<Category> subcategories;
    
    public Integer getId() {
        return this.id;
    }
    
    public Category setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Category setName(final String name) {
        this.name = name;
        return this;
    }
    
    public List<Category> getSubcategories() {
        return this.subcategories;
    }
    
    public Category setSubcategories(final List<Category> subcategories) {
        this.subcategories = subcategories;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.id, this.subcategories);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Category category = (Category)o;
        return Objects.equals(this.name, category.name) && Objects.equals(this.id, category.id) && Objects.equals(this.subcategories, category.subcategories);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Category{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", subcategories=").append(this.subcategories);
        sb.append('}');
        return sb.toString();
    }
}
