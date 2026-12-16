// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Egg;
import org.bukkit.entity.ThrownExpBottle;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.AbstractArrow$PickupStatus;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.BoundingBox;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.EntityType;

public final class kL
{
    public static EntityType KA;
    public static Class<? extends ItemFrame> KB;
    private final kN KC;
    private static kL KD;
    
    kL() {
        this.KC = iR.l(kN.class);
    }
    
    private static kL kr() {
        if (kL.KD == null) {
            kL.KD = new kL();
        }
        return kL.KD;
    }
    
    public static kN ks() {
        return kr().KC;
    }
    
    public static void d(final Entity entity, final boolean b) {
        if (entity instanceof ArmorStand) {
            a((ArmorStand)entity, b);
        }
    }
    
    public static void a(final ArmorStand armorStand, final boolean canTick) {
        if (!iY.FW) {
            return;
        }
        try {
            armorStand.setCanTick(canTick);
        }
        catch (final NoSuchMethodError noSuchMethodError) {}
    }
    
    public static void a(final Entity entity, final float n) {
        kr().KC.a(entity, n);
    }
    
    public static void e(final Entity entity, final boolean b) {
        kr().KC.e(entity, b);
    }
    
    public static void b(final Entity entity, final float n) {
        kr().KC.b(entity, n);
    }
    
    @Deprecated
    public static void a(final Entity entity, final double n, final double n2, final double n3) {
        kr().KC.a(entity, n, n2, n3);
    }
    
    @Deprecated
    public static void a(final Entity entity, final BoundingBox boundingBox) {
        kr().KC.b(entity, boundingBox.getMinX(), boundingBox.getMaxX(), boundingBox.getMinY(), boundingBox.getMaxY(), boundingBox.getMinZ(), boundingBox.getMaxZ());
    }
    
    @Deprecated
    public static BoundingBox a(final Entity entity, final double n, final double n2, final double n3, final double n4, final double n5, final double n6) {
        kr().KC.b(entity, n, n2, n3, n4, n5, n6);
        return entity.getBoundingBox();
    }
    
    public static boolean j(final LivingEntity livingEntity) {
        switch (kM.KE[livingEntity.getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static boolean L(final Entity entity) {
        switch (kM.KE[entity.getType().ordinal()]) {
            case 4:
            case 9:
            case 10:
            case 11: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static boolean M(final Entity entity) {
        return c(entity.getType()) && entity.getLocation().getBlock().getLightFromSky() > 11;
    }
    
    public static boolean c(final EntityType entityType) {
        switch (kM.KE[entityType.ordinal()]) {
            case 4:
            case 12:
            case 13:
            case 14:
            case 15: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static void a(final Projectile projectile) {
        projectile.remove();
        if (projectile instanceof Arrow && ((Arrow)projectile).getPickupStatus() != AbstractArrow$PickupStatus.ALLOWED) {
            return;
        }
        final ItemStack c = rm.c(projectile);
        if (c != null) {
            rR.a(projectile.getLocation(), c);
        }
    }
    
    public static boolean D(final Material material) {
        if (iY.Gd) {
            return material == Material.ITEM_FRAME || material.toString().equals("GLOW_ITEM_FRAME");
        }
        return material == Material.ITEM_FRAME;
    }
    
    public static boolean d(final EntityType entityType) {
        if (iY.Gd) {
            return entityType == EntityType.ITEM_FRAME || entityType == kL.KA;
        }
        return entityType == EntityType.ITEM_FRAME;
    }
    
    public static boolean e(final EntityType entityType) {
        return iY.Gd && entityType == kL.KA;
    }
    
    public static boolean b(final Projectile projectile) {
        switch (kM.KE[projectile.getType().ordinal()]) {
            case 16:
            case 17:
            case 18: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static ItemStack c(final Projectile projectile) {
        try {
            switch (kM.KE[projectile.getType().ordinal()]) {
                case 19: {
                    return ((ThrownExpBottle)projectile).getItem();
                }
                case 20: {
                    return ((Egg)projectile).getItem();
                }
                case 21: {
                    return ((EnderPearl)projectile).getItem();
                }
                case 22: {
                    return ((ThrownPotion)projectile).getItem();
                }
                case 23: {
                    return ((Snowball)projectile).getItem();
                }
                default: {
                    if (!(projectile instanceof AbstractArrow)) {
                        break;
                    }
                    if (iY.FW && iY.Gb) {
                        return ((AbstractArrow)projectile).getItemStack();
                    }
                    return ks().d(projectile);
                }
            }
        }
        catch (final NoSuchMethodError noSuchMethodError) {}
        return null;
    }
    
    static {
        kL.KA = rg.b("GLOW_ITEM_FRAME", EntityType.class, null);
        kL.KB = null;
        try {
            kL.KB = (Class<? extends ItemFrame>)iV.bM("org.bukkit.entity.GlowItemFrame");
        }
        catch (final Throwable t) {}
    }
}
