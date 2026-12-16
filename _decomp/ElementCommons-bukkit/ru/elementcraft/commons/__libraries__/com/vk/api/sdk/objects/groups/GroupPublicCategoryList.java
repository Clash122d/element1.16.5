// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupPublicCategoryList implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("subcategories")
    private List<GroupCategoryType> subcategories;
    
    public Integer getId() {
        return this.id;
    }
    
    public GroupPublicCategoryList setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public GroupPublicCategoryList setName(final String name) {
        this.name = name;
        return this;
    }
    
    public List<GroupCategoryType> getSubcategories() {
        return this.subcategories;
    }
    
    public GroupPublicCategoryList setSubcategories(final List<GroupCategoryType> subcategories) {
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
        final GroupPublicCategoryList groupPublicCategoryList = (GroupPublicCategoryList)o;
        return Objects.equals(this.name, groupPublicCategoryList.name) && Objects.equals(this.id, groupPublicCategoryList.id) && Objects.equals(this.subcategories, groupPublicCategoryList.subcategories);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupPublicCategoryList{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", subcategories=").append(this.subcategories);
        sb.append('}');
        return sb.toString();
    }
}
