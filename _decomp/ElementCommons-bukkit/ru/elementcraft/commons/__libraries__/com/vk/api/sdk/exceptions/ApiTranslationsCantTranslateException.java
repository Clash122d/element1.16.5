// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiTranslationsCantTranslateException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't translate.";
    
    public ApiTranslationsCantTranslateException(final Error error) {
        super(error.setErrorText("Can't translate."));
    }
    
    public ApiTranslationsCantTranslateException() {
        super(new Error().setErrorCode(ApiTranslationsCantTranslateException.ERROR_CODE).setErrorText("Can't translate."));
    }
    
    static {
        ERROR_CODE = 11101;
    }
}
