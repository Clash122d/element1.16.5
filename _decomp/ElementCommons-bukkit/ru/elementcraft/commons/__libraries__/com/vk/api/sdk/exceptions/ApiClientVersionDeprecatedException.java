// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiClientVersionDeprecatedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Client version deprecated";
    
    public ApiClientVersionDeprecatedException(final Error error) {
        super(error.setErrorText("Client version deprecated"));
    }
    
    public ApiClientVersionDeprecatedException() {
        super(new Error().setErrorCode(ApiClientVersionDeprecatedException.ERROR_CODE).setErrorText("Client version deprecated"));
    }
    
    static {
        ERROR_CODE = 34;
    }
}
