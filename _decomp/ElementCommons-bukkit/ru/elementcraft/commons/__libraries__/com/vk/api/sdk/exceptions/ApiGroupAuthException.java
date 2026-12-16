// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupAuthException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Group authorization failed";
    
    public ApiGroupAuthException(final Error error) {
        super(error.setErrorText("Group authorization failed"));
    }
    
    public ApiGroupAuthException() {
        super(new Error().setErrorCode(ApiGroupAuthException.ERROR_CODE).setErrorText("Group authorization failed"));
    }
    
    static {
        ERROR_CODE = 27;
    }
}
