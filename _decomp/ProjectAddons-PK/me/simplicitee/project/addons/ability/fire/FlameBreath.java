// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.fire;

import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import org.bukkit.block.Block;
import java.util.Collection;
import me.simplicitee.project.addons.WorldGuardManager;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.LinkedList;
import java.util.HashSet;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import java.util.Queue;
import java.util.Set;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FlameBreath extends FireAbility implements AddonAbility, ComboAbility, Listener
{
    private final int fireTick = 1;
    @Attribute("Range")
    private double range;
    @Attribute("Damage")
    private double damage;
    @Attribute("BurnGround")
    private boolean burnGround;
    @Attribute("BurnEntities")
    private boolean burnEntities;
    @Attribute("EasterEgg")
    private boolean rainbow;
    @Attribute("Duration")
    private long duration;
    private Set<Breath> breaths;
    private Queue<Color> colors;
    
    public FlameBreath(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.range = ProjectAddons.instance.getConfig().getDouble("Combos.Fire.FlameBreath.Range");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Combos.Fire.FlameBreath.Damage");
        this.burnGround = ProjectAddons.instance.getConfig().getBoolean("Combos.Fire.FlameBreath.Burn.Ground");
        this.burnEntities = ProjectAddons.instance.getConfig().getBoolean("Combos.Fire.FlameBreath.Burn.Entities");
        this.rainbow = ProjectAddons.instance.getConfig().getBoolean("Combos.Fire.FlameBreath.Rainbow");
        this.duration = ProjectAddons.instance.getConfig().getLong("Combos.Fire.FlameBreath.Duration");
        this.breaths = new HashSet<Breath>();
        final int turnsPerColor = 8;
        final int amount = Color.values().length * 8;
        this.colors = new LinkedList<Color>();
        for (int i = 0; i < amount; ++i) {
            final int index = (int)Math.floor(i / 8);
            this.colors.add(Color.values()[index]);
        }
    }
    
    public long getCooldown() {
        return ProjectAddons.instance.getConfig().getLong("Combos.Fire.FlameBreath.Cooldown");
    }
    
    public Location getLocation() {
        final Iterator<Breath> iter = this.breaths.iterator();
        return iter.hasNext() ? iter.next().getLocation() : this.player.getEyeLocation();
    }
    
    public List<Location> getLocations() {
        final List<Location> locList = new ArrayList<Location>();
        for (final Breath b : this.breaths) {
            locList.add(b.getLocation());
        }
        return locList;
    }
    
    public String getName() {
        return "FlameBreath";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.getStartTime() + this.duration) {
            this.remove();
            return;
        }
        final Color c = this.colors.poll();
        this.colors.add(c);
        final Breath b = new Breath(this.player, c);
        this.breaths.add(b);
        final List<Breath> removal = new ArrayList<Breath>();
        for (final Breath breath : this.breaths) {
            if (breath.advanceLocation()) {
                final float offset = (float)(0.1 * breath.getLocation().distance(this.player.getEyeLocation()));
                final int amount = (int)Math.ceil(breath.getLocation().distance(this.player.getEyeLocation()));
                if (this.rainbow && this.player.hasPermission("bending.ability.FlameBreath.rainbow")) {
                    GeneralMethods.displayColoredParticle(breath.getLocation(), ParticleEffect.LAVA, breath.getColor().getHex(), offset, offset, offset);
                }
                else {
                    playFirebendingParticles(breath.getLocation(), amount, offset, offset, offset);
                }
                if (Math.random() > 0.6) {
                    playFirebendingSound(breath.getLocation());
                }
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(breath.getLocation(), offset * 2.5)) {
                    if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                        DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                        if (!this.burnEntities) {
                            continue;
                        }
                        entity.setFireTicks(11);
                    }
                    else {
                        if (!(entity instanceof Item)) {
                            continue;
                        }
                        entity.setFireTicks(41);
                    }
                }
                if (!this.burnGround) {
                    continue;
                }
                final Block ignitable = GeneralMethods.getTopBlock(breath.getLocation(), 0, 1);
                if (ignitable == null) {
                    continue;
                }
                if (ignitable.getType().equals((Object)Material.AIR)) {
                    continue;
                }
                if (!WorldGuardManager.canFire(this.player, ignitable)) {
                    continue;
                }
                this.createTempFire(ignitable.getLocation());
            }
            else {
                removal.add(breath);
            }
        }
        this.breaths.removeAll(removal);
    }
    
    public Object createNewComboInstance(final Player player) {
        return new FlameBreath(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("HeatControl", ClickType.SHIFT_DOWN));
        combo.add(new ComboManager.AbilityInformation("HeatControl", ClickType.SHIFT_UP));
        combo.add(new ComboManager.AbilityInformation("HeatControl", ClickType.SHIFT_DOWN));
        combo.add(new ComboManager.AbilityInformation("HeatControl", ClickType.SHIFT_UP));
        combo.add(new ComboManager.AbilityInformation("HeatControl", ClickType.SHIFT_DOWN));
        return combo;
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Combos.Fire.FlameBreath.Enabled");
    }
    
    public String getDescription() {
        return "The greatest firebenders were able to breath fire! These firebenders learned from the majestic dragons that are now extinct, but fortunately they passed on their sacred bending arts to you! By breathing super-hot air, you can cause it to spontaneously combust, burning all entities and the ground within its radius!";
    }
    
    public String getInstructions() {
        return "HeatControl (double tap sneak) > HeatControl (hold sneak)";
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    private enum Color
    {
        RED("#ff0000"), 
        ORANGE("#ff6600"), 
        YELLOW("#ffff00"), 
        GREEN("#00ff00"), 
        CYAN("#00ffff"), 
        BLUE("#0000ff"), 
        PURPLE("#ff00ff");
        
        private final String hex;
        
        private Color(final String hex) {
            this.hex = hex;
        }
        
        private static Color[] $values() {
            return new Color[] { Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN, Color.BLUE, Color.PURPLE };
        }
        
        public String getHex() {
            return this.hex;
        }
    }
    
    public class Breath
    {
        protected Player player;
        protected Vector dir;
        protected Location start;
        protected Location loc;
        protected Color color;
        
        public Breath(final Player player, final Color color) {
            this.player = player;
            this.start = player.getEyeLocation().clone();
            this.dir = this.start.getDirection().clone().normalize().multiply(0.5);
            this.loc = this.start.clone();
            this.color = color;
        }
        
        public boolean advanceLocation() {
            this.loc = this.loc.add(this.dir);
            return !GeneralMethods.isSolid(this.loc.getBlock()) && !ElementalAbility.isWater(this.loc.getBlock()) && !GeneralMethods.isRegionProtectedFromBuild(this.player, this.loc) && this.start.distance(this.loc) <= FlameBreath.this.range;
        }
        
        public Vector getDirection() {
            return this.dir.clone();
        }
        
        public Location getLocation() {
            return this.loc;
        }
        
        public Location getStart() {
            return this.start;
        }
        
        public Color getColor() {
            return this.color;
        }
    }
}
