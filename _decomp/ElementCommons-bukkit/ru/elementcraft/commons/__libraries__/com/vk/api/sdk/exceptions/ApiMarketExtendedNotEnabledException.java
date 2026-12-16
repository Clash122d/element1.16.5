// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketExtendedNotEnabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Extended market not enabled";
    
    public ApiMarketExtendedNotEnabledException(final Error error) {
        super(error.setErrorText("Extended market not enabled"));
    }
    
    public ApiMarketExtendedNotEnabledException() {
        super(new Error().setErrorCode(ApiMarketExtendedNotEnabledException.ERROR_CODE).setErrorText("Extended market not enabled"));
    }
    
    static {
        ERROR_CODE = 1409;
    }
}
