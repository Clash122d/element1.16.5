// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketItemHasBadLinksException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Item has bad links in description";
    
    public ApiMarketItemHasBadLinksException(final Error error) {
        super(error.setErrorText("Item has bad links in description"));
    }
    
    public ApiMarketItemHasBadLinksException() {
        super(new Error().setErrorCode(ApiMarketItemHasBadLinksException.ERROR_CODE).setErrorText("Item has bad links in description"));
    }
    
    static {
        ERROR_CODE = 1408;
    }
}
