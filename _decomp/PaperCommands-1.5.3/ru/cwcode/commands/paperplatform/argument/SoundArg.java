// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import org.bukkit.Sound;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import java.util.Set;
import ru.cwcode.commands.Argument;

public class SoundArg extends Argument
{
    static Set<String> sounds;
    
    @Override
    public boolean valid(final String raw) {
        return SoundArg.sounds.contains(raw);
    }
    
    @Override
    public Collection<String> completions(final Sender sender) {
        return SoundArg.sounds;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.sound.name", new Object[0]);
    }
    
    static {
        SoundArg.sounds = Arrays.stream(Sound.values()).map(x -> x.name()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
}
