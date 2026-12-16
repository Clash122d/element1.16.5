// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SendMessageError implements Validable
{
    @SerializedName("code")
    private SendMessageErrorCode code;
    @SerializedName("description")
    private String description;
    
    public SendMessageErrorCode getCode() {
        return this.code;
    }
    
    public SendMessageError setCode(final SendMessageErrorCode code) {
        this.code = code;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public SendMessageError setDescription(final String description) {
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
        final SendMessageError sendMessageError = (SendMessageError)o;
        return Objects.equals(this.code, sendMessageError.code) && Objects.equals(this.description, sendMessageError.description);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SendMessageError{");
        sb.append("code=").append(this.code);
        sb.append(", description='").append(this.description).append("'");
        sb.append('}');
        return sb.toString();
    }
}
