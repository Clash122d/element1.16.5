// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketGroupingAlreadyHasSuchVariantException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Grouping already has such variant";
    
    public ApiMarketGroupingAlreadyHasSuchVariantException(final Error error) {
        super(error.setErrorText("Grouping already has such variant"));
    }
    
    public ApiMarketGroupingAlreadyHasSuchVariantException() {
        super(new Error().setErrorCode(ApiMarketGroupingAlreadyHasSuchVariantException.ERROR_CODE).setErrorText("Grouping already has such variant"));
    }
    
    static {
        ERROR_CODE = 1413;
    }
}
