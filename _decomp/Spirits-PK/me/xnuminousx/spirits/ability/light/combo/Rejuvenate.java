// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.light.combo;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.Monster;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.Random;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import me.xnuminousx.spirits.Methods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.LightAbility;

public class Rejuvenate extends LightAbility implements AddonAbility, ComboAbility
{
    private Location location;
    private Location location2;
    private Location circleCenter;
    private long time;
    private long cooldown;
    private long duration;
    private int radius;
    private int effectInt;
    private boolean damageMonsters;
    private boolean damageDarkSpirits;
    private double damage;
    private int currPoint;
    private Location location3;
    private boolean alwaysHeal;
    
    public Rejuvenate(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_WITHER_SPAWN, 0.07f, 5.0f);
        this.start();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Cooldown");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Duration");
        this.radius = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Radius");
        this.effectInt = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.EffectInterval");
        this.damage = Main.plugin.getConfig().getDouble("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Damage");
        this.damageDarkSpirits = Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.HurtDarkSpirits");
        this.damageMonsters = Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.HurtMonsters");
        this.alwaysHeal = Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.AlwaysHeal");
        this.location = this.player.getLocation();
        this.location2 = this.player.getLocation();
        this.location3 = this.player.getLocation();
        this.circleCenter = this.player.getLocation();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.location) || !this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        this.spawnCircle();
        this.grabEntities();
        if (System.currentTimeMillis() > this.time + this.duration) {
            this.remove();
        }
    }
    
    public void spawnCircle() {
        Methods.createPolygon(this.location, 8, this.radius, 0.2, ParticleEffect.INSTANT_SPELL);
        for (int i = 0; i < 6; ++i) {
            ++this.currPoint;
            if (this.currPoint > 360) {
                this.currPoint = 0;
            }
            final double angle = this.currPoint * 3.141592653589793 / 180.0;
            final double x = this.radius * Math.cos(angle);
            final double x2 = this.radius * Math.sin(angle);
            final double z = this.radius * Math.sin(angle);
            final double z2 = this.radius * Math.cos(angle);
            this.location2.add(x, 0.0, z);
            ParticleEffect.END_ROD.display(this.location2, 0.0f, 0.0f, 0.0f, 0.0f, 1);
            this.location2.subtract(x, 0.0, z);
            this.location3.add(x2, 0.0, z2);
            ParticleEffect.END_ROD.display(this.location3, 0.0f, 0.0f, 0.0f, 0.0f, 1);
            this.location3.subtract(x2, 0.0, z2);
        }
        ParticleEffect.ENCHANTMENT_TABLE.display(this.location, (float)(this.radius / 2), 0.4f, (float)(this.radius / 2), 0.0f, 10);
    }
    
    public void grabEntities() {
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.circleCenter, (double)this.radius)) {
            if (entity instanceof LivingEntity) {
                this.healEntities(entity);
            }
        }
    }
    
    public void healEntities(final Entity entity) {
        if (new Random().nextInt(this.effectInt) == 0) {
            if (entity instanceof final Player ePlayer) {
                if (this.alwaysHeal) {
                    this.healPlayer(ePlayer);
                    return;
                }
                final BendingPlayer bEntity = BendingPlayer.getBendingPlayer(ePlayer);
                if (bEntity.hasElement(Element.getElement("LightSpirit"))) {
                    this.healPlayer(ePlayer);
                }
                else if (bEntity.hasElement(Element.getElement("DarkSpirit")) && this.damageDarkSpirits) {
                    DamageHandler.damageEntity((Entity)ePlayer, this.damage, (Ability)this);
                }
            }
            else if (entity instanceof Monster && this.damageMonsters) {
                DamageHandler.damageEntity(entity, this.damage, (Ability)this);
            }
            else {
                final LivingEntity le = (LivingEntity)entity;
                le.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 120, 0));
                ParticleEffect.HEART.display(entity.getLocation().add(0.0, 2.0, 0.0), 0.0f, 0.0f, 0.0f, 0.0f, 1);
            }
        }
    }
    
    private void healPlayer(final Player pl) {
        pl.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 120, 0));
        ParticleEffect.HEART.display(pl.getLocation().add(0.0, 2.0, 0.0), 0.0f, 0.0f, 0.0f, 0.0f, 1);
    }
    
    public Object createNewComboInstance(final Player player) {
        return new Rejuvenate(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("Alleviate", ClickType.SHIFT_DOWN));
        combo.add(new ComboManager.AbilityInformation("Alleviate", ClickType.RIGHT_CLICK_BLOCK));
        combo.add(new ComboManager.AbilityInformation("Alleviate", ClickType.SHIFT_UP));
        return combo;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Rejuvenate";
    }
    
    public String getDescription() {
        return Methods.setSpiritDescription(Methods.SpiritType.LIGHT, "Combo") + Main.plugin.getConfig().getString("Language.Abilities.LightSpirit.Rejuvenate.Description");
    }
    
    public String getInstructions() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT) + Main.plugin.getConfig().getString("Language.Abilities.LightSpirit.Rejuvenate.Instructions");
    }
    
    public String getAuthor() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Enabled");
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
}
