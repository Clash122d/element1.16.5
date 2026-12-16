// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import java.util.function.Consumer;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerBedLeaveEvent;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.block.Block;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Firework;
import org.bukkit.event.entity.EntitySpawnEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.event.Listener;

public class Vulcan_Q2 implements Listener
{
    private static AbstractCheck[] Vulcan_P;
    private static final long a;
    private static final String[] b;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_f(final EntitySpawnEvent entitySpawnEvent) {
        final long n = Vulcan_Q2.a ^ 0x5A6F2B7068C4L;
        final AbstractCheck[] vulcan_f = Vulcan_f();
        Entity entity2 = null;
        Label_0035: {
            Entity entity;
            try {
                entity = (entity2 = entitySpawnEvent.getEntity());
                if (vulcan_f != null) {
                    break Label_0035;
                }
                final boolean b = entity instanceof Firework;
                if (b) {
                    break Label_0035;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = entity instanceof Firework;
                if (!b) {
                    return;
                }
                entity2 = entitySpawnEvent.getEntity();
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final Firework firework = (Firework)entity2;
        ProjectileSource projectileSource2 = null;
        Label_0076: {
            ProjectileSource projectileSource;
            try {
                projectileSource = (projectileSource2 = firework.getShooter());
                if (vulcan_f != null) {
                    break Label_0076;
                }
                final boolean b2 = projectileSource instanceof Player;
                if (b2) {
                    break Label_0076;
                }
                return;
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
            try {
                final boolean b2 = projectileSource instanceof Player;
                if (!b2) {
                    return;
                }
                projectileSource2 = firework.getShooter();
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { (Player)projectileSource2 });
        Vulcan_eR vulcan_eR = null;
        Label_0135: {
            try {
                vulcan_eR = vulcan_x;
                if (vulcan_f != null) {
                    break Label_0135;
                }
                if (vulcan_eR != null) {
                    break Label_0135;
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
            return;
        }
        vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[] { 0 });
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_y(final BlockPlaceEvent blockPlaceEvent) {
        final long n = Vulcan_Q2.a ^ 0x4B46F19CEE80L;
        final long n2 = n ^ 0x60F22E92FF57L;
        final long l = n ^ 0x1E04CE58B699L;
        final long i = n ^ 0x5417D08C207EL;
        final long j = n ^ 0x571792CDF2B0L;
        final long k = n ^ 0x5F84ADF02D50L;
        final AbstractCheck[] vulcan_f = Vulcan_f();
        final Player player = blockPlaceEvent.getPlayer();
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        final AbstractCheck[] array = vulcan_f;
        Label_0506: {
            Label_0453: {
                Label_0385: {
                    Label_0327: {
                        Label_0267: {
                            Label_0207: {
                                Label_0177: {
                                    Vulcan_e5 vulcan_e6 = null;
                                    Label_0170: {
                                        Label_0154: {
                                            Vulcan_e5 vulcan_e5 = null;
                                            Label_0098: {
                                                Vulcan_eR vulcan_eR = null;
                                                Label_0096: {
                                                    try {
                                                        vulcan_eR = vulcan_x;
                                                        if (array != null) {
                                                            break Label_0098;
                                                        }
                                                        if (vulcan_eR != null) {
                                                            break Label_0096;
                                                        }
                                                    }
                                                    catch (final RuntimeException ex) {
                                                        throw a(ex);
                                                    }
                                                    return;
                                                }
                                                try {
                                                    vulcan_e5 = (vulcan_e6 = vulcan_eR.Vulcan_F(new Object[0]));
                                                    if (array != null) {
                                                        break Label_0170;
                                                    }
                                                    final long n3 = n2;
                                                    final int n4 = 1;
                                                    final Object[] array2 = new Object[n4];
                                                    final Long n5 = n3;
                                                    final int n6 = 0;
                                                    array2[n6] = n5;
                                                    vulcan_e5.Vulcan_DQ(array2);
                                                    final BlockPlaceEvent blockPlaceEvent2 = blockPlaceEvent;
                                                    final Block block = blockPlaceEvent2.getBlock();
                                                    final int n7 = 1;
                                                    final Object[] array3 = new Object[n7];
                                                    final int n8 = 0;
                                                    array3[n8] = block;
                                                    final boolean b = Vulcan_b.Vulcan_o(array3);
                                                    if (!b) {
                                                        break Label_0154;
                                                    }
                                                    break Label_0154;
                                                }
                                                catch (final RuntimeException ex2) {
                                                    throw a(ex2);
                                                }
                                            }
                                            try {
                                                final long n3 = n2;
                                                final int n4 = 1;
                                                final Object[] array2 = new Object[n4];
                                                final Long n5 = n3;
                                                final int n6 = 0;
                                                array2[n6] = n5;
                                                vulcan_e5.Vulcan_DQ(array2);
                                                final BlockPlaceEvent blockPlaceEvent2 = blockPlaceEvent;
                                                final Block block = blockPlaceEvent2.getBlock();
                                                final int n7 = 1;
                                                final Object[] array3 = new Object[n7];
                                                final int n8 = 0;
                                                array3[n8] = block;
                                                final boolean b = Vulcan_b.Vulcan_o(array3);
                                                if (!b) {
                                                    break Label_0177;
                                                }
                                            }
                                            catch (final RuntimeException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        vulcan_e6 = vulcan_x.Vulcan_F(new Object[0]);
                                    }
                                    vulcan_e6.Vulcan_D3(new Object[0]);
                                    try {
                                        if (!blockPlaceEvent.isCancelled()) {
                                            break Label_0207;
                                        }
                                    }
                                    catch (final RuntimeException ex4) {
                                        throw a(ex4);
                                    }
                                }
                                vulcan_x.Vulcan_F(new Object[0]).Vulcan_DF(new Object[0]);
                                try {
                                    if (!Vulcan_b.Vulcan_jV(new Object[] { k, blockPlaceEvent.getBlock().getType() })) {
                                        break Label_0267;
                                    }
                                }
                                catch (final RuntimeException ex5) {
                                    throw a(ex5);
                                }
                            }
                            vulcan_x.Vulcan_F(new Object[0]).Vulcan_Dt(new Object[0]);
                            try {
                                if (!Vulcan_b.Vulcan_jA(new Object[] { j, blockPlaceEvent.getBlock().getType() })) {
                                    break Label_0327;
                                }
                            }
                            catch (final RuntimeException ex6) {
                                throw a(ex6);
                            }
                        }
                        vulcan_x.Vulcan_F(new Object[0]).Vulcan_DU(new Object[0]);
                        try {
                            if (!Vulcan_b.Vulcan_N(new Object[] { blockPlaceEvent.getBlock().getType(), i })) {
                                break Label_0385;
                            }
                        }
                        catch (final RuntimeException ex7) {
                            throw a(ex7);
                        }
                    }
                    vulcan_x.Vulcan_F(new Object[0]).Vulcan_D(new Object[0]);
                    try {
                        if (!vulcan_x.Vulcan_p(new Object[0]).Vulcan_yf(new Object[0])) {
                            break Label_0453;
                        }
                    }
                    catch (final RuntimeException ex8) {
                        throw a(ex8);
                    }
                }
                Label_0448: {
                    Player player3 = null;
                    Label_0433: {
                        Player player2;
                        try {
                            player2 = (player3 = player);
                            if (array != null) {
                                break Label_0433;
                            }
                            final Entity entity = player2.getVehicle();
                            if (entity != null) {
                                break Label_0433;
                            }
                            break Label_0448;
                        }
                        catch (final RuntimeException ex9) {
                            throw a(ex9);
                        }
                        try {
                            final Entity entity = player2.getVehicle();
                            if (entity == null) {
                                break Label_0448;
                            }
                            player3 = player;
                        }
                        catch (final RuntimeException ex10) {
                            throw a(ex10);
                        }
                    }
                    player3.leaveVehicle();
                }
                blockPlaceEvent.setCancelled(true);
                try {
                    if (!Vulcan_b.Vulcan_jM(new Object[] { blockPlaceEvent.getBlock().getType() })) {
                        break Label_0506;
                    }
                }
                catch (final RuntimeException ex11) {
                    throw a(ex11);
                }
            }
            vulcan_x.Vulcan_F(new Object[0]).Vulcan_fe(new Object[] { blockPlaceEvent });
        }
        vulcan_x.Vulcan_F(new Object[0]).Vulcan_D5(new Object[0]);
        Vulcan_ez.INSTANCE.Vulcan_C().Vulcan_Z(new Object[] { vulcan_x, new Vulcan_QF(Vulcan_O.RECEIVE, new NMSPacket(blockPlaceEvent), (byte)120), l });
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void Vulcan_r(final BlockBreakEvent blockBreakEvent) {
        final long l = Vulcan_Q2.a ^ 0x26CC3E45DDB5L ^ 0x738E018185ACL;
        final AbstractCheck[] vulcan_f = Vulcan_f();
        final Player player = blockBreakEvent.getPlayer();
        final AbstractCheck[] array = vulcan_f;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Label_0350: {
            boolean b3 = false;
            Label_0320: {
                boolean booleanValue = false;
                Label_0305: {
                    Label_0249: {
                        boolean b2 = false;
                        Label_0214: {
                            Label_0183: {
                                Vulcan_e5 vulcan_e6 = null;
                                Label_0176: {
                                    Label_0160: {
                                        Vulcan_e5 vulcan_e5 = null;
                                        Label_0070: {
                                            Vulcan_eR vulcan_eR = null;
                                            Label_0068: {
                                                try {
                                                    vulcan_eR = vulcan_x;
                                                    if (array != null) {
                                                        break Label_0070;
                                                    }
                                                    if (vulcan_eR != null) {
                                                        break Label_0068;
                                                    }
                                                }
                                                catch (final RuntimeException ex) {
                                                    throw a(ex);
                                                }
                                                return;
                                            }
                                            try {
                                                vulcan_e5 = (vulcan_e6 = vulcan_eR.Vulcan_F(new Object[0]));
                                                if (array != null) {
                                                    break Label_0176;
                                                }
                                                final BlockBreakEvent blockBreakEvent2 = blockBreakEvent;
                                                final Block block = blockBreakEvent2.getBlock();
                                                final int n = block.getX();
                                                final double n2 = n;
                                                final BlockBreakEvent blockBreakEvent3 = blockBreakEvent;
                                                final Block block2 = blockBreakEvent3.getBlock();
                                                final int n3 = block2.getY();
                                                final double n4 = n3;
                                                final BlockBreakEvent blockBreakEvent4 = blockBreakEvent;
                                                final Block block3 = blockBreakEvent4.getBlock();
                                                final int n5 = block3.getZ();
                                                final double n6 = n5;
                                                final int n7 = 3;
                                                final Object[] array2 = new Object[n7];
                                                final Double n8 = n6;
                                                final int n9 = 2;
                                                array2[n9] = n8;
                                                final Double n10 = n4;
                                                final int n11 = 1;
                                                array2[n11] = n10;
                                                final Double n12 = n2;
                                                final int n13 = 0;
                                                array2[n13] = n12;
                                                vulcan_e5.Vulcan_Os(array2);
                                                final BlockBreakEvent blockBreakEvent5 = blockBreakEvent;
                                                final boolean b = blockBreakEvent5.isCancelled();
                                                if (!b) {
                                                    break Label_0160;
                                                }
                                                break Label_0160;
                                            }
                                            catch (final RuntimeException ex2) {
                                                throw a(ex2);
                                            }
                                        }
                                        try {
                                            final BlockBreakEvent blockBreakEvent2 = blockBreakEvent;
                                            final Block block = blockBreakEvent2.getBlock();
                                            final int n = block.getX();
                                            final double n2 = n;
                                            final BlockBreakEvent blockBreakEvent3 = blockBreakEvent;
                                            final Block block2 = blockBreakEvent3.getBlock();
                                            final int n3 = block2.getY();
                                            final double n4 = n3;
                                            final BlockBreakEvent blockBreakEvent4 = blockBreakEvent;
                                            final Block block3 = blockBreakEvent4.getBlock();
                                            final int n5 = block3.getZ();
                                            final double n6 = n5;
                                            final int n7 = 3;
                                            final Object[] array2 = new Object[n7];
                                            final Double n8 = n6;
                                            final int n9 = 2;
                                            array2[n9] = n8;
                                            final Double n10 = n4;
                                            final int n11 = 1;
                                            array2[n11] = n10;
                                            final Double n12 = n2;
                                            final int n13 = 0;
                                            array2[n13] = n12;
                                            vulcan_e5.Vulcan_Os(array2);
                                            final BlockBreakEvent blockBreakEvent5 = blockBreakEvent;
                                            final boolean b = blockBreakEvent5.isCancelled();
                                            if (!b) {
                                                break Label_0183;
                                            }
                                        }
                                        catch (final RuntimeException ex3) {
                                            throw a(ex3);
                                        }
                                    }
                                    vulcan_e6 = vulcan_x.Vulcan_F(new Object[0]);
                                }
                                vulcan_e6.Vulcan_j(new Object[0]);
                                try {
                                    if (!vulcan_x.Vulcan_p(new Object[0]).Vulcan_yf(new Object[0])) {
                                        break Label_0214;
                                    }
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                            }
                            blockBreakEvent.setCancelled(true);
                            try {
                                b2 = (booleanValue = (b3 = blockBreakEvent.getBlock().getType().toString().equals(Vulcan_Q2.b[3])));
                                if (array != null) {
                                    break Label_0305;
                                }
                                if (b2) {
                                    break Label_0249;
                                }
                                break Label_0249;
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (b2) {
                                vulcan_x.Vulcan_F(new Object[0]).Vulcan_p0(new Object[] { 0 });
                            }
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    b3 = (booleanValue = Vulcan__j.Vulcan_rl.get(Vulcan_Q2.b[8]));
                    try {
                        if (array != null) {
                            break Label_0350;
                        }
                        if (!booleanValue) {
                            break Label_0320;
                        }
                        break Label_0350;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (booleanValue) {
                        break Label_0350;
                    }
                    b3 = Vulcan__j.Vulcan_rl.get(Vulcan_Q2.b[9]);
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            try {
                if (b3) {
                    Vulcan_ez.INSTANCE.Vulcan_C().Vulcan_Z(new Object[] { vulcan_x, new Vulcan_QF(Vulcan_O.RECEIVE, new NMSPacket(blockBreakEvent), (byte)100), l });
                }
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_L(final PlayerPickupItemEvent playerPickupItemEvent) {
        final long n = Vulcan_Q2.a ^ 0x1D47BC230710L;
        final AbstractCheck[] vulcan_f = Vulcan_f();
        final Player player = playerPickupItemEvent.getPlayer();
        final AbstractCheck[] array = vulcan_f;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Vulcan_eR vulcan_eR = null;
        Label_0059: {
            try {
                vulcan_eR = vulcan_x;
                if (array != null) {
                    break Label_0059;
                }
                if (vulcan_eR != null) {
                    break Label_0059;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return;
        }
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_DD(new Object[0]);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_z(final PlayerItemConsumeEvent playerItemConsumeEvent) {
        final long l = Vulcan_Q2.a ^ 0x4AB9EA4936A8L ^ 0x1FFBD58D6EB1L;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { playerItemConsumeEvent.getPlayer() });
        try {
            if (vulcan_x == null) {
                return;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        try {
            if (playerItemConsumeEvent.getItem().toString().contains(Vulcan_Q2.b[5])) {
                vulcan_x.Vulcan_F(new Object[0]).Vulcan_N(new Object[0]);
            }
        }
        catch (final RuntimeException ex2) {
            throw a(ex2);
        }
        Vulcan_ez.INSTANCE.Vulcan_C().Vulcan_Z(new Object[] { vulcan_x, new Vulcan_QF(Vulcan_O.RECEIVE, new NMSPacket(playerItemConsumeEvent), (byte)97), l });
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_T(final PlayerBedEnterEvent playerBedEnterEvent) {
        final long n = Vulcan_Q2.a ^ 0xFCAB0926C75L;
        final AbstractCheck[] vulcan_f = Vulcan_f();
        final Player player = playerBedEnterEvent.getPlayer();
        final AbstractCheck[] array = vulcan_f;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Vulcan_eR vulcan_eR = null;
        Label_0059: {
            try {
                vulcan_eR = vulcan_x;
                if (array != null) {
                    break Label_0059;
                }
                if (vulcan_eR != null) {
                    break Label_0059;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return;
        }
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_DP(new Object[0]);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_f(final PlayerBedLeaveEvent playerBedLeaveEvent) {
        final long n = Vulcan_Q2.a ^ 0x61DC06DB47E5L;
        final AbstractCheck[] vulcan_f = Vulcan_f();
        final Player player = playerBedLeaveEvent.getPlayer();
        final AbstractCheck[] array = vulcan_f;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Vulcan_eR vulcan_eR = null;
        Label_0059: {
            try {
                vulcan_eR = vulcan_x;
                if (array != null) {
                    break Label_0059;
                }
                if (vulcan_eR != null) {
                    break Label_0059;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return;
        }
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_Dr(new Object[0]);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_m(final PlayerInteractEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          92435928481031
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          1459574416670
        //    13: lxor           
        //    14: lstore          4
        //    16: pop2           
        //    17: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    20: astore          6
        //    22: aload_1        
        //    23: aload           6
        //    25: ifnonnull       81
        //    28: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //    31: getstatic       org/bukkit/event/block/Action.RIGHT_CLICK_AIR:Lorg/bukkit/event/block/Action;
        //    34: if_acmpeq       73
        //    37: goto            44
        //    40: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    43: athrow         
        //    44: aload_1        
        //    45: aload           6
        //    47: ifnonnull       194
        //    50: goto            57
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //    60: getstatic       org/bukkit/event/block/Action.RIGHT_CLICK_BLOCK:Lorg/bukkit/event/block/Action;
        //    63: if_acmpne       193
        //    66: goto            73
        //    69: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: aload_1        
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload           6
        //    83: ifnonnull       194
        //    86: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getItem:()Lorg/bukkit/inventory/ItemStack;
        //    89: ifnull          193
        //    92: goto            99
        //    95: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: aload_1        
        //   100: aload           6
        //   102: ifnonnull       194
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getItem:()Lorg/bukkit/inventory/ItemStack;
        //   115: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   118: iconst_1       
        //   119: anewarray       Ljava/lang/Object;
        //   122: dup_x1         
        //   123: swap           
        //   124: iconst_0       
        //   125: swap           
        //   126: aastore        
        //   127: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_C:([Ljava/lang/Object;)Z
        //   130: ifeq            193
        //   133: goto            140
        //   136: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload_1        
        //   141: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   144: astore          8
        //   146: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   149: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   152: aload           8
        //   154: iconst_1       
        //   155: anewarray       Ljava/lang/Object;
        //   158: dup_x1         
        //   159: swap           
        //   160: iconst_0       
        //   161: swap           
        //   162: aastore        
        //   163: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   166: astore          9
        //   168: aload           9
        //   170: iconst_0       
        //   171: anewarray       Ljava/lang/Object;
        //   174: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   177: iconst_0       
        //   178: iconst_1       
        //   179: anewarray       Ljava/lang/Object;
        //   182: dup_x1         
        //   183: swap           
        //   184: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   187: iconst_0       
        //   188: swap           
        //   189: aastore        
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pB:([Ljava/lang/Object;)V
        //   193: aload_1        
        //   194: aload           6
        //   196: ifnonnull       359
        //   199: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   202: ifnull          358
        //   205: goto            212
        //   208: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   211: athrow         
        //   212: aload_1        
        //   213: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //   216: getstatic       org/bukkit/event/block/Action.RIGHT_CLICK_BLOCK:Lorg/bukkit/event/block/Action;
        //   219: aload           6
        //   221: ifnonnull       377
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: if_acmpne       358
        //   234: goto            241
        //   237: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: aload_1        
        //   242: aload           6
        //   244: ifnonnull       359
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   257: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   262: iconst_1       
        //   263: anewarray       Ljava/lang/Object;
        //   266: dup_x1         
        //   267: swap           
        //   268: iconst_0       
        //   269: swap           
        //   270: aastore        
        //   271: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j9:([Ljava/lang/Object;)Z
        //   274: ifeq            358
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: aload_1        
        //   285: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   288: astore          8
        //   290: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   293: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   296: aload           8
        //   298: iconst_1       
        //   299: anewarray       Ljava/lang/Object;
        //   302: dup_x1         
        //   303: swap           
        //   304: iconst_0       
        //   305: swap           
        //   306: aastore        
        //   307: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   310: astore          9
        //   312: aload           9
        //   314: aload           6
        //   316: ifnonnull       332
        //   319: ifnonnull       330
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: return         
        //   330: aload           9
        //   332: iconst_0       
        //   333: anewarray       Ljava/lang/Object;
        //   336: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   339: invokestatic    java/lang/System.currentTimeMillis:()J
        //   342: iconst_1       
        //   343: anewarray       Ljava/lang/Object;
        //   346: dup_x2         
        //   347: dup_x2         
        //   348: pop            
        //   349: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   352: iconst_0       
        //   353: swap           
        //   354: aastore        
        //   355: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_k:([Ljava/lang/Object;)V
        //   358: aload_1        
        //   359: aload           6
        //   361: ifnonnull       417
        //   364: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //   367: getstatic       org/bukkit/event/block/Action.LEFT_CLICK_BLOCK:Lorg/bukkit/event/block/Action;
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: if_acmpeq       409
        //   380: aload_1        
        //   381: aload           6
        //   383: ifnonnull       417
        //   386: goto            393
        //   389: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   392: athrow         
        //   393: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //   396: getstatic       org/bukkit/event/block/Action.RIGHT_CLICK_BLOCK:Lorg/bukkit/event/block/Action;
        //   399: if_acmpne       979
        //   402: goto            409
        //   405: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   408: athrow         
        //   409: aload_1        
        //   410: goto            417
        //   413: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   420: astore          8
        //   422: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   425: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   428: aload           8
        //   430: iconst_1       
        //   431: anewarray       Ljava/lang/Object;
        //   434: dup_x1         
        //   435: swap           
        //   436: iconst_0       
        //   437: swap           
        //   438: aastore        
        //   439: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   442: astore          9
        //   444: aload           9
        //   446: ifnonnull       454
        //   449: return         
        //   450: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   453: athrow         
        //   454: aload_1        
        //   455: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //   458: getstatic       org/bukkit/event/block/Action.RIGHT_CLICK_BLOCK:Lorg/bukkit/event/block/Action;
        //   461: aload           6
        //   463: ifnonnull       593
        //   466: if_acmpne       574
        //   469: goto            476
        //   472: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: aload_1        
        //   477: aload           6
        //   479: ifnonnull       575
        //   482: goto            489
        //   485: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   488: athrow         
        //   489: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getItem:()Lorg/bukkit/inventory/ItemStack;
        //   492: ifnull          574
        //   495: goto            502
        //   498: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   501: athrow         
        //   502: aload_1        
        //   503: aload           6
        //   505: ifnonnull       575
        //   508: goto            515
        //   511: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   514: athrow         
        //   515: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getItem:()Lorg/bukkit/inventory/ItemStack;
        //   518: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   521: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   524: getstatic       me/frep/vulcan/spigot/Vulcan_Q2.b:[Ljava/lang/String;
        //   527: iconst_0       
        //   528: aaload         
        //   529: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   532: ifeq            574
        //   535: goto            542
        //   538: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   541: athrow         
        //   542: aload           9
        //   544: iconst_0       
        //   545: anewarray       Ljava/lang/Object;
        //   548: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   551: iconst_0       
        //   552: iconst_1       
        //   553: anewarray       Ljava/lang/Object;
        //   556: dup_x1         
        //   557: swap           
        //   558: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   561: iconst_0       
        //   562: swap           
        //   563: aastore        
        //   564: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pe:([Ljava/lang/Object;)V
        //   567: goto            574
        //   570: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   573: athrow         
        //   574: aload_1        
        //   575: aload           6
        //   577: ifnonnull       597
        //   580: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //   583: getstatic       org/bukkit/event/block/Action.RIGHT_CLICK_BLOCK:Lorg/bukkit/event/block/Action;
        //   586: goto            593
        //   589: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   592: athrow         
        //   593: if_acmpne       907
        //   596: aload_1        
        //   597: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getItem:()Lorg/bukkit/inventory/ItemStack;
        //   600: aload           6
        //   602: ifnonnull       638
        //   605: ifnull          907
        //   608: goto            615
        //   611: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   614: athrow         
        //   615: aload_1        
        //   616: aload           6
        //   618: ifnonnull       663
        //   621: goto            628
        //   624: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   627: athrow         
        //   628: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getItem:()Lorg/bukkit/inventory/ItemStack;
        //   631: goto            638
        //   634: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   637: athrow         
        //   638: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   641: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   644: getstatic       me/frep/vulcan/spigot/Vulcan_Q2.b:[Ljava/lang/String;
        //   647: iconst_2       
        //   648: aaload         
        //   649: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   652: ifeq            907
        //   655: aload_1        
        //   656: goto            663
        //   659: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   662: athrow         
        //   663: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   666: aload           6
        //   668: ifnonnull       692
        //   671: ifnull          907
        //   674: goto            681
        //   677: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   680: athrow         
        //   681: aload_1        
        //   682: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   685: goto            692
        //   688: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   691: athrow         
        //   692: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   697: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   700: aload           6
        //   702: ifnonnull       731
        //   705: ifne            907
        //   708: goto            715
        //   711: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   714: athrow         
        //   715: aload_1        
        //   716: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   719: invokeinterface org/bukkit/block/Block.getX:()I
        //   724: goto            731
        //   727: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   730: athrow         
        //   731: i2d            
        //   732: dstore          10
        //   734: aload_1        
        //   735: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   738: invokeinterface org/bukkit/block/Block.getY:()I
        //   743: i2d            
        //   744: dstore          12
        //   746: aload_1        
        //   747: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   750: invokeinterface org/bukkit/block/Block.getZ:()I
        //   755: i2d            
        //   756: dstore          14
        //   758: aload           8
        //   760: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   765: invokevirtual   org/bukkit/Location.getX:()D
        //   768: dstore          16
        //   770: aload           8
        //   772: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   777: invokevirtual   org/bukkit/Location.getY:()D
        //   780: dstore          18
        //   782: aload           8
        //   784: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   789: invokevirtual   org/bukkit/Location.getZ:()D
        //   792: dstore          20
        //   794: dload           10
        //   796: dload           16
        //   798: dsub           
        //   799: invokestatic    java/lang/Math.abs:(D)D
        //   802: dload           12
        //   804: dload           18
        //   806: dsub           
        //   807: invokestatic    java/lang/Math.abs:(D)D
        //   810: dload           14
        //   812: dload           20
        //   814: dsub           
        //   815: invokestatic    java/lang/Math.abs:(D)D
        //   818: iconst_3       
        //   819: anewarray       Ljava/lang/Object;
        //   822: dup_x2         
        //   823: dup_x2         
        //   824: pop            
        //   825: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   828: iconst_2       
        //   829: swap           
        //   830: aastore        
        //   831: dup_x2         
        //   832: dup_x2         
        //   833: pop            
        //   834: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   837: iconst_1       
        //   838: swap           
        //   839: aastore        
        //   840: dup_x2         
        //   841: dup_x2         
        //   842: pop            
        //   843: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   846: iconst_0       
        //   847: swap           
        //   848: aastore        
        //   849: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan__:([Ljava/lang/Object;)D
        //   852: dstore          22
        //   854: aload           6
        //   856: ifnonnull       923
        //   859: dload           22
        //   861: ldc2_w          2.25
        //   864: dcmpg          
        //   865: ifge            907
        //   868: goto            875
        //   871: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   874: athrow         
        //   875: aload           9
        //   877: iconst_0       
        //   878: anewarray       Ljava/lang/Object;
        //   881: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   884: iconst_0       
        //   885: iconst_1       
        //   886: anewarray       Ljava/lang/Object;
        //   889: dup_x1         
        //   890: swap           
        //   891: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   894: iconst_0       
        //   895: swap           
        //   896: aastore        
        //   897: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pJ:([Ljava/lang/Object;)V
        //   900: goto            907
        //   903: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   906: athrow         
        //   907: aload           9
        //   909: iconst_0       
        //   910: anewarray       Ljava/lang/Object;
        //   913: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   916: iconst_0       
        //   917: anewarray       Ljava/lang/Object;
        //   920: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dj:([Ljava/lang/Object;)V
        //   923: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   926: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_C:()Lme/frep/vulcan/spigot/Vulcan_s3;
        //   929: aload           9
        //   931: new             Lme/frep/vulcan/spigot/Vulcan_QF;
        //   934: dup            
        //   935: getstatic       me/frep/vulcan/spigot/Vulcan_O.RECEIVE:Lme/frep/vulcan/spigot/Vulcan_O;
        //   938: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   941: dup            
        //   942: aload_1        
        //   943: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   946: bipush          96
        //   948: invokespecial   me/frep/vulcan/spigot/Vulcan_QF.<init>:(Lme/frep/vulcan/spigot/Vulcan_O;Lio/github/repooper/packetevents/packetwrappers/NMSPacket;B)V
        //   951: lload           4
        //   953: iconst_3       
        //   954: anewarray       Ljava/lang/Object;
        //   957: dup_x2         
        //   958: dup_x2         
        //   959: pop            
        //   960: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   963: iconst_2       
        //   964: swap           
        //   965: aastore        
        //   966: dup_x1         
        //   967: swap           
        //   968: iconst_1       
        //   969: swap           
        //   970: aastore        
        //   971: dup_x1         
        //   972: swap           
        //   973: iconst_0       
        //   974: swap           
        //   975: aastore        
        //   976: invokevirtual   me/frep/vulcan/spigot/Vulcan_s3.Vulcan_Z:([Ljava/lang/Object;)V
        //   979: aload           6
        //   981: ifnull          997
        //   984: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   987: istore          7
        //   989: iinc            7, 1
        //   992: iload           7
        //   994: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   997: return         
        //    StackMapTable: 00 51 FF 00 28 00 05 07 00 02 07 01 53 04 04 07 00 29 00 01 07 00 19 03 48 07 00 19 43 07 01 53 4B 07 00 19 03 43 07 00 19 43 07 01 53 4D 07 00 19 03 48 07 00 19 43 07 01 53 57 07 00 19 03 34 40 07 01 53 4D 07 00 19 03 4E 07 00 19 FF 00 03 00 05 07 00 02 07 01 53 04 04 07 00 29 00 02 07 01 59 07 01 59 45 07 00 19 03 48 07 00 19 43 07 01 53 59 07 00 19 03 FF 00 28 00 08 07 00 02 07 01 53 04 04 07 00 29 00 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48 F8 00 19 40 07 01 53 4D 07 00 19 FF 00 03 00 05 07 00 02 07 01 53 04 04 07 00 29 00 02 07 01 59 07 01 59 4B 07 00 19 43 07 01 53 4B 07 00 19 03 43 07 00 19 43 07 01 53 FF 00 20 00 08 07 00 02 07 01 53 04 04 07 00 29 00 07 00 34 07 00 48 00 01 07 00 19 03 51 07 00 19 03 48 07 00 19 43 07 01 53 48 07 00 19 03 48 07 00 19 43 07 01 53 56 07 00 19 03 5B 07 00 19 03 40 07 01 53 4D 07 00 19 FF 00 03 00 08 07 00 02 07 01 53 04 04 07 00 29 00 07 00 34 07 00 48 00 02 07 01 59 07 01 59 43 07 01 53 4D 07 00 19 03 48 07 00 19 43 07 01 53 45 07 00 19 43 07 01 31 54 07 00 19 43 07 01 53 4D 07 00 19 03 46 07 00 19 43 07 00 8F 52 07 00 19 03 4B 07 00 19 43 01 FF 00 8B 00 0F 07 00 02 07 01 53 04 04 07 00 29 00 07 00 34 07 00 48 03 03 03 03 03 03 03 00 01 07 00 19 03 5B 07 00 19 FF 00 03 00 08 07 00 02 07 01 53 04 04 07 00 29 00 07 00 34 07 00 48 00 00 0F F8 00 37 11
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  22     37     40     44     Ljava/lang/RuntimeException;
        //  28     50     53     57     Ljava/lang/RuntimeException;
        //  44     66     69     73     Ljava/lang/RuntimeException;
        //  57     74     77     81     Ljava/lang/RuntimeException;
        //  81     92     95     99     Ljava/lang/RuntimeException;
        //  86     105    108    112    Ljava/lang/RuntimeException;
        //  99     133    136    140    Ljava/lang/RuntimeException;
        //  194    205    208    212    Ljava/lang/RuntimeException;
        //  199    224    227    231    Ljava/lang/RuntimeException;
        //  212    234    237    241    Ljava/lang/RuntimeException;
        //  231    247    250    254    Ljava/lang/RuntimeException;
        //  241    277    280    284    Ljava/lang/RuntimeException;
        //  312    322    325    329    Ljava/lang/RuntimeException;
        //  359    370    373    377    Ljava/lang/RuntimeException;
        //  377    386    389    393    Ljava/lang/RuntimeException;
        //  380    402    405    409    Ljava/lang/RuntimeException;
        //  393    410    413    417    Ljava/lang/RuntimeException;
        //  444    450    450    454    Ljava/lang/RuntimeException;
        //  454    469    472    476    Ljava/lang/RuntimeException;
        //  466    482    485    489    Ljava/lang/RuntimeException;
        //  476    495    498    502    Ljava/lang/RuntimeException;
        //  489    508    511    515    Ljava/lang/RuntimeException;
        //  502    535    538    542    Ljava/lang/RuntimeException;
        //  515    567    570    574    Ljava/lang/RuntimeException;
        //  575    586    589    593    Ljava/lang/RuntimeException;
        //  597    608    611    615    Ljava/lang/RuntimeException;
        //  605    621    624    628    Ljava/lang/RuntimeException;
        //  615    631    634    638    Ljava/lang/RuntimeException;
        //  638    656    659    663    Ljava/lang/RuntimeException;
        //  663    674    677    681    Ljava/lang/RuntimeException;
        //  671    685    688    692    Ljava/lang/RuntimeException;
        //  692    708    711    715    Ljava/lang/RuntimeException;
        //  705    724    727    731    Ljava/lang/RuntimeException;
        //  854    868    871    875    Ljava/lang/RuntimeException;
        //  859    900    903    907    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0044:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_b(final PlayerDeathEvent playerDeathEvent) {
        final long n = Vulcan_Q2.a ^ 0x57CB23EF936FL;
        final Player entity = playerDeathEvent.getEntity();
        final AbstractCheck[] vulcan_f = Vulcan_f();
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { entity });
        final AbstractCheck[] array = vulcan_f;
        Vulcan_eR vulcan_eR = null;
        Label_0059: {
            try {
                vulcan_eR = vulcan_x;
                if (array != null) {
                    break Label_0059;
                }
                if (vulcan_eR != null) {
                    break Label_0059;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return;
        }
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_DC(new Object[0]);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan__(final EntityDamageEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          7956098439791
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          87208767473900
        //    13: lxor           
        //    14: lstore          4
        //    16: pop2           
        //    17: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    20: astore          6
        //    22: aload_1        
        //    23: invokevirtual   org/bukkit/event/entity/EntityDamageEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //    26: instanceof      Lorg/bukkit/entity/Player;
        //    29: aload           6
        //    31: ifnonnull       67
        //    34: ifeq            70
        //    37: goto            44
        //    40: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    43: athrow         
        //    44: aload_1        
        //    45: aload           6
        //    47: ifnonnull       72
        //    50: goto            57
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: invokevirtual   org/bukkit/event/entity/EntityDamageEvent.isCancelled:()Z
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: ifeq            71
        //    70: return         
        //    71: aload_1        
        //    72: invokevirtual   org/bukkit/event/entity/EntityDamageEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //    75: checkcast       Lorg/bukkit/entity/Player;
        //    78: astore          7
        //    80: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    83: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //    86: aload           7
        //    88: iconst_1       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x1         
        //    93: swap           
        //    94: iconst_0       
        //    95: swap           
        //    96: aastore        
        //    97: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   100: astore          8
        //   102: aload           8
        //   104: aload           6
        //   106: ifnonnull       122
        //   109: ifnonnull       120
        //   112: goto            119
        //   115: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: return         
        //   120: aload           8
        //   122: aload           6
        //   124: ifnonnull       165
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   134: iconst_0       
        //   135: anewarray       Ljava/lang/Object;
        //   138: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //   141: ifeq            163
        //   144: goto            151
        //   147: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: iconst_1       
        //   153: invokevirtual   org/bukkit/event/entity/EntityDamageEvent.setCancelled:(Z)V
        //   156: goto            163
        //   159: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: aload           8
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   172: aload_1        
        //   173: invokevirtual   org/bukkit/event/entity/EntityDamageEvent.getCause:()Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;
        //   176: lload           4
        //   178: dup2_x1        
        //   179: pop2           
        //   180: iconst_2       
        //   181: anewarray       Ljava/lang/Object;
        //   184: dup_x1         
        //   185: swap           
        //   186: iconst_1       
        //   187: swap           
        //   188: aastore        
        //   189: dup_x2         
        //   190: dup_x2         
        //   191: pop            
        //   192: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   195: iconst_0       
        //   196: swap           
        //   197: aastore        
        //   198: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Sn:([Ljava/lang/Object;)V
        //   201: return         
        //    StackMapTable: 00 12 FF 00 28 00 05 07 00 02 07 01 C1 04 04 07 00 29 00 01 07 00 19 03 48 07 00 19 43 07 01 C1 45 07 00 19 43 01 02 00 40 07 01 C1 FF 00 2A 00 07 07 00 02 07 01 C1 04 04 07 00 29 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48 58 07 00 19 03 47 07 00 19 03 41 07 00 48
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  22     37     40     44     Ljava/lang/RuntimeException;
        //  34     50     53     57     Ljava/lang/RuntimeException;
        //  44     60     63     67     Ljava/lang/RuntimeException;
        //  102    112    115    119    Ljava/lang/RuntimeException;
        //  122    144    147    151    Ljava/lang/RuntimeException;
        //  127    156    159    163    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0044:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_p(final PlayerInteractEntityEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          50108159120195
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: aload_1        
        //    12: invokevirtual   org/bukkit/event/player/PlayerInteractEntityEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //    15: astore          5
        //    17: astore          4
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    22: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //    25: aload           5
        //    27: iconst_1       
        //    28: anewarray       Ljava/lang/Object;
        //    31: dup_x1         
        //    32: swap           
        //    33: iconst_0       
        //    34: swap           
        //    35: aastore        
        //    36: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //    39: astore          6
        //    41: aload           6
        //    43: ifnonnull       51
        //    46: return         
        //    47: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    50: athrow         
        //    51: getstatic       me/frep/vulcan/spigot/Vulcan_ee.Vulcan__:[I
        //    54: aload_1        
        //    55: invokevirtual   org/bukkit/event/player/PlayerInteractEntityEvent.getRightClicked:()Lorg/bukkit/entity/Entity;
        //    58: invokeinterface org/bukkit/entity/Entity.getType:()Lorg/bukkit/entity/EntityType;
        //    63: invokevirtual   org/bukkit/entity/EntityType.ordinal:()I
        //    66: iaload         
        //    67: tableswitch {
        //                2: 104
        //                3: 104
        //                4: 104
        //                5: 104
        //                6: 104
        //                7: 144
        //          default: 179
        //        }
        //   104: aload           6
        //   106: iconst_0       
        //   107: anewarray       Ljava/lang/Object;
        //   110: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   113: invokestatic    java/lang/System.currentTimeMillis:()J
        //   116: iconst_1       
        //   117: anewarray       Ljava/lang/Object;
        //   120: dup_x2         
        //   121: dup_x2         
        //   122: pop            
        //   123: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   126: iconst_0       
        //   127: swap           
        //   128: aastore        
        //   129: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan__:([Ljava/lang/Object;)V
        //   132: aload           4
        //   134: ifnull          179
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: aload           6
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   153: invokestatic    java/lang/System.currentTimeMillis:()J
        //   156: iconst_1       
        //   157: anewarray       Ljava/lang/Object;
        //   160: dup_x2         
        //   161: dup_x2         
        //   162: pop            
        //   163: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_q:([Ljava/lang/Object;)V
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: return         
        //    StackMapTable: 00 07 FF 00 2F 00 06 07 00 02 07 01 D0 04 07 00 29 07 00 34 07 00 48 00 01 07 00 19 03 34 63 07 00 19 03 5E 07 00 19 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  41     47     47     51     Ljava/lang/RuntimeException;
        //  51     137    140    144    Ljava/lang/RuntimeException;
        //  104    172    175    179    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0104:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_Y(final ProjectileLaunchEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          27837470745761
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          83645919034552
        //    13: lxor           
        //    14: lstore          4
        //    16: pop2           
        //    17: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    20: astore          6
        //    22: aload_1        
        //    23: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //    26: instanceof      Lorg/bukkit/entity/Arrow;
        //    29: aload           6
        //    31: ifnonnull       233
        //    34: ifeq            219
        //    37: goto            44
        //    40: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    43: athrow         
        //    44: aload_1        
        //    45: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //    48: checkcast       Lorg/bukkit/entity/Arrow;
        //    51: astore          7
        //    53: aload           7
        //    55: invokeinterface org/bukkit/entity/Arrow.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //    60: aload           6
        //    62: ifnonnull       89
        //    65: ifnull          214
        //    68: goto            75
        //    71: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: aload           7
        //    77: invokeinterface org/bukkit/entity/Arrow.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //    82: goto            89
        //    85: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: aload           6
        //    91: ifnonnull       121
        //    94: instanceof      Lorg/bukkit/entity/Player;
        //    97: ifeq            214
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: aload           7
        //   109: invokeinterface org/bukkit/entity/Arrow.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   114: goto            121
        //   117: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: checkcast       Lorg/bukkit/entity/Player;
        //   124: astore          8
        //   126: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   129: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   132: aload           8
        //   134: iconst_1       
        //   135: anewarray       Ljava/lang/Object;
        //   138: dup_x1         
        //   139: swap           
        //   140: iconst_0       
        //   141: swap           
        //   142: aastore        
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   146: astore          9
        //   148: aload           9
        //   150: ifnonnull       158
        //   153: return         
        //   154: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_C:()Lme/frep/vulcan/spigot/Vulcan_s3;
        //   164: aload           9
        //   166: new             Lme/frep/vulcan/spigot/Vulcan_QF;
        //   169: dup            
        //   170: getstatic       me/frep/vulcan/spigot/Vulcan_O.RECEIVE:Lme/frep/vulcan/spigot/Vulcan_O;
        //   173: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   176: dup            
        //   177: aload_1        
        //   178: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   181: bipush          98
        //   183: invokespecial   me/frep/vulcan/spigot/Vulcan_QF.<init>:(Lme/frep/vulcan/spigot/Vulcan_O;Lio/github/repooper/packetevents/packetwrappers/NMSPacket;B)V
        //   186: lload           4
        //   188: iconst_3       
        //   189: anewarray       Ljava/lang/Object;
        //   192: dup_x2         
        //   193: dup_x2         
        //   194: pop            
        //   195: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   198: iconst_2       
        //   199: swap           
        //   200: aastore        
        //   201: dup_x1         
        //   202: swap           
        //   203: iconst_1       
        //   204: swap           
        //   205: aastore        
        //   206: dup_x1         
        //   207: swap           
        //   208: iconst_0       
        //   209: swap           
        //   210: aastore        
        //   211: invokevirtual   me/frep/vulcan/spigot/Vulcan_s3.Vulcan_Z:([Ljava/lang/Object;)V
        //   214: aload           6
        //   216: ifnull          737
        //   219: aload_1        
        //   220: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //   223: instanceof      Lorg/bukkit/entity/Snowball;
        //   226: goto            233
        //   229: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   232: athrow         
        //   233: aload           6
        //   235: ifnonnull       405
        //   238: ifeq            391
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: aload_1        
        //   249: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //   252: checkcast       Lorg/bukkit/entity/Snowball;
        //   255: astore          7
        //   257: aload           7
        //   259: invokeinterface org/bukkit/entity/Snowball.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   264: aload           6
        //   266: ifnonnull       293
        //   269: ifnull          386
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: aload           7
        //   281: invokeinterface org/bukkit/entity/Snowball.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload           6
        //   295: ifnonnull       325
        //   298: instanceof      Lorg/bukkit/entity/Player;
        //   301: ifeq            386
        //   304: goto            311
        //   307: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   310: athrow         
        //   311: aload           7
        //   313: invokeinterface org/bukkit/entity/Snowball.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   324: athrow         
        //   325: checkcast       Lorg/bukkit/entity/Player;
        //   328: astore          8
        //   330: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   333: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   336: aload           8
        //   338: iconst_1       
        //   339: anewarray       Ljava/lang/Object;
        //   342: dup_x1         
        //   343: swap           
        //   344: iconst_0       
        //   345: swap           
        //   346: aastore        
        //   347: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   350: astore          9
        //   352: aload           9
        //   354: aload           6
        //   356: ifnonnull       372
        //   359: ifnonnull       370
        //   362: goto            369
        //   365: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   368: athrow         
        //   369: return         
        //   370: aload           9
        //   372: iconst_0       
        //   373: anewarray       Ljava/lang/Object;
        //   376: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   379: iconst_0       
        //   380: anewarray       Ljava/lang/Object;
        //   383: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dh:([Ljava/lang/Object;)V
        //   386: aload           6
        //   388: ifnull          737
        //   391: aload_1        
        //   392: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //   395: instanceof      Lorg/bukkit/entity/Egg;
        //   398: goto            405
        //   401: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   404: athrow         
        //   405: aload           6
        //   407: ifnonnull       589
        //   410: ifeq            563
        //   413: goto            420
        //   416: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   419: athrow         
        //   420: aload_1        
        //   421: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //   424: checkcast       Lorg/bukkit/entity/Egg;
        //   427: astore          7
        //   429: aload           7
        //   431: invokeinterface org/bukkit/entity/Egg.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   436: aload           6
        //   438: ifnonnull       465
        //   441: ifnull          558
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: aload           7
        //   453: invokeinterface org/bukkit/entity/Egg.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   458: goto            465
        //   461: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   464: athrow         
        //   465: aload           6
        //   467: ifnonnull       497
        //   470: instanceof      Lorg/bukkit/entity/Player;
        //   473: ifeq            558
        //   476: goto            483
        //   479: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   482: athrow         
        //   483: aload           7
        //   485: invokeinterface org/bukkit/entity/Egg.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   490: goto            497
        //   493: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   496: athrow         
        //   497: checkcast       Lorg/bukkit/entity/Player;
        //   500: astore          8
        //   502: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   505: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   508: aload           8
        //   510: iconst_1       
        //   511: anewarray       Ljava/lang/Object;
        //   514: dup_x1         
        //   515: swap           
        //   516: iconst_0       
        //   517: swap           
        //   518: aastore        
        //   519: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   522: astore          9
        //   524: aload           9
        //   526: aload           6
        //   528: ifnonnull       544
        //   531: ifnonnull       542
        //   534: goto            541
        //   537: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   540: athrow         
        //   541: return         
        //   542: aload           9
        //   544: iconst_0       
        //   545: anewarray       Ljava/lang/Object;
        //   548: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   551: iconst_0       
        //   552: anewarray       Ljava/lang/Object;
        //   555: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dh:([Ljava/lang/Object;)V
        //   558: aload           6
        //   560: ifnull          737
        //   563: aload_1        
        //   564: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //   567: aload           6
        //   569: ifnonnull       603
        //   572: goto            579
        //   575: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   578: athrow         
        //   579: instanceof      Lorg/bukkit/entity/ThrownExpBottle;
        //   582: goto            589
        //   585: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   588: athrow         
        //   589: ifeq            737
        //   592: aload_1        
        //   593: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //   596: goto            603
        //   599: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   602: athrow         
        //   603: checkcast       Lorg/bukkit/entity/ThrownExpBottle;
        //   606: astore          7
        //   608: aload           7
        //   610: invokeinterface org/bukkit/entity/ThrownExpBottle.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   615: aload           6
        //   617: ifnonnull       644
        //   620: ifnull          737
        //   623: goto            630
        //   626: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   629: athrow         
        //   630: aload           7
        //   632: invokeinterface org/bukkit/entity/ThrownExpBottle.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   637: goto            644
        //   640: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   643: athrow         
        //   644: aload           6
        //   646: ifnonnull       676
        //   649: instanceof      Lorg/bukkit/entity/Player;
        //   652: ifeq            737
        //   655: goto            662
        //   658: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   661: athrow         
        //   662: aload           7
        //   664: invokeinterface org/bukkit/entity/ThrownExpBottle.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   669: goto            676
        //   672: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   675: athrow         
        //   676: checkcast       Lorg/bukkit/entity/Player;
        //   679: astore          8
        //   681: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   684: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   687: aload           8
        //   689: iconst_1       
        //   690: anewarray       Ljava/lang/Object;
        //   693: dup_x1         
        //   694: swap           
        //   695: iconst_0       
        //   696: swap           
        //   697: aastore        
        //   698: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   701: astore          9
        //   703: aload           9
        //   705: aload           6
        //   707: ifnonnull       723
        //   710: ifnonnull       721
        //   713: goto            720
        //   716: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   719: athrow         
        //   720: return         
        //   721: aload           9
        //   723: iconst_0       
        //   724: anewarray       Ljava/lang/Object;
        //   727: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   730: iconst_0       
        //   731: anewarray       Ljava/lang/Object;
        //   734: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dh:([Ljava/lang/Object;)V
        //   737: return         
        //    StackMapTable: 00 45 FF 00 28 00 05 07 00 02 07 01 EE 04 04 07 00 29 00 01 07 00 19 03 FF 00 1A 00 06 07 00 02 07 01 EE 04 04 07 00 29 07 01 F3 00 01 07 00 19 03 49 07 00 19 43 07 00 36 4D 07 00 19 03 49 07 00 19 43 07 00 36 FF 00 20 00 08 07 00 02 07 01 EE 04 04 07 00 29 07 01 F3 07 00 34 07 00 48 00 01 07 00 19 03 F9 00 37 FA 00 04 49 07 00 19 43 01 4A 07 00 19 03 FF 00 1A 00 06 07 00 02 07 01 EE 04 04 07 00 29 07 01 F6 00 01 07 00 19 03 49 07 00 19 43 07 00 36 4D 07 00 19 03 49 07 00 19 43 07 00 36 FF 00 27 00 08 07 00 02 07 01 EE 04 04 07 00 29 07 01 F6 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48 F9 00 0D FA 00 04 49 07 00 19 43 01 4A 07 00 19 03 FF 00 1A 00 06 07 00 02 07 01 EE 04 04 07 00 29 07 01 FC 00 01 07 00 19 03 49 07 00 19 43 07 00 36 4D 07 00 19 03 49 07 00 19 43 07 00 36 FF 00 27 00 08 07 00 02 07 01 EE 04 04 07 00 29 07 01 FC 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48 F9 00 0D FA 00 04 4B 07 00 19 43 07 01 FF 45 07 00 19 43 01 49 07 00 19 43 07 01 FF FF 00 16 00 06 07 00 02 07 01 EE 04 04 07 00 29 07 02 01 00 01 07 00 19 03 49 07 00 19 43 07 00 36 4D 07 00 19 03 49 07 00 19 43 07 00 36 FF 00 27 00 08 07 00 02 07 01 EE 04 04 07 00 29 07 02 01 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48 F8 00 0D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  22     37     40     44     Ljava/lang/RuntimeException;
        //  53     68     71     75     Ljava/lang/RuntimeException;
        //  65     82     85     89     Ljava/lang/RuntimeException;
        //  89     100    103    107    Ljava/lang/RuntimeException;
        //  94     114    117    121    Ljava/lang/RuntimeException;
        //  148    154    154    158    Ljava/lang/RuntimeException;
        //  214    226    229    233    Ljava/lang/RuntimeException;
        //  233    241    244    248    Ljava/lang/RuntimeException;
        //  257    272    275    279    Ljava/lang/RuntimeException;
        //  269    286    289    293    Ljava/lang/RuntimeException;
        //  293    304    307    311    Ljava/lang/RuntimeException;
        //  298    318    321    325    Ljava/lang/RuntimeException;
        //  352    362    365    369    Ljava/lang/RuntimeException;
        //  386    398    401    405    Ljava/lang/RuntimeException;
        //  405    413    416    420    Ljava/lang/RuntimeException;
        //  429    444    447    451    Ljava/lang/RuntimeException;
        //  441    458    461    465    Ljava/lang/RuntimeException;
        //  465    476    479    483    Ljava/lang/RuntimeException;
        //  470    490    493    497    Ljava/lang/RuntimeException;
        //  524    534    537    541    Ljava/lang/RuntimeException;
        //  558    572    575    579    Ljava/lang/RuntimeException;
        //  563    582    585    589    Ljava/lang/RuntimeException;
        //  589    596    599    603    Ljava/lang/RuntimeException;
        //  608    623    626    630    Ljava/lang/RuntimeException;
        //  620    637    640    644    Ljava/lang/RuntimeException;
        //  644    655    658    662    Ljava/lang/RuntimeException;
        //  649    669    672    676    Ljava/lang/RuntimeException;
        //  703    713    716    720    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0563:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void Vulcan_E(final PlayerTeleportEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          99396339012169
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          113150966787365
        //    13: lxor           
        //    14: lstore          4
        //    16: pop2           
        //    17: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    20: aload_1        
        //    21: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //    24: astore          7
        //    26: astore          6
        //    28: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    31: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //    34: aload           7
        //    36: iconst_1       
        //    37: anewarray       Ljava/lang/Object;
        //    40: dup_x1         
        //    41: swap           
        //    42: iconst_0       
        //    43: swap           
        //    44: aastore        
        //    45: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //    48: astore          8
        //    50: aload           8
        //    52: ifnonnull       60
        //    55: return         
        //    56: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    59: athrow         
        //    60: aload_1        
        //    61: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getCause:()Lorg/bukkit/event/player/PlayerTeleportEvent$TeleportCause;
        //    64: getstatic       org/bukkit/event/player/PlayerTeleportEvent$TeleportCause.ENDER_PEARL:Lorg/bukkit/event/player/PlayerTeleportEvent$TeleportCause;
        //    67: if_acmpne       124
        //    70: aload           8
        //    72: iconst_0       
        //    73: anewarray       Ljava/lang/Object;
        //    76: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    79: iconst_0       
        //    80: anewarray       Ljava/lang/Object;
        //    83: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dp:([Ljava/lang/Object;)V
        //    86: aload           8
        //    88: iconst_0       
        //    89: anewarray       Ljava/lang/Object;
        //    92: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    95: iconst_0       
        //    96: anewarray       Ljava/lang/Object;
        //    99: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //   102: ifne            119
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: goto            124
        //   115: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: aload_1        
        //   120: iconst_1       
        //   121: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.setCancelled:(Z)V
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   131: ifeq            186
        //   134: aload_1        
        //   135: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getCause:()Lorg/bukkit/event/player/PlayerTeleportEvent$TeleportCause;
        //   138: getstatic       org/bukkit/event/player/PlayerTeleportEvent$TeleportCause.CHORUS_FRUIT:Lorg/bukkit/event/player/PlayerTeleportEvent$TeleportCause;
        //   141: aload           6
        //   143: ifnonnull       193
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: if_acmpne       186
        //   156: goto            163
        //   159: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: aload           8
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_D9:([Ljava/lang/Object;)V
        //   179: goto            186
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   185: athrow         
        //   186: aload_1        
        //   187: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getCause:()Lorg/bukkit/event/player/PlayerTeleportEvent$TeleportCause;
        //   190: getstatic       org/bukkit/event/player/PlayerTeleportEvent$TeleportCause.UNKNOWN:Lorg/bukkit/event/player/PlayerTeleportEvent$TeleportCause;
        //   193: aload           6
        //   195: ifnonnull       222
        //   198: if_acmpeq       248
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: aload_1        
        //   209: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getCause:()Lorg/bukkit/event/player/PlayerTeleportEvent$TeleportCause;
        //   212: getstatic       org/bukkit/event/player/PlayerTeleportEvent$TeleportCause.ENDER_PEARL:Lorg/bukkit/event/player/PlayerTeleportEvent$TeleportCause;
        //   215: goto            222
        //   218: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: if_acmpeq       248
        //   225: aload           8
        //   227: iconst_0       
        //   228: anewarray       Ljava/lang/Object;
        //   231: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   234: iconst_0       
        //   235: anewarray       Ljava/lang/Object;
        //   238: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DL:([Ljava/lang/Object;)V
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: iconst_0       
        //   249: anewarray       Ljava/lang/Object;
        //   252: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   255: aload           6
        //   257: ifnonnull       287
        //   260: ifeq            479
        //   263: goto            270
        //   266: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: aload_1        
        //   271: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getTo:()Lorg/bukkit/Location;
        //   274: invokevirtual   org/bukkit/Location.getX:()D
        //   277: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   280: goto            287
        //   283: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   286: athrow         
        //   287: istore          9
        //   289: aload_1        
        //   290: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getTo:()Lorg/bukkit/Location;
        //   293: invokevirtual   org/bukkit/Location.getY:()D
        //   296: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   299: istore          10
        //   301: aload_1        
        //   302: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getTo:()Lorg/bukkit/Location;
        //   305: invokevirtual   org/bukkit/Location.getZ:()D
        //   308: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   311: istore          11
        //   313: aload_1        
        //   314: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getTo:()Lorg/bukkit/Location;
        //   317: invokevirtual   org/bukkit/Location.getWorld:()Lorg/bukkit/World;
        //   320: aload           6
        //   322: ifnonnull       349
        //   325: ifnull          479
        //   328: goto            335
        //   331: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   334: athrow         
        //   335: aload_1        
        //   336: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getTo:()Lorg/bukkit/Location;
        //   339: invokevirtual   org/bukkit/Location.getWorld:()Lorg/bukkit/World;
        //   342: goto            349
        //   345: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   348: athrow         
        //   349: iload           9
        //   351: iconst_4       
        //   352: ishr           
        //   353: iload           11
        //   355: iconst_4       
        //   356: ishr           
        //   357: aload           6
        //   359: ifnonnull       395
        //   362: invokeinterface org/bukkit/World.isChunkLoaded:(II)Z
        //   367: ifeq            479
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: aload_1        
        //   378: invokevirtual   org/bukkit/event/player/PlayerTeleportEvent.getTo:()Lorg/bukkit/Location;
        //   381: invokevirtual   org/bukkit/Location.getWorld:()Lorg/bukkit/World;
        //   384: iload           9
        //   386: iload           10
        //   388: goto            395
        //   391: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   394: athrow         
        //   395: iload           11
        //   397: lload           4
        //   399: iconst_1       
        //   400: bipush          6
        //   402: anewarray       Ljava/lang/Object;
        //   405: dup_x1         
        //   406: swap           
        //   407: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   410: iconst_5       
        //   411: swap           
        //   412: aastore        
        //   413: dup_x2         
        //   414: dup_x2         
        //   415: pop            
        //   416: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   419: iconst_4       
        //   420: swap           
        //   421: aastore        
        //   422: dup_x1         
        //   423: swap           
        //   424: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   427: iconst_3       
        //   428: swap           
        //   429: aastore        
        //   430: dup_x1         
        //   431: swap           
        //   432: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   435: iconst_2       
        //   436: swap           
        //   437: aastore        
        //   438: dup_x1         
        //   439: swap           
        //   440: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   443: iconst_1       
        //   444: swap           
        //   445: aastore        
        //   446: dup_x1         
        //   447: swap           
        //   448: iconst_0       
        //   449: swap           
        //   450: aastore        
        //   451: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_s:([Ljava/lang/Object;)Ljava/util/List;
        //   454: astore          12
        //   456: aload           8
        //   458: iconst_0       
        //   459: anewarray       Ljava/lang/Object;
        //   462: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   465: aload           12
        //   467: iconst_1       
        //   468: anewarray       Ljava/lang/Object;
        //   471: dup_x1         
        //   472: swap           
        //   473: iconst_0       
        //   474: swap           
        //   475: aastore        
        //   476: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zs:([Ljava/lang/Object;)V
        //   479: return         
        //    StackMapTable: 00 21 FF 00 38 00 07 07 00 02 07 02 0C 04 04 07 00 29 07 00 34 07 00 48 00 01 07 00 19 03 6F 07 00 19 03 42 07 00 19 03 04 58 07 00 19 FF 00 03 00 07 07 00 02 07 02 0C 04 04 07 00 29 07 00 34 07 00 48 00 02 07 02 12 07 02 12 45 07 00 19 03 52 07 00 19 03 FF 00 06 00 07 07 00 02 07 02 0C 04 04 07 00 29 07 00 34 07 00 48 00 02 07 02 12 07 02 12 4A 07 00 19 03 49 07 00 19 FF 00 03 00 07 07 00 02 07 02 0C 04 04 07 00 29 07 00 34 07 00 48 00 02 07 02 12 07 02 12 55 07 00 19 03 51 07 00 19 03 4C 07 00 19 43 01 FF 00 2B 00 0A 07 00 02 07 02 0C 04 04 07 00 29 07 00 34 07 00 48 01 01 01 00 01 07 00 19 03 49 07 00 19 43 07 02 3D 57 07 00 19 03 4D 07 00 19 FF 00 03 00 0A 07 00 02 07 02 0C 04 04 07 00 29 07 00 34 07 00 48 01 01 01 00 03 07 02 3D 01 01 F8 00 53
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  50     56     56     60     Ljava/lang/RuntimeException;
        //  60     105    108    112    Ljava/lang/RuntimeException;
        //  70     115    115    119    Ljava/lang/RuntimeException;
        //  124    146    149    153    Ljava/lang/RuntimeException;
        //  134    156    159    163    Ljava/lang/RuntimeException;
        //  153    179    182    186    Ljava/lang/RuntimeException;
        //  193    201    204    208    Ljava/lang/RuntimeException;
        //  198    215    218    222    Ljava/lang/RuntimeException;
        //  222    241    244    248    Ljava/lang/RuntimeException;
        //  248    263    266    270    Ljava/lang/RuntimeException;
        //  260    280    283    287    Ljava/lang/RuntimeException;
        //  313    328    331    335    Ljava/lang/RuntimeException;
        //  325    342    345    349    Ljava/lang/RuntimeException;
        //  349    370    373    377    Ljava/lang/RuntimeException;
        //  362    388    391    395    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0153:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_i(final PlayerChangedWorldEvent playerChangedWorldEvent) {
        final long n = Vulcan_Q2.a ^ 0x5D1A65DCFCA7L;
        final AbstractCheck[] vulcan_f = Vulcan_f();
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { playerChangedWorldEvent.getPlayer() });
        final AbstractCheck[] array = vulcan_f;
        Vulcan_eR vulcan_eR = null;
        Label_0059: {
            try {
                vulcan_eR = vulcan_x;
                if (array != null) {
                    break Label_0059;
                }
                if (vulcan_eR != null) {
                    break Label_0059;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return;
        }
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_Z(final PlayerFishEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          95023004630355
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: astore          4
        //    13: aload_1        
        //    14: invokevirtual   org/bukkit/event/player/PlayerFishEvent.getCaught:()Lorg/bukkit/entity/Entity;
        //    17: instanceof      Lorg/bukkit/entity/Player;
        //    20: aload           4
        //    22: ifnonnull       131
        //    25: ifeq            105
        //    28: goto            35
        //    31: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    34: athrow         
        //    35: aload_1        
        //    36: invokevirtual   org/bukkit/event/player/PlayerFishEvent.getCaught:()Lorg/bukkit/entity/Entity;
        //    39: checkcast       Lorg/bukkit/entity/Player;
        //    42: astore          5
        //    44: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    47: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //    50: aload           5
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x1         
        //    57: swap           
        //    58: iconst_0       
        //    59: swap           
        //    60: aastore        
        //    61: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //    64: astore          6
        //    66: aload           6
        //    68: aload           4
        //    70: ifnonnull       86
        //    73: ifnonnull       84
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: return         
        //    84: aload           6
        //    86: iconst_0       
        //    87: anewarray       Ljava/lang/Object;
        //    90: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    93: iconst_0       
        //    94: anewarray       Ljava/lang/Object;
        //    97: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_U:([Ljava/lang/Object;)V
        //   100: aload           4
        //   102: ifnull          181
        //   105: aload_1        
        //   106: aload           4
        //   108: ifnonnull       182
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: invokevirtual   org/bukkit/event/player/PlayerFishEvent.getCaught:()Lorg/bukkit/entity/Entity;
        //   121: instanceof      Lorg/bukkit/entity/Boat;
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: ifeq            181
        //   134: aload_1        
        //   135: invokevirtual   org/bukkit/event/player/PlayerFishEvent.getCaught:()Lorg/bukkit/entity/Entity;
        //   138: checkcast       Lorg/bukkit/entity/Boat;
        //   141: astore          5
        //   143: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_h:()Ljava/util/Map;
        //   149: aload           5
        //   151: invokeinterface org/bukkit/entity/Boat.getEntityId:()I
        //   156: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   159: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   172: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   175: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   180: pop            
        //   181: aload_1        
        //   182: invokevirtual   org/bukkit/event/player/PlayerFishEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   185: astore          5
        //   187: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   193: aload           5
        //   195: iconst_1       
        //   196: anewarray       Ljava/lang/Object;
        //   199: dup_x1         
        //   200: swap           
        //   201: iconst_0       
        //   202: swap           
        //   203: aastore        
        //   204: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   207: astore          6
        //   209: aload           6
        //   211: aload           4
        //   213: ifnonnull       229
        //   216: ifnonnull       227
        //   219: goto            226
        //   222: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: return         
        //   227: aload           6
        //   229: iconst_0       
        //   230: anewarray       Ljava/lang/Object;
        //   233: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   236: iconst_0       
        //   237: anewarray       Ljava/lang/Object;
        //   240: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Do:([Ljava/lang/Object;)V
        //   243: return         
        //    StackMapTable: 00 11 FF 00 1F 00 04 07 00 02 07 02 55 04 07 00 29 00 01 07 00 19 03 FF 00 2B 00 06 07 00 02 07 02 55 04 07 00 29 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48 F9 00 12 48 07 00 19 43 07 02 55 48 07 00 19 43 01 31 40 07 02 55 FF 00 27 00 06 07 00 02 07 02 55 04 07 00 29 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  13     28     31     35     Ljava/lang/RuntimeException;
        //  66     76     79     83     Ljava/lang/RuntimeException;
        //  86     111    114    118    Ljava/lang/RuntimeException;
        //  105    124    127    131    Ljava/lang/RuntimeException;
        //  209    219    222    226    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0105:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_K(final EntityDamageByEntityEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          101255917628929
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          116999591271944
        //    13: lxor           
        //    14: lstore          4
        //    16: pop2           
        //    17: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    20: astore          6
        //    22: aload_1        
        //    23: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //    26: instanceof      Lorg/bukkit/entity/Player;
        //    29: aload           6
        //    31: ifnonnull       188
        //    34: ifeq            181
        //    37: goto            44
        //    40: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    43: athrow         
        //    44: aload_1        
        //    45: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //    48: checkcast       Lorg/bukkit/entity/Player;
        //    51: astore          7
        //    53: aload           7
        //    55: getstatic       me/frep/vulcan/spigot/Vulcan_Q2.b:[Ljava/lang/String;
        //    58: iconst_4       
        //    59: aaload         
        //    60: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //    65: aload           6
        //    67: ifnonnull       100
        //    70: ifne            103
        //    73: goto            80
        //    76: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: aload           7
        //    82: getstatic       me/frep/vulcan/spigot/Vulcan_Q2.b:[Ljava/lang/String;
        //    85: bipush          10
        //    87: aaload         
        //    88: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //    93: goto            100
        //    96: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: ifeq            104
        //   103: return         
        //   104: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   107: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   110: aload           7
        //   112: iconst_1       
        //   113: anewarray       Ljava/lang/Object;
        //   116: dup_x1         
        //   117: swap           
        //   118: iconst_0       
        //   119: swap           
        //   120: aastore        
        //   121: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   124: astore          8
        //   126: aload           8
        //   128: ifnonnull       136
        //   131: return         
        //   132: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: aload_1        
        //   137: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getDamager:()Lorg/bukkit/entity/Entity;
        //   140: invokeinterface org/bukkit/entity/Entity.getType:()Lorg/bukkit/entity/EntityType;
        //   145: astore          9
        //   147: aload           8
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   156: lload           4
        //   158: aload           9
        //   160: iconst_2       
        //   161: anewarray       Ljava/lang/Object;
        //   164: dup_x1         
        //   165: swap           
        //   166: iconst_1       
        //   167: swap           
        //   168: aastore        
        //   169: dup_x2         
        //   170: dup_x2         
        //   171: pop            
        //   172: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   175: iconst_0       
        //   176: swap           
        //   177: aastore        
        //   178: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_nV:([Ljava/lang/Object;)V
        //   181: aload_1        
        //   182: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //   185: instanceof      Lorg/bukkit/entity/Player;
        //   188: aload           6
        //   190: ifnonnull       447
        //   193: ifeq            440
        //   196: goto            203
        //   199: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   202: athrow         
        //   203: aload_1        
        //   204: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getDamager:()Lorg/bukkit/entity/Entity;
        //   207: instanceof      Lorg/bukkit/entity/Arrow;
        //   210: aload           6
        //   212: ifnonnull       447
        //   215: goto            222
        //   218: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: ifeq            440
        //   225: goto            232
        //   228: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   231: athrow         
        //   232: aload_1        
        //   233: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getDamager:()Lorg/bukkit/entity/Entity;
        //   236: checkcast       Lorg/bukkit/entity/Arrow;
        //   239: astore          7
        //   241: aload_1        
        //   242: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //   245: checkcast       Lorg/bukkit/entity/Player;
        //   248: astore          8
        //   250: aload           7
        //   252: aload           6
        //   254: ifnonnull       444
        //   257: invokeinterface org/bukkit/entity/Arrow.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   262: ifnull          440
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: aload           7
        //   274: invokeinterface org/bukkit/entity/Arrow.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   279: instanceof      Lorg/bukkit/entity/Player;
        //   282: aload           6
        //   284: ifnonnull       447
        //   287: goto            294
        //   290: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: ifeq            440
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: aload           7
        //   306: invokeinterface org/bukkit/entity/Arrow.getShooter:()Lorg/bukkit/projectiles/ProjectileSource;
        //   311: checkcast       Lorg/bukkit/entity/Player;
        //   314: astore          9
        //   316: aload           8
        //   318: invokeinterface org/bukkit/entity/Player.getEntityId:()I
        //   323: aload           6
        //   325: ifnonnull       447
        //   328: aload           9
        //   330: invokeinterface org/bukkit/entity/Player.getEntityId:()I
        //   335: if_icmpne       440
        //   338: goto            345
        //   341: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   344: athrow         
        //   345: aload           7
        //   347: invokeinterface org/bukkit/entity/Arrow.getKnockbackStrength:()I
        //   352: aload           6
        //   354: ifnonnull       447
        //   357: goto            364
        //   360: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   363: athrow         
        //   364: iconst_2       
        //   365: if_icmplt       440
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   374: athrow         
        //   375: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   378: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   381: aload           8
        //   383: iconst_1       
        //   384: anewarray       Ljava/lang/Object;
        //   387: dup_x1         
        //   388: swap           
        //   389: iconst_0       
        //   390: swap           
        //   391: aastore        
        //   392: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   395: astore          10
        //   397: aload           10
        //   399: aload           6
        //   401: ifnonnull       417
        //   404: ifnonnull       415
        //   407: goto            414
        //   410: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   413: athrow         
        //   414: return         
        //   415: aload           10
        //   417: iconst_0       
        //   418: anewarray       Ljava/lang/Object;
        //   421: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   424: iconst_0       
        //   425: iconst_1       
        //   426: anewarray       Ljava/lang/Object;
        //   429: dup_x1         
        //   430: swap           
        //   431: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   434: iconst_0       
        //   435: swap           
        //   436: aastore        
        //   437: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pF:([Ljava/lang/Object;)V
        //   440: aload_1        
        //   441: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //   444: instanceof      Lorg/bukkit/entity/Player;
        //   447: aload           6
        //   449: ifnonnull       476
        //   452: ifeq            517
        //   455: goto            462
        //   458: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   461: athrow         
        //   462: aload_1        
        //   463: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getDamager:()Lorg/bukkit/entity/Entity;
        //   466: instanceof      Lorg/bukkit/entity/Player;
        //   469: goto            476
        //   472: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: aload           6
        //   478: ifnonnull       514
        //   481: ifeq            517
        //   484: goto            491
        //   487: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   490: athrow         
        //   491: aload_1        
        //   492: aload           6
        //   494: ifnonnull       519
        //   497: goto            504
        //   500: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   503: athrow         
        //   504: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.isCancelled:()Z
        //   507: goto            514
        //   510: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   513: athrow         
        //   514: ifeq            518
        //   517: return         
        //   518: aload_1        
        //   519: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getDamager:()Lorg/bukkit/entity/Entity;
        //   522: checkcast       Lorg/bukkit/entity/Player;
        //   525: astore          7
        //   527: aload_1        
        //   528: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //   531: checkcast       Lorg/bukkit/entity/Player;
        //   534: astore          8
        //   536: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   539: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   542: aload           7
        //   544: iconst_1       
        //   545: anewarray       Ljava/lang/Object;
        //   548: dup_x1         
        //   549: swap           
        //   550: iconst_0       
        //   551: swap           
        //   552: aastore        
        //   553: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   556: astore          9
        //   558: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   561: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   564: aload           8
        //   566: iconst_1       
        //   567: anewarray       Ljava/lang/Object;
        //   570: dup_x1         
        //   571: swap           
        //   572: iconst_0       
        //   573: swap           
        //   574: aastore        
        //   575: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   578: astore          10
        //   580: aload           9
        //   582: aload           6
        //   584: ifnonnull       599
        //   587: ifnull          614
        //   590: goto            597
        //   593: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   596: athrow         
        //   597: aload           10
        //   599: aload           6
        //   601: ifnonnull       617
        //   604: ifnonnull       615
        //   607: goto            614
        //   610: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   613: athrow         
        //   614: return         
        //   615: aload           10
        //   617: iconst_0       
        //   618: anewarray       Ljava/lang/Object;
        //   621: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   624: iconst_0       
        //   625: anewarray       Ljava/lang/Object;
        //   628: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //   631: aload           6
        //   633: ifnonnull       669
        //   636: ifne            672
        //   639: goto            646
        //   642: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   645: athrow         
        //   646: aload           9
        //   648: iconst_0       
        //   649: anewarray       Ljava/lang/Object;
        //   652: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   655: iconst_0       
        //   656: anewarray       Ljava/lang/Object;
        //   659: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //   662: goto            669
        //   665: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   668: athrow         
        //   669: ifeq            684
        //   672: aload_1        
        //   673: iconst_1       
        //   674: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.setCancelled:(Z)V
        //   677: goto            684
        //   680: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   683: athrow         
        //   684: aload_1        
        //   685: invokevirtual   org/bukkit/event/entity/EntityDamageByEntityEvent.getCause:()Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;
        //   688: getstatic       org/bukkit/event/entity/EntityDamageEvent$DamageCause.ENTITY_ATTACK:Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;
        //   691: if_acmpne       733
        //   694: aload           9
        //   696: iconst_0       
        //   697: anewarray       Ljava/lang/Object;
        //   700: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   703: iconst_0       
        //   704: anewarray       Ljava/lang/Object;
        //   707: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_a:([Ljava/lang/Object;)V
        //   710: aload           10
        //   712: iconst_0       
        //   713: anewarray       Ljava/lang/Object;
        //   716: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   719: iconst_0       
        //   720: anewarray       Ljava/lang/Object;
        //   723: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_m:([Ljava/lang/Object;)V
        //   726: goto            733
        //   729: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   732: athrow         
        //   733: return         
        //    StackMapTable: 00 42 FF 00 28 00 05 07 00 02 07 02 7C 04 04 07 00 29 00 01 07 00 19 03 FF 00 1F 00 06 07 00 02 07 02 7C 04 04 07 00 29 07 00 34 00 01 07 00 19 03 4F 07 00 19 43 01 02 00 FF 00 1B 00 07 07 00 02 07 02 7C 04 04 07 00 29 07 00 34 07 00 48 00 01 07 00 19 03 F9 00 2C 46 01 4A 07 00 19 03 4E 07 00 19 43 01 45 07 00 19 03 FF 00 23 00 07 07 00 02 07 02 7C 04 04 07 00 29 07 01 F3 07 00 34 00 01 07 00 19 03 51 07 00 19 43 01 45 07 00 19 03 FF 00 24 00 08 07 00 02 07 02 7C 04 04 07 00 29 07 01 F3 07 00 34 07 00 34 00 01 07 00 19 03 4E 07 00 19 43 01 46 07 00 19 03 FF 00 22 00 09 07 00 02 07 02 7C 04 04 07 00 29 07 01 F3 07 00 34 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48 FF 00 16 00 05 07 00 02 07 02 7C 04 04 07 00 29 00 00 43 07 00 2E 42 01 4A 07 00 19 03 49 07 00 19 43 01 4A 07 00 19 03 48 07 00 19 43 07 02 7C 45 07 00 19 43 01 02 00 40 07 02 7C FF 00 49 00 09 07 00 02 07 02 7C 04 04 07 00 29 07 00 34 07 00 34 07 00 48 07 00 48 00 01 07 00 19 03 41 07 00 48 4A 07 00 19 03 00 41 07 00 48 58 07 00 19 03 52 07 00 19 43 01 02 47 07 00 19 03 6C 07 00 19 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  22     37     40     44     Ljava/lang/RuntimeException;
        //  53     73     76     80     Ljava/lang/RuntimeException;
        //  70     93     96     100    Ljava/lang/RuntimeException;
        //  126    132    132    136    Ljava/lang/RuntimeException;
        //  188    196    199    203    Ljava/lang/RuntimeException;
        //  193    215    218    222    Ljava/lang/RuntimeException;
        //  203    225    228    232    Ljava/lang/RuntimeException;
        //  250    265    268    272    Ljava/lang/RuntimeException;
        //  257    287    290    294    Ljava/lang/RuntimeException;
        //  272    297    300    304    Ljava/lang/RuntimeException;
        //  316    338    341    345    Ljava/lang/RuntimeException;
        //  328    357    360    364    Ljava/lang/RuntimeException;
        //  345    368    371    375    Ljava/lang/RuntimeException;
        //  397    407    410    414    Ljava/lang/RuntimeException;
        //  447    455    458    462    Ljava/lang/RuntimeException;
        //  452    469    472    476    Ljava/lang/RuntimeException;
        //  476    484    487    491    Ljava/lang/RuntimeException;
        //  481    497    500    504    Ljava/lang/RuntimeException;
        //  491    507    510    514    Ljava/lang/RuntimeException;
        //  580    590    593    597    Ljava/lang/RuntimeException;
        //  599    607    610    614    Ljava/lang/RuntimeException;
        //  617    639    642    646    Ljava/lang/RuntimeException;
        //  636    662    665    669    Ljava/lang/RuntimeException;
        //  669    677    680    684    Ljava/lang/RuntimeException;
        //  684    726    729    733    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0203:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_X(final PlayerMoveEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          117126368534802
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          94597120515710
        //    13: lxor           
        //    14: lstore          4
        //    16: dup2           
        //    17: ldc2_w          75969080166937
        //    20: lxor           
        //    21: lstore          6
        //    23: dup2           
        //    24: ldc2_w          2596830625958
        //    27: lxor           
        //    28: lstore          8
        //    30: dup2           
        //    31: ldc2_w          94730660025440
        //    34: lxor           
        //    35: lstore          10
        //    37: dup2           
        //    38: ldc2_w          92191919702926
        //    41: lxor           
        //    42: lstore          12
        //    44: pop2           
        //    45: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    48: astore          14
        //    50: aload_1        
        //    51: aload           14
        //    53: ifnonnull       160
        //    56: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getFrom:()Lorg/bukkit/Location;
        //    59: invokevirtual   org/bukkit/Location.getX:()D
        //    62: aload_1        
        //    63: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //    66: invokevirtual   org/bukkit/Location.getX:()D
        //    69: dcmpl          
        //    70: ifne            159
        //    73: goto            80
        //    76: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: aload_1        
        //    81: aload           14
        //    83: ifnonnull       160
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getFrom:()Lorg/bukkit/Location;
        //    96: invokevirtual   org/bukkit/Location.getY:()D
        //    99: aload_1        
        //   100: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //   103: invokevirtual   org/bukkit/Location.getY:()D
        //   106: dcmpl          
        //   107: ifne            159
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: aload_1        
        //   118: aload           14
        //   120: ifnonnull       160
        //   123: goto            130
        //   126: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getFrom:()Lorg/bukkit/Location;
        //   133: invokevirtual   org/bukkit/Location.getZ:()D
        //   136: aload_1        
        //   137: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //   140: invokevirtual   org/bukkit/Location.getZ:()D
        //   143: dcmpl          
        //   144: ifne            159
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: return         
        //   155: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: aload_1        
        //   160: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   163: astore          15
        //   165: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   171: aload           15
        //   173: iconst_1       
        //   174: anewarray       Ljava/lang/Object;
        //   177: dup_x1         
        //   178: swap           
        //   179: iconst_0       
        //   180: swap           
        //   181: aastore        
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   185: astore          16
        //   187: aload           16
        //   189: ifnonnull       197
        //   192: return         
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: aload_1        
        //   198: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.isCancelled:()Z
        //   201: ifeq            236
        //   204: aload           16
        //   206: iconst_0       
        //   207: anewarray       Ljava/lang/Object;
        //   210: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   213: iconst_0       
        //   214: iconst_1       
        //   215: anewarray       Ljava/lang/Object;
        //   218: dup_x1         
        //   219: swap           
        //   220: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   223: iconst_0       
        //   224: swap           
        //   225: aastore        
        //   226: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pG:([Ljava/lang/Object;)V
        //   229: goto            236
        //   232: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: aload           16
        //   238: iconst_0       
        //   239: anewarray       Ljava/lang/Object;
        //   242: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   245: astore          17
        //   247: aload           16
        //   249: iconst_0       
        //   250: anewarray       Ljava/lang/Object;
        //   253: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   256: astore          18
        //   258: aload           18
        //   260: iconst_0       
        //   261: iconst_1       
        //   262: anewarray       Ljava/lang/Object;
        //   265: dup_x1         
        //   266: swap           
        //   267: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   270: iconst_0       
        //   271: swap           
        //   272: aastore        
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Du:([Ljava/lang/Object;)V
        //   276: aload           18
        //   278: iconst_0       
        //   279: iconst_1       
        //   280: anewarray       Ljava/lang/Object;
        //   283: dup_x1         
        //   284: swap           
        //   285: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   288: iconst_0       
        //   289: swap           
        //   290: aastore        
        //   291: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:([Ljava/lang/Object;)V
        //   294: aload           18
        //   296: iconst_0       
        //   297: iconst_1       
        //   298: anewarray       Ljava/lang/Object;
        //   301: dup_x1         
        //   302: swap           
        //   303: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   306: iconst_0       
        //   307: swap           
        //   308: aastore        
        //   309: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_D1:([Ljava/lang/Object;)V
        //   312: aload           18
        //   314: iconst_0       
        //   315: iconst_1       
        //   316: anewarray       Ljava/lang/Object;
        //   319: dup_x1         
        //   320: swap           
        //   321: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   324: iconst_0       
        //   325: swap           
        //   326: aastore        
        //   327: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_p2:([Ljava/lang/Object;)V
        //   330: aload           18
        //   332: iconst_0       
        //   333: iconst_1       
        //   334: anewarray       Ljava/lang/Object;
        //   337: dup_x1         
        //   338: swap           
        //   339: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   342: iconst_0       
        //   343: swap           
        //   344: aastore        
        //   345: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DI:([Ljava/lang/Object;)V
        //   348: aload           18
        //   350: iconst_0       
        //   351: iconst_1       
        //   352: anewarray       Ljava/lang/Object;
        //   355: dup_x1         
        //   356: swap           
        //   357: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   360: iconst_0       
        //   361: swap           
        //   362: aastore        
        //   363: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dq:([Ljava/lang/Object;)V
        //   366: aload           15
        //   368: invokeinterface org/bukkit/entity/Player.getActivePotionEffects:()Ljava/util/Collection;
        //   373: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   378: astore          19
        //   380: aload           19
        //   382: invokeinterface java/util/Iterator.hasNext:()Z
        //   387: ifeq            717
        //   390: aload           19
        //   392: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   397: checkcast       Lorg/bukkit/potion/PotionEffect;
        //   400: astore          20
        //   402: aload           20
        //   404: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   407: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //   410: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   413: aload           14
        //   415: ifnonnull       724
        //   418: aload           14
        //   420: ifnonnull       500
        //   423: goto            430
        //   426: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   429: athrow         
        //   430: ifeq            489
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: aload           18
        //   442: iconst_1       
        //   443: iconst_1       
        //   444: anewarray       Ljava/lang/Object;
        //   447: dup_x1         
        //   448: swap           
        //   449: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   452: iconst_0       
        //   453: swap           
        //   454: aastore        
        //   455: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Du:([Ljava/lang/Object;)V
        //   458: aload           18
        //   460: aload           20
        //   462: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   465: iconst_1       
        //   466: iadd           
        //   467: iconst_1       
        //   468: anewarray       Ljava/lang/Object;
        //   471: dup_x1         
        //   472: swap           
        //   473: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   476: iconst_0       
        //   477: swap           
        //   478: aastore        
        //   479: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:([Ljava/lang/Object;)V
        //   482: goto            489
        //   485: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   488: athrow         
        //   489: aload           20
        //   491: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   494: getstatic       org/bukkit/potion/PotionEffectType.JUMP:Lorg/bukkit/potion/PotionEffectType;
        //   497: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   500: aload           14
        //   502: ifnonnull       571
        //   505: ifeq            564
        //   508: goto            515
        //   511: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   514: athrow         
        //   515: aload           18
        //   517: iconst_1       
        //   518: iconst_1       
        //   519: anewarray       Ljava/lang/Object;
        //   522: dup_x1         
        //   523: swap           
        //   524: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   527: iconst_0       
        //   528: swap           
        //   529: aastore        
        //   530: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_D1:([Ljava/lang/Object;)V
        //   533: aload           18
        //   535: aload           20
        //   537: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   540: iconst_1       
        //   541: iadd           
        //   542: iconst_1       
        //   543: anewarray       Ljava/lang/Object;
        //   546: dup_x1         
        //   547: swap           
        //   548: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   551: iconst_0       
        //   552: swap           
        //   553: aastore        
        //   554: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_p2:([Ljava/lang/Object;)V
        //   557: goto            564
        //   560: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   563: athrow         
        //   564: iconst_0       
        //   565: anewarray       Ljava/lang/Object;
        //   568: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_C:([Ljava/lang/Object;)Z
        //   571: aload           14
        //   573: ifnonnull       651
        //   576: ifeq            644
        //   579: goto            586
        //   582: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   585: athrow         
        //   586: aload           20
        //   588: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   591: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //   594: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   597: aload           14
        //   599: ifnonnull       651
        //   602: goto            609
        //   605: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   608: athrow         
        //   609: ifeq            644
        //   612: goto            619
        //   615: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   618: athrow         
        //   619: aload           18
        //   621: iconst_1       
        //   622: iconst_1       
        //   623: anewarray       Ljava/lang/Object;
        //   626: dup_x1         
        //   627: swap           
        //   628: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   631: iconst_0       
        //   632: swap           
        //   633: aastore        
        //   634: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dq:([Ljava/lang/Object;)V
        //   637: goto            644
        //   640: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   643: athrow         
        //   644: iconst_0       
        //   645: anewarray       Ljava/lang/Object;
        //   648: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   651: aload           14
        //   653: ifnonnull       684
        //   656: ifeq            712
        //   659: goto            666
        //   662: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   665: athrow         
        //   666: aload           20
        //   668: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   671: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //   674: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   677: goto            684
        //   680: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   683: athrow         
        //   684: ifeq            712
        //   687: aload           18
        //   689: iconst_1       
        //   690: iconst_1       
        //   691: anewarray       Ljava/lang/Object;
        //   694: dup_x1         
        //   695: swap           
        //   696: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   699: iconst_0       
        //   700: swap           
        //   701: aastore        
        //   702: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DI:([Ljava/lang/Object;)V
        //   705: goto            712
        //   708: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   711: athrow         
        //   712: aload           14
        //   714: ifnull          380
        //   717: iconst_0       
        //   718: anewarray       Ljava/lang/Object;
        //   721: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   724: aload           14
        //   726: ifnonnull       802
        //   729: ifeq            793
        //   732: goto            739
        //   735: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   738: athrow         
        //   739: aload           15
        //   741: invokeinterface org/bukkit/entity/Player.isGliding:()Z
        //   746: aload           14
        //   748: ifnonnull       802
        //   751: goto            758
        //   754: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   757: athrow         
        //   758: ifeq            793
        //   761: goto            768
        //   764: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   767: athrow         
        //   768: aload           17
        //   770: iconst_0       
        //   771: iconst_1       
        //   772: anewarray       Ljava/lang/Object;
        //   775: dup_x1         
        //   776: swap           
        //   777: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   780: iconst_0       
        //   781: swap           
        //   782: aastore        
        //   783: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_MW:([Ljava/lang/Object;)V
        //   786: goto            793
        //   789: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   792: athrow         
        //   793: aload           17
        //   795: iconst_0       
        //   796: anewarray       Ljava/lang/Object;
        //   799: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //   802: aload           14
        //   804: ifnonnull       962
        //   807: ifeq            955
        //   810: goto            817
        //   813: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   816: athrow         
        //   817: aload           15
        //   819: lload           10
        //   821: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qE:Ljava/lang/String;
        //   824: iconst_2       
        //   825: anewarray       Ljava/lang/Object;
        //   828: dup_x1         
        //   829: swap           
        //   830: iconst_1       
        //   831: swap           
        //   832: aastore        
        //   833: dup_x2         
        //   834: dup_x2         
        //   835: pop            
        //   836: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   839: iconst_0       
        //   840: swap           
        //   841: aastore        
        //   842: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   845: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   850: aload_1        
        //   851: new             Lorg/bukkit/Location;
        //   854: dup            
        //   855: aload           15
        //   857: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //   862: aload           16
        //   864: iconst_0       
        //   865: anewarray       Ljava/lang/Object;
        //   868: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   871: iconst_0       
        //   872: anewarray       Ljava/lang/Object;
        //   875: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:([Ljava/lang/Object;)D
        //   878: aload           16
        //   880: iconst_0       
        //   881: anewarray       Ljava/lang/Object;
        //   884: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   887: iconst_0       
        //   888: anewarray       Ljava/lang/Object;
        //   891: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)D
        //   894: aload           16
        //   896: iconst_0       
        //   897: anewarray       Ljava/lang/Object;
        //   900: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   903: iconst_0       
        //   904: anewarray       Ljava/lang/Object;
        //   907: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)D
        //   910: aload           16
        //   912: iconst_0       
        //   913: anewarray       Ljava/lang/Object;
        //   916: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   919: iconst_0       
        //   920: anewarray       Ljava/lang/Object;
        //   923: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //   926: aload           16
        //   928: iconst_0       
        //   929: anewarray       Ljava/lang/Object;
        //   932: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   935: iconst_0       
        //   936: anewarray       Ljava/lang/Object;
        //   939: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   942: invokespecial   org/bukkit/Location.<init>:(Lorg/bukkit/World;DDDFF)V
        //   945: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.setTo:(Lorg/bukkit/Location;)V
        //   948: goto            955
        //   951: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   954: athrow         
        //   955: iconst_0       
        //   956: anewarray       Ljava/lang/Object;
        //   959: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   962: aload           14
        //   964: ifnonnull       1095
        //   967: ifeq            1088
        //   970: goto            977
        //   973: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   976: athrow         
        //   977: aload           15
        //   979: lload           8
        //   981: iconst_2       
        //   982: anewarray       Ljava/lang/Object;
        //   985: dup_x2         
        //   986: dup_x2         
        //   987: pop            
        //   988: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   991: iconst_1       
        //   992: swap           
        //   993: aastore        
        //   994: dup_x1         
        //   995: swap           
        //   996: iconst_0       
        //   997: swap           
        //   998: aastore        
        //   999: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_E:([Ljava/lang/Object;)Z
        //  1002: aload           14
        //  1004: ifnonnull       1095
        //  1007: goto            1014
        //  1010: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1013: athrow         
        //  1014: ifeq            1088
        //  1017: goto            1024
        //  1020: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1023: athrow         
        //  1024: aload           18
        //  1026: iconst_0       
        //  1027: anewarray       Ljava/lang/Object;
        //  1030: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)Z
        //  1033: aload           14
        //  1035: ifnonnull       1095
        //  1038: goto            1045
        //  1041: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1044: athrow         
        //  1045: ifeq            1088
        //  1048: goto            1055
        //  1051: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1054: athrow         
        //  1055: aload           18
        //  1057: iconst_0       
        //  1058: iconst_1       
        //  1059: anewarray       Ljava/lang/Object;
        //  1062: dup_x1         
        //  1063: swap           
        //  1064: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1067: iconst_0       
        //  1068: swap           
        //  1069: aastore        
        //  1070: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ds:([Ljava/lang/Object;)V
        //  1073: aload           15
        //  1075: iconst_1       
        //  1076: invokeinterface org/bukkit/entity/Player.setGliding:(Z)V
        //  1081: goto            1088
        //  1084: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1087: athrow         
        //  1088: iconst_0       
        //  1089: anewarray       Ljava/lang/Object;
        //  1092: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1095: aload           14
        //  1097: ifnonnull       1142
        //  1100: ifeq            2027
        //  1103: goto            1110
        //  1106: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1109: athrow         
        //  1110: aload           15
        //  1112: lload           6
        //  1114: iconst_2       
        //  1115: anewarray       Ljava/lang/Object;
        //  1118: dup_x2         
        //  1119: dup_x2         
        //  1120: pop            
        //  1121: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1124: iconst_1       
        //  1125: swap           
        //  1126: aastore        
        //  1127: dup_x1         
        //  1128: swap           
        //  1129: iconst_0       
        //  1130: swap           
        //  1131: aastore        
        //  1132: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_P:([Ljava/lang/Object;)Z
        //  1135: goto            1142
        //  1138: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1141: athrow         
        //  1142: aload           14
        //  1144: ifnonnull       1245
        //  1147: ifeq            1235
        //  1150: goto            1157
        //  1153: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1156: athrow         
        //  1157: aload           16
        //  1159: iconst_0       
        //  1160: anewarray       Ljava/lang/Object;
        //  1163: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1166: iconst_0       
        //  1167: anewarray       Ljava/lang/Object;
        //  1170: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_i:([Ljava/lang/Object;)Z
        //  1173: aload           14
        //  1175: ifnonnull       1245
        //  1178: goto            1185
        //  1181: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1184: athrow         
        //  1185: ifeq            1235
        //  1188: goto            1195
        //  1191: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1194: athrow         
        //  1195: aload           16
        //  1197: iconst_0       
        //  1198: anewarray       Ljava/lang/Object;
        //  1201: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1204: iconst_0       
        //  1205: iconst_1       
        //  1206: anewarray       Ljava/lang/Object;
        //  1209: dup_x1         
        //  1210: swap           
        //  1211: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1214: iconst_0       
        //  1215: swap           
        //  1216: aastore        
        //  1217: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:([Ljava/lang/Object;)V
        //  1220: aload           15
        //  1222: iconst_1       
        //  1223: invokeinterface org/bukkit/entity/Player.setSwimming:(Z)V
        //  1228: goto            1235
        //  1231: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1234: athrow         
        //  1235: aload_1        
        //  1236: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1239: invokevirtual   org/bukkit/Location.getX:()D
        //  1242: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //  1245: istore          19
        //  1247: aload_1        
        //  1248: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1251: invokevirtual   org/bukkit/Location.getY:()D
        //  1254: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //  1257: istore          20
        //  1259: aload_1        
        //  1260: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1263: invokevirtual   org/bukkit/Location.getZ:()D
        //  1266: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //  1269: istore          21
        //  1271: aload_1        
        //  1272: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1275: invokevirtual   org/bukkit/Location.getWorld:()Lorg/bukkit/World;
        //  1278: iload           19
        //  1280: iload           20
        //  1282: iload           21
        //  1284: lload           4
        //  1286: iconst_1       
        //  1287: bipush          6
        //  1289: anewarray       Ljava/lang/Object;
        //  1292: dup_x1         
        //  1293: swap           
        //  1294: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1297: iconst_5       
        //  1298: swap           
        //  1299: aastore        
        //  1300: dup_x2         
        //  1301: dup_x2         
        //  1302: pop            
        //  1303: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1306: iconst_4       
        //  1307: swap           
        //  1308: aastore        
        //  1309: dup_x1         
        //  1310: swap           
        //  1311: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1314: iconst_3       
        //  1315: swap           
        //  1316: aastore        
        //  1317: dup_x1         
        //  1318: swap           
        //  1319: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1322: iconst_2       
        //  1323: swap           
        //  1324: aastore        
        //  1325: dup_x1         
        //  1326: swap           
        //  1327: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1330: iconst_1       
        //  1331: swap           
        //  1332: aastore        
        //  1333: dup_x1         
        //  1334: swap           
        //  1335: iconst_0       
        //  1336: swap           
        //  1337: aastore        
        //  1338: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_s:([Ljava/lang/Object;)Ljava/util/List;
        //  1341: astore          22
        //  1343: aload           16
        //  1345: iconst_0       
        //  1346: anewarray       Ljava/lang/Object;
        //  1349: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1352: aload           22
        //  1354: iconst_1       
        //  1355: anewarray       Ljava/lang/Object;
        //  1358: dup_x1         
        //  1359: swap           
        //  1360: iconst_0       
        //  1361: swap           
        //  1362: aastore        
        //  1363: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zs:([Ljava/lang/Object;)V
        //  1366: aload_1        
        //  1367: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1370: invokevirtual   org/bukkit/Location.getWorld:()Lorg/bukkit/World;
        //  1373: lload           12
        //  1375: iload           19
        //  1377: iload           20
        //  1379: iload           21
        //  1381: iconst_5       
        //  1382: anewarray       Ljava/lang/Object;
        //  1385: dup_x1         
        //  1386: swap           
        //  1387: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1390: iconst_4       
        //  1391: swap           
        //  1392: aastore        
        //  1393: dup_x1         
        //  1394: swap           
        //  1395: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1398: iconst_3       
        //  1399: swap           
        //  1400: aastore        
        //  1401: dup_x1         
        //  1402: swap           
        //  1403: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1406: iconst_2       
        //  1407: swap           
        //  1408: aastore        
        //  1409: dup_x2         
        //  1410: dup_x2         
        //  1411: pop            
        //  1412: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1415: iconst_1       
        //  1416: swap           
        //  1417: aastore        
        //  1418: dup_x1         
        //  1419: swap           
        //  1420: iconst_0       
        //  1421: swap           
        //  1422: aastore        
        //  1423: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_D:([Ljava/lang/Object;)Ljava/util/List;
        //  1426: astore          23
        //  1428: aload           16
        //  1430: iconst_0       
        //  1431: anewarray       Ljava/lang/Object;
        //  1434: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1437: aload           23
        //  1439: iconst_1       
        //  1440: anewarray       Ljava/lang/Object;
        //  1443: dup_x1         
        //  1444: swap           
        //  1445: iconst_0       
        //  1446: swap           
        //  1447: aastore        
        //  1448: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z8:([Ljava/lang/Object;)V
        //  1451: aload_1        
        //  1452: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1455: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1458: astore          24
        //  1460: aload_1        
        //  1461: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1464: invokevirtual   org/bukkit/Location.clone:()Lorg/bukkit/Location;
        //  1467: dconst_0       
        //  1468: dconst_1       
        //  1469: dconst_0       
        //  1470: invokevirtual   org/bukkit/Location.subtract:(DDD)Lorg/bukkit/Location;
        //  1473: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1476: astore          25
        //  1478: aload_1        
        //  1479: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1482: invokevirtual   org/bukkit/Location.clone:()Lorg/bukkit/Location;
        //  1485: dconst_0       
        //  1486: ldc2_w          2.0
        //  1489: dconst_0       
        //  1490: invokevirtual   org/bukkit/Location.subtract:(DDD)Lorg/bukkit/Location;
        //  1493: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1496: astore          26
        //  1498: aload_1        
        //  1499: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1502: invokevirtual   org/bukkit/Location.clone:()Lorg/bukkit/Location;
        //  1505: dconst_0       
        //  1506: ldc2_w          3.0
        //  1509: dconst_0       
        //  1510: invokevirtual   org/bukkit/Location.subtract:(DDD)Lorg/bukkit/Location;
        //  1513: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1516: astore          27
        //  1518: aload_1        
        //  1519: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1522: invokevirtual   org/bukkit/Location.clone:()Lorg/bukkit/Location;
        //  1525: dconst_0       
        //  1526: dconst_1       
        //  1527: dconst_0       
        //  1528: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1531: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1534: astore          28
        //  1536: aload_1        
        //  1537: invokevirtual   org/bukkit/event/player/PlayerMoveEvent.getTo:()Lorg/bukkit/Location;
        //  1540: invokevirtual   org/bukkit/Location.clone:()Lorg/bukkit/Location;
        //  1543: dconst_0       
        //  1544: ldc2_w          2.0
        //  1547: dconst_0       
        //  1548: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1551: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1554: astore          29
        //  1556: aload           25
        //  1558: invokeinterface org/bukkit/block/Block.getBlockData:()Lorg/bukkit/block/data/BlockData;
        //  1563: instanceof      Lorg/bukkit/block/data/Waterlogged;
        //  1566: aload           14
        //  1568: ifnonnull       1648
        //  1571: ifeq            1638
        //  1574: goto            1581
        //  1577: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1580: athrow         
        //  1581: aload           25
        //  1583: invokeinterface org/bukkit/block/Block.getBlockData:()Lorg/bukkit/block/data/BlockData;
        //  1588: checkcast       Lorg/bukkit/block/data/Waterlogged;
        //  1591: astore          30
        //  1593: aload           30
        //  1595: invokeinterface org/bukkit/block/data/Waterlogged.isWaterlogged:()Z
        //  1600: aload           14
        //  1602: ifnonnull       1648
        //  1605: ifeq            1638
        //  1608: goto            1615
        //  1611: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1614: athrow         
        //  1615: aload           16
        //  1617: iconst_0       
        //  1618: anewarray       Ljava/lang/Object;
        //  1621: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1624: iconst_0       
        //  1625: anewarray       Ljava/lang/Object;
        //  1628: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_nY:([Ljava/lang/Object;)V
        //  1631: goto            1638
        //  1634: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1637: athrow         
        //  1638: aload           24
        //  1640: invokeinterface org/bukkit/block/Block.getBlockData:()Lorg/bukkit/block/data/BlockData;
        //  1645: instanceof      Lorg/bukkit/block/data/Waterlogged;
        //  1648: aload           14
        //  1650: ifnonnull       1730
        //  1653: ifeq            1720
        //  1656: goto            1663
        //  1659: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1662: athrow         
        //  1663: aload           24
        //  1665: invokeinterface org/bukkit/block/Block.getBlockData:()Lorg/bukkit/block/data/BlockData;
        //  1670: checkcast       Lorg/bukkit/block/data/Waterlogged;
        //  1673: astore          30
        //  1675: aload           30
        //  1677: invokeinterface org/bukkit/block/data/Waterlogged.isWaterlogged:()Z
        //  1682: aload           14
        //  1684: ifnonnull       1730
        //  1687: ifeq            1720
        //  1690: goto            1697
        //  1693: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1696: athrow         
        //  1697: aload           16
        //  1699: iconst_0       
        //  1700: anewarray       Ljava/lang/Object;
        //  1703: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1706: iconst_0       
        //  1707: anewarray       Ljava/lang/Object;
        //  1710: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_nY:([Ljava/lang/Object;)V
        //  1713: goto            1720
        //  1716: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1719: athrow         
        //  1720: aload           28
        //  1722: invokeinterface org/bukkit/block/Block.getBlockData:()Lorg/bukkit/block/data/BlockData;
        //  1727: instanceof      Lorg/bukkit/block/data/Waterlogged;
        //  1730: aload           14
        //  1732: ifnonnull       1824
        //  1735: ifeq            1802
        //  1738: goto            1745
        //  1741: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1744: athrow         
        //  1745: aload           28
        //  1747: invokeinterface org/bukkit/block/Block.getBlockData:()Lorg/bukkit/block/data/BlockData;
        //  1752: checkcast       Lorg/bukkit/block/data/Waterlogged;
        //  1755: astore          30
        //  1757: aload           30
        //  1759: invokeinterface org/bukkit/block/data/Waterlogged.isWaterlogged:()Z
        //  1764: aload           14
        //  1766: ifnonnull       1824
        //  1769: ifeq            1802
        //  1772: goto            1779
        //  1775: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1778: athrow         
        //  1779: aload           16
        //  1781: iconst_0       
        //  1782: anewarray       Ljava/lang/Object;
        //  1785: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1788: iconst_0       
        //  1789: anewarray       Ljava/lang/Object;
        //  1792: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_nY:([Ljava/lang/Object;)V
        //  1795: goto            1802
        //  1798: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1801: athrow         
        //  1802: aload           29
        //  1804: invokeinterface org/bukkit/block/Block.getBlockData:()Lorg/bukkit/block/data/BlockData;
        //  1809: aload           14
        //  1811: ifnonnull       1841
        //  1814: instanceof      Lorg/bukkit/block/data/Waterlogged;
        //  1817: goto            1824
        //  1820: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1823: athrow         
        //  1824: ifeq            1891
        //  1827: aload           29
        //  1829: invokeinterface org/bukkit/block/Block.getBlockData:()Lorg/bukkit/block/data/BlockData;
        //  1834: goto            1841
        //  1837: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1840: athrow         
        //  1841: checkcast       Lorg/bukkit/block/data/Waterlogged;
        //  1844: astore          30
        //  1846: aload           14
        //  1848: ifnonnull       1975
        //  1851: aload           30
        //  1853: invokeinterface org/bukkit/block/data/Waterlogged.isWaterlogged:()Z
        //  1858: ifeq            1891
        //  1861: goto            1868
        //  1864: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1867: athrow         
        //  1868: aload           16
        //  1870: iconst_0       
        //  1871: anewarray       Ljava/lang/Object;
        //  1874: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1877: iconst_0       
        //  1878: anewarray       Ljava/lang/Object;
        //  1881: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_nY:([Ljava/lang/Object;)V
        //  1884: goto            1891
        //  1887: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1890: athrow         
        //  1891: aload           16
        //  1893: iconst_0       
        //  1894: anewarray       Ljava/lang/Object;
        //  1897: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1900: aload           25
        //  1902: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1907: iconst_1       
        //  1908: anewarray       Ljava/lang/Object;
        //  1911: dup_x1         
        //  1912: swap           
        //  1913: iconst_0       
        //  1914: swap           
        //  1915: aastore        
        //  1916: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_tu:([Ljava/lang/Object;)V
        //  1919: aload           16
        //  1921: iconst_0       
        //  1922: anewarray       Ljava/lang/Object;
        //  1925: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1928: aload           26
        //  1930: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1935: iconst_1       
        //  1936: anewarray       Ljava/lang/Object;
        //  1939: dup_x1         
        //  1940: swap           
        //  1941: iconst_0       
        //  1942: swap           
        //  1943: aastore        
        //  1944: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t_:([Ljava/lang/Object;)V
        //  1947: aload           16
        //  1949: iconst_0       
        //  1950: anewarray       Ljava/lang/Object;
        //  1953: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1956: aload           27
        //  1958: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1963: iconst_1       
        //  1964: anewarray       Ljava/lang/Object;
        //  1967: dup_x1         
        //  1968: swap           
        //  1969: iconst_0       
        //  1970: swap           
        //  1971: aastore        
        //  1972: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_to:([Ljava/lang/Object;)V
        //  1975: aload           15
        //  1977: aload           14
        //  1979: ifnonnull       2029
        //  1982: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  1987: ifnull          2027
        //  1990: goto            1997
        //  1993: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1996: athrow         
        //  1997: aload           16
        //  1999: iconst_0       
        //  2000: anewarray       Ljava/lang/Object;
        //  2003: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2006: aload           22
        //  2008: iconst_1       
        //  2009: anewarray       Ljava/lang/Object;
        //  2012: dup_x1         
        //  2013: swap           
        //  2014: iconst_0       
        //  2015: swap           
        //  2016: aastore        
        //  2017: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)V
        //  2020: goto            2027
        //  2023: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2026: athrow         
        //  2027: aload           15
        //  2029: ldc2_w          1.5
        //  2032: ldc2_w          1.5
        //  2035: ldc2_w          1.5
        //  2038: invokeinterface org/bukkit/entity/Player.getNearbyEntities:(DDD)Ljava/util/List;
        //  2043: astore          19
        //  2045: aload           17
        //  2047: aload           19
        //  2049: iconst_1       
        //  2050: anewarray       Ljava/lang/Object;
        //  2053: dup_x1         
        //  2054: swap           
        //  2055: iconst_0       
        //  2056: swap           
        //  2057: aastore        
        //  2058: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zo:([Ljava/lang/Object;)V
        //  2061: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //  2064: ifeq            2081
        //  2067: iconst_1       
        //  2068: anewarray       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //  2071: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_W:([Lme/frep/vulcan/spigot/check/AbstractCheck;)V
        //  2074: goto            2081
        //  2077: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2080: athrow         
        //  2081: return         
        //    StackMapTable: 00 7B FF 00 4C 00 09 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 00 01 07 00 19 03 48 07 00 19 43 07 02 B2 53 07 00 19 03 48 07 00 19 43 07 02 B2 53 07 00 19 03 40 07 00 19 03 40 07 02 B2 FF 00 20 00 0B 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 00 01 07 00 19 03 62 07 00 19 03 FE 00 8F 07 00 54 07 00 76 07 02 DA FF 00 2D 00 0F 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 07 00 54 07 00 76 07 02 DA 07 02 E3 00 01 07 00 19 43 01 45 07 00 19 03 6C 07 00 19 03 4A 01 4A 07 00 19 03 6C 07 00 19 03 46 01 4A 07 00 19 03 52 07 00 19 43 01 45 07 00 19 03 54 07 00 19 03 46 01 4A 07 00 19 03 4D 07 00 19 43 01 57 07 00 19 03 FA 00 04 46 01 4A 07 00 19 03 4E 07 00 19 43 01 45 07 00 19 03 54 07 00 19 03 48 01 4A 07 00 19 03 F7 00 85 07 00 19 03 46 01 4A 07 00 19 03 60 07 00 19 43 01 45 07 00 19 03 50 07 00 19 43 01 45 07 00 19 03 5C 07 00 19 03 46 01 4A 07 00 19 03 5B 07 00 19 43 01 4A 07 00 19 03 57 07 00 19 43 01 45 07 00 19 03 63 07 00 19 03 49 01 FF 01 4B 00 18 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 07 00 54 07 00 76 01 01 01 07 03 56 07 03 56 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 00 01 07 00 19 03 FF 00 1D 00 19 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 07 00 54 07 00 76 01 01 01 07 03 56 07 03 56 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 03 54 00 01 07 00 19 03 52 07 00 19 FA 00 03 49 01 4A 07 00 19 03 FF 00 1D 00 19 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 07 00 54 07 00 76 01 01 01 07 03 56 07 03 56 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 03 54 00 01 07 00 19 03 52 07 00 19 FA 00 03 49 01 4A 07 00 19 03 FF 00 1D 00 19 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 07 00 54 07 00 76 01 01 01 07 03 56 07 03 56 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 03 54 00 01 07 00 19 03 52 07 00 19 FA 00 03 51 07 00 19 43 01 4C 07 00 19 43 07 03 5E FF 00 16 00 19 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 07 00 54 07 00 76 01 01 01 07 03 56 07 03 56 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 00 8F 07 03 54 00 01 07 00 19 03 52 07 00 19 FA 00 03 FB 00 53 51 07 00 19 03 59 07 00 19 FF 00 03 00 0D 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 07 00 54 07 00 76 00 00 41 07 00 34 FF 00 2F 00 0E 07 00 02 07 02 B2 04 04 04 04 04 04 07 00 29 07 00 34 07 00 48 07 00 54 07 00 76 07 03 56 00 01 07 00 19 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  50     73     76     80     Ljava/lang/RuntimeException;
        //  56     86     89     93     Ljava/lang/RuntimeException;
        //  80     110    113    117    Ljava/lang/RuntimeException;
        //  93     123    126    130    Ljava/lang/RuntimeException;
        //  117    147    150    154    Ljava/lang/RuntimeException;
        //  130    155    155    159    Ljava/lang/RuntimeException;
        //  187    193    193    197    Ljava/lang/RuntimeException;
        //  197    229    232    236    Ljava/lang/RuntimeException;
        //  402    423    426    430    Ljava/lang/RuntimeException;
        //  418    433    436    440    Ljava/lang/RuntimeException;
        //  430    482    485    489    Ljava/lang/RuntimeException;
        //  500    508    511    515    Ljava/lang/RuntimeException;
        //  505    557    560    564    Ljava/lang/RuntimeException;
        //  571    579    582    586    Ljava/lang/RuntimeException;
        //  576    602    605    609    Ljava/lang/RuntimeException;
        //  586    612    615    619    Ljava/lang/RuntimeException;
        //  609    637    640    644    Ljava/lang/RuntimeException;
        //  651    659    662    666    Ljava/lang/RuntimeException;
        //  656    677    680    684    Ljava/lang/RuntimeException;
        //  684    705    708    712    Ljava/lang/RuntimeException;
        //  724    732    735    739    Ljava/lang/RuntimeException;
        //  729    751    754    758    Ljava/lang/RuntimeException;
        //  739    761    764    768    Ljava/lang/RuntimeException;
        //  758    786    789    793    Ljava/lang/RuntimeException;
        //  802    810    813    817    Ljava/lang/RuntimeException;
        //  807    948    951    955    Ljava/lang/RuntimeException;
        //  962    970    973    977    Ljava/lang/RuntimeException;
        //  967    1007   1010   1014   Ljava/lang/RuntimeException;
        //  977    1017   1020   1024   Ljava/lang/RuntimeException;
        //  1014   1038   1041   1045   Ljava/lang/RuntimeException;
        //  1024   1048   1051   1055   Ljava/lang/RuntimeException;
        //  1045   1081   1084   1088   Ljava/lang/RuntimeException;
        //  1095   1103   1106   1110   Ljava/lang/RuntimeException;
        //  1100   1135   1138   1142   Ljava/lang/RuntimeException;
        //  1142   1150   1153   1157   Ljava/lang/RuntimeException;
        //  1147   1178   1181   1185   Ljava/lang/RuntimeException;
        //  1157   1188   1191   1195   Ljava/lang/RuntimeException;
        //  1185   1228   1231   1235   Ljava/lang/RuntimeException;
        //  1556   1574   1577   1581   Ljava/lang/RuntimeException;
        //  1593   1608   1611   1615   Ljava/lang/RuntimeException;
        //  1605   1631   1634   1638   Ljava/lang/RuntimeException;
        //  1648   1656   1659   1663   Ljava/lang/RuntimeException;
        //  1675   1690   1693   1697   Ljava/lang/RuntimeException;
        //  1687   1713   1716   1720   Ljava/lang/RuntimeException;
        //  1730   1738   1741   1745   Ljava/lang/RuntimeException;
        //  1757   1772   1775   1779   Ljava/lang/RuntimeException;
        //  1769   1795   1798   1802   Ljava/lang/RuntimeException;
        //  1802   1817   1820   1824   Ljava/lang/RuntimeException;
        //  1824   1834   1837   1841   Ljava/lang/RuntimeException;
        //  1846   1861   1864   1868   Ljava/lang/RuntimeException;
        //  1851   1884   1887   1891   Ljava/lang/RuntimeException;
        //  1975   1990   1993   1997   Ljava/lang/RuntimeException;
        //  1982   2020   2023   2027   Ljava/lang/RuntimeException;
        //  2045   2074   2077   2081   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0080:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler
    public void Vulcan_c(final PlayerKickEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          24255341803203
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: aload_1        
        //    12: invokevirtual   org/bukkit/event/player/PlayerKickEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //    15: astore          5
        //    17: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    20: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //    23: aload           5
        //    25: iconst_1       
        //    26: anewarray       Ljava/lang/Object;
        //    29: dup_x1         
        //    30: swap           
        //    31: iconst_0       
        //    32: swap           
        //    33: aastore        
        //    34: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //    37: astore          6
        //    39: astore          4
        //    41: aload           6
        //    43: aload           4
        //    45: ifnonnull       61
        //    48: ifnonnull       59
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: return         
        //    59: aload           6
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //    75: aload           4
        //    77: ifnonnull       124
        //    80: ifeq            132
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_1        
        //    91: aload           4
        //    93: ifnonnull       128
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: invokevirtual   org/bukkit/event/player/PlayerKickEvent.getReason:()Ljava/lang/String;
        //   106: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   109: getstatic       me/frep/vulcan/spigot/Vulcan_Q2.b:[Ljava/lang/String;
        //   112: iconst_1       
        //   113: aaload         
        //   114: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/Vulcan_Q2.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: ifeq            132
        //   127: aload_1        
        //   128: iconst_1       
        //   129: invokevirtual   org/bukkit/event/player/PlayerKickEvent.setCancelled:(Z)V
        //   132: return         
        //    StackMapTable: 00 0C FF 00 36 00 06 07 00 02 07 03 7C 04 07 00 29 07 00 34 07 00 48 00 01 07 00 19 03 00 41 07 00 48 58 07 00 19 03 48 07 00 19 43 07 03 7C 50 07 00 19 43 01 43 07 03 7C 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  41     51     54     58     Ljava/lang/RuntimeException;
        //  61     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     117    120    124    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @EventHandler
    public void Vulcan_t(final PlayerJoinEvent playerJoinEvent) {
        final long n = Vulcan_Q2.a ^ 0x1924676FB9A3L;
        final Player player = playerJoinEvent.getPlayer();
        if (Vulcan__j.Vulcan_yf) {
            final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
            try {
                if (vulcan_x == null) {
                    return;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            Vulcan__j.Vulcan_i9.forEach(Vulcan_Q2::lambda$onJoin$0);
        }
    }
    
    private static void lambda$onJoin$0(final Player player, final Vulcan_eR vulcan_eR, final String s) {
        final long l = Vulcan_Q2.a ^ 0x4A27C93D5CA5L ^ 0x768961FD69D7L;
        final String[] b = Vulcan_Q2.b;
        player.sendMessage(Vulcan_E.Vulcan_F(new Object[] { l, s.replaceAll(b[7], vulcan_eR.getClientBrand()).replaceAll(b[6], player.getName()) }));
    }
    
    public static void Vulcan_W(final AbstractCheck[] vulcan_P) {
        Vulcan_Q2.Vulcan_P = vulcan_P;
    }
    
    public static AbstractCheck[] Vulcan_f() {
        return Vulcan_Q2.Vulcan_P;
    }
    
    static {
        a = Vulcan_a.a(7592318067073357683L, 1079937478835279318L, MethodHandles.lookup().lookupClass()).a(231682218057969L);
        final AbstractCheck[] array = null;
        final long n = Vulcan_Q2.a ^ 0x3B42FB6CDA5DL;
        Vulcan_W(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[11];
        int n2 = 0;
        String s;
        int n3 = (s = "Wµ¦\u008bP\u00ed\u0018-\u0010k<?\u00f6A\u009b\u0094¨±\u0001\r_\u00fc\u0096{:\b\u00fb^yH\u0010ª'\u008a\u0010¹\u0007\u009b\u0005\u00ef©\u0013¡\u0000 k\u0015&\u00c0b\u000e\b\u007f\u00e2\u0014\u00cdkHG\u00fa\b;¦\u00ef\u00e1¥bK\u0000\u0010\u00ee§\u0084'¾[Q\u00e1>k\u00edRE(\u0012H\u0010l:´\u00fa¡\u00e67°y\u00c5:\u00d3\u00e3@\u0082¹\u0010\u00e0\u0011s\u00e1\u000bf+½\u000b}\u009a\u0089\u0092ºL-").length();
        int n4 = 8;
        int n5 = -1;
    Label_0147:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0147;
                            }
                            n3 = (s = "¼\u00ceHl=y\u00e3\u0090³\u00f4b¶\u008d1r\u00f8\b\u001d3\u00eb\u00d0 \u00f8nG").length();
                            n4 = 16;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0147;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
