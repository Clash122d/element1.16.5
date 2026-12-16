// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum KeyboardButtonColor implements EnumParam<String>
{
    @SerializedName("default")
    DEFAULT("default"), 
    @SerializedName("positive")
    POSITIVE("positive"), 
    @SerializedName("negative")
    NEGATIVE("negative"), 
    @SerializedName("primary")
    PRIMARY("primary");
    
    private final String value;
    
    private KeyboardButtonColor(final String value) {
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
