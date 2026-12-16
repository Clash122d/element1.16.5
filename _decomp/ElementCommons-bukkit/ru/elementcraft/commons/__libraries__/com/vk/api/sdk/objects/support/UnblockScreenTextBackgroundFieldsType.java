// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum UnblockScreenTextBackgroundFieldsType implements EnumParam<String>
{
    @SerializedName("text_background")
    TEXT_BACKGROUND("text_background");
    
    private final String value;
    
    private UnblockScreenTextBackgroundFieldsType(final String value) {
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
