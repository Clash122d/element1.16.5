// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.samples.content.player;

import lombok.Generated;
import splug.slib.commands.content.ArgumentContent;
import splug.slib.commands.AbstractArgument;
import org.bukkit.plugin.java.JavaPlugin;

public class PlayerArgument<P extends JavaPlugin, T extends PlayerCommandData> extends AbstractArgument<P, T>
{
    public PlayerArgument(final P plugin, final int ordinal, final String permission) {
        super(plugin, ordinal, permission + ".player-list");
        this.addContent(new PlayerArgumentContent<Object, T>(plugin, this.getPermission()));
    }
    
    public PlayerArgument(final P plugin, final int ordinal, final String permission, final String pluginName) {
        super(plugin, ordinal, permission + ".player-list");
        this.addContent(new PlayerArgumentContent<Object, T>(plugin, this.getPermission(), pluginName));
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerArgument()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerArgument)) {
            return false;
        }
        final PlayerArgument<?, ?> other = (PlayerArgument<?, ?>)o;
        return other.canEqual(this) && super.equals(o);
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerArgument;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = super.hashCode();
        return result;
    }
}
