// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPrivateProfileException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "This profile is private";
    
    public ApiPrivateProfileException(final Error error) {
        super(error.setErrorText("This profile is private"));
    }
    
    public ApiPrivateProfileException() {
        super(new Error().setErrorCode(ApiPrivateProfileException.ERROR_CODE).setErrorText("This profile is private"));
    }
    
    static {
        ERROR_CODE = 30;
    }
}
