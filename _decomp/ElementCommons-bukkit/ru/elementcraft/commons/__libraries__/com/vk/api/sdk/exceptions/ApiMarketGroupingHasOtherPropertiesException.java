// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketGroupingHasOtherPropertiesException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Grouping has other properties";
    
    public ApiMarketGroupingHasOtherPropertiesException(final Error error) {
        super(error.setErrorText("Grouping has other properties"));
    }
    
    public ApiMarketGroupingHasOtherPropertiesException() {
        super(new Error().setErrorCode(ApiMarketGroupingHasOtherPropertiesException.ERROR_CODE).setErrorText("Grouping has other properties"));
    }
    
    static {
        ERROR_CODE = 1414;
    }
}
