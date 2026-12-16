// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.samples.content.string;

import lombok.Generated;
import splug.slib.commands.exception.HandleArgumentDataException;
import splug.slib.commands.content.ArgumentHandleData;
import java.util.Set;
import splug.slib.commands.content.AbstractArgumentContent;
import splug.slib.commands.data.CommandData;
import org.bukkit.plugin.java.JavaPlugin;

public class StringContent<P extends JavaPlugin, T extends CommandData> extends AbstractArgumentContent<P, T>
{
    public StringContent(final P plugin, final String permission, final String... args) {
        super(plugin, permission, args);
    }
    
    public StringContent(final P plugin, final String permission, final Set<String> args) {
        super(plugin, permission, args);
    }
    
    @Override
    public void handleArgumentData(final ArgumentHandleData<T> handleData) {
        if (!this.getArgs().contains(handleData.getTargetArg())) {
            throw new HandleArgumentDataException(handleData.isLast());
        }
    }
    
    @Generated
    @Override
    public String toString() {
        return "StringContent()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StringContent)) {
            return false;
        }
        final StringContent<?, ?> other = (StringContent<?, ?>)o;
        return other.canEqual(this) && super.equals(o);
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof StringContent;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = super.hashCode();
        return result;
    }
}
