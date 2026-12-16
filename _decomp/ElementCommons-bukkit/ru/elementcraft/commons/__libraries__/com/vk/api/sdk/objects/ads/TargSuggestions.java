// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargSuggestions implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("parent")
    private String parent;
    @SerializedName("type")
    private String type;
    
    public Integer getId() {
        return this.id;
    }
    
    public TargSuggestions setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public TargSuggestions setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getParent() {
        return this.parent;
    }
    
    public TargSuggestions setParent(final String parent) {
        this.parent = parent;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public TargSuggestions setType(final String type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.parent, this.name, this.id, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargSuggestions targSuggestions = (TargSuggestions)o;
        return Objects.equals(this.parent, targSuggestions.parent) && Objects.equals(this.name, targSuggestions.name) && Objects.equals(this.id, targSuggestions.id) && Objects.equals(this.type, targSuggestions.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargSuggestions{");
        sb.append("parent='").append(this.parent).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
