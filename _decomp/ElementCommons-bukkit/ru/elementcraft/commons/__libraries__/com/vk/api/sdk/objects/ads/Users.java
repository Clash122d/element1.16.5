// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Users implements Validable
{
    @SerializedName("accesses")
    @Required
    private List<Accesses> accesses;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public List<Accesses> getAccesses() {
        return this.accesses;
    }
    
    public Users setAccesses(final List<Accesses> accesses) {
        this.accesses = accesses;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public Users setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.userId, this.accesses);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Users users = (Users)o;
        return Objects.equals(this.userId, users.userId) && Objects.equals(this.accesses, users.accesses);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Users{");
        sb.append("userId=").append(this.userId);
        sb.append(", accesses=").append(this.accesses);
        sb.append('}');
        return sb.toString();
    }
}
