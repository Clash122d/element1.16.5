// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.samples.content.integerNum;

import lombok.Generated;
import splug.slib.commands.content.ArgumentContent;
import splug.slib.commands.AbstractArgument;
import org.bukkit.plugin.java.JavaPlugin;

public class IntegerArgument<P extends JavaPlugin, T extends IntegerCommandData> extends AbstractArgument<P, T>
{
    public IntegerArgument(final P plugin, final int ordinal, final String permission) {
        super(plugin, ordinal, permission + ".integer-number-list");
        this.addContent(new IntegerArgumentContent<Object, T>(plugin, this.getPermission()));
    }
    
    public IntegerArgument(final P plugin, final int ordinal, final String permission, final String pluginName) {
        super(plugin, ordinal, permission + ".integer-number-list");
        this.addContent(new IntegerArgumentContent<Object, T>(plugin, this.getPermission(), pluginName));
    }
    
    @Generated
    @Override
    public String toString() {
        return "IntegerArgument()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof IntegerArgument)) {
            return false;
        }
        final IntegerArgument<?, ?> other = (IntegerArgument<?, ?>)o;
        return other.canEqual(this) && super.equals(o);
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof IntegerArgument;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = super.hashCode();
        return result;
    }
}
