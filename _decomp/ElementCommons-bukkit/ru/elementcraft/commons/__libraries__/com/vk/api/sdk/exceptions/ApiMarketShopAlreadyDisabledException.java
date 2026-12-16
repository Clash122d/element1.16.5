// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketShopAlreadyDisabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Market was already disabled in this group";
    
    public ApiMarketShopAlreadyDisabledException(final Error error) {
        super(error.setErrorText("Market was already disabled in this group"));
    }
    
    public ApiMarketShopAlreadyDisabledException() {
        super(new Error().setErrorCode(ApiMarketShopAlreadyDisabledException.ERROR_CODE).setErrorText("Market was already disabled in this group"));
    }
    
    static {
        ERROR_CODE = 1432;
    }
}
