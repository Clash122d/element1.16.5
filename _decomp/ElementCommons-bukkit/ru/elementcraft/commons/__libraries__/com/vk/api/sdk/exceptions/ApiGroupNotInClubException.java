// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupNotInClubException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "User should be in club";
    
    public ApiGroupNotInClubException(final Error error) {
        super(error.setErrorText("User should be in club"));
    }
    
    public ApiGroupNotInClubException() {
        super(new Error().setErrorCode(ApiGroupNotInClubException.ERROR_CODE).setErrorText("User should be in club"));
    }
    
    static {
        ERROR_CODE = 701;
    }
}
