// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.config;

import eu.decentsoftware.holograms.api.utils.Common;
import org.bukkit.command.CommandSender;

public class Phrase extends ConfigValue<String>
{
    public Phrase(final FileConfig config, final String path, final String defaultValue) {
        super(config, path, defaultValue);
    }
    
    public void send(final CommandSender sender) {
        Common.tell(sender, this.getValue().replace("{prefix}", Common.PREFIX));
    }
    
    public void send(final CommandSender sender, final Object... args) {
        Common.tell(sender, this.getValue().replace("{prefix}", Common.PREFIX), args);
    }
    
    @Override
    public String getValue() {
        return super.getValue().replace("{prefix}", Common.PREFIX);
    }
}
