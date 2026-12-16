// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupJoinType implements EnumParam<String>
{
    @SerializedName("join")
    JOIN("join"), 
    @SerializedName("unsure")
    UNSURE("unsure"), 
    @SerializedName("accepted")
    ACCEPTED("accepted"), 
    @SerializedName("approved")
    APPROVED("approved"), 
    @SerializedName("request")
    REQUEST("request");
    
    private final String value;
    
    private GroupJoinType(final String value) {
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
