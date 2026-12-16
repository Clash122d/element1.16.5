// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupCategory implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("subcategories")
    private List<GroupSubcategory> subcategories;
    
    public Integer getId() {
        return this.id;
    }
    
    public GroupCategory setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public GroupCategory setName(final String name) {
        this.name = name;
        return this;
    }
    
    public List<GroupSubcategory> getSubcategories() {
        return this.subcategories;
    }
    
    public GroupCategory setSubcategories(final List<GroupSubcategory> subcategories) {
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
        final GroupCategory groupCategory = (GroupCategory)o;
        return Objects.equals(this.name, groupCategory.name) && Objects.equals(this.id, groupCategory.id) && Objects.equals(this.subcategories, groupCategory.subcategories);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupCategory{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", subcategories=").append(this.subcategories);
        sb.append('}');
        return sb.toString();
    }
}
