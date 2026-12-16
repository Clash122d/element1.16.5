// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetMyDescriptionResponse;

public class GetMyDescription extends BaseRequest<GetMyDescription, GetMyDescriptionResponse>
{
    public GetMyDescription() {
        super(GetMyDescriptionResponse.class);
    }
    
    public GetMyDescription languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
