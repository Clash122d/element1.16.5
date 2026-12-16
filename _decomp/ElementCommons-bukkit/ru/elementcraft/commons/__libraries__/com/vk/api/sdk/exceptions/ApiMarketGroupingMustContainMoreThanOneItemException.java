// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketGroupingMustContainMoreThanOneItemException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Grouping must have two or more items";
    
    public ApiMarketGroupingMustContainMoreThanOneItemException(final Error error) {
        super(error.setErrorText("Grouping must have two or more items"));
    }
    
    public ApiMarketGroupingMustContainMoreThanOneItemException() {
        super(new Error().setErrorCode(ApiMarketGroupingMustContainMoreThanOneItemException.ERROR_CODE).setErrorText("Grouping must have two or more items"));
    }
    
    static {
        ERROR_CODE = 1425;
    }
}
