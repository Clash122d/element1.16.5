// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketGroupingItemsWithDifferentPropertiesException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Grouping items with different properties";
    
    public ApiMarketGroupingItemsWithDifferentPropertiesException(final Error error) {
        super(error.setErrorText("Grouping items with different properties"));
    }
    
    public ApiMarketGroupingItemsWithDifferentPropertiesException() {
        super(new Error().setErrorCode(ApiMarketGroupingItemsWithDifferentPropertiesException.ERROR_CODE).setErrorText("Grouping items with different properties"));
    }
    
    static {
        ERROR_CODE = 1412;
    }
}
