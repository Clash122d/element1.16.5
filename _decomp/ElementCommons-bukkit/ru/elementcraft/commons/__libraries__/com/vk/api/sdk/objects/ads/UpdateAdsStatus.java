// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UpdateAdsStatus implements Validable
{
    @SerializedName("error_code")
    private Integer errorCode;
    @SerializedName("error_desc")
    private String errorDesc;
    @SerializedName("id")
    @Required
    private Integer id;
    
    public Integer getErrorCode() {
        return this.errorCode;
    }
    
    public UpdateAdsStatus setErrorCode(final Integer errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    
    public String getErrorDesc() {
        return this.errorDesc;
    }
    
    public UpdateAdsStatus setErrorDesc(final String errorDesc) {
        this.errorDesc = errorDesc;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public UpdateAdsStatus setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.errorDesc, this.errorCode, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UpdateAdsStatus updateAdsStatus = (UpdateAdsStatus)o;
        return Objects.equals(this.errorDesc, updateAdsStatus.errorDesc) && Objects.equals(this.errorCode, updateAdsStatus.errorCode) && Objects.equals(this.id, updateAdsStatus.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UpdateAdsStatus{");
        sb.append("errorDesc='").append(this.errorDesc).append("'");
        sb.append(", errorCode=").append(this.errorCode);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
