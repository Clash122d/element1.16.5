// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesIntentCantUseException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot use this intent";
    
    public ApiMessagesIntentCantUseException(final Error error) {
        super(error.setErrorText("Cannot use this intent"));
    }
    
    public ApiMessagesIntentCantUseException() {
        super(new Error().setErrorCode(ApiMessagesIntentCantUseException.ERROR_CODE).setErrorText("Cannot use this intent"));
    }
    
    static {
        ERROR_CODE = 943;
    }
}
