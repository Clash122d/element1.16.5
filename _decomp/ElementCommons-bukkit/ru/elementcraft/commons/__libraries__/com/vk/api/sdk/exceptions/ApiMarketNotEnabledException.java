// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketNotEnabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Market not enabled";
    
    public ApiMarketNotEnabledException(final Error error) {
        super(error.setErrorText("Market not enabled"));
    }
    
    public ApiMarketNotEnabledException() {
        super(new Error().setErrorCode(ApiMarketNotEnabledException.ERROR_CODE).setErrorText("Market not enabled"));
    }
    
    static {
        ERROR_CODE = 1438;
    }
}
