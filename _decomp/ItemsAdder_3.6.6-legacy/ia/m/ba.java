// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.Event;
import dev.lone.itemsadder.api.Events.FurniturePlaceSuccessEvent;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Particle$DustOptions;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.util.BoundingBox;
import com.google.common.util.concurrent.AtomicDouble;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.GameMode;
import org.bukkit.util.Consumer;
import java.util.function.Predicate;
import java.util.Arrays;
import dev.lone.itemsadder.Main;
import org.bukkit.block.BlockFace;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.entity.Player;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class bA extends bx
{
    public static final String mH = "furniture";
    final boolean mI;
    final int mJ;
    final boolean mK;
    final boolean mL;
    final boolean mM;
    final boolean mN;
    String mO;
    String mP;
    
    public bA(final eL el, final EntityType entityType, final boolean mi, final boolean b, final boolean b2, final int n, final boolean mk, final boolean ml, final boolean mm, final boolean mn) {
        super(el, entityType, b, b2);
        this.mI = mi;
        this.mJ = rL.l(n, 0, 15);
        this.mK = mk;
        this.mL = ml;
        this.mM = mm;
        this.mN = mn;
    }
    
    public static String getName() {
        return "furniture";
    }
    
    public static void a(final Entity entity, final ItemStack itemStack) {
        if (entity instanceof ArmorStand) {
            ((ArmorStand)entity).setHelmet(itemStack.clone());
        }
        else {
            if (!(entity instanceof ItemFrame)) {
                throw new IllegalArgumentException("Entity is not ArmorStand or ItemFrame.");
            }
            ((ItemFrame)entity).setItem(itemStack.clone(), false);
        }
    }
    
    public static boolean a(final eL el, final eL el2, final Entity entity) {
        final bA ba = (bA)el.uu.aK("furniture");
        final bA ba2 = (bA)el2.uu.aK("furniture");
        if (ba == null || ba2 == null) {
            return false;
        }
        ba2.n(entity);
        ba.a(entity, el);
        ba.m(entity);
        if (!iY.Gb && kL.d(entity.getType())) {
            return false;
        }
        if (ba.ej()) {
            rA.a(() -> ba3.a(entity2, (Player)null), 5L, ba2.ej());
        }
        ra.br(entity.getLocation().getBlock());
        ra.d(entity.getLocation().getBlock(), ba.ei());
        a(entity, g(el.gD()));
        return true;
    }
    
    public boolean eh() {
        return this.mI;
    }
    
    public int ei() {
        return this.mJ;
    }
    
    public boolean ej() {
        return this.mK;
    }
    
    public boolean ek() {
        return this.mL;
    }
    
    public boolean el() {
        return this.mM;
    }
    
    public boolean em() {
        return this.mN;
    }
    
    public String en() {
        return this.mO;
    }
    
    public void ax(final String mo) {
        this.mO = mo;
    }
    
    public String eo() {
        return this.mP;
    }
    
    public void ay(final String mp) {
        this.mP = mp;
    }
    
    @Override
    public void m(final Entity entity) {
        if (entity instanceof ArmorStand) {
            this.r(entity);
        }
        else if (entity instanceof ItemFrame) {
            this.s(entity);
        }
    }
    
    @Override
    public void a(final Entity entity, final eL el) {
        super.a(entity, el);
        entity.getPersistentDataContainer().set(bA.mp, PersistentDataType.STRING, (Object)"furniture");
        entity.setCustomName("ItemsAdder_furniture");
        entity.setCustomNameVisible(false);
    }
    
    public static boolean p(final Entity entity) {
        final String s = (String)entity.getPersistentDataContainer().get(bA.mp, PersistentDataType.STRING);
        return s != null && s.equals("furniture");
    }
    
    public Entity a(final ItemStack itemStack, final Block block) {
        return this.a(itemStack, null, block, null, null, null, null);
    }
    
    public Entity a(final ItemStack itemStack, final Location location) {
        return this.a(itemStack, location, null, null, null, null, null);
    }
    
    public Entity a(final ItemStack itemStack, final Block block, final EquipmentSlot equipmentSlot, final Player player, final cE ce, final BlockFace blockFace) {
        return this.a(itemStack, null, block, equipmentSlot, player, ce, blockFace);
    }
    
    public Entity a(final ItemStack itemStack, final Location location, final Block block, final EquipmentSlot equipmentSlot, final Player player, final cE ce, BlockFace blockFace) {
        if (player != null && ce != null && ce.Y(player)) {
            return null;
        }
        if (blockFace != null) {
            if (blockFace.equals((Object)BlockFace.DOWN)) {
                if (!this.mB) {
                    return null;
                }
            }
            else if (blockFace.equals((Object)BlockFace.UP)) {
                if (!this.mC) {
                    return null;
                }
            }
            else if (!this.mA) {
                if (!block.getRelative(BlockFace.DOWN).getType().isSolid()) {
                    return null;
                }
                if (!this.mC) {
                    return null;
                }
                blockFace = BlockFace.UP;
            }
        }
        else {
            blockFace = BlockFace.UP;
        }
        Location location2;
        if (block == null) {
            location2 = location.clone();
        }
        else {
            location2 = block.getLocation();
            location2.setX(location2.getX() + 0.5);
            location2.setY(location2.getY());
            location2.setZ(location2.getZ() + 0.5);
        }
        final int l = Main.Aw.l("entities.max-furniture-vehicles-per-chunk", 0);
        final long count = Arrays.stream(location2.getChunk().getEntities()).filter(bA::p).count();
        if (l > 0 && count + 1L > l) {
            if (player != null) {
                ru.n(player, Main.Ax.dR("max-furnitures-vehicles-reached").replace((CharSequence)"{value}", "" + l));
            }
            return null;
        }
        if (player != null) {
            if (this.ef()) {
                location2.setYaw((float)rs.b(player.getLocation().getYaw(), false));
            }
            else {
                location2.setYaw(player.getLocation().getYaw());
            }
            if (this.ek()) {
                location2.setYaw(location2.getYaw() + 180.0f);
            }
        }
        final Entity a = this.a(player, location2, itemStack, block, blockFace, (Consumer<Entity>)(entity -> sf.a((Event)new FurniturePlaceSuccessEvent(player, entity, this))));
        if (a != null) {
            ra.d(location2.getBlock(), this.mJ);
            if (player != null) {
                this.mt.vP.c(player, location2);
                mW.a(player, equipmentSlot);
                if (player.getGameMode() != GameMode.CREATIVE) {
                    itemStack.setAmount(itemStack.getAmount() - 1);
                }
                if (ce != null) {
                    ce.Z(player);
                }
            }
        }
        return a;
    }
    
    private Entity a(final Player player, final Location location, final ItemStack itemStack, final Block block, final BlockFace blockFace, final Consumer<Entity> consumer) {
        Entity entity = null;
        boolean gb = true;
        if (this.mq == EntityType.ARMOR_STAND) {
            entity = location.getWorld().spawn(location, (Class)ArmorStand.class, armorStand -> {
                armorStand.setVisible(false);
                armorStand.setAI(true);
                armorStand.setRemoveWhenFarAway(false);
                armorStand.setCanPickupItems(false);
                armorStand.setInvulnerable(false);
                armorStand.setSilent(true);
                armorStand.setSmall(this.eg());
                armorStand.setGravity(this.eh());
                armorStand.setCollidable(true);
                kL.a(armorStand, false);
                ItemStack itemStack2;
                if (this.nY.getType() == itemStack.getType()) {
                    itemStack2 = itemStack.clone();
                }
                else {
                    itemStack2 = this.nY.clone();
                }
                itemStack2.setAmount(1);
                rA.b(() -> {
                    armorStand2.setHelmet(helmet);
                    consumer2.accept((Object)armorStand2);
                }, 2L);
            });
        }
        else if (kL.d(this.mq)) {
            final ItemStack g = g(itemStack);
            try {
                entity = location.getWorld().spawn(location, (Class)(kL.e(this.mq) ? kL.KB : ItemFrame.class), itemFrame -> {
                    itemFrame.setItem(g, false);
                    if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R1.getVersionId()) {
                        itemFrame.setVisible(false);
                        itemFrame.setFixed(true);
                    }
                    itemFrame.setFacingDirection(blockFace);
                    switch (bB.mR[t((Entity)itemFrame).ordinal()]) {
                        case 1: {
                            itemFrame.setRotation(rs.m((float)rs.a(this.mL ? BlockFace.SOUTH : BlockFace.NORTH)));
                            break;
                        }
                        case 2:
                        case 3: {
                            itemFrame.setRotation(this.ef() ? rs.m((float)rs.b(location.getYaw(), false)) : rs.m(location.getYaw()));
                            break;
                        }
                    }
                    consumer.accept((Object)itemFrame);
                });
                gb = iY.Gb;
            }
            catch (final IllegalArgumentException ex) {
                return null;
            }
        }
        if (entity != null) {
            this.m(entity);
            if (gb && this.mK && block != null) {
                if (this.nY.getType().isSolid()) {
                    rA.b(() -> this.a(entity2, player2), 1L);
                }
                else {
                    this.a(entity, player);
                }
            }
            this.a(entity, this.nY);
            if (player != null && player.hasMetadata("DrawFurnitureHitbox")) {
                a(this.nY, entity, player);
            }
        }
        return entity;
    }
    
    public static ItemStack g(final ItemStack itemStack) {
        final ItemStack clone = itemStack.clone();
        clone.setAmount(1);
        final NItem nItem = new NItem(clone);
        final String al = rm.al(clone);
        if (al != null) {
            nItem.setString("IAOrigName", al);
            nItem.getCompound("display").remove("Name");
            nItem.save();
        }
        return clone;
    }
    
    public static void a(final eL el, final Entity entity, final Player player) {
        rA.a(bukkitRunnable -> {
            final Object o = new AtomicDouble();
            if (entity2.isDead() || !entity2.isValid() || !player2.hasMetadata("DrawFurnitureHitbox") || !player2.isOnline() || !player2.getWorld().equals(entity2.getWorld()) || atomicDouble.get() >= 5.0) {
                bukkitRunnable.cancel();
            }
            a(entity2.getWorld(), entity2.getBoundingBox().getMinX(), entity2.getBoundingBox().getMaxX(), entity2.getBoundingBox().getMinY(), entity2.getBoundingBox().getMaxY(), entity2.getBoundingBox().getMinZ(), entity2.getBoundingBox().getMaxZ());
            atomicDouble.set(atomicDouble.get() + 1.0);
        }, 0L, 10L);
    }
    
    public static void q(final Entity entity) {
        final bA ba = (bA)bx.c(entity, "furniture");
        if (ba != null) {
            ba.m(entity);
        }
    }
    
    private void r(final Entity entity) {
        final Location location = entity.getLocation();
        final BlockFace l = rs.l(location.getYaw());
        BoundingBox boundingBox = null;
        switch (bB.mQ[l.ordinal()]) {
            case 1:
            case 2:
            case 3: {
                boundingBox = kL.a(entity, location.getX() - this.mv / 2.0f, location.getX() + this.mv / 2.0f, location.getY(), location.getY() + this.mw, location.getZ() - this.mu / 2.0f, location.getZ() + this.mu / 2.0f).shift((double)this.my, (double)this.mz, (double)this.mx);
                break;
            }
            case 4:
            case 5:
            case 6: {
                boundingBox = kL.a(entity, location.getX() - this.mv / 2.0f, location.getX() + this.mv / 2.0f, location.getY(), location.getY() + this.mw, location.getZ() - this.mu / 2.0f, location.getZ() + this.mu / 2.0f).shift((double)(-this.my), (double)this.mz, (double)(-this.mx));
                break;
            }
            case 7: {
                boundingBox = kL.a(entity, location.getX() - this.mu / 2.0f, location.getX() + this.mu / 2.0f, location.getY(), location.getY() + this.mw, location.getZ() - this.mv / 2.0f, location.getZ() + this.mv / 2.0f).shift((double)this.mx, (double)this.mz, (double)(-this.my));
                break;
            }
            case 8: {
                boundingBox = kL.a(entity, location.getX() - this.mu / 2.0f, location.getX() + this.mu / 2.0f, location.getY(), location.getY() + this.mw, location.getZ() - this.mv / 2.0f, location.getZ() + this.mv / 2.0f).shift((double)(-this.mx), (double)this.mz, (double)this.my);
                break;
            }
        }
        if (boundingBox != null) {
            kL.a(entity, boundingBox);
        }
    }
    
    private void s(final Entity entity) {
        final ItemFrame itemFrame = (ItemFrame)entity;
        final Location location = entity.getLocation();
        final BlockFace c = rs.c(location.getDirection());
        final BlockFace a = rs.a(itemFrame.getRotation());
        BoundingBox boundingBox = null;
        switch (bB.mQ[c.ordinal()]) {
            case 9: {
                switch (bB.mQ[a.ordinal()]) {
                    case 1:
                    case 2:
                    case 3: {
                        boundingBox = kL.a(entity, location.getX() - this.mv / 2.0f, location.getX() + this.mv / 2.0f, location.getY(), location.getY() - this.mw, location.getZ() - this.mu / 2.0f, location.getZ() + this.mu / 2.0f).shift((double)this.my, (double)this.mz, (double)this.mx);
                        break;
                    }
                    case 8: {
                        boundingBox = kL.a(entity, location.getX() - this.mu / 2.0f, location.getX() + this.mu / 2.0f, location.getY(), location.getY() - this.mw, location.getZ() - this.mv / 2.0f, location.getZ() + this.mv / 2.0f).shift((double)this.mx, (double)this.mz, (double)(-this.my));
                        break;
                    }
                    case 7: {
                        boundingBox = kL.a(entity, location.getX() - this.mu / 2.0f, location.getX() + this.mu / 2.0f, location.getY(), location.getY() - this.mw, location.getZ() - this.mv / 2.0f, location.getZ() + this.mv / 2.0f).shift((double)(-this.mx), (double)this.mz, (double)this.my);
                        break;
                    }
                    case 4:
                    case 5:
                    case 6: {
                        boundingBox = kL.a(entity, location.getX() - this.mv / 2.0f, location.getX() + this.mv / 2.0f, location.getY(), location.getY() - this.mw, location.getZ() - this.mu / 2.0f, location.getZ() + this.mu / 2.0f).shift((double)(-this.my), (double)this.mz, (double)(-this.mx));
                        break;
                    }
                }
                break;
            }
            case 10: {
                switch (bB.mQ[a.ordinal()]) {
                    case 1:
                    case 2:
                    case 3: {
                        boundingBox = kL.a(entity, location.getX() + this.mv / 2.0f, location.getX() - this.mv / 2.0f, location.getY(), location.getY() + this.mw, location.getZ() - this.mu / 2.0f, location.getZ() + this.mu / 2.0f).shift((double)this.my, (double)this.mz, (double)(-this.mx));
                        break;
                    }
                    case 8: {
                        boundingBox = kL.a(entity, location.getX() + this.mu / 2.0f, location.getX() - this.mu / 2.0f, location.getY(), location.getY() + this.mw, location.getZ() - this.mv / 2.0f, location.getZ() + this.mv / 2.0f).shift((double)this.mx, (double)this.mz, (double)this.my);
                        break;
                    }
                    case 7: {
                        boundingBox = kL.a(entity, location.getX() + this.mu / 2.0f, location.getX() - this.mu / 2.0f, location.getY(), location.getY() + this.mw, location.getZ() - this.mv / 2.0f, location.getZ() + this.mv / 2.0f).shift((double)(-this.mx), (double)this.mz, (double)(-this.my));
                        break;
                    }
                    case 4:
                    case 5:
                    case 6: {
                        boundingBox = kL.a(entity, location.getX() + this.mv / 2.0f, location.getX() - this.mv / 2.0f, location.getY(), location.getY() + this.mw, location.getZ() - this.mu / 2.0f, location.getZ() + this.mu / 2.0f).shift((double)(-this.my), (double)this.mz, (double)this.mx);
                        break;
                    }
                }
                break;
            }
            case 1: {
                boundingBox = kL.a(entity, location.getX() - this.mv / 2.0f, location.getX() + this.mv / 2.0f, location.getY() - this.mu / 2.0f, location.getY() + this.mu / 2.0f, location.getZ(), location.getZ() - this.mw).shift((double)this.my, (double)this.mz, (double)this.mx);
                break;
            }
            case 4: {
                boundingBox = kL.a(entity, location.getX() - this.mv / 2.0f, location.getX() + this.mv / 2.0f, location.getY() - this.mu / 2.0f, location.getY() + this.mu / 2.0f, location.getZ(), location.getZ() + this.mw).shift((double)(-this.my), (double)this.mz, (double)this.mx);
                break;
            }
            case 7: {
                boundingBox = kL.a(entity, location.getX(), location.getX() - this.mw, location.getY() - this.mu / 2.0f, location.getY() + this.mu / 2.0f, location.getZ() - this.mv / 2.0f, location.getZ() + this.mv / 2.0f).shift((double)this.mx, (double)this.mz, (double)(-this.my));
                break;
            }
            case 8: {
                boundingBox = kL.a(entity, location.getX(), location.getX() + this.mw, location.getY() - this.mu / 2.0f, location.getY() + this.mu / 2.0f, location.getZ() - this.mv / 2.0f, location.getZ() + this.mv / 2.0f).shift((double)(-this.mx), (double)this.mz, (double)this.my);
                break;
            }
        }
        if (boundingBox != null) {
            kL.a(entity, boundingBox);
        }
    }
    
    public static bC t(final Entity entity) {
        if (!kL.d(entity.getType())) {
            return bC.FLOOR;
        }
        switch (bB.mQ[rs.c(entity.getLocation().getDirection()).ordinal()]) {
            case 9: {
                return bC.CEILING;
            }
            case 10: {
                return bC.FLOOR;
            }
            default: {
                return bC.WALL;
            }
        }
    }
    
    public static void a(final World world, final double n, final double n2, final double n3, final double n4, final double n5, final double n6) {
        b(world, n, n2, n3, n4, n5, n6).forEach(location -> world2.spawnParticle(Particle.REDSTONE, location.getX(), location.getY(), location.getZ(), 0, 0.0, 0.0, 0.0, 1.0, (Object)new Particle$DustOptions(Color.ORANGE, 1.0f)));
    }
    
    public static List<Location> b(final World world, final double n, final double n2, final double n3, final double n4, final double n5, final double n6) {
        final ArrayList list = new ArrayList();
        for (double n7 = n; n7 <= n2; ++n7) {
            for (double n8 = n5; n8 <= n6; ++n8) {
                list.add(new Location(world, n7, n3, n8));
                list.add(new Location(world, n7, n4, n8));
            }
        }
        for (double n9 = n; n9 <= n2; ++n9) {
            for (double n10 = n3; n10 <= n4; ++n10) {
                list.add(new Location(world, n9, n10, n5));
                list.add(new Location(world, n9, n10, n6));
            }
        }
        for (double n11 = n5; n11 <= n6; ++n11) {
            for (double n12 = n3; n12 <= n4; ++n12) {
                list.add(new Location(world, n, n12, n11));
                list.add(new Location(world, n2, n12, n11));
            }
        }
        return list;
    }
}
