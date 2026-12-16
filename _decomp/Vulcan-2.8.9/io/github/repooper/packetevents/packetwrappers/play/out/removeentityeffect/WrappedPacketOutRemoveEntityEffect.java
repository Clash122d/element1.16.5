// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.removeentityeffect;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutRemoveEntityEffect extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_8_x;
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private static Class holderClass;
    private static Method accessHolderValueMethod;
    private static boolean hasHolder;
    private int effectID;
    private static int Vulcan_h;
    private static final long c;
    
    public WrappedPacketOutRemoveEntityEffect(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutRemoveEntityEffect(final Entity entity, final int effectID) {
        final long n = WrappedPacketOutRemoveEntityEffect.c ^ 0x747B578562CDL;
        final int vulcan_e = Vulcan_e();
        int n2 = vulcan_e;
        try {
            this.entityID = entity.getEntityId();
            this.entity = entity;
            this.effectID = effectID;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_x(++n2);
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    public WrappedPacketOutRemoveEntityEffect(final int entityID, final int effectID) {
        this.entityID = entityID;
        this.effectID = effectID;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x57B7DBB2245DL;
        WrappedPacketOutRemoveEntityEffect.v_1_8_x = WrappedPacketOutRemoveEntityEffect.version.Vulcan_S(ServerVersion.v_1_9);
        final int vulcan_R = Vulcan_R();
        WrappedPacketOutRemoveEntityEffect.v_1_17 = WrappedPacketOutRemoveEntityEffect.version.Vulcan_i(ServerVersion.v_1_17);
        final int n = vulcan_R;
        try {
            boolean hasHolder = false;
            Label_0172: {
                Label_0120: {
                    Class holderClass = null;
                    Label_0076: {
                        try {
                            if (WrappedPacketOutRemoveEntityEffect.v_1_17) {
                                break Label_0076;
                            }
                        }
                        catch (final NoSuchMethodException ex) {
                            throw a(ex);
                        }
                        WrappedPacketOutRemoveEntityEffect.packetConstructor = PacketTypeClasses$Play$Server.REMOVE_ENTITY_EFFECT.getConstructor((Class[])new Class[0]);
                        try {
                            WrappedPacketOutRemoveEntityEffect.holderClass = NMSUtils.Vulcan_R(new Object[] { "core.Holder" });
                            holderClass = WrappedPacketOutRemoveEntityEffect.holderClass;
                            if (longValue <= 0L || n == 0) {
                                break Label_0120;
                            }
                            if (holderClass == null) {
                                return;
                            }
                        }
                        catch (final NoSuchMethodException ex2) {
                            throw a(ex2);
                        }
                    }
                    final Class entity_EFFECT = PacketTypeClasses$Play$Server.ENTITY_EFFECT;
                    try {
                        if (Reflection.Vulcan_Y(new Object[] { holderClass, WrappedPacketOutRemoveEntityEffect.holderClass, 0, l }) != null) {
                            hasHolder = true;
                            break Label_0172;
                        }
                    }
                    catch (final NoSuchMethodException ex3) {
                        throw a(ex3);
                    }
                }
                hasHolder = false;
            }
            WrappedPacketOutRemoveEntityEffect.hasHolder = hasHolder;
        }
        catch (final NoSuchMethodException ex4) {
            ex4.printStackTrace();
        }
    }
    
    public int Vulcan_h(final Object[] p0) {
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
        //    10: lstore_2       
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          21499000815397
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          77110381896668
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.Vulcan_R:()I
        //    37: istore          8
        //    39: aload_0        
        //    40: iload           8
        //    42: ifeq            253
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          252
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.v_1_8_x:Z
        //    61: iload           8
        //    63: ifeq            95
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: ifeq            96
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: aload_0        
        //    84: iconst_1       
        //    85: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.readInt:(I)I
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    94: athrow         
        //    95: ireturn        
        //    96: aconst_null    
        //    97: astore          9
        //    99: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.hasHolder:Z
        //   102: ifeq            216
        //   105: aload_0        
        //   106: iconst_0       
        //   107: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.holderClass:Ljava/lang/Class;
        //   110: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   113: astore          10
        //   115: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.accessHolderValueMethod:Ljava/lang/reflect/Method;
        //   118: iload           8
        //   120: ifeq            201
        //   123: ifnonnull       189
        //   126: goto            133
        //   129: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   132: athrow         
        //   133: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.holderClass:Ljava/lang/Class;
        //   136: iconst_0       
        //   137: iconst_0       
        //   138: anewarray       Ljava/lang/Class;
        //   141: lload           4
        //   143: dup2_x1        
        //   144: pop2           
        //   145: iconst_4       
        //   146: anewarray       Ljava/lang/Object;
        //   149: dup_x1         
        //   150: swap           
        //   151: iconst_3       
        //   152: swap           
        //   153: aastore        
        //   154: dup_x2         
        //   155: dup_x2         
        //   156: pop            
        //   157: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   160: iconst_2       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   168: iconst_1       
        //   169: swap           
        //   170: aastore        
        //   171: dup_x1         
        //   172: swap           
        //   173: iconst_0       
        //   174: swap           
        //   175: aastore        
        //   176: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   179: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.accessHolderValueMethod:Ljava/lang/reflect/Method;
        //   182: goto            189
        //   185: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   188: athrow         
        //   189: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.accessHolderValueMethod:Ljava/lang/reflect/Method;
        //   192: aload           10
        //   194: iconst_0       
        //   195: anewarray       Ljava/lang/Object;
        //   198: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   201: astore          9
        //   203: goto            213
        //   206: astore          11
        //   208: aload           11
        //   210: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   213: goto            226
        //   216: aload_0        
        //   217: iconst_0       
        //   218: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //   221: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   224: astore          9
        //   226: lload           6
        //   228: aload           9
        //   230: iconst_2       
        //   231: anewarray       Ljava/lang/Object;
        //   234: dup_x1         
        //   235: swap           
        //   236: iconst_1       
        //   237: swap           
        //   238: aastore        
        //   239: dup_x2         
        //   240: dup_x2         
        //   241: pop            
        //   242: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   245: iconst_0       
        //   246: swap           
        //   247: aastore        
        //   248: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_n:([Ljava/lang/Object;)I
        //   251: ireturn        
        //   252: aload_0        
        //   253: getfield        io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.effectID:I
        //   256: ireturn        
        //    StackMapTable: 00 14 FF 00 36 00 06 07 00 02 07 00 6B 04 04 04 01 00 01 07 00 9D 03 4A 07 00 9D 43 01 45 07 00 9D 03 47 07 00 9D 43 01 00 FF 00 20 00 08 07 00 02 07 00 6B 04 04 04 01 05 07 00 7C 00 01 07 00 9D 03 73 07 00 9D 03 4B 07 00 7C FF 00 04 00 08 07 00 02 07 00 6B 04 04 04 01 07 00 7C 07 00 7C 00 01 07 00 BD 06 FF 00 02 00 07 07 00 02 07 00 6B 04 04 04 01 05 00 00 FF 00 09 00 07 07 00 02 07 00 6B 04 04 04 01 07 00 7C 00 00 FA 00 19 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  123    182    185    189    Ljava/lang/IllegalAccessException;
        //  115    126    129    133    Ljava/lang/IllegalAccessException;
        //  73     88     91     95     Ljava/lang/IllegalAccessException;
        //  58     76     79     83     Ljava/lang/IllegalAccessException;
        //  45     66     69     73     Ljava/lang/IllegalAccessException;
        //  39     51     54     58     Ljava/lang/IllegalAccessException;
        //  189    203    206    213    Ljava/lang/IllegalAccessException;
        //  189    203    206    213    Ljava/lang/reflect/InvocationTargetException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public void Vulcan_R(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: invokevirtual   java/lang/Integer.intValue:()I
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.c:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: lload_2        
        //    30: dup2           
        //    31: ldc2_w          130715233818041
        //    34: lxor           
        //    35: lstore          5
        //    37: dup2           
        //    38: ldc2_w          40238726128893
        //    41: lxor           
        //    42: lstore          7
        //    44: pop2           
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.Vulcan_R:()I
        //    48: istore          9
        //    50: aload_0        
        //    51: iload           9
        //    53: ifeq            218
        //    56: getfield        io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    59: ifnull          210
        //    62: goto            69
        //    65: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.v_1_8_x:Z
        //    72: iload           9
        //    74: ifeq            128
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: lload_2        
        //    85: lconst_0       
        //    86: lcmp           
        //    87: iflt            121
        //    90: ifeq            119
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: aload_0        
        //   101: iconst_1       
        //   102: iload           4
        //   104: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.writeInt:(II)V
        //   107: iload           9
        //   109: ifne            223
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   118: athrow         
        //   119: iload           4
        //   121: goto            128
        //   124: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   127: athrow         
        //   128: lload           5
        //   130: iconst_2       
        //   131: anewarray       Ljava/lang/Object;
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   140: iconst_1       
        //   141: swap           
        //   142: aastore        
        //   143: dup_x1         
        //   144: swap           
        //   145: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   148: iconst_0       
        //   149: swap           
        //   150: aastore        
        //   151: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_n:([Ljava/lang/Object;)Ljava/lang/Object;
        //   154: astore          10
        //   156: aload_0        
        //   157: lload_2        
        //   158: lconst_0       
        //   159: lcmp           
        //   160: ifle            211
        //   163: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //   166: lload           7
        //   168: iconst_0       
        //   169: aload           10
        //   171: iconst_4       
        //   172: anewarray       Ljava/lang/Object;
        //   175: dup_x1         
        //   176: swap           
        //   177: iconst_3       
        //   178: swap           
        //   179: aastore        
        //   180: dup_x1         
        //   181: swap           
        //   182: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   185: iconst_2       
        //   186: swap           
        //   187: aastore        
        //   188: dup_x2         
        //   189: dup_x2         
        //   190: pop            
        //   191: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   194: iconst_1       
        //   195: swap           
        //   196: aastore        
        //   197: dup_x1         
        //   198: swap           
        //   199: iconst_0       
        //   200: swap           
        //   201: aastore        
        //   202: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.Vulcan_u:([Ljava/lang/Object;)V
        //   205: iload           9
        //   207: ifne            223
        //   210: aload_0        
        //   211: goto            218
        //   214: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   217: athrow         
        //   218: iload           4
        //   220: putfield        io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.effectID:I
        //   223: return         
        //    StackMapTable: 00 10 FF 00 41 00 07 07 00 02 07 00 6B 04 01 04 04 01 00 01 07 00 1D 03 4A 07 00 1D 43 01 4B 07 00 1D 03 4E 07 00 1D 03 41 01 42 07 00 1D 43 01 FB 00 51 40 07 00 02 42 07 00 1D 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  50     62     65     69     Ljava/lang/RuntimeException;
        //  56     77     80     84     Ljava/lang/RuntimeException;
        //  69     93     96     100    Ljava/lang/RuntimeException;
        //  84     112    115    119    Ljava/lang/RuntimeException;
        //  100    121    124    128    Ljava/lang/RuntimeException;
        //  156    211    214    218    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0069:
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
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutRemoveEntityEffect.c ^ 0x150956BE3BE4L;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x4842FB5DE25FL;
        final long j = n ^ 0x354C4C5C3FF5L;
        final long n2 = n ^ 0x42E6DDD11BD0L;
        final long n3 = n ^ 0xFC6AA295BC9L;
        final int vulcan_R = Vulcan_R();
        Label_0181: {
            int k = 0;
            Label_0067: {
                int n4;
                try {
                    n4 = (k = (WrappedPacketOutRemoveEntityEffect.v_1_17 ? 1 : 0));
                    if (vulcan_R == 0) {
                        break Label_0067;
                    }
                    if (n4 != 0) {
                        break Label_0067;
                    }
                    break Label_0181;
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                try {
                    if (n4 == 0) {
                        break Label_0181;
                    }
                    k = this.Vulcan_h(new Object[] { n3 });
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
            }
            final Object o = WrappedPacketOutRemoveEntityEffect.packetConstructor.newInstance(this.Vulcan_M(new Object[] { n2 }), NMSUtils.Vulcan_n(new Object[] { k, j }));
            if (vulcan_R != 0) {
                return o;
            }
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        final Object o = WrappedPacketOutRemoveEntityEffect.packetConstructor.newInstance(new Object[0]);
        final WrappedPacketOutRemoveEntityEffect wrappedPacketOutRemoveEntityEffect = new WrappedPacketOutRemoveEntityEffect(new NMSPacket(o));
        wrappedPacketOutRemoveEntityEffect.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { n2 }), l });
        wrappedPacketOutRemoveEntityEffect.Vulcan_R(new Object[] { this.Vulcan_h(new Object[] { n3 }), i });
        return o;
    }
    
    static {
        c = Vulcan_a.a(-8231533885380514107L, 6198919005096481178L, MethodHandles.lookup().lookupClass()).a(126373009531666L);
        final int n = 15;
        WrappedPacketOutRemoveEntityEffect.hasHolder = false;
        Vulcan_x(n);
    }
    
    public static void Vulcan_x(final int vulcan_h) {
        WrappedPacketOutRemoveEntityEffect.Vulcan_h = vulcan_h;
    }
    
    public static int Vulcan_R() {
        return WrappedPacketOutRemoveEntityEffect.Vulcan_h;
    }
    
    public static int Vulcan_e() {
        final int vulcan_R = Vulcan_R();
        try {
            if (vulcan_R == 0) {
                return 66;
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
        return 0;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
