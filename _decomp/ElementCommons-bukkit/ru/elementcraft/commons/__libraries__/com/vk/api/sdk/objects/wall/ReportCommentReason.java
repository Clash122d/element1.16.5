// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ReportCommentReason implements EnumParam<Integer>
{
    @SerializedName("0")
    SPAM(Integer.valueOf(0)), 
    @SerializedName("1")
    CHILD_PORNOGRAPHY(Integer.valueOf(1)), 
    @SerializedName("2")
    EXTREMISM(Integer.valueOf(2)), 
    @SerializedName("3")
    VIOLENCE(Integer.valueOf(3)), 
    @SerializedName("4")
    DRUG_PROPAGANDA(Integer.valueOf(4)), 
    @SerializedName("5")
    ADULT_MATERIAL(Integer.valueOf(5)), 
    @SerializedName("6")
    INSULT_ABUSE(Integer.valueOf(6)), 
    @SerializedName("8")
    SUICIDE_CALLS(Integer.valueOf(8)), 
    @SerializedName("11")
    WEAPONS_SELLING(Integer.valueOf(11));
    
    private final Integer value;
    
    private ReportCommentReason(final Integer value) {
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
