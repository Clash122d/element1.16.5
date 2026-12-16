// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamDocRestoreAccessException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to document restoring is denied";
    
    public ApiParamDocRestoreAccessException(final Error error) {
        super(error.setErrorText("Access to document restoring is denied"));
    }
    
    public ApiParamDocRestoreAccessException() {
        super(new Error().setErrorCode(ApiParamDocRestoreAccessException.ERROR_CODE).setErrorText("Access to document restoring is denied"));
    }
    
    static {
        ERROR_CODE = 1154;
    }
}
