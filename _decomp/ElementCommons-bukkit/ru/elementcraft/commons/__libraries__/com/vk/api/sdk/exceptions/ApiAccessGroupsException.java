// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessGroupsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to the groups list is denied due to the user's privacy settings";
    
    public ApiAccessGroupsException(final Error error) {
        super(error.setErrorText("Access to the groups list is denied due to the user's privacy settings"));
    }
    
    public ApiAccessGroupsException() {
        super(new Error().setErrorCode(ApiAccessGroupsException.ERROR_CODE).setErrorText("Access to the groups list is denied due to the user's privacy settings"));
    }
    
    static {
        ERROR_CODE = 260;
    }
}
