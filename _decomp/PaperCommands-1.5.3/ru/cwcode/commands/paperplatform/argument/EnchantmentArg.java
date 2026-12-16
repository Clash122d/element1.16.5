// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Collection;
import org.bukkit.enchantments.Enchantment;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.api.Sender;
import java.util.Set;
import ru.cwcode.commands.Argument;

public class EnchantmentArg extends Argument
{
    static Set<String> enchants;
    
    @Override
    public boolean valid(final String raw) {
        return EnchantmentArg.enchants.contains(raw);
    }
    
    @Override
    public Set<String> completions(final Sender sender) {
        return EnchantmentArg.enchants;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.enchantment.name", new Object[0]);
    }
    
    @Override
    public Object map() {
        return Enchantment.getByName(this.raw);
    }
    
    static {
        EnchantmentArg.enchants = Arrays.stream(Enchantment.values()).map((Function<? super Enchantment, ?>)Object::toString).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
}
