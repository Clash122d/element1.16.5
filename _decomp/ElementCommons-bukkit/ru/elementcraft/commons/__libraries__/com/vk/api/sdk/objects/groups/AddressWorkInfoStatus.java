// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum AddressWorkInfoStatus implements EnumParam<String>
{
    @SerializedName("no_information")
    NO_INFORMATION("no_information"), 
    @SerializedName("temporarily_closed")
    TEMPORARILY_CLOSED("temporarily_closed"), 
    @SerializedName("always_opened")
    ALWAYS_OPENED("always_opened"), 
    @SerializedName("timetable")
    TIMETABLE("timetable"), 
    @SerializedName("forever_closed")
    FOREVER_CLOSED("forever_closed");
    
    private final String value;
    
    private AddressWorkInfoStatus(final String value) {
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
