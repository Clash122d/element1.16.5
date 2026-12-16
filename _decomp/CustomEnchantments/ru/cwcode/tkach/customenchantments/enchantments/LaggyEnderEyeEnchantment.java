// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.bukkit.event.Event;
import org.bukkit.plugin.Plugin;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.event.EventPriority;
import java.lang.ref.WeakReference;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.customenchantments.config.Properties;

public class LaggyEnderEyeEnchantment extends CustomEnchantment
{
    private static Properties properties;
    private static JavaPlugin plugin;
    
    public LaggyEnderEyeEnchantment() {
        super("laggy_ender_eye");
        this.registerEventHandler(new EnderPearlListener());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ALL;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return true;
    }
    
    private static class EnderPearlListener extends EventHandler<ProjectileLaunchEvent>
    {
        WeakReference<ProjectileLaunchEvent> lastHandled;
        
        public EnderPearlListener() {
            super(ProjectileLaunchEvent.class, EventPriority.MONITOR);
            this.lastHandled = null;
            this.filterScope("projectile_launch_event_shooter_inventory");
        }
        
        @Override
        public void handleEvent(final ProjectileLaunchEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
            if (event.isCancelled()) {
                return;
            }
            if (this.lastHandled != null && this.lastHandled.get() == event) {
                return;
            }
            this.lastHandled = new WeakReference<ProjectileLaunchEvent>(event);
            if (!Rand.testChance(LaggyEnderEyeEnchantment.properties.getLaggyEnderPearlChance())) {
                return;
            }
            Bukkit.getScheduler().runTaskLater((Plugin)LaggyEnderEyeEnchantment.plugin, () -> ((Player)event.getEntity().getShooter()).getInventory().addItem(new ItemStack[] { new ItemStack(Material.ENDER_PEARL) }), 1L);
        }
    }
}
