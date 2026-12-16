// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetCommentsSort implements EnumParam<String>
{
    @SerializedName("asc")
    CHRONOLOGICAL("asc"), 
    @SerializedName("desc")
    REVERSE_CHRONOLOGICAL("desc"), 
    @SerializedName("smart")
    MOST_INTERESTING("smart");
    
    private final String value;
    
    private GetCommentsSort(final String value) {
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
