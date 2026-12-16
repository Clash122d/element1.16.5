// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketGroupingItemsMustHaveDistinctPropertiesException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Item must have distinct properties";
    
    public ApiMarketGroupingItemsMustHaveDistinctPropertiesException(final Error error) {
        super(error.setErrorText("Item must have distinct properties"));
    }
    
    public ApiMarketGroupingItemsMustHaveDistinctPropertiesException() {
        super(new Error().setErrorCode(ApiMarketGroupingItemsMustHaveDistinctPropertiesException.ERROR_CODE).setErrorText("Item must have distinct properties"));
    }
    
    static {
        ERROR_CODE = 1426;
    }
}
