// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFriendsTooManyFriendsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many friends";
    
    public ApiFriendsTooManyFriendsException(final Error error) {
        super(error.setErrorText("Too many friends"));
    }
    
    public ApiFriendsTooManyFriendsException() {
        super(new Error().setErrorCode(ApiFriendsTooManyFriendsException.ERROR_CODE).setErrorText("Too many friends"));
    }
    
    static {
        ERROR_CODE = 242;
    }
}
