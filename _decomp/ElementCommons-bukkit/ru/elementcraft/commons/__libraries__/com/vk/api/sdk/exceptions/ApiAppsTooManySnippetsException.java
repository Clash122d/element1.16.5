// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAppsTooManySnippetsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many snippets";
    
    public ApiAppsTooManySnippetsException(final Error error) {
        super(error.setErrorText("Too many snippets"));
    }
    
    public ApiAppsTooManySnippetsException() {
        super(new Error().setErrorCode(ApiAppsTooManySnippetsException.ERROR_CODE).setErrorText("Too many snippets"));
    }
    
    static {
        ERROR_CODE = 11005;
    }
}
