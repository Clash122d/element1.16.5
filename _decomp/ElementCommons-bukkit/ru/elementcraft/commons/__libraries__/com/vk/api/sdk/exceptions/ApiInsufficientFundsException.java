// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiInsufficientFundsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Application has insufficient funds";
    
    public ApiInsufficientFundsException(final Error error) {
        super(error.setErrorText("Application has insufficient funds"));
    }
    
    public ApiInsufficientFundsException() {
        super(new Error().setErrorCode(ApiInsufficientFundsException.ERROR_CODE).setErrorText("Application has insufficient funds"));
    }
    
    static {
        ERROR_CODE = 147;
    }
}
