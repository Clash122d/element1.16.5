// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import org.bukkit.Particle;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import java.util.Set;
import ru.cwcode.commands.Argument;

public class ParticleArg extends Argument
{
    static Set<String> particles;
    
    @Override
    public boolean valid(final String raw) {
        return ParticleArg.particles.contains(raw);
    }
    
    @Override
    public Collection<String> completions(final Sender sender) {
        return ParticleArg.particles;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.particle.name", new Object[0]);
    }
    
    static {
        ParticleArg.particles = Arrays.stream(Particle.values()).map(x -> x.name()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
}
