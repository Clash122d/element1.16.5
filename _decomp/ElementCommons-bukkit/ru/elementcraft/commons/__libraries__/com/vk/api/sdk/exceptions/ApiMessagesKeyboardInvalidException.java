// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesKeyboardInvalidException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Keyboard format is invalid";
    
    public ApiMessagesKeyboardInvalidException(final Error error) {
        super(error.setErrorText("Keyboard format is invalid"));
    }
    
    public ApiMessagesKeyboardInvalidException() {
        super(new Error().setErrorCode(ApiMessagesKeyboardInvalidException.ERROR_CODE).setErrorText("Keyboard format is invalid"));
    }
    
    static {
        ERROR_CODE = 911;
    }
}
