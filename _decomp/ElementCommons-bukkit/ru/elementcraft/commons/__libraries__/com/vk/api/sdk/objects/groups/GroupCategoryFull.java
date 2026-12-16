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

public class GroupCategoryFull implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("page_count")
    @Required
    private Integer pageCount;
    @SerializedName("page_previews")
    @Required
    private List<Group> pagePreviews;
    @SerializedName("subcategories")
    private List<GroupCategory> subcategories;
    
    public Integer getId() {
        return this.id;
    }
    
    public GroupCategoryFull setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public GroupCategoryFull setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Integer getPageCount() {
        return this.pageCount;
    }
    
    public GroupCategoryFull setPageCount(final Integer pageCount) {
        this.pageCount = pageCount;
        return this;
    }
    
    public List<Group> getPagePreviews() {
        return this.pagePreviews;
    }
    
    public GroupCategoryFull setPagePreviews(final List<Group> pagePreviews) {
        this.pagePreviews = pagePreviews;
        return this;
    }
    
    public List<GroupCategory> getSubcategories() {
        return this.subcategories;
    }
    
    public GroupCategoryFull setSubcategories(final List<GroupCategory> subcategories) {
        this.subcategories = subcategories;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.pagePreviews, this.pageCount, this.name, this.id, this.subcategories);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupCategoryFull groupCategoryFull = (GroupCategoryFull)o;
        return Objects.equals(this.pagePreviews, groupCategoryFull.pagePreviews) && Objects.equals(this.name, groupCategoryFull.name) && Objects.equals(this.id, groupCategoryFull.id) && Objects.equals(this.subcategories, groupCategoryFull.subcategories) && Objects.equals(this.pageCount, groupCategoryFull.pageCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupCategoryFull{");
        sb.append("pagePreviews=").append(this.pagePreviews);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", subcategories=").append(this.subcategories);
        sb.append(", pageCount=").append(this.pageCount);
        sb.append('}');
        return sb.toString();
    }
}
