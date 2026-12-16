// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import java.util.Arrays;
import com.jedk1.jedcore.JedCore;
import org.bukkit.Location;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import com.projectkorra.projectkorra.util.TempArmor;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.util.TempPotionEffect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.earthbending.EarthArmor;
import org.bukkit.entity.Player;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class MetalArmor extends EarthAbility implements AddonAbility
{
    private static final int GOLD_BLOCK_COLOR = 15921668;
    private static final List<Integer> METAL_COLORS;
    private boolean useIronArmor;
    private int resistStrength;
    private int resistDuration;
    
    public MetalArmor(final Player player) {
        super(player);
        if (this.bPlayer == null || !this.bPlayer.canBendIgnoreCooldowns(CoreAbility.getAbility((Class)EarthArmor.class)) || !this.bPlayer.canMetalbend()) {
            return;
        }
        if (!CoreAbility.hasAbility(player, (Class)EarthArmor.class)) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.useIronArmor = config.getBoolean("Abilities.Earth.EarthArmor.UseIronArmor");
        this.resistStrength = config.getInt("Abilities.Earth.EarthArmor.Resistance.Strength");
        this.resistDuration = config.getInt("Abilities.Earth.EarthArmor.Resistance.Duration");
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!CoreAbility.hasAbility(this.player, (Class)EarthArmor.class)) {
            this.remove();
            return;
        }
        final EarthArmor ea = (EarthArmor)CoreAbility.getAbility(this.player, (Class)EarthArmor.class);
        if (!this.bPlayer.isToggled()) {
            this.remove();
            ea.remove();
            return;
        }
        if (ea.isFormed()) {
            if (this.isMetalHelmet()) {
                ItemStack[] armors = { new ItemStack(Material.CHAINMAIL_BOOTS, 1), new ItemStack(Material.CHAINMAIL_LEGGINGS, 1), new ItemStack(Material.CHAINMAIL_CHESTPLATE, 1), new ItemStack(Material.CHAINMAIL_HELMET, 1) };
                if (this.useIronArmor) {
                    armors = new ItemStack[] { new ItemStack(Material.IRON_BOOTS, 1), new ItemStack(Material.IRON_LEGGINGS, 1), new ItemStack(Material.IRON_CHESTPLATE, 1), new ItemStack(Material.IRON_HELMET, 1) };
                }
                if (this.useIronArmor && this.getHelmetColor().equals((Object)Color.fromRGB(15921668))) {
                    armors = new ItemStack[] { new ItemStack(Material.GOLDEN_BOOTS, 1), new ItemStack(Material.GOLDEN_LEGGINGS, 1), new ItemStack(Material.GOLDEN_CHESTPLATE, 1), new ItemStack(Material.GOLDEN_HELMET, 1) };
                }
                this.player.getInventory().setArmorContents(armors);
                final PotionEffect resistance = new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, this.resistDuration / 50, this.resistStrength - 1);
                new TempPotionEffect((LivingEntity)this.player, resistance);
            }
            this.remove();
        }
    }
    
    private boolean isMetalHelmet() {
        final Color color = this.getHelmetColor();
        return MetalArmor.METAL_COLORS.contains(color.asRGB());
    }
    
    private Color getHelmetColor() {
        if (!TempArmor.hasTempArmor((LivingEntity)this.player)) {
            return Color.BLACK;
        }
        final ItemStack helm = this.player.getInventory().getHelmet();
        if (helm.getType() != Material.LEATHER_HELMET) {
            return Color.BLACK;
        }
        final LeatherArmorMeta meta = (LeatherArmorMeta)helm.getItemMeta();
        if (meta == null) {
            return Color.BLACK;
        }
        return meta.getColor();
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "MetalArmor";
    }
    
    public boolean isHiddenAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.EarthArmor.Enabled");
    }
    
    static {
        METAL_COLORS = Arrays.asList(10722705, 16053492, 10658703, 15921668, 12015190, 16774388);
    }
}
