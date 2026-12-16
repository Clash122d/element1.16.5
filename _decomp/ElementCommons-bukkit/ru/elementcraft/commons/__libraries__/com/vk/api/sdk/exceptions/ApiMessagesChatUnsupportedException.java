// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesChatUnsupportedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Chat not supported";
    
    public ApiMessagesChatUnsupportedException(final Error error) {
        super(error.setErrorText("Chat not supported"));
    }
    
    public ApiMessagesChatUnsupportedException() {
        super(new Error().setErrorCode(ApiMessagesChatUnsupportedException.ERROR_CODE).setErrorText("Chat not supported"));
    }
    
    static {
        ERROR_CODE = 946;
    }
}
