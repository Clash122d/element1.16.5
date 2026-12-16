// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketShopAlreadyEnabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Market was already enabled in this group";
    
    public ApiMarketShopAlreadyEnabledException(final Error error) {
        super(error.setErrorText("Market was already enabled in this group"));
    }
    
    public ApiMarketShopAlreadyEnabledException() {
        super(new Error().setErrorCode(ApiMarketShopAlreadyEnabledException.ERROR_CODE).setErrorText("Market was already enabled in this group"));
    }
    
    static {
        ERROR_CODE = 1431;
    }
}
