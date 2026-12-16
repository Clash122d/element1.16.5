// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessNoteException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to note denied";
    
    public ApiAccessNoteException(final Error error) {
        super(error.setErrorText("Access to note denied"));
    }
    
    public ApiAccessNoteException() {
        super(new Error().setErrorCode(ApiAccessNoteException.ERROR_CODE).setErrorText("Access to note denied"));
    }
    
    static {
        ERROR_CODE = 181;
    }
}
