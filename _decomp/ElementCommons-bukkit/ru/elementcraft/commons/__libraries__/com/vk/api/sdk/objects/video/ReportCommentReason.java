// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ReportCommentReason implements EnumParam<Integer>
{
    @SerializedName("0")
    _0(Integer.valueOf(0)), 
    @SerializedName("1")
    _1(Integer.valueOf(1)), 
    @SerializedName("2")
    _2(Integer.valueOf(2)), 
    @SerializedName("4")
    _4(Integer.valueOf(4)), 
    @SerializedName("5")
    _5(Integer.valueOf(5)), 
    @SerializedName("6")
    _6(Integer.valueOf(6)), 
    @SerializedName("8")
    _8(Integer.valueOf(8)), 
    @SerializedName("9")
    _9(Integer.valueOf(9)), 
    @SerializedName("10")
    _10(Integer.valueOf(10)), 
    @SerializedName("11")
    _11(Integer.valueOf(11)), 
    @SerializedName("12")
    _12(Integer.valueOf(12)), 
    @SerializedName("13")
    _13(Integer.valueOf(13)), 
    @SerializedName("15")
    _15(Integer.valueOf(15)), 
    @SerializedName("27")
    _27(Integer.valueOf(27)), 
    @SerializedName("41")
    _41(Integer.valueOf(41)), 
    @SerializedName("42")
    _42(Integer.valueOf(42)), 
    @SerializedName("43")
    _43(Integer.valueOf(43)), 
    @SerializedName("101")
    _101(Integer.valueOf(101));
    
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
