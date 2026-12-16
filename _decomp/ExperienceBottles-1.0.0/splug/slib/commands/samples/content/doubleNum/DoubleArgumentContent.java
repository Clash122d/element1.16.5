// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.samples.content.doubleNum;

import lombok.Generated;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import splug.slib.commands.exception.HandleArgumentDataException;
import splug.slib.commands.content.ArgumentHandleData;
import java.util.Set;
import splug.slib.commands.content.AbstractArgumentContent;
import org.bukkit.plugin.java.JavaPlugin;

public class DoubleArgumentContent<P extends JavaPlugin, T extends DoubleCommandData> extends AbstractArgumentContent<P, T>
{
    private static final Set<String> doubleNums;
    private String incorrectMSG;
    
    public DoubleArgumentContent(final P plugin, final String permission) {
        super(plugin, permission, DoubleArgumentContent.doubleNums);
        this.incorrectMSG = "§8[§6%plugin%§8] §b%s §c\u043d\u0435 \u0447\u0438\u0441\u043b\u043e";
        this.parseIncorrectMSG(plugin.getName());
    }
    
    public DoubleArgumentContent(final P plugin, final String permission, final Set<String> args) {
        super(plugin, permission, args);
        this.incorrectMSG = "§8[§6%plugin%§8] §b%s §c\u043d\u0435 \u0447\u0438\u0441\u043b\u043e";
        this.parseIncorrectMSG(plugin.getName());
    }
    
    public DoubleArgumentContent(final P plugin, final String permission, final String pluginName) {
        super(plugin, permission, DoubleArgumentContent.doubleNums);
        this.incorrectMSG = "§8[§6%plugin%§8] §b%s §c\u043d\u0435 \u0447\u0438\u0441\u043b\u043e";
        this.parseIncorrectMSG(pluginName);
    }
    
    public DoubleArgumentContent(final P plugin, final String permission, final String pluginName, final Set<String> args) {
        super(plugin, permission, args);
        this.incorrectMSG = "§8[§6%plugin%§8] §b%s §c\u043d\u0435 \u0447\u0438\u0441\u043b\u043e";
        this.parseIncorrectMSG(pluginName);
    }
    
    private void parseIncorrectMSG(final String pluginName) {
        this.incorrectMSG = this.incorrectMSG.replace("%plugin%", pluginName);
    }
    
    @Override
    public void handleArgumentData(final ArgumentHandleData<T> handleData) {
        final String numString = handleData.getTargetArg();
        double number;
        try {
            number = Double.parseDouble(numString);
        }
        catch (final NumberFormatException e) {
            handleData.getSender().sendMessage(this.incorrectMSG.formatted(numString));
            throw new HandleArgumentDataException(handleData.isLast());
        }
        handleData.getData().setDoubleNumber(number);
    }
    
    @Override
    public Set<String> getArgs(final String prefix) {
        if (this.getArgs() == null) {
            return null;
        }
        final Set<String> out = this.getArgs().stream().filter(s -> s.startsWith(prefix)).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
        if (!out.isEmpty()) {
            return out;
        }
        out.add(prefix);
        return out;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DoubleArgumentContent(incorrectMSG=" + this.incorrectMSG;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DoubleArgumentContent)) {
            return false;
        }
        final DoubleArgumentContent<?, ?> other = (DoubleArgumentContent<?, ?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Object this$incorrectMSG = this.incorrectMSG;
        final Object other$incorrectMSG = other.incorrectMSG;
        if (this$incorrectMSG == null) {
            if (other$incorrectMSG == null) {
                return true;
            }
        }
        else if (this$incorrectMSG.equals(other$incorrectMSG)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof DoubleArgumentContent;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        final Object $incorrectMSG = this.incorrectMSG;
        result = result * 59 + (($incorrectMSG == null) ? 43 : $incorrectMSG.hashCode());
        return result;
    }
    
    static {
        doubleNums = Set.of("1.0", "2.0", "3.0", "4.0", "5.0", "6.0", "7.0", "8.0", "9.0", "10.0");
    }
}
