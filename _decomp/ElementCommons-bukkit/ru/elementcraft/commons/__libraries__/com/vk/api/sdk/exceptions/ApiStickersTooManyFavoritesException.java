// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiStickersTooManyFavoritesException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many favorite stickers";
    
    public ApiStickersTooManyFavoritesException(final Error error) {
        super(error.setErrorText("Too many favorite stickers"));
    }
    
    public ApiStickersTooManyFavoritesException() {
        super(new Error().setErrorCode(ApiStickersTooManyFavoritesException.ERROR_CODE).setErrorText("Too many favorite stickers"));
    }
    
    static {
        ERROR_CODE = 2101;
    }
}
