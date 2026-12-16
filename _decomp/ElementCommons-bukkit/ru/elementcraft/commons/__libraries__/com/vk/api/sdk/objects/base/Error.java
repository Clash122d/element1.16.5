// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.PrettyCardOrError;

public class Error implements PrettyCardOrError, Validable
{
    @SerializedName("error_code")
    @Required
    private Integer errorCode;
    @SerializedName("error_msg")
    private String errorMsg;
    @SerializedName("error_subcode")
    private Integer errorSubcode;
    @SerializedName("error_text")
    private String errorText;
    @SerializedName("inner_type")
    @Required
    private ErrorInnerType innerType;
    @SerializedName("request_params")
    private List<RequestParam> requestParams;
    
    public Integer getErrorCode() {
        return this.errorCode;
    }
    
    public Error setErrorCode(final Integer errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    
    public String getErrorMsg() {
        return this.errorMsg;
    }
    
    public Error setErrorMsg(final String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    
    public Integer getErrorSubcode() {
        return this.errorSubcode;
    }
    
    public Error setErrorSubcode(final Integer errorSubcode) {
        this.errorSubcode = errorSubcode;
        return this;
    }
    
    public String getErrorText() {
        return this.errorText;
    }
    
    public Error setErrorText(final String errorText) {
        this.errorText = errorText;
        return this;
    }
    
    public ErrorInnerType getInnerType() {
        return this.innerType;
    }
    
    public Error setInnerType(final ErrorInnerType innerType) {
        this.innerType = innerType;
        return this;
    }
    
    public List<RequestParam> getRequestParams() {
        return this.requestParams;
    }
    
    public Error setRequestParams(final List<RequestParam> requestParams) {
        this.requestParams = requestParams;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.errorText, this.errorSubcode, this.innerType, this.requestParams, this.errorCode, this.errorMsg);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Error error = (Error)o;
        return Objects.equals(this.errorText, error.errorText) && Objects.equals(this.errorMsg, error.errorMsg) && Objects.equals(this.innerType, error.innerType) && Objects.equals(this.requestParams, error.requestParams) && Objects.equals(this.errorCode, error.errorCode) && Objects.equals(this.errorSubcode, error.errorSubcode);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Error{");
        sb.append("errorText='").append(this.errorText).append("'");
        sb.append(", errorMsg='").append(this.errorMsg).append("'");
        sb.append(", innerType='").append(this.innerType).append("'");
        sb.append(", requestParams=").append(this.requestParams);
        sb.append(", errorCode=").append(this.errorCode);
        sb.append(", errorSubcode=").append(this.errorSubcode);
        sb.append('}');
        return sb.toString();
    }
}
