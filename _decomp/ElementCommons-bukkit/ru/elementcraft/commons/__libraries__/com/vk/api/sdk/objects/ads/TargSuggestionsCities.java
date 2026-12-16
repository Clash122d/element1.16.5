// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargSuggestionsCities implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("parent")
    private String parent;
    
    public Integer getId() {
        return this.id;
    }
    
    public TargSuggestionsCities setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public TargSuggestionsCities setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getParent() {
        return this.parent;
    }
    
    public TargSuggestionsCities setParent(final String parent) {
        this.parent = parent;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.parent, this.name, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargSuggestionsCities targSuggestionsCities = (TargSuggestionsCities)o;
        return Objects.equals(this.parent, targSuggestionsCities.parent) && Objects.equals(this.name, targSuggestionsCities.name) && Objects.equals(this.id, targSuggestionsCities.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargSuggestionsCities{");
        sb.append("parent='").append(this.parent).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
