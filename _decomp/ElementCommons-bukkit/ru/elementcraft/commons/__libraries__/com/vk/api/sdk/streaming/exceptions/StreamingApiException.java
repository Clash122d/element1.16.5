// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.StreamingError;

public class StreamingApiException extends Exception
{
    public StreamingApiException(final StreamingError error) {
        super("Code " + error.getErrorCode() + ": " + error.getMessage());
    }
}
