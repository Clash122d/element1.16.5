// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetGroupImageUploadServerImageType implements EnumParam<String>
{
    @SerializedName("160x160")
    _160X160("160x160"), 
    @SerializedName("160x240")
    _160X240("160x240"), 
    @SerializedName("24x24")
    _24X24("24x24"), 
    @SerializedName("50x50")
    _50X50("50x50"), 
    @SerializedName("510x128")
    _510X128("510x128");
    
    private final String value;
    
    private GetGroupImageUploadServerImageType(final String value) {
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
