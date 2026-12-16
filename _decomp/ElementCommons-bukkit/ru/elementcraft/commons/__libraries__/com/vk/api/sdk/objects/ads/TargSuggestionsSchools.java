// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargSuggestionsSchools implements Validable
{
    @SerializedName("desc")
    private String desc;
    @SerializedName("id")
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("parent")
    private String parent;
    @SerializedName("type")
    private TargSuggestionsSchoolsType type;
    
    public String getDesc() {
        return this.desc;
    }
    
    public TargSuggestionsSchools setDesc(final String desc) {
        this.desc = desc;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public TargSuggestionsSchools setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public TargSuggestionsSchools setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getParent() {
        return this.parent;
    }
    
    public TargSuggestionsSchools setParent(final String parent) {
        this.parent = parent;
        return this;
    }
    
    public TargSuggestionsSchoolsType getType() {
        return this.type;
    }
    
    public TargSuggestionsSchools setType(final TargSuggestionsSchoolsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.parent, this.name, this.id, this.type, this.desc);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargSuggestionsSchools targSuggestionsSchools = (TargSuggestionsSchools)o;
        return Objects.equals(this.parent, targSuggestionsSchools.parent) && Objects.equals(this.name, targSuggestionsSchools.name) && Objects.equals(this.id, targSuggestionsSchools.id) && Objects.equals(this.type, targSuggestionsSchools.type) && Objects.equals(this.desc, targSuggestionsSchools.desc);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargSuggestionsSchools{");
        sb.append("parent='").append(this.parent).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", type=").append(this.type);
        sb.append(", desc='").append(this.desc).append("'");
        sb.append('}');
        return sb.toString();
    }
}
