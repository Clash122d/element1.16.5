// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Musician implements Validable
{
    @SerializedName("avatar")
    private String avatar;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("original_id")
    @Required
    private String originalId;
    
    public String getAvatar() {
        return this.avatar;
    }
    
    public Musician setAvatar(final String avatar) {
        this.avatar = avatar;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Musician setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Musician setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getOriginalId() {
        return this.originalId;
    }
    
    public Musician setOriginalId(final String originalId) {
        this.originalId = originalId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.avatar, this.id, this.originalId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Musician musician = (Musician)o;
        return Objects.equals(this.name, musician.name) && Objects.equals(this.avatar, musician.avatar) && Objects.equals(this.id, musician.id) && Objects.equals(this.originalId, musician.originalId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Musician{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", avatar='").append(this.avatar).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", originalId='").append(this.originalId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
