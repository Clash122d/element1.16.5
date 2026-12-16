// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

public class SendGame extends AbstractSendRequest<SendGame>
{
    public SendGame(final Object chatId, final String gameShortName) {
        super(chatId);
        this.add("game_short_name", gameShortName);
    }
}
