// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.botcommandscope.BotCommandScope;
import ru.elementcraft.commons.__libraries__.telegrambot.model.BotCommand;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetMyCommands extends BaseRequest<SetMyCommands, BaseResponse>
{
    public SetMyCommands(final BotCommand... commands) {
        super(BaseResponse.class);
        this.add("commands", commands);
    }
    
    public SetMyCommands scope(final BotCommandScope scope) {
        this.add("scope", scope);
        return this;
    }
    
    public SetMyCommands languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
