// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessNoteCommentException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "You can't comment this note";
    
    public ApiAccessNoteCommentException(final Error error) {
        super(error.setErrorText("You can't comment this note"));
    }
    
    public ApiAccessNoteCommentException() {
        super(new Error().setErrorCode(ApiAccessNoteCommentException.ERROR_CODE).setErrorText("You can't comment this note"));
    }
    
    static {
        ERROR_CODE = 182;
    }
}
