// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiUnknownGroupException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Unknown group";
    
    public ApiUnknownGroupException(final Error error) {
        super(error.setErrorText("Unknown group"));
    }
    
    public ApiUnknownGroupException() {
        super(new Error().setErrorCode(ApiUnknownGroupException.ERROR_CODE).setErrorText("Unknown group"));
    }
    
    static {
        ERROR_CODE = 40;
    }
}
