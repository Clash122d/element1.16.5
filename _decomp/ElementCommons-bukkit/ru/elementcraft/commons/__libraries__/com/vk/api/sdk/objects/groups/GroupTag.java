// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupTag implements Validable
{
    @SerializedName("color")
    @Required
    private GroupTagColor color;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("uses")
    private Integer uses;
    
    public GroupTagColor getColor() {
        return this.color;
    }
    
    public GroupTag setColor(final GroupTagColor color) {
        this.color = color;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public GroupTag setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public GroupTag setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Integer getUses() {
        return this.uses;
    }
    
    public GroupTag setUses(final Integer uses) {
        this.uses = uses;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.color, this.name, this.uses, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupTag groupTag = (GroupTag)o;
        return Objects.equals(this.color, groupTag.color) && Objects.equals(this.name, groupTag.name) && Objects.equals(this.uses, groupTag.uses) && Objects.equals(this.id, groupTag.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupTag{");
        sb.append("color='").append(this.color).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", uses=").append(this.uses);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
