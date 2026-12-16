// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamNoteIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Note not found";
    
    public ApiParamNoteIdException(final Error error) {
        super(error.setErrorText("Note not found"));
    }
    
    public ApiParamNoteIdException() {
        super(new Error().setErrorCode(ApiParamNoteIdException.ERROR_CODE).setErrorText("Note not found"));
    }
    
    static {
        ERROR_CODE = 180;
    }
}
