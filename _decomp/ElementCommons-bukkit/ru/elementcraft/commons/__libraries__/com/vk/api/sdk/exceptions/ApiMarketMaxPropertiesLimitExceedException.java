// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketMaxPropertiesLimitExceedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Max properties limit exceeded";
    
    public ApiMarketMaxPropertiesLimitExceedException(final Error error) {
        super(error.setErrorText("Max properties limit exceeded"));
    }
    
    public ApiMarketMaxPropertiesLimitExceedException() {
        super(new Error().setErrorCode(ApiMarketMaxPropertiesLimitExceedException.ERROR_CODE).setErrorText("Max properties limit exceeded"));
    }
    
    static {
        ERROR_CODE = 1418;
    }
}
