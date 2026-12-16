// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAsrAudioDurationFloodedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Total audio duration limit reached";
    
    public ApiAsrAudioDurationFloodedException(final Error error) {
        super(error.setErrorText("Total audio duration limit reached"));
    }
    
    public ApiAsrAudioDurationFloodedException() {
        super(new Error().setErrorCode(ApiAsrAudioDurationFloodedException.ERROR_CODE).setErrorText("Total audio duration limit reached"));
    }
    
    static {
        ERROR_CODE = 7701;
    }
}
