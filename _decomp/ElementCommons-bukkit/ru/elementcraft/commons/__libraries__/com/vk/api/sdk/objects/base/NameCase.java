// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum NameCase implements EnumParam<String>
{
    @SerializedName("Nom")
    NOMINATIVE("Nom"), 
    @SerializedName("Gen")
    GENITIVE("Gen"), 
    @SerializedName("Dat")
    DATIVE("Dat"), 
    @SerializedName("Acc")
    ACCUSATIVE("Acc"), 
    @SerializedName("Ins")
    INSTRUMENTAL("Ins"), 
    @SerializedName("Abl")
    PREPOSITIONAL("Abl");
    
    private final String value;
    
    private NameCase(final String value) {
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
