// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetMessagesUploadServerType implements EnumParam<String>
{
    @SerializedName("audio_message")
    AUDIO_MESSAGE("audio_message"), 
    @SerializedName("doc")
    DOC("doc"), 
    @SerializedName("graffiti")
    GRAFFITI("graffiti");
    
    private final String value;
    
    private GetMessagesUploadServerType(final String value) {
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
