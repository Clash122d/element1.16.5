// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketVariantsNotEnabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Variants not enabled";
    
    public ApiMarketVariantsNotEnabledException(final Error error) {
        super(error.setErrorText("Variants not enabled"));
    }
    
    public ApiMarketVariantsNotEnabledException() {
        super(new Error().setErrorCode(ApiMarketVariantsNotEnabledException.ERROR_CODE).setErrorText("Variants not enabled"));
    }
    
    static {
        ERROR_CODE = 1410;
    }
}
