// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import ru.cwcode.commands.api.CommandsAPI;

public class PlayerArg extends OnlinePlayers
{
    @Override
    public boolean valid(final String raw) {
        return raw.matches("^\\w{3,16}$");
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.player.name", new Object[0]);
    }
    
    @Override
    public String map() {
        return this.raw;
    }
}
