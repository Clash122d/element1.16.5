// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetTargetingStatsAdFormat implements EnumParam<Integer>
{
    @SerializedName("1")
    IMAGE_AND_TEXT(Integer.valueOf(1)), 
    @SerializedName("2")
    BIG_IMAGE(Integer.valueOf(2)), 
    @SerializedName("4")
    EXCLUSIVE_FORMAT(Integer.valueOf(4)), 
    @SerializedName("7")
    COMMUNITY_SQUARE_IMAGE(Integer.valueOf(7)), 
    @SerializedName("10")
    SPECIAL_APP_FORMAT(Integer.valueOf(10)), 
    @SerializedName("6")
    SPECIAL_COMMUNITY_FORMAT(Integer.valueOf(6)), 
    @SerializedName("9")
    POST_IN_COMMUNITY(Integer.valueOf(9)), 
    @SerializedName("11")
    APP_BOARD(Integer.valueOf(11));
    
    private final Integer value;
    
    private GetTargetingStatsAdFormat(final Integer value) {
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
