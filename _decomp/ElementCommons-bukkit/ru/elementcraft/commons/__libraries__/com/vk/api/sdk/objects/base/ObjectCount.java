// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ObjectCount implements Validable
{
    @SerializedName("count")
    private Integer count;
    
    public Integer getCount() {
        return this.count;
    }
    
    public ObjectCount setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ObjectCount objectCount = (ObjectCount)o;
        return Objects.equals(this.count, objectCount.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ObjectCount{");
        sb.append("count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
