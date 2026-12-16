// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Relative implements Validable
{
    @SerializedName("birth_date")
    private String birthDate;
    @SerializedName("id")
    private Long id;
    @SerializedName("name")
    private String name;
    @SerializedName("type")
    @Required
    private RelativeType type;
    
    public String getBirthDate() {
        return this.birthDate;
    }
    
    public Relative setBirthDate(final String birthDate) {
        this.birthDate = birthDate;
        return this;
    }
    
    public Long getId() {
        return this.id;
    }
    
    public Relative setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Relative setName(final String name) {
        this.name = name;
        return this;
    }
    
    public RelativeType getType() {
        return this.type;
    }
    
    public Relative setType(final RelativeType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.id, this.type, this.birthDate);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Relative relative = (Relative)o;
        return Objects.equals(this.birthDate, relative.birthDate) && Objects.equals(this.name, relative.name) && Objects.equals(this.id, relative.id) && Objects.equals(this.type, relative.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Relative{");
        sb.append("birthDate='").append(this.birthDate).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
