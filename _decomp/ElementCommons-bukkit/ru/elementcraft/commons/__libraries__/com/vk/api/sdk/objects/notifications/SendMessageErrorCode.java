// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SendMessageErrorCode implements EnumParam<Integer>
{
    @SerializedName("1")
    NOTIFICATIONS_DISABLED(Integer.valueOf(1)), 
    @SerializedName("2")
    FLOOD_CONTROL_PER_HOUR(Integer.valueOf(2)), 
    @SerializedName("3")
    FLOOD_CONTROL_PER_DAY(Integer.valueOf(3)), 
    @SerializedName("4")
    APP_IS_NOT_INSTALLED(Integer.valueOf(4));
    
    private final Integer value;
    
    private SendMessageErrorCode(final Integer value) {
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
