// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesIntentLimitOverflowException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Limits overflow for this intent";
    
    public ApiMessagesIntentLimitOverflowException(final Error error) {
        super(error.setErrorText("Limits overflow for this intent"));
    }
    
    public ApiMessagesIntentLimitOverflowException() {
        super(new Error().setErrorCode(ApiMessagesIntentLimitOverflowException.ERROR_CODE).setErrorText("Limits overflow for this intent"));
    }
    
    static {
        ERROR_CODE = 944;
    }
}
