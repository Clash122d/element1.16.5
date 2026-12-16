// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupNeed2faException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "You need to enable 2FA for this action";
    
    public ApiGroupNeed2faException(final Error error) {
        super(error.setErrorText("You need to enable 2FA for this action"));
    }
    
    public ApiGroupNeed2faException() {
        super(new Error().setErrorCode(ApiGroupNeed2faException.ERROR_CODE).setErrorText("You need to enable 2FA for this action"));
    }
    
    static {
        ERROR_CODE = 703;
    }
}
