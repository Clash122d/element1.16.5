// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Property implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("type")
    private PropertyType type;
    @SerializedName("variants")
    @Required
    private List<PropertyVariant> variants;
    
    public Integer getId() {
        return this.id;
    }
    
    public Property setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Property setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public PropertyType getType() {
        return this.type;
    }
    
    public Property setType(final PropertyType type) {
        this.type = type;
        return this;
    }
    
    public List<PropertyVariant> getVariants() {
        return this.variants;
    }
    
    public Property setVariants(final List<PropertyVariant> variants) {
        this.variants = variants;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.variants, this.title, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Property property = (Property)o;
        return Objects.equals(this.id, property.id) && Objects.equals(this.variants, property.variants) && Objects.equals(this.title, property.title) && Objects.equals(this.type, property.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Property{");
        sb.append("id=").append(this.id);
        sb.append(", variants=").append(this.variants);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
