// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.usage;

import java.util.Iterator;
import com.google.common.collect.Lists;
import java.util.List;

public class CommandUsage
{
    private final String command;
    private final String description;
    private final List<String> parameters;
    
    public CommandUsage(final String command, final String description, final String... parameters) {
        this.command = command;
        this.description = description;
        this.parameters = Lists.newArrayList((Object[])parameters);
    }
    
    public String getResult() {
        final String commandFormat = "    §6/%s ";
        final String parameterFormat = "§7<§6%s§7> ";
        final String descriptionFormat = "§7- %s\n";
        final StringBuilder builder = new StringBuilder("    §6/%s ".formatted(this.command));
        for (final String parameter : this.parameters) {
            builder.append("§7<§6%s§7> ".formatted(parameter));
        }
        builder.append("§7- %s\n".formatted(this.description));
        return builder.toString();
    }
}
