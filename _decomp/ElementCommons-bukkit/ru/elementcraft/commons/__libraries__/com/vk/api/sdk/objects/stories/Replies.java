// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Replies implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("new")
    private Integer _new;
    
    public Integer getCount() {
        return this.count;
    }
    
    public Replies setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer get_new() {
        return this._new;
    }
    
    public Replies set_new(final Integer _new) {
        this._new = _new;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this._new);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Replies replies = (Replies)o;
        return Objects.equals(this._new, replies._new) && Objects.equals(this.count, replies.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Replies{");
        sb.append("_new=").append(this._new);
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
