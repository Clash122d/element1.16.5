// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFriendsAddNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot add this user to friends as user not found";
    
    public ApiFriendsAddNotFoundException(final Error error) {
        super(error.setErrorText("Cannot add this user to friends as user not found"));
    }
    
    public ApiFriendsAddNotFoundException() {
        super(new Error().setErrorCode(ApiFriendsAddNotFoundException.ERROR_CODE).setErrorText("Cannot add this user to friends as user not found"));
    }
    
    static {
        ERROR_CODE = 177;
    }
}
