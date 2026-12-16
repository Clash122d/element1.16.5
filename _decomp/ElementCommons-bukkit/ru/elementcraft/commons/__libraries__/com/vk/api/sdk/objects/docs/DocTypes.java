// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DocTypes implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    
    public Integer getCount() {
        return this.count;
    }
    
    public DocTypes setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public DocTypes setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public DocTypes setName(final String name) {
        this.name = name;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.name, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DocTypes docTypes = (DocTypes)o;
        return Objects.equals(this.count, docTypes.count) && Objects.equals(this.name, docTypes.name) && Objects.equals(this.id, docTypes.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DocTypes{");
        sb.append("count=").append(this.count);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
