// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAppsEmptySnippetDataException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Empty snippet data";
    
    public ApiAppsEmptySnippetDataException(final Error error) {
        super(error.setErrorText("Empty snippet data"));
    }
    
    public ApiAppsEmptySnippetDataException() {
        super(new Error().setErrorCode(ApiAppsEmptySnippetDataException.ERROR_CODE).setErrorText("Empty snippet data"));
    }
    
    static {
        ERROR_CODE = 11004;
    }
}
