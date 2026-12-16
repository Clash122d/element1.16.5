// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.registry;

import java.util.Collection;
import java.util.Set;
import java.util.HashMap;
import ru.cwcode.tkach.customenchantments.service.EnchantmentEventService;
import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;
import java.util.Map;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class CustomEnchantmentRegistry
{
    Map<String, CustomEnchantment> enchantments;
    private EnchantmentEventService eventService;
    
    public CustomEnchantmentRegistry() {
        this.enchantments = new HashMap<String, CustomEnchantment>();
    }
    
    public Set<String> keys() {
        return this.enchantments.keySet();
    }
    
    public void register(final CustomEnchantment enchantment) {
        this.enchantments.put(enchantment.getName(), enchantment);
        this.eventService.registerEvents(enchantment);
    }
    
    public CustomEnchantment getEnchantment(final String name) {
        return this.enchantments.get(name);
    }
    
    public Collection<CustomEnchantment> getEnchantments() {
        return this.enchantments.values();
    }
}
