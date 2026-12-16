// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class ReplyKeyboardMarkup extends Keyboard implements Serializable
{
    private static final long serialVersionUID = 0L;
    private final List<List<KeyboardButton>> keyboard;
    private boolean resize_keyboard;
    private boolean one_time_keyboard;
    private String input_field_placeholder;
    private boolean selective;
    private boolean is_persistent;
    
    public ReplyKeyboardMarkup(final String[][] keyboard, final boolean resize_keyboard, final boolean one_time_keyboard, final String input_field_placeholder, final boolean selective, final boolean is_persistent) {
        this.keyboard = new ArrayList<List<KeyboardButton>>();
        this.resize_keyboard = resize_keyboard;
        this.one_time_keyboard = one_time_keyboard;
        this.input_field_placeholder = input_field_placeholder;
        this.selective = selective;
        this.is_persistent = is_persistent;
        for (final String[] line : keyboard) {
            this.addRow(line);
        }
    }
    
    public ReplyKeyboardMarkup(final String[][] keyboard, final boolean resize_keyboard, final boolean one_time_keyboard, final boolean selective, final boolean is_persistent) {
        this(keyboard, resize_keyboard, one_time_keyboard, null, selective, is_persistent);
    }
    
    public ReplyKeyboardMarkup(final String[]... keyboard) {
        this(keyboard, false, false, false, false);
    }
    
    public ReplyKeyboardMarkup(final KeyboardButton[]... keyboard) {
        this(new String[0][]);
        for (final KeyboardButton[] row : keyboard) {
            this.addRow(row);
        }
    }
    
    public ReplyKeyboardMarkup(final String... keyboard) {
        this(new String[][] { keyboard });
    }
    
    public ReplyKeyboardMarkup(final KeyboardButton... keyboard) {
        this(new KeyboardButton[][] { keyboard });
    }
    
    public ReplyKeyboardMarkup addRow(final KeyboardButton... buttons) {
        this.keyboard.add(Arrays.asList(buttons));
        return this;
    }
    
    public ReplyKeyboardMarkup addRow(final String... buttons) {
        final List<KeyboardButton> newRow = new ArrayList<KeyboardButton>();
        for (final String button : buttons) {
            newRow.add(new KeyboardButton(button));
        }
        this.keyboard.add(newRow);
        return this;
    }
    
    public ReplyKeyboardMarkup resizeKeyboard(final boolean resizeKeyboard) {
        this.resize_keyboard = resizeKeyboard;
        return this;
    }
    
    public ReplyKeyboardMarkup oneTimeKeyboard(final boolean oneTimeKeyboard) {
        this.one_time_keyboard = oneTimeKeyboard;
        return this;
    }
    
    public ReplyKeyboardMarkup inputFieldPlaceholder(final String inputFieldPlaceholder) {
        this.input_field_placeholder = inputFieldPlaceholder;
        return this;
    }
    
    public ReplyKeyboardMarkup selective(final boolean selective) {
        this.selective = selective;
        return this;
    }
    
    public ReplyKeyboardMarkup isPersistent(final boolean is_persistent) {
        this.is_persistent = is_persistent;
        return this;
    }
}
