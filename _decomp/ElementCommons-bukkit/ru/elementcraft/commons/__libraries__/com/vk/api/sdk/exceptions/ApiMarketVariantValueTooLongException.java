// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketVariantValueTooLongException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Variant value is too long";
    
    public ApiMarketVariantValueTooLongException(final Error error) {
        super(error.setErrorText("Variant value is too long"));
    }
    
    public ApiMarketVariantValueTooLongException() {
        super(new Error().setErrorCode(ApiMarketVariantValueTooLongException.ERROR_CODE).setErrorText("Variant value is too long"));
    }
    
    static {
        ERROR_CODE = 1423;
    }
}
