// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiUserDeletedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "User was deleted or banned";
    
    public ApiUserDeletedException(final Error error) {
        super(error.setErrorText("User was deleted or banned"));
    }
    
    public ApiUserDeletedException() {
        super(new Error().setErrorCode(ApiUserDeletedException.ERROR_CODE).setErrorText("User was deleted or banned"));
    }
    
    static {
        ERROR_CODE = 18;
    }
}
