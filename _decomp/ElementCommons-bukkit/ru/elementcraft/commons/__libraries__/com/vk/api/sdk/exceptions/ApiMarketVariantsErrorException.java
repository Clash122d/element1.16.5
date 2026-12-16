// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketVariantsErrorException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Variants error";
    
    public ApiMarketVariantsErrorException(final Error error) {
        super(error.setErrorText("Variants error"));
    }
    
    public ApiMarketVariantsErrorException() {
        super(new Error().setErrorCode(ApiMarketVariantsErrorException.ERROR_CODE).setErrorText("Variants error"));
    }
    
    static {
        ERROR_CODE = 1411;
    }
}
