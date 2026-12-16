// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketVariantNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Variant not found";
    
    public ApiMarketVariantNotFoundException(final Error error) {
        super(error.setErrorText("Variant not found"));
    }
    
    public ApiMarketVariantNotFoundException() {
        super(new Error().setErrorCode(ApiMarketVariantNotFoundException.ERROR_CODE).setErrorText("Variant not found"));
    }
    
    static {
        ERROR_CODE = 1416;
    }
}
