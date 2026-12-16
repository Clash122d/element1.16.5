// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketPropertyNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Property not found";
    
    public ApiMarketPropertyNotFoundException(final Error error) {
        super(error.setErrorText("Property not found"));
    }
    
    public ApiMarketPropertyNotFoundException() {
        super(new Error().setErrorCode(ApiMarketPropertyNotFoundException.ERROR_CODE).setErrorText("Property not found"));
    }
    
    static {
        ERROR_CODE = 1417;
    }
}
