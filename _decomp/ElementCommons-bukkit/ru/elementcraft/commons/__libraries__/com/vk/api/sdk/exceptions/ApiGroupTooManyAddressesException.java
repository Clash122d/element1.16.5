// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupTooManyAddressesException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many addresses in club";
    
    public ApiGroupTooManyAddressesException(final Error error) {
        super(error.setErrorText("Too many addresses in club"));
    }
    
    public ApiGroupTooManyAddressesException() {
        super(new Error().setErrorCode(ApiGroupTooManyAddressesException.ERROR_CODE).setErrorText("Too many addresses in club"));
    }
    
    static {
        ERROR_CODE = 706;
    }
}
