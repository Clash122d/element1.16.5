// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class VotersFieldsUsers implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("items")
    private List<UserFull> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public VotersFieldsUsers setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<UserFull> getItems() {
        return this.items;
    }
    
    public VotersFieldsUsers setItems(final List<UserFull> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VotersFieldsUsers votersFieldsUsers = (VotersFieldsUsers)o;
        return Objects.equals(this.count, votersFieldsUsers.count) && Objects.equals(this.items, votersFieldsUsers.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VotersFieldsUsers{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
