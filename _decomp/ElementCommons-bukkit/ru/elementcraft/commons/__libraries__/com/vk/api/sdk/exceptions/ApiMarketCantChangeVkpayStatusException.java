// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketCantChangeVkpayStatusException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "VK Pay status can not be changed";
    
    public ApiMarketCantChangeVkpayStatusException(final Error error) {
        super(error.setErrorText("VK Pay status can not be changed"));
    }
    
    public ApiMarketCantChangeVkpayStatusException() {
        super(new Error().setErrorCode(ApiMarketCantChangeVkpayStatusException.ERROR_CODE).setErrorText("VK Pay status can not be changed"));
    }
    
    static {
        ERROR_CODE = 1430;
    }
}
