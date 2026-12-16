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

public class MaterialArg extends Argument
{
    static Set<String> materials;
    
    @Override
    public boolean valid(final String raw) {
        return MaterialArg.materials.contains(raw);
    }
    
    @Override
    public Set<String> completions(final Sender sender) {
        return MaterialArg.materials;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.material.name", new Object[0]);
    }
    
    @Override
    public Material map() {
        return Material.matchMaterial(this.raw);
    }
    
    static {
        MaterialArg.materials = Arrays.stream(Material.values()).map(x -> x.name()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
}
