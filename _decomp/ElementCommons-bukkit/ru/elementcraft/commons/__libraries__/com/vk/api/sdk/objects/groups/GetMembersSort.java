// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetMembersSort implements EnumParam<String>
{
    @SerializedName("id_asc")
    ID_ASC("id_asc"), 
    @SerializedName("id_desc")
    ID_DESC("id_desc"), 
    @SerializedName("time_asc")
    TIME_ASC("time_asc"), 
    @SerializedName("time_desc")
    TIME_DESC("time_desc");
    
    private final String value;
    
    private GetMembersSort(final String value) {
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
