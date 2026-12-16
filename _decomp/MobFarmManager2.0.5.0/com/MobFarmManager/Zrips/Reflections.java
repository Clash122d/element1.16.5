// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips;

import org.bukkit.entity.minecart.HopperMinecart;
import org.bukkit.entity.Entity;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.plugin.Plugin;
import java.lang.reflect.Field;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.CMILib;
import com.MobFarmManager.Zrips.Hoppers.HopperManager;
import net.minecraft.world.level.block.entity.TileEntityHopper;
import net.minecraft.world.entity.vehicle.EntityMinecartHopper;
import net.Zrips.CMILib.Version.Version;

public class Reflections
{
    private Class<?> craftEntity;
    private Class<?> entityMinecartHopper;
    private Class<?> tileEntityHopper;
    
    public Reflections(final MFM mfm) {
        this.initialize();
    }
    
    private void initialize() {
        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            try {
                this.craftEntity = getBukkitClass("entity.CraftEntity");
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
            this.entityMinecartHopper = EntityMinecartHopper.class;
            this.tileEntityHopper = TileEntityHopper.class;
        }
        else {
            try {
                this.craftEntity = getBukkitClass("entity.CraftEntity");
            }
            catch (final ClassNotFoundException | SecurityException | IllegalArgumentException ex) {
                ((Throwable)ex).printStackTrace();
            }
            try {
                this.entityMinecartHopper = this.getMinecraftClass("EntityMinecartHopper");
            }
            catch (final ClassNotFoundException | SecurityException | IllegalArgumentException ex2) {
                ((Throwable)ex2).printStackTrace();
            }
            try {
                this.tileEntityHopper = this.getMinecraftClass("TileEntityHopper");
            }
            catch (final ClassNotFoundException | SecurityException | IllegalArgumentException ex3) {
                ((Throwable)ex3).printStackTrace();
            }
        }
    }
    
    private static Class<?> getBukkitClass(final String str) {
        return Class.forName("org.bukkit.craftbukkit." + Version.getCurrent() + "." + str);
    }
    
    public Class<?> getMinecraftClass(final String str) {
        return Class.forName("net.minecraft.server." + Version.getCurrent() + "." + str);
    }
    
    public void changeCooldown(final HopperManager.HopperInfo hopperInfo, final int n) {
        if (hopperInfo.getEntity() == null) {
            final Object cast = this.tileEntityHopper.cast(CMILib.getInstance().getReflectionManager().getTileEntityAt(hopperInfo.getLoc()));
            if (cast != null) {
                Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)MFM.getInstance(), (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        try {
                            final Class<?> class1 = cast.getClass();
                            String name = null;
                            switch (Version.getCurrent()) {
                                case v1_8_R1:
                                case v1_8_R2:
                                case v1_8_R3:
                                case v1_9_R1:
                                case v1_9_R2:
                                case v1_10_R1: {
                                    name = "g";
                                    break;
                                }
                                case v1_11_R1:
                                case v1_12_R1:
                                case v1_13_R1:
                                case v1_13_R2: {
                                    name = "f";
                                    break;
                                }
                                case v1_7_R1:
                                case v1_7_R2:
                                case v1_7_R3:
                                case v1_7_R4: {
                                    return;
                                }
                                case v1_14_R1:
                                case v1_15_R1:
                                case v1_16_R1:
                                case v1_17_R1:
                                case v1_18_R1:
                                case v1_18_R2:
                                case v1_19_R1:
                                case v1_19_R2: {
                                    name = "j";
                                    break;
                                }
                                default: {
                                    name = "k";
                                    break;
                                }
                            }
                            final Field declaredField = class1.getDeclaredField(name);
                            declaredField.setAccessible(true);
                            declaredField.set(cast, n);
                        }
                        catch (final SecurityException | IllegalAccessException | IllegalArgumentException | NoSuchFieldException ex) {
                            ((Throwable)ex).printStackTrace();
                        }
                    }
                }, 1L);
            }
            return;
        }
        Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)MFM.getInstance(), (Runnable)new Runnable() {
            @Override
            public void run() {
                final Entity entity = hopperInfo.getEntity();
                if (!entity.isDead()) {
                    final Object cast = Reflections.this.craftEntity.cast(entity);
                    try {
                        final Object invoke = cast.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(cast, new Object[0]);
                        if (!Reflections.this.entityMinecartHopper.isInstance(invoke)) {
                            return;
                        }
                        final Object cast2 = Reflections.this.entityMinecartHopper.cast(invoke);
                        cast2.getClass().getMethod("setEnabled", Boolean.TYPE).invoke(cast2, false);
                        cast2.getClass().getMethod("setCooldown", Integer.TYPE).invoke(cast2, n);
                    }
                    catch (final NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
                        return;
                    }
                    Reflections.this.enableHooper(hopperInfo);
                }
                else {
                    MFM.getInstance().getHopperManager().mapEntity.remove(hopperInfo.getEntity().getUniqueId());
                }
            }
        }, 1L);
    }
    
    public void enableHooper(final HopperManager.HopperInfo hopperInfo) {
        if (hopperInfo.getId() != 0) {
            Bukkit.getServer().getScheduler().cancelTask(hopperInfo.getId());
        }
        hopperInfo.setId(Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)MFM.getInstance(), (Runnable)new Runnable() {
            @Override
            public void run() {
                if (hopperInfo.getEntity() != null) {
                    final Entity entity = hopperInfo.getEntity();
                    if (!entity.isDead() && entity instanceof HopperMinecart) {
                        ((HopperMinecart)entity).setEnabled(true);
                    }
                }
            }
        }, (long)hopperInfo.getCooldown()));
    }
}
