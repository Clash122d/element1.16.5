// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MessageError implements Validable
{
    @SerializedName("code")
    private Integer code;
    @SerializedName("description")
    private String description;
    
    public Integer getCode() {
        return this.code;
    }
    
    public MessageError setCode(final Integer code) {
        this.code = code;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public MessageError setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.code, this.description);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageError messageError = (MessageError)o;
        return Objects.equals(this.code, messageError.code) && Objects.equals(this.description, messageError.description);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MessageError{");
        sb.append("code=").append(this.code);
        sb.append(", description='").append(this.description).append("'");
        sb.append('}');
        return sb.toString();
    }
}
