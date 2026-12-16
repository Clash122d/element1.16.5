// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ToolSaveDamageEntityHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ToolSaveBlockBreakHandler;

public class ToolSaveEnchantment extends CustomEnchantment
{
    public ToolSaveEnchantment() {
        super("tool_save");
        this.registerEventHandler(new ToolSaveBlockBreakHandler());
        this.registerEventHandler(new ToolSaveDamageEntityHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.TOOL;
    }
}
