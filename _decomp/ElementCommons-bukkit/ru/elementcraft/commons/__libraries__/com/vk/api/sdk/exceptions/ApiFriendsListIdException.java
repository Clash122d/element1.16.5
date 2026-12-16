// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFriendsListIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid list id";
    
    public ApiFriendsListIdException(final Error error) {
        super(error.setErrorText("Invalid list id"));
    }
    
    public ApiFriendsListIdException() {
        super(new Error().setErrorCode(ApiFriendsListIdException.ERROR_CODE).setErrorText("Invalid list id"));
    }
    
    static {
        ERROR_CODE = 171;
    }
}
