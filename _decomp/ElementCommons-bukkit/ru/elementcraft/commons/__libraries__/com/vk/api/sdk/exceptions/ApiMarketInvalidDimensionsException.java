// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketInvalidDimensionsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Specify width, length, height and weight all together";
    
    public ApiMarketInvalidDimensionsException(final Error error) {
        super(error.setErrorText("Specify width, length, height and weight all together"));
    }
    
    public ApiMarketInvalidDimensionsException() {
        super(new Error().setErrorCode(ApiMarketInvalidDimensionsException.ERROR_CODE).setErrorText("Specify width, length, height and weight all together"));
    }
    
    static {
        ERROR_CODE = 1429;
    }
}
