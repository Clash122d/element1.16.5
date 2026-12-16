// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CreateSubtype implements EnumParam<Integer>
{
    @SerializedName("0")
    NONE(Integer.valueOf(0)), 
    @SerializedName("1")
    PLACE_OR_BUSINESS(Integer.valueOf(1)), 
    @SerializedName("2")
    COMPANY_OR_WEBSITE(Integer.valueOf(2)), 
    @SerializedName("3")
    PERSON_OR_GROUP(Integer.valueOf(3)), 
    @SerializedName("4")
    PRODUCT_OR_ART(Integer.valueOf(4));
    
    private final Integer value;
    
    private CreateSubtype(final Integer value) {
        this.value = value;
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toString().toLowerCase();
    }
}
