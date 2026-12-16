// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.NameRequest;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SaveProfileInfoResponse implements Validable
{
    @SerializedName("changed")
    @Required
    private BoolInt changed;
    @SerializedName("name_request")
    private NameRequest nameRequest;
    
    public boolean isChanged() {
        return this.changed == BoolInt.YES;
    }
    
    public BoolInt getChanged() {
        return this.changed;
    }
    
    public NameRequest getNameRequest() {
        return this.nameRequest;
    }
    
    public SaveProfileInfoResponse setNameRequest(final NameRequest nameRequest) {
        this.nameRequest = nameRequest;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.nameRequest, this.changed);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SaveProfileInfoResponse saveProfileInfoResponse = (SaveProfileInfoResponse)o;
        return Objects.equals(this.nameRequest, saveProfileInfoResponse.nameRequest) && Objects.equals(this.changed, saveProfileInfoResponse.changed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SaveProfileInfoResponse{");
        sb.append("nameRequest=").append(this.nameRequest);
        sb.append(", changed=").append(this.changed);
        sb.append('}');
        return sb.toString();
    }
}
