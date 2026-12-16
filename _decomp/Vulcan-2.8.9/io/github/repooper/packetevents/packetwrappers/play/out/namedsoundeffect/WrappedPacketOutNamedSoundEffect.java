// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.namedsoundeffect;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import java.util.Optional;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import me.frep.vulcan.spigot.check.AbstractCheck;
import ac.vulcan.anticheat.Vulcan_Qh;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutNamedSoundEffect extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_9;
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private static Constructor soundEffectConstructor;
    private static Class enumSoundCategoryClass;
    private static boolean soundEffectVarExists;
    private static float pitchMultiplier;
    private String soundEffectName;
    private WrappedPacketOutNamedSoundEffect$SoundCategory soundCategory;
    private Vector3d effectPosition;
    private float volume;
    private float pitch;
    private static final long b;
    
    public WrappedPacketOutNamedSoundEffect(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutNamedSoundEffect(final String soundEffectName, @Vulcan_Qh final WrappedPacketOutNamedSoundEffect$SoundCategory soundCategory, final Vector3d effectPosition, final float volume, final float pitch) {
        this.soundEffectName = soundEffectName;
        this.soundCategory = soundCategory;
        this.effectPosition = effectPosition;
        this.volume = volume;
        this.pitch = pitch;
    }
    
    public WrappedPacketOutNamedSoundEffect(final String soundEffectName, @Vulcan_Qh final WrappedPacketOutNamedSoundEffect$SoundCategory soundCategory, final double n, final double n2, final double n3, final float volume, final float pitch) {
        final long n4 = WrappedPacketOutNamedSoundEffect.b ^ 0x3EABBAB3EED8L;
        this.soundEffectName = soundEffectName;
        final int vulcan_b = WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b();
        this.soundCategory = soundCategory;
        this.effectPosition = new Vector3d(n, n2, n3);
        this.volume = volume;
        int n5 = vulcan_b;
        try {
            this.pitch = pitch;
            if (AbstractCheck.Vulcan_U() == 0) {
                WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_I(++n5);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] p0) {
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
        //    12: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b:()I
        //    15: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    18: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    21: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    24: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.v_1_9:Z
        //    27: istore          4
        //    29: lload_2        
        //    30: lconst_0       
        //    31: lcmp           
        //    32: iflt            52
        //    35: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    38: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    41: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    44: iload           4
        //    46: ifeq            73
        //    49: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.v_1_17:Z
        //    52: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.soundEffectClass:Ljava/lang/Class;
        //    55: ifnull          76
        //    58: goto            65
        //    61: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: iconst_1       
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: goto            77
        //    76: iconst_0       
        //    77: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.soundEffectVarExists:Z
        //    80: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.soundEffectVarExists:Z
        //    83: iload           4
        //    85: lload_2        
        //    86: lconst_0       
        //    87: lcmp           
        //    88: ifle            222
        //    91: ifeq            214
        //    94: ifeq            205
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: ldc             "SoundCategory"
        //   106: iconst_1       
        //   107: anewarray       Ljava/lang/Object;
        //   110: dup_x1         
        //   111: swap           
        //   112: iconst_0       
        //   113: swap           
        //   114: aastore        
        //   115: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/Class;
        //   118: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.enumSoundCategoryClass:Ljava/lang/Class;
        //   121: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.enumSoundCategoryClass:Ljava/lang/Class;
        //   124: iload           4
        //   126: lload_2        
        //   127: lconst_0       
        //   128: lcmp           
        //   129: iflt            180
        //   132: ifeq            179
        //   135: goto            142
        //   138: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   141: athrow         
        //   142: ifnonnull       176
        //   145: goto            152
        //   148: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   151: athrow         
        //   152: ldc             "sounds.SoundCategory"
        //   154: iconst_1       
        //   155: anewarray       Ljava/lang/Object;
        //   158: dup_x1         
        //   159: swap           
        //   160: iconst_0       
        //   161: swap           
        //   162: aastore        
        //   163: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/Class;
        //   166: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.enumSoundCategoryClass:Ljava/lang/Class;
        //   169: goto            176
        //   172: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   175: athrow         
        //   176: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.soundEffectClass:Ljava/lang/Class;
        //   179: iconst_1       
        //   180: anewarray       Ljava/lang/Class;
        //   183: dup            
        //   184: iconst_0       
        //   185: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //   188: aastore        
        //   189: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   192: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.soundEffectConstructor:Ljava/lang/reflect/Constructor;
        //   195: goto            205
        //   198: astore          5
        //   200: aload           5
        //   202: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   205: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   208: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9_4:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   211: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   214: lload_2        
        //   215: lconst_0       
        //   216: lcmp           
        //   217: iflt            252
        //   220: iload           4
        //   222: ifeq            252
        //   225: ifeq            243
        //   228: goto            235
        //   231: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   234: athrow         
        //   235: fconst_1       
        //   236: goto            266
        //   239: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   242: athrow         
        //   243: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   246: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   249: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   252: ifeq            264
        //   255: ldc             63.5
        //   257: goto            266
        //   260: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   263: athrow         
        //   264: ldc             63.0
        //   266: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.pitchMultiplier:F
        //   269: iload           4
        //   271: lload_2        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: iflt            358
        //   277: ifeq            350
        //   280: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.v_1_17:Z
        //   283: ifeq            361
        //   286: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.NAMED_SOUND_EFFECT:Ljava/lang/Class;
        //   289: bipush          7
        //   291: anewarray       Ljava/lang/Class;
        //   294: dup            
        //   295: iconst_0       
        //   296: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.soundEffectClass:Ljava/lang/Class;
        //   299: aastore        
        //   300: dup            
        //   301: iconst_1       
        //   302: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.enumSoundCategoryClass:Ljava/lang/Class;
        //   305: aastore        
        //   306: dup            
        //   307: iconst_2       
        //   308: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   311: aastore        
        //   312: dup            
        //   313: iconst_3       
        //   314: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   317: aastore        
        //   318: dup            
        //   319: iconst_4       
        //   320: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   323: aastore        
        //   324: dup            
        //   325: iconst_5       
        //   326: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //   329: aastore        
        //   330: dup            
        //   331: bipush          6
        //   333: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //   336: aastore        
        //   337: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   340: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.packetConstructor:Ljava/lang/reflect/Constructor;
        //   343: goto            350
        //   346: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   349: athrow         
        //   350: lload_2        
        //   351: lconst_0       
        //   352: lcmp           
        //   353: ifle            374
        //   356: iload           4
        //   358: ifne            381
        //   361: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.NAMED_SOUND_EFFECT:Ljava/lang/Class;
        //   364: iconst_0       
        //   365: anewarray       Ljava/lang/Class;
        //   368: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   371: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.packetConstructor:Ljava/lang/reflect/Constructor;
        //   374: goto            381
        //   377: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   380: athrow         
        //   381: goto            391
        //   384: astore          5
        //   386: aload           5
        //   388: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   391: return         
        //    StackMapTable: 00 26 FD 00 34 04 01 48 07 00 54 03 43 07 00 54 43 01 02 40 01 56 07 00 54 03 61 07 00 54 43 07 00 7F 45 07 00 54 03 53 07 00 54 03 42 07 00 7F FF 00 00 00 04 07 00 02 07 00 86 04 01 00 02 07 00 7F 01 51 07 00 54 06 48 01 FF 00 07 00 04 07 00 02 07 00 86 04 01 00 02 01 01 48 07 00 54 03 43 07 00 54 03 48 01 47 07 00 54 03 41 02 F7 00 4F 07 00 54 03 47 01 02 0C 42 07 00 54 03 42 07 00 54 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  142    169    172    176    Ljava/lang/NoSuchMethodException;
        //  104    145    148    152    Ljava/lang/NoSuchMethodException;
        //  94     135    138    142    Ljava/lang/NoSuchMethodException;
        //  77     97     100    104    Ljava/lang/NoSuchMethodException;
        //  49     66     69     73     Ljava/lang/NoSuchMethodException;
        //  29     58     61     65     Ljava/lang/NoSuchMethodException;
        //  176    195    198    205    Ljava/lang/NoSuchMethodException;
        //  350    374    377    381    Ljava/lang/NoSuchMethodException;
        //  280    343    346    350    Ljava/lang/NoSuchMethodException;
        //  252    260    260    264    Ljava/lang/NoSuchMethodException;
        //  225    239    239    243    Ljava/lang/NoSuchMethodException;
        //  214    228    231    235    Ljava/lang/NoSuchMethodException;
        //  269    381    384    391    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0052:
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
    
    public String Vulcan_e(final Object[] array) {
        final long l = WrappedPacketOutNamedSoundEffect.b ^ (long)array[0] ^ 0x67E10A4B6A47L;
        final int vulcan_W = WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_W();
        Label_0128: {
            Label_0051: {
                try {
                    final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = this;
                    if (vulcan_W != 0) {
                        return wrappedPacketOutNamedSoundEffect.soundEffectName;
                    }
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket != null) {
                        break Label_0051;
                    }
                    break Label_0128;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket == null) {
                        break Label_0128;
                    }
                    if (!WrappedPacketOutNamedSoundEffect.soundEffectVarExists) {
                        return this.readString(0);
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return new WrappedPacket(new NMSPacket(this.readObject(0, NMSUtils.soundEffectClass))).Vulcan_V(new Object[] { l, 0 });
        }
        final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = this;
        return wrappedPacketOutNamedSoundEffect.soundEffectName;
    }
    
    public void Vulcan_e(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          19039895289547
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b:()I
        //    37: istore          7
        //    39: aload_0        
        //    40: iload           7
        //    42: ifeq            202
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          194
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.soundEffectVarExists:Z
        //    61: lload_3        
        //    62: lconst_0       
        //    63: lcmp           
        //    64: ifle            184
        //    67: ifeq            176
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_2        
        //    78: iconst_1       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x1         
        //    83: swap           
        //    84: iconst_0       
        //    85: swap           
        //    86: aastore        
        //    87: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_B:([Ljava/lang/Object;)Ljava/lang/Object;
        //    90: astore          8
        //    92: aconst_null    
        //    93: astore          9
        //    95: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.soundEffectConstructor:Ljava/lang/reflect/Constructor;
        //    98: iconst_1       
        //    99: anewarray       Ljava/lang/Object;
        //   102: dup            
        //   103: iconst_0       
        //   104: aload           8
        //   106: aastore        
        //   107: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   110: astore          9
        //   112: goto            122
        //   115: astore          10
        //   117: aload           10
        //   119: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   122: aload_0        
        //   123: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.soundEffectClass:Ljava/lang/Class;
        //   126: lload           5
        //   128: iconst_0       
        //   129: aload           9
        //   131: iconst_4       
        //   132: anewarray       Ljava/lang/Object;
        //   135: dup_x1         
        //   136: swap           
        //   137: iconst_3       
        //   138: swap           
        //   139: aastore        
        //   140: dup_x1         
        //   141: swap           
        //   142: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   145: iconst_2       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x2         
        //   149: dup_x2         
        //   150: pop            
        //   151: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   154: iconst_1       
        //   155: swap           
        //   156: aastore        
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_0       
        //   160: swap           
        //   161: aastore        
        //   162: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.Vulcan_u:([Ljava/lang/Object;)V
        //   165: iload           7
        //   167: lload_3        
        //   168: lconst_0       
        //   169: lcmp           
        //   170: ifle            184
        //   173: ifne            206
        //   176: aload_0        
        //   177: iconst_0       
        //   178: aload_2        
        //   179: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.writeString:(ILjava/lang/String;)V
        //   182: iload           7
        //   184: ifne            206
        //   187: goto            194
        //   190: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   193: athrow         
        //   194: aload_0        
        //   195: goto            202
        //   198: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   201: athrow         
        //   202: aload_2        
        //   203: putfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.soundEffectName:Ljava/lang/String;
        //   206: return         
        //    StackMapTable: 00 0D FF 00 36 00 06 07 00 02 07 00 86 07 00 4C 04 04 01 00 01 07 00 D4 03 4E 07 00 D4 03 FF 00 25 00 08 07 00 02 07 00 86 07 00 4C 04 04 01 07 00 77 07 00 77 00 01 07 00 E5 06 F9 00 35 47 01 45 07 00 D4 03 43 07 00 D4 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  45     70     73     77     Ljava/lang/InstantiationException;
        //  39     51     54     58     Ljava/lang/InstantiationException;
        //  95     112    115    122    Ljava/lang/InstantiationException;
        //  95     112    115    122    Ljava/lang/IllegalAccessException;
        //  95     112    115    122    Ljava/lang/reflect/InvocationTargetException;
        //  122    187    190    194    Ljava/lang/InstantiationException;
        //  176    195    198    202    Ljava/lang/InstantiationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0176:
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
    
    public Optional Vulcan_K(final Object[] array) {
        final long n = WrappedPacketOutNamedSoundEffect.b ^ (long)array[0];
        final int vulcan_W = WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_W();
        Label_0078: {
            Label_0042: {
                try {
                    if (!WrappedPacketOutNamedSoundEffect.v_1_9) {
                        return Optional.empty();
                    }
                    final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = this;
                    final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect2 = this;
                    final int n2 = vulcan_W;
                    if (n2 == 0) {
                        break Label_0042;
                    }
                    return Optional.of(wrappedPacketOutNamedSoundEffect.soundCategory);
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = this;
                    final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect2 = this;
                    final int n2 = vulcan_W;
                    if (n2 != 0) {
                        return Optional.of(wrappedPacketOutNamedSoundEffect.soundCategory);
                    }
                    if (wrappedPacketOutNamedSoundEffect2.packet == null) {
                        break Label_0078;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return Optional.ofNullable(WrappedPacketOutNamedSoundEffect$SoundCategory.values()[this.readEnumConstant(0, WrappedPacketOutNamedSoundEffect.enumSoundCategoryClass).ordinal()]);
        }
        final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = this;
        return Optional.of(wrappedPacketOutNamedSoundEffect.soundCategory);
    }
    
    public void Vulcan_m(final Object[] array) {
        final WrappedPacketOutNamedSoundEffect$SoundCategory soundCategory = (WrappedPacketOutNamedSoundEffect$SoundCategory)array[0];
        final long n = WrappedPacketOutNamedSoundEffect.b ^ (long)array[1];
        final int vulcan_W = WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_W();
        try {
            if (!WrappedPacketOutNamedSoundEffect.v_1_9) {
                return;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = null;
        Label_0107: {
            try {
                wrappedPacketOutNamedSoundEffect = this;
                if (vulcan_W != 0) {
                    break Label_0107;
                }
                if (this.packet == null) {
                    break Label_0107;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
            final Enum vulcan_d = EnumUtil.Vulcan_d(new Object[] { WrappedPacketOutNamedSoundEffect.enumSoundCategoryClass, soundCategory.ordinal() });
            try {
                wrappedPacketOutNamedSoundEffect = this;
                if (n >= 0L) {
                    this.writeEnumConstant(0, vulcan_d);
                    if (vulcan_W == 0) {
                        return;
                    }
                    wrappedPacketOutNamedSoundEffect = this;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        wrappedPacketOutNamedSoundEffect.soundCategory = soundCategory;
    }
    
    public Vector3d Vulcan_E(final Object[] array) {
        final long n = WrappedPacketOutNamedSoundEffect.b ^ (long)array[0];
        final int vulcan_b = WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b();
        Label_0092: {
            try {
                final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = this;
                if (vulcan_b == 0) {
                    return wrappedPacketOutNamedSoundEffect.effectPosition;
                }
                if (this.packet == null) {
                    break Label_0092;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return new Vector3d(this.readInt(0) / 8.0, this.readInt(1) / 8.0, this.readInt(2) / 8.0);
        }
        final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = this;
        return wrappedPacketOutNamedSoundEffect.effectPosition;
    }
    
    public void Vulcan_X(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b:()I
        //    28: istore          5
        //    30: aload_0        
        //    31: iload           5
        //    33: ifeq            111
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          103
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_0        
        //    50: iconst_0       
        //    51: aload_2        
        //    52: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    55: ldc2_w          8.0
        //    58: ddiv           
        //    59: d2i            
        //    60: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.writeInt:(II)V
        //    63: aload_0        
        //    64: iconst_1       
        //    65: aload_2        
        //    66: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    69: ldc2_w          8.0
        //    72: ddiv           
        //    73: d2i            
        //    74: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.writeInt:(II)V
        //    77: aload_0        
        //    78: iconst_2       
        //    79: aload_2        
        //    80: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //    83: ldc2_w          8.0
        //    86: ddiv           
        //    87: d2i            
        //    88: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.writeInt:(II)V
        //    91: iload           5
        //    93: ifne            115
        //    96: goto            103
        //    99: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   102: athrow         
        //   103: aload_0        
        //   104: goto            111
        //   107: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   110: athrow         
        //   111: aload_2        
        //   112: putfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.effectPosition:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   115: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 86 07 00 3E 04 01 00 01 07 00 32 03 71 07 00 32 03 43 07 00 32 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  36     96     99     103    Ljava/lang/RuntimeException;
        //  49     104    107    111    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0049:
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
    
    public float Vulcan_S(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b:()I
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifeq            78
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          77
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: aload_0        
        //    43: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.v_1_17:Z
        //    46: iload           4
        //    48: ifeq            69
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: ifeq            72
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: iconst_1       
        //    69: goto            73
        //    72: iconst_0       
        //    73: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.readFloat:(I)F
        //    76: freturn        
        //    77: aload_0        
        //    78: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.volume:F
        //    81: freturn        
        //    StackMapTable: 00 0B FF 00 26 00 04 07 00 02 07 00 86 04 01 00 01 07 00 32 03 4B 07 00 32 FF 00 03 00 04 07 00 02 07 00 86 04 01 00 02 07 00 02 01 45 07 00 32 43 07 00 02 FF 00 00 00 04 07 00 02 07 00 86 04 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 04 07 00 02 07 00 86 04 01 00 02 07 00 02 01 03 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     51     54     58     Ljava/lang/RuntimeException;
        //  42     61     64     68     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0042:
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
    
    public void Vulcan_L(final Object[] p0) {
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
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifeq            102
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          94
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.v_1_17:Z
        //    57: iload           5
        //    59: ifeq            80
        //    62: goto            69
        //    65: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: ifeq            83
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: fload           4
        //    86: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.writeFloat:(IF)V
        //    89: iload           5
        //    91: ifne            107
        //    94: aload_0        
        //    95: goto            102
        //    98: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: fload           4
        //   104: putfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.volume:F
        //   107: return         
        //    StackMapTable: 00 0D FF 00 31 00 05 07 00 02 07 00 86 04 02 01 00 01 07 00 32 03 4B 07 00 32 FF 00 03 00 05 07 00 02 07 00 86 04 02 01 00 02 07 00 02 01 45 07 00 32 43 07 00 02 FF 00 00 00 05 07 00 02 07 00 86 04 02 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 86 04 02 01 00 02 07 00 02 01 09 43 07 00 32 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     62     65     69     Ljava/lang/RuntimeException;
        //  53     72     75     79     Ljava/lang/RuntimeException;
        //  84     95     98     102    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    public float Vulcan_I(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b:()I
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifeq            120
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          119
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    45: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_10:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    48: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    51: iload           4
        //    53: ifeq            85
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    62: athrow         
        //    63: ifeq            91
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aload_0        
        //    74: iconst_3       
        //    75: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.readInt:(I)I
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    84: athrow         
        //    85: i2f            
        //    86: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.pitchMultiplier:F
        //    89: fdiv           
        //    90: freturn        
        //    91: aload_0        
        //    92: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.v_1_17:Z
        //    95: iload           4
        //    97: ifeq            111
        //   100: ifeq            114
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: iconst_2       
        //   111: goto            115
        //   114: iconst_1       
        //   115: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.readFloat:(I)F
        //   118: freturn        
        //   119: aload_0        
        //   120: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.pitch:F
        //   123: freturn        
        //    StackMapTable: 00 10 FF 00 26 00 04 07 00 02 07 00 86 04 01 00 01 07 00 32 03 50 07 00 32 43 01 45 07 00 32 03 47 07 00 32 43 01 05 4E 07 00 32 43 07 00 02 FF 00 00 00 04 07 00 02 07 00 86 04 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 04 07 00 02 07 00 86 04 01 00 02 07 00 02 01 03 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     56     59     63     Ljava/lang/RuntimeException;
        //  42     66     69     73     Ljava/lang/RuntimeException;
        //  63     78     81     85     Ljava/lang/RuntimeException;
        //  91     103    106    110    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0042:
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
    
    public void Vulcan_r(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Float;
        //     7: invokevirtual   java/lang/Float.floatValue:()F
        //    10: fstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b:()I
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            148
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          140
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: lload_3        
        //    53: lconst_0       
        //    54: lcmp           
        //    55: iflt            100
        //    58: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    61: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_10:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    64: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    67: ifeq            100
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_0        
        //    78: iconst_1       
        //    79: fload_2        
        //    80: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.pitchMultiplier:F
        //    83: fmul           
        //    84: f2i            
        //    85: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.writeInt:(II)V
        //    88: iload           5
        //    90: ifne            152
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: aload_0        
        //   101: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.v_1_17:Z
        //   104: iload           5
        //   106: ifeq            127
        //   109: goto            116
        //   112: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   115: athrow         
        //   116: ifeq            130
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   125: athrow         
        //   126: iconst_2       
        //   127: goto            131
        //   130: iconst_1       
        //   131: fload_2        
        //   132: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.writeFloat:(IF)V
        //   135: iload           5
        //   137: ifne            152
        //   140: aload_0        
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: fload_2        
        //   149: putfield        io/github/repooper/packetevents/packetwrappers/play/out/namedsoundeffect/WrappedPacketOutNamedSoundEffect.pitch:F
        //   152: return         
        //    StackMapTable: 00 11 FF 00 30 00 05 07 00 02 07 00 86 02 04 01 00 01 07 00 32 03 54 07 00 32 03 52 07 00 32 03 4B 07 00 32 FF 00 03 00 05 07 00 02 07 00 86 02 04 01 00 02 07 00 02 01 45 07 00 32 43 07 00 02 FF 00 00 00 05 07 00 02 07 00 86 02 04 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 86 02 04 01 00 02 07 00 02 01 08 43 07 00 32 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     70     73     77     Ljava/lang/RuntimeException;
        //  52     93     96     100    Ljava/lang/RuntimeException;
        //  77     109    112    116    Ljava/lang/RuntimeException;
        //  100    119    122    126    Ljava/lang/RuntimeException;
        //  131    141    144    148    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0052:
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
        final long n = WrappedPacketOutNamedSoundEffect.b ^ 0x3F155DA83725L;
        final long l = n ^ 0x57972C8034A8L;
        final long i = n ^ 0x4968153D1076L;
        final long n2 = n ^ 0xAC9155862E6L;
        final long n3 = n ^ 0x272AD9D05E74L;
        final long j = n ^ 0x618DCC5C0644L;
        final long k = n ^ 0x2A2AD4CE4AA9L;
        final long n4 = n ^ 0x3D4111256625L;
        final long n5 = n ^ 0x35EF510B7439L;
        final long n6 = n ^ 0x7E36575D924FL;
        final long m = n ^ 0x495CF17F4C9CL;
        final int vulcan_b = WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_b();
        if (WrappedPacketOutNamedSoundEffect.v_1_17) {
            final Object instance = WrappedPacketOutNamedSoundEffect.soundEffectConstructor.newInstance(NMSUtils.Vulcan_B(new Object[] { this.Vulcan_e(new Object[] { n2 }) }));
            final Enum vulcan_d = EnumUtil.Vulcan_d(new Object[] { WrappedPacketOutNamedSoundEffect.enumSoundCategoryClass, this.Vulcan_K(new Object[] { n5 }).get().ordinal() });
            final Vector3d vulcan_E = this.Vulcan_E(new Object[] { n4 });
            final Object o = WrappedPacketOutNamedSoundEffect.packetConstructor.newInstance(instance, vulcan_d, vulcan_E.x, vulcan_E.y, vulcan_E.z, this.Vulcan_S(new Object[] { n6 }), this.Vulcan_I(new Object[] { n3 }));
            if (vulcan_b != 0) {
                return o;
            }
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        final Object o = WrappedPacketOutNamedSoundEffect.packetConstructor.newInstance(new Object[0]);
        final WrappedPacketOutNamedSoundEffect wrappedPacketOutNamedSoundEffect = new WrappedPacketOutNamedSoundEffect(new NMSPacket(o));
        Label_0574: {
            Label_0426: {
                try {
                    wrappedPacketOutNamedSoundEffect.Vulcan_e(new Object[] { this.Vulcan_e(new Object[] { n2 }), l });
                    if (vulcan_b == 0) {
                        break Label_0574;
                    }
                    final boolean b = WrappedPacketOutNamedSoundEffect.soundEffectVarExists;
                    if (b) {
                        break Label_0426;
                    }
                    break Label_0426;
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = WrappedPacketOutNamedSoundEffect.soundEffectVarExists;
                    if (b) {
                        wrappedPacketOutNamedSoundEffect.Vulcan_m(new Object[] { this.Vulcan_K(new Object[] { n5 }).get(), k });
                    }
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
            }
            wrappedPacketOutNamedSoundEffect.Vulcan_X(new Object[] { this.Vulcan_E(new Object[] { n4 }), j });
            wrappedPacketOutNamedSoundEffect.Vulcan_r(new Object[] { this.Vulcan_I(new Object[] { n3 }), m });
        }
        wrappedPacketOutNamedSoundEffect.Vulcan_L(new Object[] { i, this.Vulcan_S(new Object[] { n6 }) });
        return o;
    }
    
    static {
        b = Vulcan_a.a(8704205522972795866L, -2521439667958645448L, MethodHandles.lookup().lookupClass()).a(267843748391113L);
        WrappedPacketOutNamedSoundEffect.pitchMultiplier = 63.0f;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
