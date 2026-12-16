// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Collection;
import org.bukkit.potion.PotionEffectType;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.api.Sender;
import java.util.Set;
import ru.cwcode.commands.Argument;

public class PotionEffectArg extends Argument
{
    static Set<String> effects;
    
    @Override
    public boolean valid(final String raw) {
        return PotionEffectArg.effects.contains(raw);
    }
    
    @Override
    public Set<String> completions(final Sender sender) {
        return PotionEffectArg.effects;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.potionEffect.name", new Object[0]);
    }
    
    @Override
    public Object map() {
        return PotionEffectType.getByName(this.raw);
    }
    
    static {
        PotionEffectArg.effects = Arrays.stream(PotionEffectType.values()).map((Function<? super PotionEffectType, ?>)PotionEffectType::getName).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
}
