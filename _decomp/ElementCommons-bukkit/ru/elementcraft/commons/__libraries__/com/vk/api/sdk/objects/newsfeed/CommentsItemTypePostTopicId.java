// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CommentsItemTypePostTopicId implements EnumParam<Integer>
{
    @SerializedName("0")
    EMPTY_TOPIC(Integer.valueOf(0)), 
    @SerializedName("1")
    ART(Integer.valueOf(1)), 
    @SerializedName("7")
    IT(Integer.valueOf(7)), 
    @SerializedName("12")
    GAMES(Integer.valueOf(12)), 
    @SerializedName("16")
    MUSIC(Integer.valueOf(16)), 
    @SerializedName("19")
    PHOTO(Integer.valueOf(19)), 
    @SerializedName("21")
    SCIENCE_AND_TECH(Integer.valueOf(21)), 
    @SerializedName("23")
    SPORT(Integer.valueOf(23)), 
    @SerializedName("25")
    TRAVEL(Integer.valueOf(25)), 
    @SerializedName("26")
    TV_AND_CINEMA(Integer.valueOf(26)), 
    @SerializedName("32")
    HUMOR(Integer.valueOf(32)), 
    @SerializedName("43")
    FASHION(Integer.valueOf(43));
    
    private final Integer value;
    
    private CommentsItemTypePostTopicId(final Integer value) {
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
