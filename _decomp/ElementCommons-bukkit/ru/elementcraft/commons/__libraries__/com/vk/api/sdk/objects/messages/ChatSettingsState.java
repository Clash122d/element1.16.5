// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ChatSettingsState implements EnumParam<String>
{
    @SerializedName("in")
    IN("in"), 
    @SerializedName("kicked")
    KICKED("kicked"), 
    @SerializedName("left")
    LEFT("left"), 
    @SerializedName("out")
    OUT("out");
    
    private final String value;
    
    private ChatSettingsState(final String value) {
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
