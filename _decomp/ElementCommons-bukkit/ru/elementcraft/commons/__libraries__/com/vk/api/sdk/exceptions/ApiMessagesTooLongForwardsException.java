// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesTooLongForwardsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many forwarded messages";
    
    public ApiMessagesTooLongForwardsException(final Error error) {
        super(error.setErrorText("Too many forwarded messages"));
    }
    
    public ApiMessagesTooLongForwardsException() {
        super(new Error().setErrorCode(ApiMessagesTooLongForwardsException.ERROR_CODE).setErrorText("Too many forwarded messages"));
    }
    
    static {
        ERROR_CODE = 913;
    }
}
