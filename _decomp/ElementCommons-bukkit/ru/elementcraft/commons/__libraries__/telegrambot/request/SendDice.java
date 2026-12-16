// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

public class SendDice extends AbstractSendRequest<SendDice>
{
    public SendDice(final Object chatId) {
        super(chatId);
    }
    
    public SendDice emoji(final String emoji) {
        return ((BaseRequest<SendDice, R>)this).add("emoji", emoji);
    }
    
    public SendDice darts() {
        return this.emoji("\ud83c\udfaf");
    }
    
    public SendDice basketball() {
        return this.emoji("\ud83c\udfc0");
    }
    
    public SendDice football() {
        return this.emoji("\u26bd");
    }
    
    public SendDice slotMachine() {
        return this.emoji("\ud83c\udfb0");
    }
    
    public SendDice bowling() {
        return this.emoji("\ud83c\udfb3");
    }
}
