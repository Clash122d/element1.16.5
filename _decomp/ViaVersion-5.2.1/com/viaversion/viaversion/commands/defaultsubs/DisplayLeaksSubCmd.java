// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.commands.defaultsubs;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.Arrays;
import io.netty.util.ResourceLeakDetector;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.command.ViaSubCommand;

public class DisplayLeaksSubCmd implements ViaSubCommand
{
    @Override
    public String name() {
        return "displayleaks";
    }
    
    @Override
    public String description() {
        return "Try to hunt memory leaks!";
    }
    
    @Override
    public String usage() {
        return "displayleaks <level>";
    }
    
    @Override
    public boolean execute(final ViaCommandSender sender, final String[] args) {
        if (args.length == 1) {
            try {
                final ResourceLeakDetector.Level level = ResourceLeakDetector.Level.valueOf(args[0]);
                ResourceLeakDetector.setLevel(level);
                this.sendMessage(sender, "&6Set leak detector level to &2" + level, new Object[0]);
            }
            catch (final IllegalArgumentException e) {
                this.sendMessage(sender, "&cInvalid level (" + Arrays.toString(ResourceLeakDetector.Level.values()), new Object[0]);
            }
        }
        else {
            this.sendMessage(sender, "&6Current leak detection level is &2" + ResourceLeakDetector.getLevel(), new Object[0]);
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final ViaCommandSender sender, final String[] args) {
        if (args.length == 1) {
            return Arrays.stream(ResourceLeakDetector.Level.values()).map((Function<? super ResourceLeakDetector.Level, ?>)Enum::name).filter(it -> it.startsWith(args[0])).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        return super.onTabComplete(sender, args);
    }
}
