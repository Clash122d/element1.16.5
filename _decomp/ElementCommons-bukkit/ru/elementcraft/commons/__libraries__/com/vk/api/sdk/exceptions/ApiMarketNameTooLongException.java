// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketNameTooLongException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Name too long";
    
    public ApiMarketNameTooLongException(final Error error) {
        super(error.setErrorText("Name too long"));
    }
    
    public ApiMarketNameTooLongException() {
        super(new Error().setErrorCode(ApiMarketNameTooLongException.ERROR_CODE).setErrorText("Name too long"));
    }
    
    static {
        ERROR_CODE = 1421;
    }
}
