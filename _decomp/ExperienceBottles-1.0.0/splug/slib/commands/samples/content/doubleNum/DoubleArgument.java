// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.samples.content.doubleNum;

import lombok.Generated;
import splug.slib.commands.content.ArgumentContent;
import splug.slib.commands.AbstractArgument;
import org.bukkit.plugin.java.JavaPlugin;

public class DoubleArgument<P extends JavaPlugin, T extends DoubleCommandData> extends AbstractArgument<P, T>
{
    public DoubleArgument(final P plugin, final int ordinal, final String permission) {
        super(plugin, ordinal, permission + ".double-number-list");
        this.addContent(new DoubleArgumentContent<Object, T>(plugin, this.getPermission()));
    }
    
    public DoubleArgument(final P plugin, final int ordinal, final String permission, final String pluginName) {
        super(plugin, ordinal, permission + ".double-number-list");
        this.addContent(new DoubleArgumentContent<Object, T>(plugin, this.getPermission(), pluginName));
    }
    
    @Generated
    @Override
    public String toString() {
        return "DoubleArgument()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DoubleArgument)) {
            return false;
        }
        final DoubleArgument<?, ?> other = (DoubleArgument<?, ?>)o;
        return other.canEqual(this) && super.equals(o);
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof DoubleArgument;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = super.hashCode();
        return result;
    }
}
