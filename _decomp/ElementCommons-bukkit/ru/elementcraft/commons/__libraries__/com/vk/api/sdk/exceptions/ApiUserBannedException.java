// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiUserBannedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "User was banned";
    
    public ApiUserBannedException(final Error error) {
        super(error.setErrorText("User was banned"));
    }
    
    public ApiUserBannedException() {
        super(new Error().setErrorCode(ApiUserBannedException.ERROR_CODE).setErrorText("User was banned"));
    }
    
    static {
        ERROR_CODE = 37;
    }
}
