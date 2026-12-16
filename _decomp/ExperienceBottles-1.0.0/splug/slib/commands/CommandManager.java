// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands;

import lombok.Generated;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandManager<P extends JavaPlugin>
{
    private final Set<AbstractCommand<P, ?>> commands;
    
    public void register(final AbstractCommand<P, ?> command) {
        this.commands.add(command);
    }
    
    public void unRegister(final AbstractCommand<P, ?> command) {
        this.commands.remove(command);
    }
    
    public void unRegisterAll() {
        this.commands.clear();
    }
    
    @Generated
    public CommandManager() {
        this.commands = new HashSet<AbstractCommand<P, ?>>();
    }
    
    @Generated
    public Set<AbstractCommand<P, ?>> getCommands() {
        return this.commands;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CommandManager)) {
            return false;
        }
        final CommandManager<?> other = (CommandManager<?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$commands = this.getCommands();
        final Object other$commands = other.getCommands();
        if (this$commands == null) {
            if (other$commands == null) {
                return true;
            }
        }
        else if (this$commands.equals(other$commands)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof CommandManager;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $commands = this.getCommands();
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CommandManager(commands=" + String.valueOf(this.getCommands());
    }
}
