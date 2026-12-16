// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiCuaConfirmationRequiredException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "CheckUserAction confirmation required";
    
    public ApiCuaConfirmationRequiredException(final Error error) {
        super(error.setErrorText("CheckUserAction confirmation required"));
    }
    
    public ApiCuaConfirmationRequiredException() {
        super(new Error().setErrorCode(ApiCuaConfirmationRequiredException.ERROR_CODE).setErrorText("CheckUserAction confirmation required"));
    }
    
    static {
        ERROR_CODE = 11500;
    }
}
