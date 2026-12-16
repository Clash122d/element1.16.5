// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetMyNameResponse;

public class GetMyName extends BaseRequest<GetMyName, GetMyNameResponse>
{
    public GetMyName() {
        super(GetMyNameResponse.class);
    }
    
    public GetMyName languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
