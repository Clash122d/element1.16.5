// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum LookalikeRequestStatus implements EnumParam<String>
{
    @SerializedName("search_in_progress")
    SEARCH_IN_PROGRESS("search_in_progress"), 
    @SerializedName("search_failed")
    SEARCH_FAILED("search_failed"), 
    @SerializedName("search_done")
    SEARCH_DONE("search_done"), 
    @SerializedName("save_in_progress")
    SAVE_IN_PROGRESS("save_in_progress"), 
    @SerializedName("save_failed")
    SAVE_FAILED("save_failed"), 
    @SerializedName("save_done")
    SAVE_DONE("save_done");
    
    private final String value;
    
    private LookalikeRequestStatus(final String value) {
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
