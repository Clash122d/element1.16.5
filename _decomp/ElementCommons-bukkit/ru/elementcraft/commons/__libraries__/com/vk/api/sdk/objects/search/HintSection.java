// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.search;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum HintSection implements EnumParam<String>
{
    @SerializedName("groups")
    GROUPS("groups"), 
    @SerializedName("events")
    EVENTS("events"), 
    @SerializedName("publics")
    PUBLICS("publics"), 
    @SerializedName("correspondents")
    CORRESPONDENTS("correspondents"), 
    @SerializedName("people")
    PEOPLE("people"), 
    @SerializedName("friends")
    FRIENDS("friends"), 
    @SerializedName("mutual_friends")
    MUTUAL_FRIENDS("mutual_friends"), 
    @SerializedName("promo")
    PROMO("promo");
    
    private final String value;
    
    private HintSection(final String value) {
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
