// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.settings;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.HashSet;
import java.util.Set;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInSettings extends WrappedPacket
{
    private static Class chatVisibilityEnumClass;
    private static boolean isLowerThan_v_1_8;
    private static boolean v_1_17;
    private static boolean v_1_18;
    private static final long b;
    
    public WrappedPacketInSettings(final NMSPacket nmsPacket) {
        super(nmsPacket);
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
        //    12: lload_2        
        //    13: dup2           
        //    14: ldc2_w          14527807583746
        //    17: lxor           
        //    18: lstore          4
        //    20: pop2           
        //    21: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings$DisplayedSkinPart.Vulcan_w:()Z
        //    24: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    27: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    30: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    33: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.isLowerThan_v_1_8:Z
        //    36: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    39: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    42: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    45: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.v_1_17:Z
        //    48: istore          6
        //    50: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    53: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_18:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    56: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    59: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.v_1_18:Z
        //    62: ldc             "EnumChatVisibility"
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x1         
        //    69: swap           
        //    70: iconst_0       
        //    71: swap           
        //    72: aastore        
        //    73: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/Class;
        //    76: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.chatVisibilityEnumClass:Ljava/lang/Class;
        //    79: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.chatVisibilityEnumClass:Ljava/lang/Class;
        //    82: iload           6
        //    84: ifne            124
        //    87: ifnonnull       182
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: ldc             "world.entity.player.EnumChatVisibility"
        //    99: iconst_1       
        //   100: anewarray       Ljava/lang/Object;
        //   103: dup_x1         
        //   104: swap           
        //   105: iconst_0       
        //   106: swap           
        //   107: aastore        
        //   108: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/Class;
        //   111: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.chatVisibilityEnumClass:Ljava/lang/Class;
        //   114: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.chatVisibilityEnumClass:Ljava/lang/Class;
        //   117: goto            124
        //   120: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: iload           6
        //   126: ifne            179
        //   129: ifnonnull       182
        //   132: goto            139
        //   135: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: lload           4
        //   141: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityHumanClass:Ljava/lang/Class;
        //   144: ldc             "EnumChatVisibility"
        //   146: iconst_3       
        //   147: anewarray       Ljava/lang/Object;
        //   150: dup_x1         
        //   151: swap           
        //   152: iconst_2       
        //   153: swap           
        //   154: aastore        
        //   155: dup_x1         
        //   156: swap           
        //   157: iconst_1       
        //   158: swap           
        //   159: aastore        
        //   160: dup_x2         
        //   161: dup_x2         
        //   162: pop            
        //   163: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_e:([Ljava/lang/Object;)Ljava/lang/Class;
        //   172: goto            179
        //   175: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.chatVisibilityEnumClass:Ljava/lang/Class;
        //   182: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   185: lload_2        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: iflt            196
        //   191: ifne            218
        //   194: iload           6
        //   196: ifeq            214
        //   199: goto            206
        //   202: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: iconst_0       
        //   207: goto            215
        //   210: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: iconst_1       
        //   215: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings$DisplayedSkinPart.Vulcan_i:(Z)V
        //   218: return         
        //    StackMapTable: 00 10 FF 00 5D 00 05 07 00 02 07 00 4B 04 04 01 00 01 07 00 15 03 56 07 00 15 43 07 00 56 4A 07 00 15 03 63 07 00 15 43 07 00 56 02 4D 01 45 07 00 15 03 43 07 00 15 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  50     90     93     97     Ljava/lang/RuntimeException;
        //  87     117    120    124    Ljava/lang/RuntimeException;
        //  124    132    135    139    Ljava/lang/RuntimeException;
        //  129    172    175    179    Ljava/lang/RuntimeException;
        //  182    199    202    206    Ljava/lang/RuntimeException;
        //  194    210    210    214    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0196:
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
    
    public String Vulcan_S(final Object[] array) {
        return this.readString(0);
    }
    
    public void Vulcan_U(final Object[] array) {
        this.writeString(0, (String)array[0]);
    }
    
    public int Vulcan_C(final Object[] array) {
        final long n = WrappedPacketInSettings.b ^ (long)array[0];
        final boolean vulcan_z = WrappedPacketInSettings$DisplayedSkinPart.Vulcan_z();
        Label_0064: {
            Label_0045: {
                int n2;
                try {
                    final int v_1_17;
                    n2 = (v_1_17 = (WrappedPacketInSettings.v_1_17 ? 1 : 0));
                    if (!vulcan_z) {
                        break Label_0045;
                    }
                    if (n2 == 0) {
                        break Label_0064;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                final boolean v_1_18;
                int v_1_17 = (v_1_18 = WrappedPacketInSettings.v_1_18) ? 1 : 0;
                try {
                    if (!vulcan_z) {
                        return this.readInt(v_1_17);
                    }
                    if (n2 != 0) {
                        break Label_0064;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            int v_1_17 = 1;
            return this.readInt(v_1_17);
        }
        int v_1_17 = 0;
        return this.readInt(v_1_17);
    }
    
    public void Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacketInSettings.b ^ longValue;
        final boolean vulcan_z = WrappedPacketInSettings$DisplayedSkinPart.Vulcan_z();
        int v_1_17 = 0;
        Label_0075: {
            Label_0074: {
                Label_0071: {
                    Label_0055: {
                        int n2;
                        try {
                            n2 = (v_1_17 = (WrappedPacketInSettings.v_1_17 ? 1 : 0));
                            if (!vulcan_z) {
                                break Label_0055;
                            }
                            if (n2 == 0) {
                                break Label_0074;
                            }
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        final boolean v_1_18;
                        v_1_17 = ((v_1_18 = WrappedPacketInSettings.v_1_18) ? 1 : 0);
                        try {
                            if (!vulcan_z) {
                                break Label_0071;
                            }
                            if (n2 != 0) {
                                break Label_0074;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    v_1_17 = 1;
                }
                break Label_0075;
            }
            v_1_17 = 0;
        }
        this.writeInt(v_1_17, intValue);
    }
    
    public WrappedPacketInSettings$ChatVisibility Vulcan_L(final Object[] array) {
        return WrappedPacketInSettings$ChatVisibility.values()[this.readEnumConstant(0, WrappedPacketInSettings.chatVisibilityEnumClass).ordinal()];
    }
    
    public void Vulcan_y(final Object[] array) {
        this.writeEnumConstant(0, EnumUtil.Vulcan_d(new Object[] { WrappedPacketInSettings.chatVisibilityEnumClass, ((WrappedPacketInSettings$ChatVisibility)array[0]).ordinal() }));
    }
    
    public boolean Vulcan_L(final Object[] array) {
        return this.readBoolean(0);
    }
    
    public void Vulcan_q(final Object[] array) {
        this.writeBoolean(0, (boolean)array[0]);
    }
    
    public boolean Vulcan_Y(final Object[] array) {
        final long n = WrappedPacketInSettings.b ^ (long)array[0];
        final boolean vulcan_w = WrappedPacketInSettings$DisplayedSkinPart.Vulcan_w();
        Label_0041: {
            boolean b;
            try {
                final boolean v_1_17;
                b = (v_1_17 = WrappedPacketInSettings.v_1_17);
                if (vulcan_w) {
                    return v_1_17;
                }
                if (b) {
                    break Label_0041;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return this.readBoolean(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return false;
    }
    
    public void Vulcan_W(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long n = WrappedPacketInSettings.b ^ (long)array[1];
        try {
            if (WrappedPacketInSettings.v_1_17) {
                this.writeBoolean(1, booleanValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public boolean Vulcan_N(final Object[] array) {
        final long n = WrappedPacketInSettings.b ^ (long)array[0];
        final boolean vulcan_w = WrappedPacketInSettings$DisplayedSkinPart.Vulcan_w();
        Label_0041: {
            boolean b;
            try {
                final boolean v_1_18;
                b = (v_1_18 = WrappedPacketInSettings.v_1_18);
                if (vulcan_w) {
                    return v_1_18;
                }
                if (b) {
                    break Label_0041;
                }
                return true;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return this.readBoolean(2);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return true;
    }
    
    public void Vulcan_d(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = WrappedPacketInSettings.b ^ longValue;
        try {
            if (WrappedPacketInSettings.v_1_18) {
                this.writeBoolean(2, booleanValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public byte Vulcan_b(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings$DisplayedSkinPart.Vulcan_w:()Z
        //    21: iconst_0       
        //    22: istore          5
        //    24: istore          4
        //    26: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.isLowerThan_v_1_8:Z
        //    29: iload           4
        //    31: ifne            56
        //    34: ifeq            100
        //    37: goto            44
        //    40: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    43: athrow         
        //    44: aload_0        
        //    45: iconst_1       
        //    46: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.readBoolean:(I)Z
        //    49: goto            56
        //    52: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    55: athrow         
        //    56: istore          6
        //    58: iload           6
        //    60: iload           4
        //    62: ifne            87
        //    65: ifeq            89
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: iload           5
        //    77: iconst_1       
        //    78: ior            
        //    79: i2b            
        //    80: goto            87
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: istore          5
        //    89: iload           4
        //    91: lload_2        
        //    92: lconst_0       
        //    93: lcmp           
        //    94: iflt            163
        //    97: ifeq            161
        //   100: aload_0        
        //   101: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.v_1_17:Z
        //   104: iload           4
        //   106: lload_2        
        //   107: lconst_0       
        //   108: lcmp           
        //   109: ifle            137
        //   112: ifne            135
        //   115: goto            122
        //   118: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: ifeq            154
        //   125: goto            132
        //   128: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   131: athrow         
        //   132: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.v_1_18:Z
        //   135: iload           4
        //   137: ifne            151
        //   140: ifne            154
        //   143: goto            150
        //   146: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: iconst_2       
        //   151: goto            155
        //   154: iconst_1       
        //   155: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.readInt:(I)I
        //   158: i2b            
        //   159: istore          5
        //   161: iload           5
        //   163: ireturn        
        //    StackMapTable: 00 17 FF 00 28 00 05 07 00 02 07 00 4B 04 01 01 00 01 07 00 15 03 47 07 00 15 43 01 FF 00 0E 00 06 07 00 02 07 00 4B 04 01 01 01 00 01 07 00 15 03 47 07 00 15 43 01 01 FA 00 0A 51 07 00 15 FF 00 03 00 05 07 00 02 07 00 4B 04 01 01 00 02 07 00 02 01 45 07 00 15 43 07 00 02 FF 00 02 00 05 07 00 02 07 00 4B 04 01 01 00 02 07 00 02 01 FF 00 01 00 05 07 00 02 07 00 4B 04 01 01 00 03 07 00 02 01 01 48 07 00 15 43 07 00 02 FF 00 00 00 05 07 00 02 07 00 4B 04 01 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 4B 04 01 01 00 02 07 00 02 01 05 41 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  26     37     40     44     Ljava/lang/RuntimeException;
        //  34     49     52     56     Ljava/lang/RuntimeException;
        //  58     68     71     75     Ljava/lang/RuntimeException;
        //  65     80     83     87     Ljava/lang/RuntimeException;
        //  89     115    118    122    Ljava/lang/RuntimeException;
        //  100    125    128    132    Ljava/lang/RuntimeException;
        //  135    143    146    150    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0100:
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
    
    public void Vulcan_X(final Object[] p0) {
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
        //    10: istore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings$DisplayedSkinPart.Vulcan_w:()Z
        //    31: istore          5
        //    33: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.isLowerThan_v_1_8:Z
        //    36: iload           5
        //    38: ifne            61
        //    41: ifeq            115
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    50: athrow         
        //    51: iload_2        
        //    52: iconst_1       
        //    53: iand           
        //    54: goto            61
        //    57: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: iload           5
        //    63: lload_3        
        //    64: lconst_0       
        //    65: lcmp           
        //    66: iflt            73
        //    69: ifne            91
        //    72: iconst_1       
        //    73: if_icmpne       94
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: iconst_1       
        //    84: goto            91
        //    87: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: goto            95
        //    94: iconst_0       
        //    95: istore          6
        //    97: aload_0        
        //    98: iconst_1       
        //    99: iload           6
        //   101: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.writeBoolean:(IZ)V
        //   104: lload_3        
        //   105: lconst_0       
        //   106: lcmp           
        //   107: iflt            115
        //   110: iload           5
        //   112: ifeq            174
        //   115: aload_0        
        //   116: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.v_1_17:Z
        //   119: iload           5
        //   121: lload_3        
        //   122: lconst_0       
        //   123: lcmp           
        //   124: ifle            152
        //   127: ifne            150
        //   130: goto            137
        //   133: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: ifeq            169
        //   140: goto            147
        //   143: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.v_1_18:Z
        //   150: iload           5
        //   152: ifne            166
        //   155: ifne            169
        //   158: goto            165
        //   161: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: iconst_2       
        //   166: goto            170
        //   169: iconst_1       
        //   170: iload_2        
        //   171: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/settings/WrappedPacketInSettings.writeInt:(II)V
        //   174: return         
        //    StackMapTable: 00 18 FF 00 2F 00 05 07 00 02 07 00 4B 01 04 01 00 01 07 00 15 03 45 07 00 15 43 01 FF 00 0B 00 05 07 00 02 07 00 4B 01 04 01 00 02 01 01 45 07 00 15 03 43 07 00 15 43 01 02 40 01 13 51 07 00 15 FF 00 03 00 05 07 00 02 07 00 4B 01 04 01 00 02 07 00 02 01 45 07 00 15 43 07 00 02 FF 00 02 00 05 07 00 02 07 00 4B 01 04 01 00 02 07 00 02 01 FF 00 01 00 05 07 00 02 07 00 4B 01 04 01 00 03 07 00 02 01 01 48 07 00 15 43 07 00 02 FF 00 00 00 05 07 00 02 07 00 4B 01 04 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 4B 01 04 01 00 02 07 00 02 01 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     44     47     51     Ljava/lang/RuntimeException;
        //  41     54     57     61     Ljava/lang/RuntimeException;
        //  61     76     79     83     Ljava/lang/RuntimeException;
        //  72     84     87     91     Ljava/lang/RuntimeException;
        //  97     130    133    137    Ljava/lang/RuntimeException;
        //  115    140    143    147    Ljava/lang/RuntimeException;
        //  150    158    161    165    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0073:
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
    public Set Vulcan_c(final Object[] array) {
        final long n = WrappedPacketInSettings.b ^ (long)array[0];
        final long l = n ^ 0x7E38D2022FDFL;
        final HashSet set = new HashSet();
        final byte vulcan_b = this.Vulcan_b(new Object[] { l });
        final boolean vulcan_w = WrappedPacketInSettings$DisplayedSkinPart.Vulcan_w();
        final WrappedPacketInSettings$DisplayedSkinPart[] values = WrappedPacketInSettings$DisplayedSkinPart.values();
        final int length = values.length;
        final boolean b = vulcan_w;
        int i = 0;
    Label_0075:
        while (i < length) {
            int n2 = 0;
            while (true) {
                final WrappedPacketInSettings$DisplayedSkinPart wrappedPacketInSettings$DisplayedSkinPart = values[i];
                while (true) {
                    boolean b2 = false;
                    Label_0143: {
                        Label_0123: {
                            try {
                                b2 = b;
                                if (n < 0L) {
                                    break Label_0143;
                                }
                                if (n2 != 0) {
                                    break Label_0143;
                                }
                                final byte b3 = vulcan_b;
                                final WrappedPacketInSettings$DisplayedSkinPart wrappedPacketInSettings$DisplayedSkinPart2 = wrappedPacketInSettings$DisplayedSkinPart;
                                final byte b4 = wrappedPacketInSettings$DisplayedSkinPart2.maskFlag;
                                final int n3 = b3 & b4;
                                final WrappedPacketInSettings$DisplayedSkinPart wrappedPacketInSettings$DisplayedSkinPart3 = wrappedPacketInSettings$DisplayedSkinPart;
                                final byte b5 = wrappedPacketInSettings$DisplayedSkinPart3.maskFlag;
                                if (n3 == b5) {
                                    break Label_0123;
                                }
                                break Label_0123;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                final byte b3 = vulcan_b;
                                final WrappedPacketInSettings$DisplayedSkinPart wrappedPacketInSettings$DisplayedSkinPart2 = wrappedPacketInSettings$DisplayedSkinPart;
                                final byte b4 = wrappedPacketInSettings$DisplayedSkinPart2.maskFlag;
                                final int n3 = b3 & b4;
                                final WrappedPacketInSettings$DisplayedSkinPart wrappedPacketInSettings$DisplayedSkinPart3 = wrappedPacketInSettings$DisplayedSkinPart;
                                final byte b5 = wrappedPacketInSettings$DisplayedSkinPart3.maskFlag;
                                if (n3 == b5) {
                                    set.add(wrappedPacketInSettings$DisplayedSkinPart);
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        ++i;
                    }
                    if (!b2) {
                        continue Label_0075;
                    }
                    int vulcan_K = AbstractCheck.Vulcan_K();
                    final int n4;
                    n2 = (n4 = ++vulcan_K);
                    if (n >= 0L) {
                        break;
                    }
                    continue;
                }
            }
            AbstractCheck.Vulcan_y(n2);
            break;
        }
        return set;
    }
    
    public void Vulcan_V(final Object[] array) {
        final Set set = (Set)array[0];
        final long n = WrappedPacketInSettings.b ^ (long)array[1];
        final long l = n ^ 0x1FE5EC39E21CL;
        final boolean vulcan_w = WrappedPacketInSettings$DisplayedSkinPart.Vulcan_w();
        byte i = 0;
        final boolean b = vulcan_w;
        final Iterator iterator = set.iterator();
    Label_0052:
        while (iterator.hasNext()) {
            i |= ((WrappedPacketInSettings$DisplayedSkinPart)iterator.next()).maskFlag;
            try {
                do {
                    final boolean b2 = b;
                    if (n > 0L && b2) {
                        return;
                    }
                    if (b2) {
                        continue;
                    }
                    continue Label_0052;
                } while (n <= 0L);
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            break;
        }
        this.Vulcan_X(new Object[] { i, l });
    }
    
    static {
        b = Vulcan_a.a(6788915292052895649L, -6512756941470480138L, MethodHandles.lookup().lookupClass()).a(80268740893251L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
