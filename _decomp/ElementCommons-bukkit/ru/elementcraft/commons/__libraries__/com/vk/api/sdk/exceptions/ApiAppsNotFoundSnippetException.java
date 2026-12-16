// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAppsNotFoundSnippetException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Not found snippet";
    
    public ApiAppsNotFoundSnippetException(final Error error) {
        super(error.setErrorText("Not found snippet"));
    }
    
    public ApiAppsNotFoundSnippetException() {
        super(new Error().setErrorCode(ApiAppsNotFoundSnippetException.ERROR_CODE).setErrorText("Not found snippet"));
    }
    
    static {
        ERROR_CODE = 11006;
    }
}
