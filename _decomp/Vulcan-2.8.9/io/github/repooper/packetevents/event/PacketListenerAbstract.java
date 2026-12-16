// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.event.impl.PlayerEjectEvent;
import io.github.repooper.packetevents.event.impl.PlayerInjectEvent;
import io.github.repooper.packetevents.event.impl.PostPlayerInjectEvent;
import io.github.repooper.packetevents.event.impl.PostPacketPlaySendEvent;
import io.github.repooper.packetevents.event.impl.PostPacketPlayReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketPlaySendEvent;
import io.github.repooper.packetevents.event.impl.PacketPlayReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketConfigSendEvent;
import io.github.repooper.packetevents.event.impl.PacketConfigReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketLoginSendEvent;
import io.github.repooper.packetevents.event.impl.PacketLoginReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketHandshakeReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketStatusSendEvent;
import io.github.repooper.packetevents.event.impl.PacketStatusReceiveEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.event.priority.PacketEventPriority;
import io.github.repooper.packetevents.utils.immutableset.ImmutableSetCustom;

public abstract class PacketListenerAbstract
{
    private final PacketListenerPriority priority;
    public ImmutableSetCustom serverSidedStatusAllowance;
    public ImmutableSetCustom serverSidedLoginAllowance;
    public ImmutableSetCustom serverSidedPlayAllowance;
    public ImmutableSetCustom clientSidedStatusAllowance;
    public ImmutableSetCustom clientSidedHandshakeAllowance;
    public ImmutableSetCustom clientSidedLoginAllowance;
    public ImmutableSetCustom clientSidedPlayAllowance;
    private static final long a;
    
    @Deprecated
    public PacketListenerAbstract(final PacketEventPriority packetEventPriority) {
        this(PacketListenerPriority.Vulcan_v(packetEventPriority.Vulcan_s()));
    }
    
    public PacketListenerAbstract(final PacketListenerPriority priority) {
        final long n = PacketListenerAbstract.a ^ 0xD6E0C00C4C0L;
        this.priority = priority;
        this.serverSidedStatusAllowance = null;
        final String[] vulcan_T = PacketEvent.Vulcan_T();
        this.serverSidedLoginAllowance = null;
        this.serverSidedPlayAllowance = null;
        final String[] array = vulcan_T;
        this.clientSidedStatusAllowance = null;
        this.clientSidedHandshakeAllowance = null;
        this.clientSidedLoginAllowance = null;
        this.clientSidedPlayAllowance = null;
        if (array != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public PacketListenerAbstract() {
        this(PacketListenerPriority.NORMAL);
    }
    
    public PacketListenerPriority Vulcan_s(final Object[] array) {
        return this.priority;
    }
    
    public void Vulcan_I(final Object[] array) {
        final PacketStatusReceiveEvent packetStatusReceiveEvent = (PacketStatusReceiveEvent)array[0];
    }
    
    public void Vulcan_W(final Object[] array) {
        final PacketStatusSendEvent packetStatusSendEvent = (PacketStatusSendEvent)array[0];
    }
    
    public void Vulcan_c(final Object[] array) {
        final PacketHandshakeReceiveEvent packetHandshakeReceiveEvent = (PacketHandshakeReceiveEvent)array[0];
    }
    
    public void Vulcan_o(final Object[] array) {
        final PacketLoginReceiveEvent packetLoginReceiveEvent = (PacketLoginReceiveEvent)array[0];
    }
    
    public void Vulcan_J(final Object[] array) {
        final PacketLoginSendEvent packetLoginSendEvent = (PacketLoginSendEvent)array[0];
    }
    
    public void Vulcan_r(final Object[] array) {
        final PacketConfigReceiveEvent packetConfigReceiveEvent = (PacketConfigReceiveEvent)array[0];
    }
    
    public void Vulcan_f(final Object[] array) {
        final PacketConfigSendEvent packetConfigSendEvent = (PacketConfigSendEvent)array[0];
    }
    
    public void Vulcan_t(final PacketPlayReceiveEvent packetPlayReceiveEvent) {
    }
    
    public void Vulcan_D(final PacketPlaySendEvent packetPlaySendEvent) {
    }
    
    public void Vulcan_V(final Object[] array) {
        final PostPacketPlayReceiveEvent postPacketPlayReceiveEvent = (PostPacketPlayReceiveEvent)array[0];
    }
    
    public void Vulcan_y(final Object[] array) {
        final PostPacketPlaySendEvent postPacketPlaySendEvent = (PostPacketPlaySendEvent)array[0];
    }
    
    public void Vulcan_c(final PostPlayerInjectEvent postPlayerInjectEvent) {
    }
    
    public void Vulcan_n(final Object[] array) {
        final PlayerInjectEvent playerInjectEvent = (PlayerInjectEvent)array[0];
    }
    
    public void Vulcan_a(final PlayerEjectEvent playerEjectEvent) {
    }
    
    public void Vulcan_g(final Object[] array) {
        final PacketEvent packetEvent = (PacketEvent)array[0];
    }
    
    public final void Vulcan_N(final Object[] p0) {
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
        //    10: istore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       [Ljava/lang/Byte;
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore          4
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore          5
        //    40: pop            
        //    41: iload_3        
        //    42: i2l            
        //    43: bipush          32
        //    45: lshl           
        //    46: iload           4
        //    48: i2l            
        //    49: bipush          48
        //    51: lshl           
        //    52: bipush          32
        //    54: lushr          
        //    55: lor            
        //    56: iload           5
        //    58: i2l            
        //    59: bipush          48
        //    61: lshl           
        //    62: bipush          48
        //    64: lushr          
        //    65: lor            
        //    66: getstatic       io/github/repooper/packetevents/event/PacketListenerAbstract.a:J
        //    69: lxor           
        //    70: lstore          6
        //    72: invokestatic    io/github/repooper/packetevents/event/PacketEvent.Vulcan_T:()[Ljava/lang/String;
        //    75: astore          8
        //    77: aload_0        
        //    78: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedStatusAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    81: aload           8
        //    83: ifnonnull       131
        //    86: ifnonnull       120
        //    89: goto            96
        //    92: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: aload_0        
        //    97: new             Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //   100: dup            
        //   101: aload_2        
        //   102: invokespecial   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.<init>:([Ljava/lang/Object;)V
        //   105: putfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedStatusAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //   108: aload           8
        //   110: ifnull          144
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_0        
        //   121: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedStatusAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //   124: goto            131
        //   127: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_2        
        //   132: iconst_1       
        //   133: anewarray       Ljava/lang/Object;
        //   136: dup_x1         
        //   137: swap           
        //   138: iconst_0       
        //   139: swap           
        //   140: aastore        
        //   141: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan_e:([Ljava/lang/Object;)V
        //   144: return         
        //    StackMapTable: 00 07 FF 00 5C 00 08 07 00 02 07 00 82 07 00 80 01 01 01 04 07 00 4C 00 01 07 00 79 03 53 07 00 79 03 46 07 00 79 43 07 00 87 0C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  77     89     92     96     Ljava/lang/RuntimeException;
        //  86     113    116    120    Ljava/lang/RuntimeException;
        //  96     124    127    131    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0096:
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
    
    public final void Vulcan_H(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Byte;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/event/PacketListenerAbstract.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/event/PacketEvent.Vulcan_T:()[Ljava/lang/String;
        //    29: astore          5
        //    31: aload_0        
        //    32: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedLoginAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    35: aload           5
        //    37: ifnonnull       86
        //    40: ifnonnull       75
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    49: athrow         
        //    50: aload_0        
        //    51: new             Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    54: dup            
        //    55: aload           4
        //    57: invokespecial   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.<init>:([Ljava/lang/Object;)V
        //    60: putfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedLoginAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    63: aload           5
        //    65: ifnull          100
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: aload_0        
        //    76: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedLoginAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload           4
        //    88: iconst_1       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x1         
        //    93: swap           
        //    94: iconst_0       
        //    95: swap           
        //    96: aastore        
        //    97: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan_e:([Ljava/lang/Object;)V
        //   100: return         
        //    StackMapTable: 00 07 FF 00 2E 00 05 07 00 02 07 00 82 04 07 00 80 07 00 4C 00 01 07 00 79 03 54 07 00 79 03 46 07 00 79 43 07 00 87 0D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  40     68     71     75     Ljava/lang/RuntimeException;
        //  50     79     82     86     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0050:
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
    
    public final void Vulcan_X(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Byte;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/event/PacketListenerAbstract.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/event/PacketEvent.Vulcan_T:()[Ljava/lang/String;
        //    29: astore          5
        //    31: aload_0        
        //    32: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedPlayAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    35: aload           5
        //    37: ifnonnull       86
        //    40: ifnonnull       75
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    49: athrow         
        //    50: aload_0        
        //    51: new             Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    54: dup            
        //    55: aload           4
        //    57: invokespecial   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.<init>:([Ljava/lang/Object;)V
        //    60: putfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedPlayAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    63: aload           5
        //    65: ifnull          100
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: aload_0        
        //    76: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedPlayAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload           4
        //    88: iconst_1       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x1         
        //    93: swap           
        //    94: iconst_0       
        //    95: swap           
        //    96: aastore        
        //    97: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan_e:([Ljava/lang/Object;)V
        //   100: return         
        //    StackMapTable: 00 07 FF 00 2E 00 05 07 00 02 07 00 82 04 07 00 80 07 00 4C 00 01 07 00 79 03 54 07 00 79 03 46 07 00 79 43 07 00 87 0D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  40     68     71     75     Ljava/lang/RuntimeException;
        //  50     79     82     86     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0050:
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
    
    public final void Vulcan_i(final Object[] p0) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       [Ljava/lang/Byte;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/event/PacketListenerAbstract.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/event/PacketEvent.Vulcan_T:()[Ljava/lang/String;
        //    28: astore          5
        //    30: aload_0        
        //    31: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedStatusAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    34: aload           5
        //    36: ifnonnull       84
        //    39: ifnonnull       73
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    48: athrow         
        //    49: aload_0        
        //    50: new             Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    53: dup            
        //    54: aload_2        
        //    55: invokespecial   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.<init>:([Ljava/lang/Object;)V
        //    58: putfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedStatusAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    61: aload           5
        //    63: ifnull          97
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: aload_0        
        //    74: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedStatusAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_2        
        //    85: iconst_1       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x1         
        //    90: swap           
        //    91: iconst_0       
        //    92: swap           
        //    93: aastore        
        //    94: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan_e:([Ljava/lang/Object;)V
        //    97: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 82 07 00 80 04 07 00 4C 00 01 07 00 79 03 53 07 00 79 03 46 07 00 79 43 07 00 87 0C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  39     66     69     73     Ljava/lang/RuntimeException;
        //  49     77     80     84     Ljava/lang/RuntimeException;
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
    
    public final void Vulcan_O(final Object[] p0) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       [Ljava/lang/Byte;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/event/PacketListenerAbstract.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/event/PacketEvent.Vulcan_T:()[Ljava/lang/String;
        //    28: astore          5
        //    30: aload_0        
        //    31: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedHandshakeAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    34: aload           5
        //    36: ifnonnull       84
        //    39: ifnonnull       73
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    48: athrow         
        //    49: aload_0        
        //    50: new             Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    53: dup            
        //    54: aload_2        
        //    55: invokespecial   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.<init>:([Ljava/lang/Object;)V
        //    58: putfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedHandshakeAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    61: aload           5
        //    63: ifnull          97
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: aload_0        
        //    74: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedHandshakeAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_2        
        //    85: iconst_1       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x1         
        //    90: swap           
        //    91: iconst_0       
        //    92: swap           
        //    93: aastore        
        //    94: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan_e:([Ljava/lang/Object;)V
        //    97: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 82 07 00 80 04 07 00 4C 00 01 07 00 79 03 53 07 00 79 03 46 07 00 79 43 07 00 87 0C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  39     66     69     73     Ljava/lang/RuntimeException;
        //  49     77     80     84     Ljava/lang/RuntimeException;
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
    
    public final void Vulcan_B(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Byte;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/event/PacketListenerAbstract.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/event/PacketEvent.Vulcan_T:()[Ljava/lang/String;
        //    29: astore          5
        //    31: aload_0        
        //    32: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedLoginAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    35: aload           5
        //    37: ifnonnull       86
        //    40: ifnonnull       75
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    49: athrow         
        //    50: aload_0        
        //    51: new             Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    54: dup            
        //    55: aload           4
        //    57: invokespecial   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.<init>:([Ljava/lang/Object;)V
        //    60: putfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedLoginAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    63: aload           5
        //    65: ifnull          100
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: aload_0        
        //    76: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedLoginAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload           4
        //    88: iconst_1       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x1         
        //    93: swap           
        //    94: iconst_0       
        //    95: swap           
        //    96: aastore        
        //    97: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan_e:([Ljava/lang/Object;)V
        //   100: return         
        //    StackMapTable: 00 07 FF 00 2E 00 05 07 00 02 07 00 82 04 07 00 80 07 00 4C 00 01 07 00 79 03 54 07 00 79 03 46 07 00 79 43 07 00 87 0D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  40     68     71     75     Ljava/lang/RuntimeException;
        //  50     79     82     86     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0050:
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
    
    public final void Vulcan_e(final Object[] p0) {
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
        //    10: istore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore_2       
        //    21: dup            
        //    22: iconst_2       
        //    23: aaload         
        //    24: checkcast       [Ljava/lang/Byte;
        //    27: astore          5
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore          4
        //    40: pop            
        //    41: iload_3        
        //    42: i2l            
        //    43: bipush          32
        //    45: lshl           
        //    46: iload_2        
        //    47: i2l            
        //    48: bipush          48
        //    50: lshl           
        //    51: bipush          32
        //    53: lushr          
        //    54: lor            
        //    55: iload           4
        //    57: i2l            
        //    58: bipush          48
        //    60: lshl           
        //    61: bipush          48
        //    63: lushr          
        //    64: lor            
        //    65: getstatic       io/github/repooper/packetevents/event/PacketListenerAbstract.a:J
        //    68: lxor           
        //    69: lstore          6
        //    71: invokestatic    io/github/repooper/packetevents/event/PacketEvent.Vulcan_T:()[Ljava/lang/String;
        //    74: astore          8
        //    76: aload_0        
        //    77: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedPlayAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    80: aload           8
        //    82: ifnonnull       131
        //    85: ifnonnull       120
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: new             Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    99: dup            
        //   100: aload           5
        //   102: invokespecial   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.<init>:([Ljava/lang/Object;)V
        //   105: putfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedPlayAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //   108: aload           8
        //   110: ifnull          145
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_0        
        //   121: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.clientSidedPlayAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //   124: goto            131
        //   127: invokestatic    io/github/repooper/packetevents/event/PacketListenerAbstract.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload           5
        //   133: iconst_1       
        //   134: anewarray       Ljava/lang/Object;
        //   137: dup_x1         
        //   138: swap           
        //   139: iconst_0       
        //   140: swap           
        //   141: aastore        
        //   142: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan_e:([Ljava/lang/Object;)V
        //   145: return         
        //    StackMapTable: 00 07 FF 00 5B 00 08 07 00 02 07 00 82 01 01 01 07 00 80 04 07 00 4C 00 01 07 00 79 03 54 07 00 79 03 46 07 00 79 43 07 00 87 0D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  76     88     91     95     Ljava/lang/RuntimeException;
        //  85     113    116    120    Ljava/lang/RuntimeException;
        //  95     124    127    131    Ljava/lang/RuntimeException;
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
    
    public final void Vulcan_x(final Object[] array) {
        final long n = PacketListenerAbstract.a ^ (long)array[0];
        this.Vulcan_Y(new Object[0]);
        this.Vulcan_b(new Object[0]);
        this.Vulcan_w(new Object[0]);
        this.Vulcan_R(new Object[0]);
        this.Vulcan_m(new Object[0]);
        PacketEvent.Vulcan_T();
        this.Vulcan_d(new Object[0]);
        try {
            this.Vulcan_k(new Object[0]);
            if (AbstractCheck.Vulcan_K() != 0) {
                PacketEvent.Vulcan_P(new String[4]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public final void Vulcan_Y(final Object[] array) {
        this.serverSidedStatusAllowance = new ImmutableSetCustom();
    }
    
    public final void Vulcan_b(final Object[] array) {
        this.serverSidedLoginAllowance = new ImmutableSetCustom();
    }
    
    public final void Vulcan_w(final Object[] array) {
        this.serverSidedPlayAllowance = new ImmutableSetCustom();
    }
    
    public final void Vulcan_R(final Object[] array) {
        this.clientSidedStatusAllowance = new ImmutableSetCustom();
    }
    
    public final void Vulcan_m(final Object[] array) {
        this.clientSidedHandshakeAllowance = new ImmutableSetCustom();
    }
    
    public final void Vulcan_d(final Object[] array) {
        this.clientSidedLoginAllowance = new ImmutableSetCustom();
    }
    
    public final void Vulcan_k(final Object[] array) {
        this.clientSidedPlayAllowance = new ImmutableSetCustom();
    }
    
    static {
        a = Vulcan_a.a(530792227794607447L, 2907304708864568545L, MethodHandles.lookup().lookupClass()).a(132446116969994L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
