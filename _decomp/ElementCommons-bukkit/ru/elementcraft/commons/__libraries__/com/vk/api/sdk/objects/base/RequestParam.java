// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class RequestParam implements Validable
{
    @SerializedName("key")
    @Required
    private String key;
    @SerializedName("value")
    @Required
    private String value;
    
    public String getKey() {
        return this.key;
    }
    
    public RequestParam setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public RequestParam setValue(final String value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value, this.key);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RequestParam requestParam = (RequestParam)o;
        return Objects.equals(this.value, requestParam.value) && Objects.equals(this.key, requestParam.key);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("RequestParam{");
        sb.append("value='").append(this.value).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append('}');
        return sb.toString();
    }
}
