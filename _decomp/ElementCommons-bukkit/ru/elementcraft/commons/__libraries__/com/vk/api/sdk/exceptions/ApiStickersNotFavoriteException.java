// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiStickersNotFavoriteException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Stickers are not favorite";
    
    public ApiStickersNotFavoriteException(final Error error) {
        super(error.setErrorText("Stickers are not favorite"));
    }
    
    public ApiStickersNotFavoriteException() {
        super(new Error().setErrorCode(ApiStickersNotFavoriteException.ERROR_CODE).setErrorText("Stickers are not favorite"));
    }
    
    static {
        ERROR_CODE = 2102;
    }
}
