// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallAddPostException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to adding post denied";
    
    public ApiWallAddPostException(final Error error) {
        super(error.setErrorText("Access to adding post denied"));
    }
    
    public ApiWallAddPostException() {
        super(new Error().setErrorCode(ApiWallAddPostException.ERROR_CODE).setErrorText("Access to adding post denied"));
    }
    
    static {
        ERROR_CODE = 214;
    }
}
