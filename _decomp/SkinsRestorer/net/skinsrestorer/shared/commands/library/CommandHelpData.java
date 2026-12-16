// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import java.util.Objects;
import net.skinsrestorer.shared.subjects.messages.Message;

public final class CommandHelpData
{
    private final boolean privateCommand;
    private final Message commandDescription;
    
    public CommandHelpData(final boolean privateCommand, final Message commandDescription) {
        this.privateCommand = privateCommand;
        this.commandDescription = commandDescription;
    }
    
    public boolean privateCommand() {
        return this.privateCommand;
    }
    
    public Message commandDescription() {
        return this.commandDescription;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommandHelpData)) {
            return false;
        }
        final CommandHelpData commandHelpData = (CommandHelpData)o;
        return this.privateCommand == commandHelpData.privateCommand && Objects.equals(this.commandDescription, commandHelpData.commandDescription);
    }
    
    @Override
    public int hashCode() {
        return (0 * 31 + Boolean.hashCode(this.privateCommand)) * 31 + Objects.hashCode(this.commandDescription);
    }
    
    @Override
    public String toString() {
        return String.format("%s[privateCommand=%s, commandDescription=%s]", this.getClass().getSimpleName(), Boolean.toString(this.privateCommand), Objects.toString(this.commandDescription));
    }
}
