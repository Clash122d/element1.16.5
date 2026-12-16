// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum NameRequestStatus implements EnumParam<String>
{
    @SerializedName("success")
    SUCCESS("success"), 
    @SerializedName("processing")
    PROCESSING("processing"), 
    @SerializedName("declined")
    DECLINED("declined"), 
    @SerializedName("was_accepted")
    WAS_ACCEPTED("was_accepted"), 
    @SerializedName("was_declined")
    WAS_DECLINED("was_declined"), 
    @SerializedName("declined_with_link")
    DECLINED_WITH_LINK("declined_with_link"), 
    @SerializedName("response")
    RESPONSE("response"), 
    @SerializedName("response_with_link")
    RESPONSE_WITH_LINK("response_with_link");
    
    private final String value;
    
    private NameRequestStatus(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toLowerCase();
    }
}
