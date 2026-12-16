// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesMessageRequestAlreadySentException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Message request already sent";
    
    public ApiMessagesMessageRequestAlreadySentException(final Error error) {
        super(error.setErrorText("Message request already sent"));
    }
    
    public ApiMessagesMessageRequestAlreadySentException() {
        super(new Error().setErrorCode(ApiMessagesMessageRequestAlreadySentException.ERROR_CODE).setErrorText("Message request already sent"));
    }
    
    static {
        ERROR_CODE = 939;
    }
}
