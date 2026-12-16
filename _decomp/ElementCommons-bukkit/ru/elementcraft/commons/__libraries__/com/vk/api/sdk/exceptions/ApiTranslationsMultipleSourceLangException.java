// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiTranslationsMultipleSourceLangException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Multiple source languages. Only one allowed.";
    
    public ApiTranslationsMultipleSourceLangException(final Error error) {
        super(error.setErrorText("Multiple source languages. Only one allowed."));
    }
    
    public ApiTranslationsMultipleSourceLangException() {
        super(new Error().setErrorCode(ApiTranslationsMultipleSourceLangException.ERROR_CODE).setErrorText("Multiple source languages. Only one allowed."));
    }
    
    static {
        ERROR_CODE = 11102;
    }
}
