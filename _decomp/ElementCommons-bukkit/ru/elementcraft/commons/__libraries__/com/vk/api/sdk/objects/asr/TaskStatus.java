// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.asr;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum TaskStatus implements EnumParam<String>
{
    @SerializedName("processing")
    PROCESSING("processing"), 
    @SerializedName("finished")
    FINISHED("finished"), 
    @SerializedName("internal_error")
    INTERNAL_ERROR("internal_error"), 
    @SerializedName("transcoding_error")
    TRANSCODING_ERROR("transcoding_error"), 
    @SerializedName("recognition_error")
    RECOGNITION_ERROR("recognition_error");
    
    private final String value;
    
    private TaskStatus(final String value) {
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
