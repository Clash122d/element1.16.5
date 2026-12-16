// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PushParamsMode implements EnumParam<String>
{
    @SerializedName("on")
    ON("on"), 
    @SerializedName("off")
    OFF("off"), 
    @SerializedName("no_sound")
    NO_SOUND("no_sound"), 
    @SerializedName("no_text")
    NO_TEXT("no_text");
    
    private final String value;
    
    private PushParamsMode(final String value) {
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
