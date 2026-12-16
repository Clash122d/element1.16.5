// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.manager;

import me.frep.vulcan.spigot.check.impl.player.tower.TowerA;
import me.frep.vulcan.spigot.check.impl.player.timer.TimerD;
import me.frep.vulcan.spigot.check.impl.player.timer.TimerA;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldO;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldN;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldM;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldK;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldJ;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldI;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldH;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldG;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldF;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldE;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldD;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldC;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldB;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldA;
import me.frep.vulcan.spigot.check.impl.player.inventory.InventoryB;
import me.frep.vulcan.spigot.check.impl.player.inventory.InventoryA;
import me.frep.vulcan.spigot.check.impl.player.airplace.AirPlaceA;
import me.frep.vulcan.spigot.check.impl.movement.vclip.VClipA;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidJ;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidI;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidG;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidF;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidE;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidD;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidC;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidA;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableF;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableE;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableD;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableC;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableB;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableA;
import me.frep.vulcan.spigot.check.impl.player.groundspoof.GroundSpoofC;
import me.frep.vulcan.spigot.check.impl.player.groundspoof.GroundSpoofB;
import me.frep.vulcan.spigot.check.impl.player.groundspoof.GroundSpoofA;
import me.frep.vulcan.spigot.check.impl.player.fastbreak.FastBreakA;
import me.frep.vulcan.spigot.check.impl.player.fastplace.FastPlaceA;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsZ;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsY;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsX;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsW;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsV;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsT;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsR;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsQ;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsP;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsO;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsN;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsM;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsK;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsJ;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsI;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsH;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsG;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsF;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsE;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsD;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsC;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsB;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsA;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPackets7;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPackets6;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPackets5;
import me.frep.vulcan.spigot.check.impl.player.baritone.BaritoneB;
import me.frep.vulcan.spigot.check.impl.player.baritone.BaritoneA;
import me.frep.vulcan.spigot.check.impl.movement.wallclimb.WallClimbA;
import me.frep.vulcan.spigot.check.impl.movement.strafe.StrafeA;
import me.frep.vulcan.spigot.check.impl.movement.sprint.SprintA;
import me.frep.vulcan.spigot.check.impl.movement.step.StepC;
import me.frep.vulcan.spigot.check.impl.movement.step.StepA;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedE;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedD;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedC;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedB;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedA;
import me.frep.vulcan.spigot.check.impl.movement.noslow.NoSlowC;
import me.frep.vulcan.spigot.check.impl.movement.noslow.NoSlowB;
import me.frep.vulcan.spigot.check.impl.movement.noslow.NoSlowA;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionH;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionG;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionE;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionD;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionC;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionB;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionA;
import me.frep.vulcan.spigot.check.impl.movement.jump.JumpC;
import me.frep.vulcan.spigot.check.impl.movement.jump.JumpB;
import me.frep.vulcan.spigot.check.impl.movement.jump.JumpA;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusE;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusD;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusC;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusB;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusA;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightE;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightD;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightC;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightB;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightA;
import me.frep.vulcan.spigot.check.impl.movement.fastclimb.FastClimbA;
import me.frep.vulcan.spigot.check.impl.combat.criticals.CriticalsB;
import me.frep.vulcan.spigot.check.impl.combat.criticals.CriticalsA;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraN;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraM;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraL;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraK;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraI;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraG;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraF;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraC;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraB;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraA;
import me.frep.vulcan.spigot.check.impl.player.ghosthand.GhostHandA;
import me.frep.vulcan.spigot.check.impl.movement.entityflight.EntityFlightB;
import me.frep.vulcan.spigot.check.impl.movement.entityflight.EntityFlightA;
import me.frep.vulcan.spigot.check.impl.movement.entityspeed.EntitySpeedA;
import me.frep.vulcan.spigot.check.impl.movement.nosaddle.NoSaddleA;
import me.frep.vulcan.spigot.check.impl.movement.antilevitation.AntiLevitationA;
import me.frep.vulcan.spigot.check.impl.movement.boatfly.BoatFlyC;
import me.frep.vulcan.spigot.check.impl.movement.boatfly.BoatFlyB;
import me.frep.vulcan.spigot.check.impl.movement.boatfly.BoatFlyA;
import me.frep.vulcan.spigot.check.impl.combat.velocity.VelocityD;
import me.frep.vulcan.spigot.check.impl.combat.velocity.VelocityC;
import me.frep.vulcan.spigot.check.impl.combat.velocity.VelocityB;
import me.frep.vulcan.spigot.check.impl.combat.velocity.VelocityA;
import me.frep.vulcan.spigot.check.impl.combat.reach.ReachB;
import me.frep.vulcan.spigot.check.impl.combat.reach.ReachA;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraL;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraK;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraJ;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraH;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraF;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraD;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraC;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraB;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraA;
import me.frep.vulcan.spigot.check.impl.combat.hitbox.HitboxB;
import me.frep.vulcan.spigot.check.impl.combat.hitbox.HitboxA;
import me.frep.vulcan.spigot.check.impl.combat.fastbow.FastBowA;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerT;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerS;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerR;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerQ;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerP;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerO;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerN;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerM;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerL;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerK;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerJ;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerI;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerH;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerG;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerF;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerE;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerD;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerC;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerB;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerA;
import me.frep.vulcan.spigot.check.impl.combat.autoblock.AutoBlockD;
import me.frep.vulcan.spigot.check.impl.combat.autoblock.AutoBlockC;
import me.frep.vulcan.spigot.check.impl.combat.autoblock.AutoBlockB;
import me.frep.vulcan.spigot.check.impl.combat.autoblock.AutoBlockA;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimY;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimX;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimW;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimU;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimS;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimR;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimQ;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimP;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimO;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimN;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimL;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimK;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimI;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimH;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimG;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimF;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimE;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimD;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimC;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimB;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimA;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import me.frep.vulcan.spigot.Vulcan_sT;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.List;

public class CheckManager
{
    public static final List Vulcan_v;
    public static final Class[] Vulcan_F;
    private static String Vulcan_R;
    private static final long a;
    private static final String[] b;
    
    public static List Vulcan_S(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = CheckManager.a ^ longValue;
        final long l = n ^ 0x25DD33E1F3C0L;
        final String vulcan_Q = Vulcan_Q();
        final ArrayList list = new ArrayList();
        final String s = vulcan_Q;
        final Iterator iterator = CheckManager.Vulcan_v.iterator();
        ArrayList list2 = null;
    Label_0058:
        while (iterator.hasNext()) {
            int n2;
            while (true) {
                final Constructor constructor = (Constructor)iterator.next();
                while (true) {
                    try {
                        list2 = list;
                        Object instance;
                        final String s2 = (String)(instance = s);
                        if (n >= 0L) {
                            if (s2 != null) {
                                return list2;
                            }
                            instance = constructor.newInstance(vulcan_eR);
                        }
                        list2.add(instance);
                    }
                    catch (final Exception ex) {
                        Vulcan_sT.Vulcan_h(new Object[] { l, CheckManager.b[2] + vulcan_eR.Vulcan_h(new Object[0]).getName() });
                        ex.printStackTrace();
                    }
                    if (s == null) {
                        continue Label_0058;
                    }
                    int vulcan_K = AbstractCheck.Vulcan_K();
                    n2 = ++vulcan_K;
                    if (n >= 0L) {
                        break;
                    }
                    continue;
                }
            }
            AbstractCheck.Vulcan_y(n2);
            break;
        }
        return list2;
    }
    
    public static void Vulcan_h(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_1       
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/check/manager/CheckManager.a:J
        //    15: lload_1        
        //    16: lxor           
        //    17: lstore_1       
        //    18: lload_1        
        //    19: dup2           
        //    20: ldc2_w          93853177277136
        //    23: lxor           
        //    24: lstore_3       
        //    25: pop2           
        //    26: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.Vulcan_Q:()Ljava/lang/String;
        //    29: getstatic       me/frep/vulcan/spigot/check/manager/CheckManager.Vulcan_F:[Ljava/lang/Class;
        //    32: astore          6
        //    34: astore          5
        //    36: aload           6
        //    38: arraylength    
        //    39: istore          7
        //    41: iconst_0       
        //    42: istore          8
        //    44: iload           8
        //    46: iload           7
        //    48: if_icmpge       290
        //    51: aload           6
        //    53: iload           8
        //    55: aaload         
        //    56: astore          9
        //    58: aload           9
        //    60: ldc             Lme/frep/vulcan/spigot/check/api/CheckInfo;.class
        //    62: aload           5
        //    64: ifnonnull       161
        //    67: invokevirtual   java/lang/Class.isAnnotationPresent:(Ljava/lang/Class;)Z
        //    70: ifne            150
        //    73: goto            80
        //    76: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: new             Ljava/lang/StringBuilder;
        //    83: dup            
        //    84: invokespecial   java/lang/StringBuilder.<init>:()V
        //    87: getstatic       me/frep/vulcan/spigot/check/manager/CheckManager.b:[Ljava/lang/String;
        //    90: iconst_0       
        //    91: aaload         
        //    92: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    95: aload           9
        //    97: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   100: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   103: getstatic       me/frep/vulcan/spigot/check/manager/CheckManager.b:[Ljava/lang/String;
        //   106: iconst_1       
        //   107: aaload         
        //   108: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   111: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   114: lload_3        
        //   115: dup2_x1        
        //   116: pop2           
        //   117: iconst_2       
        //   118: anewarray       Ljava/lang/Object;
        //   121: dup_x1         
        //   122: swap           
        //   123: iconst_1       
        //   124: swap           
        //   125: aastore        
        //   126: dup_x2         
        //   127: dup_x2         
        //   128: pop            
        //   129: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   132: iconst_0       
        //   133: swap           
        //   134: aastore        
        //   135: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_h:([Ljava/lang/Object;)V
        //   138: aload           5
        //   140: ifnull          282
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: aload           9
        //   152: ldc             Lme/frep/vulcan/spigot/check/api/CheckInfo;.class
        //   154: goto            161
        //   157: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   160: athrow         
        //   161: invokevirtual   java/lang/Class.getAnnotation:(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
        //   164: checkcast       Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   167: astore          10
        //   169: new             Ljava/lang/StringBuilder;
        //   172: dup            
        //   173: invokespecial   java/lang/StringBuilder.<init>:()V
        //   176: aload           10
        //   178: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //   183: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   186: aload           10
        //   188: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //   193: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   196: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   199: ldc             " "
        //   201: ldc             ""
        //   203: invokevirtual   java/lang/String.replace:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        //   206: astore          11
        //   208: aload           5
        //   210: lload_1        
        //   211: lconst_0       
        //   212: lcmp           
        //   213: iflt            287
        //   216: ifnonnull       285
        //   219: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        //   222: aload           11
        //   224: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   229: checkcast       Ljava/lang/Boolean;
        //   232: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   235: ifeq            282
        //   238: goto            245
        //   241: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   244: athrow         
        //   245: getstatic       me/frep/vulcan/spigot/check/manager/CheckManager.Vulcan_v:Ljava/util/List;
        //   248: aload           9
        //   250: iconst_1       
        //   251: anewarray       Ljava/lang/Class;
        //   254: dup            
        //   255: iconst_0       
        //   256: ldc             Lme/frep/vulcan/spigot/Vulcan_eR;.class
        //   258: aastore        
        //   259: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   262: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   267: pop            
        //   268: goto            282
        //   271: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   274: athrow         
        //   275: astore          12
        //   277: aload           12
        //   279: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   282: iinc            8, 1
        //   285: aload           5
        //   287: ifnull          44
        //   290: lload_1        
        //   291: lconst_0       
        //   292: lcmp           
        //   293: ifle            307
        //   296: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   299: ifeq            314
        //   302: ldc             "z2wPxc"
        //   304: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.Vulcan_n:(Ljava/lang/String;)V
        //   307: goto            314
        //   310: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   313: athrow         
        //   314: return         
        //    StackMapTable: 00 12 FF 00 2C 00 07 07 00 34 04 04 07 00 36 07 00 7E 01 01 00 00 FF 00 1F 00 08 07 00 34 04 04 07 00 36 07 00 7E 01 01 07 00 82 00 01 07 00 77 03 F7 00 41 07 00 77 03 46 07 00 77 FF 00 03 00 08 07 00 34 04 04 07 00 36 07 00 7E 01 01 07 00 82 00 02 07 00 82 07 00 82 FF 00 4F 00 0A 07 00 34 04 04 07 00 36 07 00 7E 01 01 07 00 82 07 00 80 07 00 36 00 01 07 00 77 03 59 07 00 79 43 07 00 77 F9 00 06 02 41 07 00 36 FA 00 02 10 42 07 00 77 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  208    238    241    245    Ljava/lang/NoSuchMethodException;
        //  80     154    157    161    Ljava/lang/NoSuchMethodException;
        //  67     143    146    150    Ljava/lang/NoSuchMethodException;
        //  58     73     76     80     Ljava/lang/NoSuchMethodException;
        //  245    268    275    282    Ljava/lang/NoSuchMethodException;
        //  219    271    271    275    Ljava/lang/RuntimeException;
        //  290    307    310    314    Ljava/lang/NoSuchMethodException;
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
    
    static {
        a = Vulcan_a.a(2897703347741880684L, 671723813312347803L, MethodHandles.lookup().lookupClass()).a(1673486073805L);
        final String s = null;
        final long n = CheckManager.a ^ 0x29DD994C6809L;
        Vulcan_n(s);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[3];
        int n2 = 0;
        final String s2;
        final int length = (s2 = "\u008d<%\u00d3\u008fcn\u00da/qf\u0001\u00d6G^8\u00feP¬y\u00f7\u00f1\u0006ª\u0081\u00f7\u00dd\u0087\u00cb\u00dd,\u000e hª\u0082\u00c5\u00d5\u007fa\u00e3¸>¹#\u00c7K8s \u009c(\u0081\u007f¡\u00ff\u00ec:\u00d3\u00ee\u0092¼f5\u00fc \u008d<%\u00d3\u008fcn\u00da/qf\u0001\u00d6G^8]@\u00cbx9\u0006¯#{\u00f5\u00f4ZZ!`\u00f0").length();
        int char1 = 32;
        int index = -1;
        while (true) {
            ++index;
            final String s3 = s2;
            final int beginIndex = index;
            b2[n2++] = a(instance.doFinal(s3.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s2.charAt(index);
        }
        b = b2;
        Vulcan_v = new ArrayList();
        Vulcan_F = new Class[] { AimA.class, AimB.class, AimC.class, AimD.class, AimE.class, AimF.class, AimG.class, AimH.class, AimI.class, AimK.class, AimL.class, AimN.class, AimO.class, AimP.class, AimQ.class, AimR.class, AimS.class, AimU.class, AimW.class, AimX.class, AimY.class, AutoBlockA.class, AutoBlockB.class, AutoBlockC.class, AutoBlockD.class, AutoClickerA.class, AutoClickerB.class, AutoClickerC.class, AutoClickerD.class, AutoClickerE.class, AutoClickerF.class, AutoClickerG.class, AutoClickerH.class, AutoClickerI.class, AutoClickerJ.class, AutoClickerK.class, AutoClickerL.class, AutoClickerM.class, AutoClickerN.class, AutoClickerO.class, AutoClickerP.class, AutoClickerQ.class, AutoClickerR.class, AutoClickerS.class, AutoClickerT.class, FastBowA.class, HitboxA.class, HitboxB.class, KillAuraA.class, KillAuraB.class, KillAuraC.class, KillAuraD.class, KillAuraF.class, KillAuraH.class, KillAuraJ.class, KillAuraK.class, KillAuraL.class, ReachA.class, ReachB.class, VelocityA.class, VelocityB.class, VelocityC.class, VelocityD.class, BoatFlyA.class, BoatFlyB.class, BoatFlyC.class, AntiLevitationA.class, NoSaddleA.class, EntitySpeedA.class, EntityFlightA.class, EntityFlightB.class, GhostHandA.class, ElytraA.class, ElytraB.class, ElytraC.class, ElytraF.class, ElytraG.class, ElytraI.class, ElytraK.class, ElytraL.class, ElytraM.class, ElytraN.class, CriticalsA.class, CriticalsB.class, FastClimbA.class, FlightA.class, FlightB.class, FlightC.class, FlightD.class, FlightE.class, JesusA.class, JesusB.class, JesusC.class, JesusD.class, JesusE.class, JumpA.class, JumpB.class, JumpC.class, MotionA.class, MotionB.class, MotionC.class, MotionD.class, MotionE.class, MotionG.class, MotionH.class, NoSlowA.class, NoSlowB.class, NoSlowC.class, SpeedA.class, SpeedB.class, SpeedC.class, SpeedD.class, SpeedE.class, StepA.class, StepC.class, SprintA.class, StrafeA.class, WallClimbA.class, BaritoneA.class, BaritoneB.class, BadPackets5.class, BadPackets6.class, BadPackets7.class, BadPacketsA.class, BadPacketsB.class, BadPacketsC.class, BadPacketsD.class, BadPacketsE.class, BadPacketsF.class, BadPacketsG.class, BadPacketsH.class, BadPacketsI.class, BadPacketsJ.class, BadPacketsK.class, BadPacketsM.class, BadPacketsN.class, BadPacketsO.class, BadPacketsP.class, BadPacketsQ.class, BadPacketsR.class, BadPacketsT.class, BadPacketsV.class, BadPacketsW.class, BadPacketsX.class, BadPacketsY.class, BadPacketsZ.class, FastPlaceA.class, FastBreakA.class, GroundSpoofA.class, GroundSpoofB.class, GroundSpoofC.class, ImprobableA.class, ImprobableB.class, ImprobableC.class, ImprobableD.class, ImprobableE.class, ImprobableF.class, InvalidA.class, InvalidC.class, InvalidD.class, InvalidE.class, InvalidF.class, InvalidG.class, InvalidI.class, InvalidJ.class, VClipA.class, AirPlaceA.class, InventoryA.class, InventoryB.class, ScaffoldA.class, ScaffoldB.class, ScaffoldC.class, ScaffoldD.class, ScaffoldE.class, ScaffoldF.class, ScaffoldG.class, ScaffoldH.class, ScaffoldI.class, ScaffoldJ.class, ScaffoldK.class, ScaffoldM.class, ScaffoldN.class, ScaffoldO.class, TimerA.class, TimerD.class, TowerA.class };
    }
    
    public static void Vulcan_n(final String vulcan_R) {
        CheckManager.Vulcan_R = vulcan_R;
    }
    
    public static String Vulcan_Q() {
        return CheckManager.Vulcan_R;
    }
    
    private static Exception a(final Exception ex) {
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
