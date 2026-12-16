// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum DocAttachmentType implements EnumParam<String>
{
    @SerializedName("doc")
    DOC("doc"), 
    @SerializedName("graffiti")
    GRAFFITI("graffiti"), 
    @SerializedName("audio_message")
    AUDIO_MESSAGE("audio_message");
    
    private final String value;
    
    private DocAttachmentType(final String value) {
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
