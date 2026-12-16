// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessPageException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to page denied";
    
    public ApiAccessPageException(final Error error) {
        super(error.setErrorText("Access to page denied"));
    }
    
    public ApiAccessPageException() {
        super(new Error().setErrorCode(ApiAccessPageException.ERROR_CODE).setErrorText("Access to page denied"));
    }
    
    static {
        ERROR_CODE = 141;
    }
}
