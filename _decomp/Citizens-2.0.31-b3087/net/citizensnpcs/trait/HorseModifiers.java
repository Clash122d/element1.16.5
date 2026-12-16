// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.util.NMS;
import org.bukkit.entity.ChestedHorse;
import java.lang.invoke.MethodHandle;
import org.bukkit.entity.Horse;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("horsemodifiers")
public class HorseModifiers extends Trait
{
    @Persist("armor")
    private ItemStack armor;
    @Persist("carryingChest")
    private boolean carryingChest;
    @Persist("color")
    private Horse.Color color;
    @Persist("saddle")
    private ItemStack saddle;
    @Persist("style")
    private Horse.Style style;
    private static MethodHandle CARRYING_CHEST_METHOD;
    
    public HorseModifiers() {
        super("horsemodifiers");
        this.armor = null;
        this.color = Horse.Color.CREAMY;
        this.saddle = null;
        this.style = Horse.Style.NONE;
    }
    
    public ItemStack getArmor() {
        return this.armor;
    }
    
    public Horse.Color getColor() {
        return this.color;
    }
    
    public ItemStack getSaddle() {
        return this.saddle;
    }
    
    public Horse.Style getStyle() {
        return this.style;
    }
    
    @Override
    public void onSpawn() {
        this.updateModifiers();
    }
    
    @Override
    public void run() {
        if (this.npc.getEntity() instanceof Horse) {
            final Horse horse = (Horse)this.npc.getEntity();
            this.saddle = horse.getInventory().getSaddle();
            this.armor = horse.getInventory().getArmor();
        }
    }
    
    public void setArmor(final ItemStack armor) {
        this.armor = armor;
    }
    
    public void setCarryingChest(final boolean carryingChest) {
        this.carryingChest = carryingChest;
        this.updateModifiers();
    }
    
    public void setColor(final Horse.Color color) {
        this.color = color;
        this.updateModifiers();
    }
    
    public void setSaddle(final ItemStack saddle) {
        this.saddle = saddle;
    }
    
    public void setStyle(final Horse.Style style) {
        this.style = style;
        this.updateModifiers();
    }
    
    private void updateModifiers() {
        if (this.npc.getEntity() instanceof Horse) {
            final Horse horse = (Horse)this.npc.getEntity();
            horse.setColor(this.color);
            horse.setStyle(this.style);
            horse.getInventory().setArmor(this.armor);
            horse.getInventory().setSaddle(this.saddle);
        }
        if (HorseModifiers.CARRYING_CHEST_METHOD == null) {
            return;
        }
        if (this.npc.getEntity() instanceof ChestedHorse) {
            try {
                HorseModifiers.CARRYING_CHEST_METHOD.invoke(this.npc.getEntity(), this.carryingChest);
            }
            catch (final Throwable t) {}
        }
    }
    
    static {
        try {
            HorseModifiers.CARRYING_CHEST_METHOD = NMS.getMethodHandle(Class.forName("org.bukkit.entity.ChestedHorse"), "setCarryingChest", false, Boolean.TYPE);
        }
        catch (final Throwable t) {}
    }
}
