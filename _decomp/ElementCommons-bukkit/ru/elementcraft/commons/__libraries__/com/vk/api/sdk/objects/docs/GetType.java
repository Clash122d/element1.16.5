// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetType implements EnumParam<Integer>
{
    @SerializedName("0")
    ALL(Integer.valueOf(0)), 
    @SerializedName("1")
    TEXT(Integer.valueOf(1)), 
    @SerializedName("2")
    ARCHIVE(Integer.valueOf(2)), 
    @SerializedName("3")
    GIF(Integer.valueOf(3)), 
    @SerializedName("4")
    IMAGE(Integer.valueOf(4)), 
    @SerializedName("5")
    AUDIO(Integer.valueOf(5)), 
    @SerializedName("6")
    VIDEO(Integer.valueOf(6)), 
    @SerializedName("7")
    EBOOK(Integer.valueOf(7)), 
    @SerializedName("8")
    DEFAULT(Integer.valueOf(8));
    
    private final Integer value;
    
    private GetType(final Integer value) {
        this.value = value;
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toString().toLowerCase();
    }
}
