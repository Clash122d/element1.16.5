// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.botcommandscope.BotCommandScope;
import ru.elementcraft.commons.__libraries__.telegrambot.response.GetMyCommandsResponse;

public class GetMyCommands extends BaseRequest<GetMyCommands, GetMyCommandsResponse>
{
    public GetMyCommands() {
        super(GetMyCommandsResponse.class);
    }
    
    public GetMyCommands scope(final BotCommandScope scope) {
        this.add("scope", scope);
        return this;
    }
    
    public GetMyCommands languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
