// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import org.bukkit.entity.Item;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class Metallokinesis extends MetalAbility implements AddonAbility
{
    Object target;
    private long cooldown;
    
    public Metallokinesis(final Player player) {
        super(player);
    }
    
    private static boolean checkForMetallics(final Object o) {
        if (o instanceof final Entity entity) {
            if (entity.getType() == EntityType.IRON_GOLEM) {
                return true;
            }
            if (o instanceof final LivingEntity livingEntity) {
                final ItemStack[] armor = livingEntity.getEquipment().getArmorContents();
                int metals = 0;
                for (final ItemStack i : armor) {
                    if (checkForMetallics(i)) {
                        ++metals;
                    }
                }
                return metals > 1;
            }
            if (o instanceof final FallingBlock fallingBlock) {
                final String m = fallingBlock.getMaterial().toString();
                return m.contains("IRON") || m.contains("GOLD");
            }
            if (o instanceof final Item item) {
                final String m = item.getItemStack().getType().toString();
                return m.contains("IRON") || m.contains("GOLD");
            }
        }
        else {
            if (o instanceof final Block block) {
                final String m = block.getType().toString();
                return m.contains("IRON") || m.contains("GOLD");
            }
            if (o instanceof final ItemStack itemStack) {
                final String m = itemStack.getType().toString();
                return m.contains("IRON") || m.contains("GOLD");
            }
        }
        return false;
    }
    
    public void progress() {
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Metallokinesis";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public boolean isEnabled() {
        return false;
    }
    
    private enum MetallicType
    {
        IRON_GOLEM, 
        FALLING_BLOCK, 
        ITEM, 
        ITEM_STACK, 
        BLOCK, 
        ENTITY_WEARING_ARMOR;
    }
    
    public class MetalObject
    {
        Object obj;
        Location location;
        MetallicType type;
        
        private MetalObject(final Object o, final Location l, final MetallicType type) {
            this.obj = o;
            this.location = l;
            this.type = type;
        }
    }
}
