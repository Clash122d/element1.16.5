// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesInvalidReactionIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Unknown reaction passed";
    
    public ApiMessagesInvalidReactionIdException(final Error error) {
        super(error.setErrorText("Unknown reaction passed"));
    }
    
    public ApiMessagesInvalidReactionIdException() {
        super(new Error().setErrorCode(ApiMessagesInvalidReactionIdException.ERROR_CODE).setErrorText("Unknown reaction passed"));
    }
    
    static {
        ERROR_CODE = 1009;
    }
}
