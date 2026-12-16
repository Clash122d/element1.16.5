// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.util.Objects;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class InlineKeyboardMarkup extends Keyboard implements Serializable
{
    private static final long serialVersionUID = 0L;
    private final List<List<InlineKeyboardButton>> inline_keyboard;
    
    public InlineKeyboardMarkup() {
        this.inline_keyboard = new ArrayList<List<InlineKeyboardButton>>();
    }
    
    public InlineKeyboardMarkup(final InlineKeyboardButton[]... keyboard) {
        this();
        for (final InlineKeyboardButton[] row : keyboard) {
            this.addRow(row);
        }
    }
    
    public InlineKeyboardMarkup(final InlineKeyboardButton... keyboard) {
        this(new InlineKeyboardButton[][] { keyboard });
    }
    
    public InlineKeyboardMarkup addRow(final InlineKeyboardButton... keyboard) {
        this.inline_keyboard.add(Arrays.asList(keyboard));
        return this;
    }
    
    public InlineKeyboardButton[][] inlineKeyboard() {
        final InlineKeyboardButton[][] res = new InlineKeyboardButton[this.inline_keyboard.size()][];
        for (int i = 0; i < this.inline_keyboard.size(); ++i) {
            final List<InlineKeyboardButton> line = this.inline_keyboard.get(i);
            res[i] = line.toArray(new InlineKeyboardButton[0]);
        }
        return res;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final InlineKeyboardMarkup that = (InlineKeyboardMarkup)o;
        return Objects.equals(this.inline_keyboard, that.inline_keyboard);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.inline_keyboard);
    }
    
    @Override
    public String toString() {
        return "InlineKeyboardMarkup{inline_keyboard=" + this.inline_keyboard + '}';
    }
}
