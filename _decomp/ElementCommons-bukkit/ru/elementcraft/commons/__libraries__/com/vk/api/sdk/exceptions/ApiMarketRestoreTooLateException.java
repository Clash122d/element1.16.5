// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketRestoreTooLateException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too late for restore";
    
    public ApiMarketRestoreTooLateException(final Error error) {
        super(error.setErrorText("Too late for restore"));
    }
    
    public ApiMarketRestoreTooLateException() {
        super(new Error().setErrorCode(ApiMarketRestoreTooLateException.ERROR_CODE).setErrorText("Too late for restore"));
    }
    
    static {
        ERROR_CODE = 1400;
    }
}
