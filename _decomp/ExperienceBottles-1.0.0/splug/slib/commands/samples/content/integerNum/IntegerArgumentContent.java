// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.samples.content.integerNum;

import lombok.Generated;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import splug.slib.commands.exception.HandleArgumentDataException;
import splug.slib.commands.content.ArgumentHandleData;
import java.util.Set;
import splug.slib.commands.content.AbstractArgumentContent;
import org.bukkit.plugin.java.JavaPlugin;

public class IntegerArgumentContent<P extends JavaPlugin, T extends IntegerCommandData> extends AbstractArgumentContent<P, T>
{
    private static final Set<String> intNums;
    private String incorrectMSG;
    
    public IntegerArgumentContent(final P plugin, final String permission) {
        super(plugin, permission, IntegerArgumentContent.intNums);
        this.incorrectMSG = "§8[§6%plugin%§8] §b%s §c\u043d\u0435 \u0447\u0438\u0441\u043b\u043e";
        this.parseIncorrectMSG(plugin.getName());
    }
    
    public IntegerArgumentContent(final P plugin, final String permission, final Set<String> args) {
        super(plugin, permission, args);
        this.incorrectMSG = "§8[§6%plugin%§8] §b%s §c\u043d\u0435 \u0447\u0438\u0441\u043b\u043e";
        this.parseIncorrectMSG(plugin.getName());
    }
    
    public IntegerArgumentContent(final P plugin, final String permission, final String pluginName) {
        super(plugin, permission, IntegerArgumentContent.intNums);
        this.incorrectMSG = "§8[§6%plugin%§8] §b%s §c\u043d\u0435 \u0447\u0438\u0441\u043b\u043e";
        this.parseIncorrectMSG(pluginName);
    }
    
    public IntegerArgumentContent(final P plugin, final String permission, final String pluginName, final Set<String> args) {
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
        int number;
        try {
            number = Integer.parseInt(numString);
        }
        catch (final NumberFormatException e) {
            handleData.getSender().sendMessage(this.incorrectMSG.formatted(numString));
            throw new HandleArgumentDataException(handleData.isLast());
        }
        handleData.getData().setIntegerNumber(number);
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
        return "IntegerArgumentContent(incorrectMSG=" + this.incorrectMSG;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof IntegerArgumentContent)) {
            return false;
        }
        final IntegerArgumentContent<?, ?> other = (IntegerArgumentContent<?, ?>)o;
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
        return other instanceof IntegerArgumentContent;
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
        intNums = Set.of("1", "2", "3", "4", "5", "6", "7", "8", "9", "10");
    }
}
