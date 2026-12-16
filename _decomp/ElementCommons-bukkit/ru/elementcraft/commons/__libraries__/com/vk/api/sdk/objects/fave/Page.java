// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Page implements Validable
{
    @SerializedName("description")
    @Required
    private String description;
    @SerializedName("group")
    private GroupFull group;
    @SerializedName("tags")
    @Required
    private List<Tag> tags;
    @SerializedName("type")
    @Required
    private PageType type;
    @SerializedName("updated_date")
    private Integer updatedDate;
    @SerializedName("user")
    private UserFull user;
    
    public String getDescription() {
        return this.description;
    }
    
    public Page setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public GroupFull getGroup() {
        return this.group;
    }
    
    public Page setGroup(final GroupFull group) {
        this.group = group;
        return this;
    }
    
    public List<Tag> getTags() {
        return this.tags;
    }
    
    public Page setTags(final List<Tag> tags) {
        this.tags = tags;
        return this;
    }
    
    public PageType getType() {
        return this.type;
    }
    
    public Page setType(final PageType type) {
        this.type = type;
        return this;
    }
    
    public Integer getUpdatedDate() {
        return this.updatedDate;
    }
    
    public Page setUpdatedDate(final Integer updatedDate) {
        this.updatedDate = updatedDate;
        return this;
    }
    
    public UserFull getUser() {
        return this.user;
    }
    
    public Page setUser(final UserFull user) {
        this.user = user;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.description, this.updatedDate, this.type, this.user, this.group, this.tags);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Page page = (Page)o;
        return Objects.equals(this.description, page.description) && Objects.equals(this.updatedDate, page.updatedDate) && Objects.equals(this.type, page.type) && Objects.equals(this.user, page.user) && Objects.equals(this.group, page.group) && Objects.equals(this.tags, page.tags);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Page{");
        sb.append("description='").append(this.description).append("'");
        sb.append(", updatedDate=").append(this.updatedDate);
        sb.append(", type=").append(this.type);
        sb.append(", user=").append(this.user);
        sb.append(", group=").append(this.group);
        sb.append(", tags=").append(this.tags);
        sb.append('}');
        return sb.toString();
    }
}
