// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesTooBigException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't sent this message, because it's too big";
    
    public ApiMessagesTooBigException(final Error error) {
        super(error.setErrorText("Can't sent this message, because it's too big"));
    }
    
    public ApiMessagesTooBigException() {
        super(new Error().setErrorCode(ApiMessagesTooBigException.ERROR_CODE).setErrorText("Can't sent this message, because it's too big"));
    }
    
    static {
        ERROR_CODE = 910;
    }
}
