// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketGroupingMustHaveVariantsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Grouping must have variants";
    
    public ApiMarketGroupingMustHaveVariantsException(final Error error) {
        super(error.setErrorText("Grouping must have variants"));
    }
    
    public ApiMarketGroupingMustHaveVariantsException() {
        super(new Error().setErrorCode(ApiMarketGroupingMustHaveVariantsException.ERROR_CODE).setErrorText("Grouping must have variants"));
    }
    
    static {
        ERROR_CODE = 1415;
    }
}
