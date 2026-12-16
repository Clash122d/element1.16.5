// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Accesses implements Validable
{
    @SerializedName("client_id")
    private String clientId;
    @SerializedName("role")
    private AccessRole role;
    
    public String getClientId() {
        return this.clientId;
    }
    
    public Accesses setClientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }
    
    public AccessRole getRole() {
        return this.role;
    }
    
    public Accesses setRole(final AccessRole role) {
        this.role = role;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.role, this.clientId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Accesses accesses = (Accesses)o;
        return Objects.equals(this.role, accesses.role) && Objects.equals(this.clientId, accesses.clientId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Accesses{");
        sb.append("role=").append(this.role);
        sb.append(", clientId='").append(this.clientId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
