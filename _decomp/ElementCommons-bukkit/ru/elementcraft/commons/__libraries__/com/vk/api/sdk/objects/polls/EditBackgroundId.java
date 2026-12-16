// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum EditBackgroundId implements EnumParam<String>
{
    @SerializedName("0")
    _0("0"), 
    @SerializedName("1")
    _1("1"), 
    @SerializedName("2")
    _2("2"), 
    @SerializedName("3")
    _3("3"), 
    @SerializedName("4")
    _4("4"), 
    @SerializedName("6")
    _6("6"), 
    @SerializedName("8")
    _8("8"), 
    @SerializedName("9")
    _9("9");
    
    private final String value;
    
    private EditBackgroundId(final String value) {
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
