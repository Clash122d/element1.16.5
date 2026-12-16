// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.entityaction;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import ac.vulcan.anticheat.Vulcan_Qh;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket$SupportedVersions;

public enum WrappedPacketInEntityAction$PlayerAction
{
    public static final WrappedPacketInEntityAction$PlayerAction START_SNEAKING;
    public static final WrappedPacketInEntityAction$PlayerAction STOP_SNEAKING;
    public static final WrappedPacketInEntityAction$PlayerAction STOP_SLEEPING;
    public static final WrappedPacketInEntityAction$PlayerAction START_SPRINTING;
    public static final WrappedPacketInEntityAction$PlayerAction STOP_SPRINTING;
    public static final WrappedPacketInEntityAction$PlayerAction START_RIDING_JUMP;
    public static final WrappedPacketInEntityAction$PlayerAction STOP_RIDING_JUMP;
    public static final WrappedPacketInEntityAction$PlayerAction OPEN_INVENTORY;
    public static final WrappedPacketInEntityAction$PlayerAction START_FALL_FLYING;
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_7_10, ServerVersion.v_1_8_8 })
    @Deprecated
    public static final WrappedPacketInEntityAction$PlayerAction RIDING_JUMP;
    final byte actionID;
    final String alias;
    private static final WrappedPacketInEntityAction$PlayerAction[] $VALUES;
    private static final long a;
    
    private WrappedPacketInEntityAction$PlayerAction(final String name, final int ordinal, final byte actionID) {
        this.actionID = actionID;
        this.alias = "empty";
    }
    
    private WrappedPacketInEntityAction$PlayerAction(final String name, final int ordinal, final byte actionID, final String alias) {
        this.actionID = actionID;
        this.alias = alias;
    }
    
    @Vulcan_Qh
    public static WrappedPacketInEntityAction$PlayerAction Vulcan_j(final byte p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          91439903320170
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_v:()I
        //    11: istore_3       
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    15: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    18: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    21: iload_3        
        //    22: ifeq            36
        //    25: ifeq            129
        //    28: goto            35
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    34: athrow         
        //    35: iload_0        
        //    36: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.RIDING_JUMP:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.actionID:B
        //    42: if_icmpne       53
        //    45: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.RIDING_JUMP:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //    48: areturn        
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.values:()[Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //    56: astore          4
        //    58: aload           4
        //    60: arraylength    
        //    61: istore          5
        //    63: iconst_0       
        //    64: istore          6
        //    66: iload           6
        //    68: iload           5
        //    70: if_icmpge       125
        //    73: aload           4
        //    75: iload           6
        //    77: aaload         
        //    78: astore          7
        //    80: iload_3        
        //    81: ifeq            139
        //    84: iload_3        
        //    85: ifeq            121
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload           7
        //    97: getfield        io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.actionID:B
        //   100: iload_0        
        //   101: if_icmpne       118
        //   104: goto            111
        //   107: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: aload           7
        //   113: areturn        
        //   114: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: iinc            6, 1
        //   121: iload_3        
        //   122: ifne            66
        //   125: iload_3        
        //   126: ifne            139
        //   129: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.values:()[Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   132: iload_0        
        //   133: aaload         
        //   134: areturn        
        //   135: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aconst_null    
        //   140: areturn        
        //    RuntimeInvisibleTypeAnnotations: 00 01 14 00 00 3B 00 00
        //    StackMapTable: 00 11 FF 00 1F 00 03 01 04 01 00 01 07 00 3D 03 40 01 4C 07 00 3D 03 FE 00 0C 07 00 23 01 01 FF 00 18 00 07 01 04 01 07 00 23 01 01 07 00 02 00 01 07 00 3D 03 4B 07 00 3D 03 42 07 00 3D 03 02 FA 00 03 F8 00 03 45 07 00 3D FE 00 03 07 00 23 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     28     31     35     Ljava/lang/RuntimeException;
        //  36     49     49     53     Ljava/lang/RuntimeException;
        //  80     88     91     95     Ljava/lang/RuntimeException;
        //  84     104    107    111    Ljava/lang/RuntimeException;
        //  95     114    114    118    Ljava/lang/RuntimeException;
        //  125    135    135    139    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0095:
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
    
    @Vulcan_Qh
    public static WrappedPacketInEntityAction$PlayerAction Vulcan_X(final String p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          20074241448678
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.values:()[Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //    11: astore          4
        //    13: aload           4
        //    15: arraylength    
        //    16: istore          5
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_v:()I
        //    21: iconst_0       
        //    22: istore          6
        //    24: istore_3       
        //    25: iload           6
        //    27: iload           5
        //    29: if_icmpge       109
        //    32: aload           4
        //    34: iload           6
        //    36: aaload         
        //    37: astore          7
        //    39: aload           7
        //    41: iload_3        
        //    42: ifeq            101
        //    45: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.name:()Ljava/lang/String;
        //    48: aload_0        
        //    49: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    52: ifne            92
        //    55: goto            62
        //    58: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: aload           7
        //    64: iload_3        
        //    65: ifeq            101
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: getfield        io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.alias:Ljava/lang/String;
        //    78: aload_0        
        //    79: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    82: ifeq            102
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: aload           7
        //    94: goto            101
        //    97: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: areturn        
        //   102: iinc            6, 1
        //   105: iload_3        
        //   106: ifne            25
        //   109: aconst_null    
        //   110: areturn        
        //    RuntimeInvisibleTypeAnnotations: 00 01 14 00 00 3B 00 00
        //    StackMapTable: 00 0B FF 00 19 00 06 07 00 61 04 01 07 00 23 01 01 00 00 FF 00 20 00 07 07 00 61 04 01 07 00 23 01 01 07 00 02 00 01 07 00 3D 03 48 07 00 3D 43 07 00 02 4C 07 00 3D 03 44 07 00 3D 43 07 00 02 00 FA 00 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     55     58     62     Ljava/lang/RuntimeException;
        //  45     68     71     75     Ljava/lang/RuntimeException;
        //  62     85     88     92     Ljava/lang/RuntimeException;
        //  75     94     97     101    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0062:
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
    
    public byte Vulcan_N() {
        return this.actionID;
    }
    
    static {
        a = Vulcan_a.a(-6658442042126517823L, 6997978378587516246L, MethodHandles.lookup().lookupClass()).a(281162636094323L);
        START_SNEAKING = new WrappedPacketInEntityAction$PlayerAction("START_SNEAKING", 0, (byte)0, "PRESS_SHIFT_KEY");
        STOP_SNEAKING = new WrappedPacketInEntityAction$PlayerAction("STOP_SNEAKING", 1, (byte)1, "RELEASE_SHIFT_KEY");
        STOP_SLEEPING = new WrappedPacketInEntityAction$PlayerAction("STOP_SLEEPING", 2, (byte)2);
        START_SPRINTING = new WrappedPacketInEntityAction$PlayerAction("START_SPRINTING", 3, (byte)3);
        STOP_SPRINTING = new WrappedPacketInEntityAction$PlayerAction("STOP_SPRINTING", 4, (byte)4);
        START_RIDING_JUMP = new WrappedPacketInEntityAction$PlayerAction("START_RIDING_JUMP", 5, (byte)5);
        STOP_RIDING_JUMP = new WrappedPacketInEntityAction$PlayerAction("STOP_RIDING_JUMP", 6, (byte)6);
        OPEN_INVENTORY = new WrappedPacketInEntityAction$PlayerAction("OPEN_INVENTORY", 7, (byte)7);
        START_FALL_FLYING = new WrappedPacketInEntityAction$PlayerAction("START_FALL_FLYING", 8, (byte)8);
        RIDING_JUMP = new WrappedPacketInEntityAction$PlayerAction("RIDING_JUMP", 9, (byte)5);
        $VALUES = new WrappedPacketInEntityAction$PlayerAction[] { WrappedPacketInEntityAction$PlayerAction.START_SNEAKING, WrappedPacketInEntityAction$PlayerAction.STOP_SNEAKING, WrappedPacketInEntityAction$PlayerAction.STOP_SLEEPING, WrappedPacketInEntityAction$PlayerAction.START_SPRINTING, WrappedPacketInEntityAction$PlayerAction.STOP_SPRINTING, WrappedPacketInEntityAction$PlayerAction.START_RIDING_JUMP, WrappedPacketInEntityAction$PlayerAction.STOP_RIDING_JUMP, WrappedPacketInEntityAction$PlayerAction.OPEN_INVENTORY, WrappedPacketInEntityAction$PlayerAction.START_FALL_FLYING, WrappedPacketInEntityAction$PlayerAction.RIDING_JUMP };
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
