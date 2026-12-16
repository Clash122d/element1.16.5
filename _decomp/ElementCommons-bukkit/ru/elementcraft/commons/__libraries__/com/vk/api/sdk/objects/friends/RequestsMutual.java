// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class RequestsMutual implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("users")
    private List<Long> users;
    
    public Integer getCount() {
        return this.count;
    }
    
    public RequestsMutual setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Long> getUsers() {
        return this.users;
    }
    
    public RequestsMutual setUsers(final List<Long> users) {
        this.users = users;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.users);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RequestsMutual requestsMutual = (RequestsMutual)o;
        return Objects.equals(this.count, requestsMutual.count) && Objects.equals(this.users, requestsMutual.users);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("RequestsMutual{");
        sb.append("count=").append(this.count);
        sb.append(", users=").append(this.users);
        sb.append('}');
        return sb.toString();
    }
}
