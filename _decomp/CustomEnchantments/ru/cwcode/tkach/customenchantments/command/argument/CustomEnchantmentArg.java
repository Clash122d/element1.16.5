// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.command.argument;

import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.tkach.customenchantments.registry.CustomEnchantmentRegistry;
import ru.cwcode.commands.Argument;

public class CustomEnchantmentArg extends Argument
{
    private static CustomEnchantmentRegistry enchantmentRegistry;
    
    public boolean valid(final String s) {
        return CustomEnchantmentArg.enchantmentRegistry.getEnchantment(s) != null;
    }
    
    public Collection<String> completions(final Sender sender) {
        return CustomEnchantmentArg.enchantmentRegistry.keys();
    }
    
    public String argumentName() {
        return "custom enchantment";
    }
    
    public Object map() {
        return CustomEnchantmentArg.enchantmentRegistry.getEnchantment(this.raw);
    }
}
