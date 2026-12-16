// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPollsAccessWithoutVoteException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access denied, please vote first";
    
    public ApiPollsAccessWithoutVoteException(final Error error) {
        super(error.setErrorText("Access denied, please vote first"));
    }
    
    public ApiPollsAccessWithoutVoteException() {
        super(new Error().setErrorCode(ApiPollsAccessWithoutVoteException.ERROR_CODE).setErrorText("Access denied, please vote first"));
    }
    
    static {
        ERROR_CODE = 253;
    }
}
