// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum TargSuggestionsSchoolsType implements EnumParam<String>
{
    @SerializedName("school")
    SCHOOL("school"), 
    @SerializedName("university")
    UNIVERSITY("university"), 
    @SerializedName("faculty")
    FACULTY("faculty"), 
    @SerializedName("chair")
    CHAIR("chair");
    
    private final String value;
    
    private TargSuggestionsSchoolsType(final String value) {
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
