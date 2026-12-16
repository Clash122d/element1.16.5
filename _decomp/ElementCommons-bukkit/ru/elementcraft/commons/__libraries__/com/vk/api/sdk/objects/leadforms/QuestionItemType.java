// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum QuestionItemType implements EnumParam<String>
{
    @SerializedName("input")
    INPUT("input"), 
    @SerializedName("textarea")
    TEXTAREA("textarea"), 
    @SerializedName("radio")
    RADIO("radio"), 
    @SerializedName("checkbox")
    CHECKBOX("checkbox"), 
    @SerializedName("select")
    SELECT("select");
    
    private final String value;
    
    private QuestionItemType(final String value) {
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
