// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.menu.buttons;

import lombok.Generated;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Collection;
import java.util.HashSet;
import org.bukkit.inventory.ItemStack;
import java.util.Set;

public class CommandButton extends AbstractMenuButton
{
    private final Set<String> commands;
    
    public CommandButton(final ItemStack itemStack, final String... commands) {
        this(itemStack, Set.of(commands));
    }
    
    public CommandButton(final ItemStack itemStack, final Set<String> commands) {
        super(itemStack);
        (this.commands = new HashSet<String>()).addAll(commands);
    }
    
    @Override
    public void onClick(final InventoryClickEvent event) {
        event.setCancelled(true);
        for (final String command : this.commands) {
            Bukkit.dispatchCommand((CommandSender)event.getWhoClicked(), command);
        }
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CommandButton)) {
            return false;
        }
        final CommandButton other = (CommandButton)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Object this$commands = this.commands;
        final Object other$commands = other.commands;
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
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof CommandButton;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        final Object $commands = this.commands;
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CommandButton(commands=" + String.valueOf(this.commands);
    }
}
