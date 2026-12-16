// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketMaxVariantsLimitExceedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Max variant limit exceeded";
    
    public ApiMarketMaxVariantsLimitExceedException(final Error error) {
        super(error.setErrorText("Max variant limit exceeded"));
    }
    
    public ApiMarketMaxVariantsLimitExceedException() {
        super(new Error().setErrorCode(ApiMarketMaxVariantsLimitExceedException.ERROR_CODE).setErrorText("Max variant limit exceeded"));
    }
    
    static {
        ERROR_CODE = 1419;
    }
}
