// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiStickersNotPurchasedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Stickers are not purchased";
    
    public ApiStickersNotPurchasedException(final Error error) {
        super(error.setErrorText("Stickers are not purchased"));
    }
    
    public ApiStickersNotPurchasedException() {
        super(new Error().setErrorCode(ApiStickersNotPurchasedException.ERROR_CODE).setErrorText("Stickers are not purchased"));
    }
    
    static {
        ERROR_CODE = 2100;
    }
}
