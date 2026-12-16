// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import lombok.Generated;
import java.util.function.Predicate;
import com.projectkorra.projectkorra.Element;
import java.util.ArrayList;
import java.util.Random;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.type.Leaves;
import com.projectkorra.projectkorra.util.MovementHandler;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.boss.BarColor;
import net.md_5.bungee.api.ChatColor;
import java.util.HashSet;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Color;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.Material;
import java.util.Collections;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.earthbending.EarthArmor;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Set;
import org.bukkit.util.Vector;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.World;
import com.projectkorra.projectkorra.util.TempArmor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.boss.BossBar;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.MultiAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class PlantArmor extends PlantAbility implements AddonAbility, MultiAbility
{
    @Attribute("Duration")
    private long duration;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Durability")
    private int maxDurability;
    @Attribute("SwimBoost")
    private int swim;
    @Attribute("SpeedBoost")
    private int speed;
    @Attribute("JumpBoost")
    private int jump;
    private int durability;
    private ArmorState state;
    private ArmorAbility active;
    private BossBar bar;
    private ItemStack[] armors;
    private TempArmor armor;
    private World origin;
    private Location current;
    private List<Location> circle;
    private Vector direction;
    @Attribute("RequiredPlants")
    private int requiredPlants;
    @Attribute("SelectRange")
    private double selectRange;
    private Set<TempBlock> sources;
    @Attribute("VineWhip_Range")
    private int maxRange;
    @Attribute("VineWhip_Damage")
    private double vdmg;
    private boolean forward;
    private int range;
    @Attribute("LeafShield_Radius")
    private int radius;
    private Set<TempBlock> shield;
    @Attribute("Tangle_Radius")
    private double tRadius;
    @Attribute("Tangle_Duration")
    private long tDuration;
    @Attribute("Tangle_Range")
    private double tRange;
    private int angle;
    @Attribute("Grapple_Range")
    private int gMax;
    @Attribute("Grapple_Speed")
    private double gSpeed;
    private Location target;
    private int gRange;
    private boolean pulling;
    @Attribute("Leap_Power")
    private double power;
    @Attribute("LeafDome_Radius")
    private int dRadius;
    @Attribute("Regenerate_Amount")
    private int regen;
    private boolean isStartedInMatch;
    
    public PlantArmor(final Player player, final ClickType type) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        if (hasAbility(player, (Class)EarthArmor.class)) {
            return;
        }
        final PlantArmor abil = (PlantArmor)getAbility(player, (Class)PlantArmor.class);
        if (abil != null) {
            abil.activate(player.getInventory().getHeldItemSlot(), type);
            return;
        }
        if (type == ClickType.SHIFT_DOWN) {
            MultiAbilityManager.bindMultiAbility(player, "PlantArmor");
            this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Water.PlantArmor.Duration");
            this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Water.PlantArmor.Cooldown");
            final int int1 = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.Durability");
            this.maxDurability = int1;
            this.durability = int1;
            this.swim = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.Boost.Swim") - 1;
            this.speed = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.Boost.Speed") - 1;
            this.jump = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.Boost.Jump") - 1;
            this.armor = null;
            this.circle = Collections.emptyList();
            final ItemStack head = new ItemStack(Material.OAK_LEAVES, 1);
            final ItemStack chestplate = new ItemStack(Material.LEATHER_CHESTPLATE, 1);
            final ItemStack leggings = new ItemStack(Material.LEATHER_LEGGINGS, 1);
            final ItemStack boots = new ItemStack(Material.LEATHER_BOOTS, 1);
            final LeatherArmorMeta metaChest = (LeatherArmorMeta)chestplate.getItemMeta();
            final LeatherArmorMeta metaLegs = (LeatherArmorMeta)leggings.getItemMeta();
            final LeatherArmorMeta metaBottom = (LeatherArmorMeta)boots.getItemMeta();
            metaChest.setColor(Color.fromRGB(61, 153, 112));
            metaLegs.setColor(Color.fromRGB(61, 153, 112));
            metaBottom.setColor(Color.fromRGB(61, 153, 112));
            chestplate.setItemMeta((ItemMeta)metaChest);
            leggings.setItemMeta((ItemMeta)metaLegs);
            boots.setItemMeta((ItemMeta)metaBottom);
            this.armors = new ItemStack[] { boots, leggings, chestplate, head };
            if (this.durability < 1000) {
                this.durability = 1000;
            }
            else if (this.durability > 10000) {
                this.durability = 10000;
            }
            this.state = ArmorState.FORMING;
            this.active = ArmorAbility.NONE;
            this.origin = player.getWorld();
            this.requiredPlants = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.RequiredPlants");
            this.selectRange = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.PlantArmor.SelectRange");
            this.sources = new HashSet<TempBlock>();
            this.forward = true;
            this.range = 0;
            this.maxRange = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.SubAbilities.VineWhip.Range");
            this.vdmg = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.PlantArmor.SubAbilities.VineWhip.Damage");
            this.shield = new HashSet<TempBlock>();
            this.radius = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.SubAbilities.LeafShield.Radius");
            this.current = null;
            this.tRadius = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.PlantArmor.SubAbilities.Tangle.Radius");
            this.tRange = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.PlantArmor.SubAbilities.Tangle.Range");
            this.tDuration = ProjectAddons.instance.getConfig().getLong("Abilities.Water.PlantArmor.SubAbilities.Tangle.Duration");
            this.angle = 0;
            this.gMax = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.SubAbilities.Grapple.Range");
            this.gSpeed = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.PlantArmor.SubAbilities.Grapple.Speed");
            this.pulling = false;
            this.gRange = 0;
            this.dRadius = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.SubAbilities.LeafDome.Radius");
            this.power = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.PlantArmor.SubAbilities.Leap.Power");
            this.regen = ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.SubAbilities.Regenerate.RegenAmount");
            this.isStartedInMatch = ProjectAddons.instance.getDuelsHolder().isInMatch(player);
            this.start();
        }
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.getWorld().equals(this.origin)) {
            this.remove();
            return;
        }
        if (this.durability <= 0) {
            this.remove();
            return;
        }
        if (this.duration > 0L && System.currentTimeMillis() >= this.getStartTime() + this.duration) {
            this.remove();
            return;
        }
        if (this.state == ArmorState.FORMING) {
            this.progressForming();
        }
        else {
            if (this.state != ArmorState.FORMED) {
                this.remove();
                return;
            }
            this.bar.setProgress(this.durability / (double)this.maxDurability);
            if (this.bar.getProgress() <= 0.5 && this.bar.getProgress() > 0.15) {
                this.bar.setTitle(String.valueOf(ChatColor.DARK_AQUA) + "\u0412\u044b\u043d\u043e\u0441\u043b\u0438\u0432\u043e\u0441\u0442\u044c [" + String.valueOf(ChatColor.YELLOW) + this.durability + String.valueOf(ChatColor.DARK_AQUA) + " / " + this.maxDurability);
                this.bar.setColor(BarColor.YELLOW);
            }
            else if (this.bar.getProgress() <= 0.15) {
                this.bar.setTitle(String.valueOf(ChatColor.DARK_AQUA) + "\u0412\u044b\u043d\u043e\u0441\u043b\u0438\u0432\u043e\u0441\u0442\u044c [" + String.valueOf(ChatColor.RED) + this.durability + String.valueOf(ChatColor.DARK_AQUA) + " / " + this.maxDurability);
                this.bar.setColor(BarColor.RED);
            }
            else {
                this.bar.setTitle(String.valueOf(ChatColor.DARK_AQUA) + "\u0412\u044b\u043d\u043e\u0441\u043b\u0438\u0432\u043e\u0441\u0442\u044c [" + String.valueOf(ChatColor.GREEN) + this.durability + String.valueOf(ChatColor.DARK_AQUA) + " / " + this.maxDurability);
                this.bar.setColor(BarColor.GREEN);
            }
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, this.speed));
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, 60, this.jump));
            if (this.active != ArmorAbility.NONE && this.player.getInventory().getHeldItemSlot() != this.active.getSlot()) {
                this.reset();
                return;
            }
            switch (this.active) {
                case VINEWHIP: {
                    this.progressVineWhip();
                    break;
                }
                case REGENERATE: {
                    this.progressRegenerate();
                    break;
                }
                case LEAFSHIELD: {
                    this.progressLeafShield();
                    break;
                }
                case TANGLE: {
                    this.progressTangle();
                    break;
                }
                case LEAP: {
                    this.leap();
                    break;
                }
                case GRAPPLE: {
                    this.progressGrapple();
                    break;
                }
                case LEAFDOME: {
                    this.progressLeafDome();
                    break;
                }
            }
        }
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
        MultiAbilityManager.unbindMultiAbility(this.player);
        if (this.player != null && this.armor != null) {
            final boolean isInMatch = ProjectAddons.instance.getDuelsHolder().isInMatch(this.player);
            if (!this.isStartedInMatch || isInMatch) {
                if (!this.isStartedInMatch && isInMatch) {
                    this.armor.remove();
                }
                else {
                    this.armor.revert();
                }
            }
            this.armor.remove();
        }
        for (final TempBlock tb : this.sources) {
            if (tb.getBlock().getType() == Material.AIR) {
                tb.revertBlock();
            }
        }
        for (final TempBlock tb : this.shield) {
            tb.revertBlock();
        }
        this.sources.clear();
        this.shield.clear();
        if (this.bar != null) {
            this.bar.removeAll();
        }
    }
    
    private void reset() {
        if (this.active != ArmorAbility.NONE) {
            this.bPlayer.addCooldown(this.active.getName(), ProjectAddons.instance.getConfig().getLong("Abilities.Water.PlantArmor.SubAbilities." + this.active.getName() + ".Cooldown"));
            this.active = ArmorAbility.NONE;
        }
        this.range = 0;
        this.forward = true;
        if (!this.shield.isEmpty()) {
            for (final TempBlock tb : this.shield) {
                tb.revertBlock();
            }
            this.shield.clear();
        }
        this.target = null;
        this.pulling = false;
        this.gRange = 0;
        this.current = null;
        this.direction = null;
        this.angle = 0;
    }
    
    public void activate(final int slot, final ClickType type) {
        if (this.active != ArmorAbility.NONE) {
            return;
        }
        final ArmorAbility ability = ArmorAbility.getAbility(slot);
        if (type != ability.getType()) {
            return;
        }
        if (this.bPlayer.isOnCooldown(ability.getName())) {
            return;
        }
        if (ability.getPredicate() != null && !ability.getPredicate().test(this.player)) {
            return;
        }
        if (ability.hasCost() && !this.damage(this.getAbilityCost(ability.getName()))) {
            return;
        }
        if (ability == ArmorAbility.RAZORLEAF) {
            new RazorLeaf(this.player, false);
        }
        else if (ability == ArmorAbility.DISPERSE) {
            this.state = ArmorState.DISPERSING;
        }
        else if ((this.active = ability) == ArmorAbility.GRAPPLE) {
            this.current = GeneralMethods.getRightSide(this.player.getLocation(), 0.45).add(0.0, 1.0, 0.0);
            this.target = this.player.getTargetBlock(getTransparentMaterialSet(), this.gMax).getLocation().clone().add(0.5, 0.5, 0.5);
        }
        else {
            this.current = this.player.getEyeLocation();
            this.direction = this.current.getDirection().clone().normalize();
        }
    }
    
    public boolean damage(final int amount) {
        final int diff = this.durability - amount;
        if (diff < 0) {
            return false;
        }
        this.durability = diff;
        return true;
    }
    
    private void progressForming() {
        if (this.sources.size() == this.requiredPlants) {
            this.state = ArmorState.FORMED;
            this.armor = new TempArmor((LivingEntity)this.player, 72000000L, (CoreAbility)this, this.armors);
            (this.bar = Bukkit.createBossBar(String.valueOf(ChatColor.DARK_AQUA) + "\u0412\u044b\u043d\u043e\u0441\u043b\u0438\u0432\u043e\u0441\u0442\u044c [" + String.valueOf(ChatColor.GREEN) + this.durability + String.valueOf(ChatColor.DARK_AQUA) + " / " + this.maxDurability, BarColor.GREEN, BarStyle.SOLID, new BarFlag[0])).setProgress(this.durability / (double)this.maxDurability);
            this.bar.addPlayer(this.player);
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (!this.sources.isEmpty()) {
            final Location display = this.player.getLocation().clone();
            for (int y = 0; y < this.sources.size(); ++y) {
                for (int angle = 0; angle < 360; angle += 15) {
                    final double x = 0.5 * Math.cos(Math.toRadians(angle));
                    final double z = 0.5 * Math.sin(Math.toRadians(angle));
                    final double dy = y / (double)this.requiredPlants * this.player.getHeight();
                    display.add(x, dy, z);
                    GeneralMethods.displayColoredParticle(display, "3D9970");
                    display.subtract(x, dy, z);
                }
            }
        }
        final Block b = this.getRandomPlantSource();
        if (b == null) {
            return;
        }
        this.sources.add(TempBlockManager.createTempBlock(b, Material.AIR));
    }
    
    private void progressVineWhip() {
        if (this.forward) {
            ++this.range;
            if (this.range >= this.maxRange) {
                this.forward = false;
                return;
            }
        }
        else {
            --this.range;
            if (this.range <= 0) {
                this.reset();
                return;
            }
        }
        final Location last = GeneralMethods.getRightSide(this.player.getLocation().clone().add(0.0, 1.0, 0.0), 0.45);
        last.getDirection().normalize().multiply(1.2);
        for (int i = 0; i < this.range; ++i) {
            last.add(last.getDirection());
            if (last.getBlock().getType().isSolid()) {
                this.forward = false;
                return;
            }
            GeneralMethods.displayColoredParticle(last, "3D9970", 0.1f, 0.1f, 0.1f);
            for (final Entity e : last.getWorld().getNearbyEntities(last, 1.0, 1.0, 1.0)) {
                if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                    DamageHandler.damageEntity(e, this.vdmg, (Ability)this);
                    this.forward = false;
                    return;
                }
            }
        }
    }
    
    private void progressLeafShield() {
        if (!this.player.isSneaking()) {
            this.reset();
            return;
        }
        if (!this.shield.isEmpty()) {
            for (final TempBlock tb : this.shield) {
                tb.revertBlock();
            }
            this.shield.clear();
        }
        final Vector direction = this.player.getEyeLocation().getDirection().clone();
        final Location center = this.player.getEyeLocation().clone().add(direction.normalize().multiply(this.radius + 1));
        final Block centerBlock = center.getBlock();
        if ((isAir(centerBlock.getType()) || centerBlock.isLiquid() || centerBlock.getType() == Material.AIR) && !TempBlockManager.isTempBlock(centerBlock)) {
            this.shield.add(TempBlockManager.createTempBlock(center.getBlock(), Material.OAK_LEAVES));
        }
        for (int i = 1; i <= this.radius; ++i) {
            for (double angle = 0.0; angle < 360.0; angle += 360.0 / (i * 9.0)) {
                final Vector orTho = GeneralMethods.getOrthogonalVector(direction, angle, (double)i);
                center.add(orTho);
                final Block b = center.getBlock();
                if ((isAir(b.getType()) || b.isLiquid() || b.getType() == Material.AIR) && !TempBlockManager.isTempBlock(b)) {
                    this.shield.add(TempBlockManager.createTempBlock(b, Material.OAK_LEAVES));
                }
                center.subtract(orTho);
            }
        }
    }
    
    private void progressTangle() {
        if (this.player.getEyeLocation().distance(this.current) > this.tRange) {
            this.reset();
            return;
        }
        this.current.add(this.direction);
        if (!this.current.getBlock().isLiquid() && this.current.getBlock().getType() != Material.AIR) {
            this.reset();
            return;
        }
        for (Entity e : this.current.getWorld().getNearbyEntities(this.current, this.tRadius + 0.5, this.tRadius + 0.5, this.tRadius + 0.5)) {
            if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                new MovementHandler((LivingEntity)e, (CoreAbility)this).stopWithDuration(this.tDuration / 1000L * 20L, String.valueOf(ChatColor.DARK_AQUA) + "* Tangled *");
                final Block block = e.getLocation().getBlock();
                if (block.getType() == Material.AIR) {
                    TempBlockManager.createTempBlock(block, Material.OAK_LEAVES).setRevertTime(this.tDuration);
                }
                final Block upBlock = e.getLocation().clone().add(0.0, e.getHeight(), 0.0).getBlock();
                if (block.getType() == Material.AIR) {
                    TempBlockManager.createTempBlock(upBlock, Material.OAK_LEAVES).setRevertTime(this.tDuration);
                }
                this.reset();
                return;
            }
        }
        for (int i = 0; i < 3; ++i) {
            final Vector ov = GeneralMethods.getOrthogonalVector(this.direction, (double)(this.angle + 120 * i), this.tRadius);
            final Location pl = this.current.clone().add(ov.clone());
            GeneralMethods.displayColoredParticle(pl, "3D9970");
        }
        this.angle += 30;
        if (this.angle == 360) {
            this.angle = 0;
        }
    }
    
    private void leap() {
        final Location ground = this.player.getLocation().clone();
        for (double i = 0.0; i < 1.0; i += 0.25) {
            for (int angle = 0; angle < 360; angle += 15) {
                final double x = (1.0 - i) * Math.cos(Math.toRadians(angle));
                final double z = (1.0 - i) * Math.sin(Math.toRadians(angle));
                ground.add(x, i, z);
                GeneralMethods.displayColoredParticle(ground, "3D9970");
                ground.subtract(x, i, z);
            }
        }
        this.player.setVelocity(this.direction.add(new Vector(0.0, 0.8, 0.0)).multiply(this.power));
        this.reset();
    }
    
    private void progressGrapple() {
        this.current = GeneralMethods.getRightSide(this.player.getLocation(), 0.45).add(0.0, 1.0, 0.0);
        if (this.current.distance(this.target) < 2.0) {
            this.reset();
            return;
        }
        if (!this.pulling) {
            ++this.gRange;
            if (this.gRange >= this.gMax) {
                this.reset();
                return;
            }
        }
        else {
            this.gRange = (int)Math.floor(this.current.distance(this.target));
        }
        final Vector direction = GeneralMethods.getDirection(this.current, this.target).normalize();
        for (int i = 0; i < this.gRange; ++i) {
            this.current.add(direction);
            GeneralMethods.displayColoredParticle(this.current, "3D9970");
            if (!this.current.getBlock().isLiquid() && this.current.getBlock().getType() != Material.AIR && !this.pulling) {
                if (this.current.distance(this.target) >= 1.0) {
                    this.reset();
                    return;
                }
                this.pulling = true;
            }
        }
        if (this.pulling) {
            this.player.setVelocity(direction.multiply(this.gSpeed));
        }
    }
    
    private void progressLeafDome() {
        if (!this.player.isSneaking()) {
            this.circle = Collections.emptyList();
            this.reset();
            return;
        }
        final List<Location> circle = GeneralMethods.getCircle(this.player.getLocation(), this.dRadius, 0, true, true, 0);
        if (circle.equals(this.circle)) {
            return;
        }
        this.circle = circle;
        if (!this.shield.isEmpty()) {
            for (final TempBlock tb : this.shield) {
                tb.revertBlock();
            }
            this.shield.clear();
        }
        for (final Location loc : circle) {
            if ((loc.getBlock().isLiquid() || loc.getBlock().getType() == Material.AIR) && !TempBlockManager.isTempBlock(loc.getBlock())) {
                final TempBlock tempBlock = TempBlockManager.createTempBlock(loc.getBlock(), Material.OAK_LEAVES);
                final Leaves leaves = (Leaves)tempBlock.getBlock().getBlockData();
                leaves.setPersistent(true);
                tempBlock.setType((BlockData)leaves);
                this.shield.add(tempBlock);
            }
        }
    }
    
    private void progressRegenerate() {
        if (!this.player.isSneaking()) {
            this.reset();
            return;
        }
        if (this.durability >= this.maxDurability) {
            this.durability = this.maxDurability;
            this.reset();
            return;
        }
        if (this.bPlayer.isOnCooldown("regen interval")) {
            return;
        }
        final Block b = this.getRandomPlantSource();
        if (b == null) {
            return;
        }
        this.sources.add(TempBlockManager.createTempBlock(b, Material.AIR));
        this.durability += this.regen;
        if (this.durability >= this.maxDurability) {
            this.durability = this.maxDurability;
            this.reset();
            return;
        }
        this.bPlayer.addCooldown("regen interval", 1000L);
    }
    
    private int getAbilityCost(final String ability) {
        return ProjectAddons.instance.getConfig().getInt("Abilities.Water.PlantArmor.SubAbilities." + ability + ".Cost");
    }
    
    private Block getRandomPlantSource() {
        final List<Block> blocks = GeneralMethods.getBlocksAroundPoint(this.player.getLocation(), this.selectRange);
        blocks.removeIf(b -> !this.isPlantbendable(b));
        if (blocks.isEmpty()) {
            return null;
        }
        return blocks.get(new Random().nextInt(blocks.size()));
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "PlantArmor";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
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
    
    public ArrayList<MultiAbilityManager.MultiAbilityInfoSub> getMultiAbilities() {
        final ArrayList<MultiAbilityManager.MultiAbilityInfoSub> info = new ArrayList<MultiAbilityManager.MultiAbilityInfoSub>();
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.VINEWHIP.getName(), (Element)Element.PLANT));
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.RAZORLEAF.getName(), (Element)Element.PLANT));
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.LEAFSHIELD.getName(), (Element)Element.PLANT));
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.TANGLE.getName(), (Element)Element.PLANT));
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.LEAP.getName(), (Element)Element.PLANT));
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.GRAPPLE.getName(), (Element)Element.PLANT));
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.LEAFDOME.getName(), (Element)Element.PLANT));
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.REGENERATE.getName(), (Element)Element.PLANT));
        info.add(new MultiAbilityManager.MultiAbilityInfoSub(ArmorAbility.DISPERSE.getName(), (Element)Element.PLANT));
        return info;
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Water.PlantArmor.Enabled");
    }
    
    public String getDescription() {
        return "Wrap your body in vines and leaves to create a protective armor which nullifies falling and drowning damage, while also giving speed, jump, and swim boosts! The armor then acts as a source for many subabilities!" + String.valueOf(ChatColor.WHITE) + "\n[VineWhip] : " + String.valueOf(ChatColor.DARK_AQUA) + "Throw a whip of vines to damage entities!" + String.valueOf(ChatColor.WHITE) + "\n[RazorLeaf] : " + String.valueOf(ChatColor.DARK_AQUA) + "Control a spinning disc of leaves to damage entities!" + String.valueOf(ChatColor.WHITE) + "\n[LeafShield] : " + String.valueOf(ChatColor.DARK_AQUA) + "Hold a circular shield of leaves to block attacks!" + String.valueOf(ChatColor.WHITE) + "\n[Tangle] : " + String.valueOf(ChatColor.DARK_AQUA) + "Shoot a bundle of vines to constrict enemies!" + String.valueOf(ChatColor.WHITE) + "\n[Leap] : " + String.valueOf(ChatColor.DARK_AQUA) + "Launch yourself really high into the air!" + String.valueOf(ChatColor.WHITE) + "\n[Grapple] : " + String.valueOf(ChatColor.DARK_AQUA) + "Grapple to a point with your vines!" + String.valueOf(ChatColor.WHITE) + "\n[LeafDome] : " + String.valueOf(ChatColor.DARK_AQUA) + "Surround your body in a dome of leaves!" + String.valueOf(ChatColor.WHITE) + "\n[Regenerate] : " + String.valueOf(ChatColor.DARK_AQUA) + "Gather more plants to repair armor!" + String.valueOf(ChatColor.WHITE) + "\n[Disperse] : " + String.valueOf(ChatColor.DARK_AQUA) + "Deactivate your plantarmor!";
    }
    
    public String getInstructions() {
        return """
               Press sneak to activate multiability
               [VineWhip, Tangle, Leap, Grapple, Disperse]: Left Click
               [RazorLeaf, LeafShield, LeafDome, Regenerate]: Hold Sneak""";
    }
    
    public enum ArmorState
    {
        FORMING, 
        FORMED, 
        DISPERSING;
    }
    
    public enum ArmorAbility
    {
        NONE("null", -1, false, ClickType.LEFT_CLICK, (Predicate<Player>)null), 
        VINEWHIP("VineWhip", 0, true, ClickType.LEFT_CLICK, (Predicate<Player>)null), 
        RAZORLEAF("RazorLeaf", 1, true, ClickType.SHIFT_DOWN, player -> !CoreAbility.hasAbility(player, (Class)RazorLeaf.class)), 
        LEAFSHIELD("LeafShield", 2, true, ClickType.SHIFT_DOWN, (Predicate<Player>)null), 
        TANGLE("Tangle", 3, true, ClickType.LEFT_CLICK, (Predicate<Player>)null), 
        LEAP("Leap", 4, true, ClickType.LEFT_CLICK, Entity::isOnGround), 
        GRAPPLE("Grapple", 5, true, ClickType.LEFT_CLICK, (Predicate<Player>)null), 
        LEAFDOME("LeafDome", 6, true, ClickType.SHIFT_DOWN, (Predicate<Player>)null), 
        REGENERATE("Regenerate", 7, false, ClickType.SHIFT_DOWN, (Predicate<Player>)null), 
        DISPERSE("Disperse", 8, false, ClickType.LEFT_CLICK, (Predicate<Player>)null);
        
        private final String name;
        private final int slot;
        private final boolean cost;
        private final ClickType type;
        private final Predicate<Player> pred;
        
        private ArmorAbility(final String name, final int slot, final boolean cost, final ClickType type, final Predicate<Player> pred) {
            this.name = name;
            this.slot = slot;
            this.cost = cost;
            this.type = type;
            this.pred = pred;
        }
        
        public static ArmorAbility getAbility(final int slot) {
            for (final ArmorAbility ability : values()) {
                if (ability.getSlot() == slot) {
                    return ability;
                }
            }
            return ArmorAbility.NONE;
        }
        
        public int getDisplaySlot() {
            return this.slot + 1;
        }
        
        public boolean hasCost() {
            return this.cost;
        }
        
        public Predicate<Player> getPredicate() {
            return this.pred;
        }
        
        @Generated
        public String getName() {
            return this.name;
        }
        
        @Generated
        public int getSlot() {
            return this.slot;
        }
        
        @Generated
        public boolean isCost() {
            return this.cost;
        }
        
        @Generated
        public ClickType getType() {
            return this.type;
        }
        
        @Generated
        public Predicate<Player> getPred() {
            return this.pred;
        }
    }
}
