// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCallbackConfirmationCodeResponse implements Validable
{
    @SerializedName("code")
    @Required
    private String code;
    
    public String getCode() {
        return this.code;
    }
    
    public GetCallbackConfirmationCodeResponse setCode(final String code) {
        this.code = code;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.code);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCallbackConfirmationCodeResponse getCallbackConfirmationCodeResponse = (GetCallbackConfirmationCodeResponse)o;
        return Objects.equals(this.code, getCallbackConfirmationCodeResponse.code);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCallbackConfirmationCodeResponse{");
        sb.append("code='").append(this.code).append("'");
        sb.append('}');
        return sb.toString();
    }
}
