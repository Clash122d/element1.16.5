// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.usage;

import lombok.Generated;
import java.util.Iterator;
import com.google.common.collect.Lists;
import java.util.List;

public class CommandUsageExecutor
{
    private String usageMessage;
    private final List<CommandUsage> commands;
    
    public CommandUsageExecutor(final String pluginName) {
        this.usageMessage = """
                                
                            §7§m%defises%§r§7> §b%plugin-name% By §x§D§B§A§9§0§0_§x§E§2§9§8§0§0S§x§E§9§8§6§0§0m§x§E§F§7§5§0§0o§x§F§6§6§3§0§0u§x§F§D§5§2§0§0p §7<§m%defises%§r
                                
                            
                                §7\u0412\u0435\u0440\u0441\u0438\u044f: §6%version%
                                
                            
                                §7\u0421\u043f\u0438\u0441\u043e\u043a \u043a\u043e\u043c\u0430\u043d\u0434:
                                
                            
                            %commands%
                                
                            
                            §7§m--------------------------%fix%--------------------------
                            """;
        this.commands = Lists.newArrayList();
        this.handleMessage(pluginName);
    }
    
    private void handleMessage(final String pluginName) {
        final StringBuilder sBuilder = new StringBuilder("--------------------");
        final int from = sBuilder.length() - (int)Math.floor(pluginName.length() / 2.0);
        sBuilder.delete(from, sBuilder.length());
        this.usageMessage = this.usageMessage.replace("%plugin-name%", pluginName);
        this.usageMessage = this.usageMessage.replace("%defises%", sBuilder.toString());
        this.usageMessage = this.usageMessage.replace("%fix%", (pluginName.length() % 2 == 0) ? "" : "-");
    }
    
    public void version(final String version) {
        this.usageMessage = this.usageMessage.replace("%version%", version);
    }
    
    public void command(final String command, final String description, final String... parameters) {
        this.commands.add(new CommandUsage(command, description, parameters));
    }
    
    public void build() {
        final StringBuilder sBuilder = new StringBuilder();
        for (final CommandUsage usage : this.commands) {
            sBuilder.append(usage.getResult());
        }
        this.setUsageMessage(this.usageMessage.replace("%commands%", sBuilder.toString()));
    }
    
    @Generated
    public String getUsageMessage() {
        return this.usageMessage;
    }
    
    @Generated
    public List<CommandUsage> getCommands() {
        return this.commands;
    }
    
    @Generated
    public void setUsageMessage(final String usageMessage) {
        this.usageMessage = usageMessage;
    }
}
