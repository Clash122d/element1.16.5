// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupHostNeed2faException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "User needs to enable 2FA for this action";
    
    public ApiGroupHostNeed2faException(final Error error) {
        super(error.setErrorText("User needs to enable 2FA for this action"));
    }
    
    public ApiGroupHostNeed2faException() {
        super(new Error().setErrorCode(ApiGroupHostNeed2faException.ERROR_CODE).setErrorText("User needs to enable 2FA for this action"));
    }
    
    static {
        ERROR_CODE = 704;
    }
}
