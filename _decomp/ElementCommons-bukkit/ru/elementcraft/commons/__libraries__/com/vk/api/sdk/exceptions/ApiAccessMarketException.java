// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessMarketException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access denied";
    
    public ApiAccessMarketException(final Error error) {
        super(error.setErrorText("Access denied"));
    }
    
    public ApiAccessMarketException() {
        super(new Error().setErrorCode(ApiAccessMarketException.ERROR_CODE).setErrorText("Access denied"));
    }
    
    static {
        ERROR_CODE = 205;
    }
}
