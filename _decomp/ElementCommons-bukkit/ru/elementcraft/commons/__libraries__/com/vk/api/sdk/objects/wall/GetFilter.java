// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetFilter implements EnumParam<String>
{
    @SerializedName("owner")
    OWNER("owner"), 
    @SerializedName("others")
    OTHERS("others"), 
    @SerializedName("all")
    ALL("all"), 
    @SerializedName("postponed")
    POSTPONED("postponed"), 
    @SerializedName("suggests")
    SUGGESTS("suggests"), 
    @SerializedName("archived")
    ARCHIVED("archived"), 
    @SerializedName("donut")
    DONUT("donut");
    
    private final String value;
    
    private GetFilter(final String value) {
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
