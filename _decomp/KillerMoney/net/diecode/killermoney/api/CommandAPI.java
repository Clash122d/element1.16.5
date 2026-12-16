// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.api;

import net.diecode.killermoney.managers.CommandManager;
import net.diecode.killermoney.objects.KMSubCommand;
import net.diecode.killermoney.enums.KMCommandType;

public class CommandAPI
{
    public static KMSubCommand getSubCommand(final KMCommandType type, final String command) {
        return CommandManager.getSubCommand(type, command);
    }
}
