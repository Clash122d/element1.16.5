// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.ObjectWithName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupSubcategory implements Validable
{
    @SerializedName("genders")
    private List<ObjectWithName> genders;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    
    public List<ObjectWithName> getGenders() {
        return this.genders;
    }
    
    public GroupSubcategory setGenders(final List<ObjectWithName> genders) {
        this.genders = genders;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public GroupSubcategory setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public GroupSubcategory setName(final String name) {
        this.name = name;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.genders, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupSubcategory groupSubcategory = (GroupSubcategory)o;
        return Objects.equals(this.name, groupSubcategory.name) && Objects.equals(this.genders, groupSubcategory.genders) && Objects.equals(this.id, groupSubcategory.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupSubcategory{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", genders=").append(this.genders);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
