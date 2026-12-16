// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SaveProfileInfoRelation implements EnumParam<Integer>
{
    @SerializedName("0")
    NOT_SPECIFIED(Integer.valueOf(0)), 
    @SerializedName("1")
    SINGLE(Integer.valueOf(1)), 
    @SerializedName("2")
    RELATIONSHIP(Integer.valueOf(2)), 
    @SerializedName("3")
    ENGAGED(Integer.valueOf(3)), 
    @SerializedName("4")
    MARRIED(Integer.valueOf(4)), 
    @SerializedName("5")
    COMPLICATED(Integer.valueOf(5)), 
    @SerializedName("6")
    ACTIVELY_SEARCHING(Integer.valueOf(6)), 
    @SerializedName("7")
    IN_LOVE(Integer.valueOf(7)), 
    @SerializedName("8")
    IN_A_CIVIL_UNION(Integer.valueOf(8));
    
    private final Integer value;
    
    private SaveProfileInfoRelation(final Integer value) {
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
