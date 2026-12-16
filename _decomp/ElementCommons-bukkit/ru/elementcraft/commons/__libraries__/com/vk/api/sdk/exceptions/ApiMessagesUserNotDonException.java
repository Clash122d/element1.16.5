// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesUserNotDonException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "You can't access donut chat without subscription";
    
    public ApiMessagesUserNotDonException(final Error error) {
        super(error.setErrorText("You can't access donut chat without subscription"));
    }
    
    public ApiMessagesUserNotDonException() {
        super(new Error().setErrorCode(ApiMessagesUserNotDonException.ERROR_CODE).setErrorText("You can't access donut chat without subscription"));
    }
    
    static {
        ERROR_CODE = 962;
    }
}
