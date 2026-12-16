// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetMyShortDescriptionResponse;

public class GetMyShortDescription extends BaseRequest<GetMyShortDescription, GetMyShortDescriptionResponse>
{
    public GetMyShortDescription() {
        super(GetMyShortDescriptionResponse.class);
    }
    
    public GetMyShortDescription languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
