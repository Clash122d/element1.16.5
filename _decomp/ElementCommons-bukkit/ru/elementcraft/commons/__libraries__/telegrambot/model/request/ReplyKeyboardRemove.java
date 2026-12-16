// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class ReplyKeyboardRemove extends Keyboard implements Serializable
{
    private static final long serialVersionUID = 0L;
    private final boolean remove_keyboard = true;
    private final boolean selective;
    
    public ReplyKeyboardRemove() {
        this(false);
    }
    
    public ReplyKeyboardRemove(final boolean selective) {
        this.selective = selective;
    }
}
