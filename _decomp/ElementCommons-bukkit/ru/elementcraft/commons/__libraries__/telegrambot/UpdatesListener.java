// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Update;
import java.util.List;

public interface UpdatesListener
{
    public static final int CONFIRMED_UPDATES_ALL = -1;
    public static final int CONFIRMED_UPDATES_NONE = -2;
    
    int process(final List<Update> p0);
}
