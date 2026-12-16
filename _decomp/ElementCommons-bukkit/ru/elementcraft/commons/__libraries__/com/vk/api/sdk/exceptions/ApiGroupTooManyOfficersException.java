// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupTooManyOfficersException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many officers in club";
    
    public ApiGroupTooManyOfficersException(final Error error) {
        super(error.setErrorText("Too many officers in club"));
    }
    
    public ApiGroupTooManyOfficersException() {
        super(new Error().setErrorCode(ApiGroupTooManyOfficersException.ERROR_CODE).setErrorText("Too many officers in club"));
    }
    
    static {
        ERROR_CODE = 702;
    }
}
