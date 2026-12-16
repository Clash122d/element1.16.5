// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesMessageCannotBeForwardedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Message cannot be forwarded";
    
    public ApiMessagesMessageCannotBeForwardedException(final Error error) {
        super(error.setErrorText("Message cannot be forwarded"));
    }
    
    public ApiMessagesMessageCannotBeForwardedException() {
        super(new Error().setErrorCode(ApiMessagesMessageCannotBeForwardedException.ERROR_CODE).setErrorText("Message cannot be forwarded"));
    }
    
    static {
        ERROR_CODE = 969;
    }
}
