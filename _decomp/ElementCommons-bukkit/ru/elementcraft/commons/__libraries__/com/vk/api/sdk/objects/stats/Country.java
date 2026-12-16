// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Country implements Validable
{
    @SerializedName("code")
    private String code;
    @SerializedName("count")
    private Integer count;
    @SerializedName("name")
    private String name;
    @SerializedName("value")
    private Integer value;
    
    public String getCode() {
        return this.code;
    }
    
    public Country setCode(final String code) {
        this.code = code;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public Country setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Country setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Integer getValue() {
        return this.value;
    }
    
    public Country setValue(final Integer value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.code, this.count, this.name, this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Country country = (Country)o;
        return Objects.equals(this.code, country.code) && Objects.equals(this.count, country.count) && Objects.equals(this.name, country.name) && Objects.equals(this.value, country.value);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Country{");
        sb.append("code='").append(this.code).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", value=").append(this.value);
        sb.append('}');
        return sb.toString();
    }
}
