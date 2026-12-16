// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessGroupException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to group denied";
    
    public ApiAccessGroupException(final Error error) {
        super(error.setErrorText("Access to group denied"));
    }
    
    public ApiAccessGroupException() {
        super(new Error().setErrorCode(ApiAccessGroupException.ERROR_CODE).setErrorText("Access to group denied"));
    }
    
    static {
        ERROR_CODE = 203;
    }
}
