// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupAttach implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_favorite")
    @Required
    private Boolean isFavorite;
    @SerializedName("size")
    @Required
    private Integer size;
    @SerializedName("status")
    @Required
    private String status;
    @SerializedName("text")
    @Required
    private String text;
    
    public Integer getId() {
        return this.id;
    }
    
    public GroupAttach setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public GroupAttach setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public Integer getSize() {
        return this.size;
    }
    
    public GroupAttach setSize(final Integer size) {
        this.size = size;
        return this;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public GroupAttach setStatus(final String status) {
        this.status = status;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public GroupAttach setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.size, this.id, this.text, this.isFavorite, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupAttach groupAttach = (GroupAttach)o;
        return Objects.equals(this.isFavorite, groupAttach.isFavorite) && Objects.equals(this.size, groupAttach.size) && Objects.equals(this.id, groupAttach.id) && Objects.equals(this.text, groupAttach.text) && Objects.equals(this.status, groupAttach.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupAttach{");
        sb.append("isFavorite=").append(this.isFavorite);
        sb.append(", size=").append(this.size);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
