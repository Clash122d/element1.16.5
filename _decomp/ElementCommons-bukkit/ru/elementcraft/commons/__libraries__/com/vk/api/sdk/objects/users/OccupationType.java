// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum OccupationType implements EnumParam<String>
{
    @SerializedName("school")
    SCHOOL("school"), 
    @SerializedName("university")
    UNIVERSITY("university"), 
    @SerializedName("work")
    WORK("work");
    
    private final String value;
    
    private OccupationType(final String value) {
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
