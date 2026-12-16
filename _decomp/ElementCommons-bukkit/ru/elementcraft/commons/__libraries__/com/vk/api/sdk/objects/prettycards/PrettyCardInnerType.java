// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PrettyCardInnerType implements EnumParam<String>
{
    @SerializedName("prettyCards_prettyCard")
    PRETTYCARDS_PRETTYCARD("prettyCards_prettyCard");
    
    private final String value;
    
    private PrettyCardInnerType(final String value) {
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
