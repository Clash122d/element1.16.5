// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Collection;
import org.bukkit.Material;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.api.Sender;
import java.util.Set;
import ru.cwcode.commands.Argument;

public class BlockArg extends Argument
{
    static Set<String> blocks;
    
    @Override
    public boolean valid(final String raw) {
        return BlockArg.blocks.contains(raw);
    }
    
    @Override
    public Set<String> completions(final Sender sender) {
        return BlockArg.blocks;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.block.name", new Object[0]);
    }
    
    @Override
    public Material map() {
        return Material.matchMaterial(this.raw);
    }
    
    static {
        BlockArg.blocks = Arrays.stream(Material.values()).filter(Material::isBlock).map(x -> x.name()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
}
