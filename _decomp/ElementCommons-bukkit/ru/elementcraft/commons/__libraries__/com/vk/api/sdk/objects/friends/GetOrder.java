// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetOrder implements EnumParam<String>
{
    @SerializedName("hints")
    HINTS("hints"), 
    @SerializedName("mobile")
    MOBILE("mobile"), 
    @SerializedName("name")
    NAME("name"), 
    @SerializedName("random")
    RANDOM("random"), 
    @SerializedName("smart")
    SMART("smart");
    
    private final String value;
    
    private GetOrder(final String value) {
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
