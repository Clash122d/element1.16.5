// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.impl;

import ac.vulcan.anticheat.Vulcan_sl;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.event.eventtypes.PostTaskEvent;
import io.github.repooper.packetevents.event.eventtypes.CancellableNMSPacketEvent;

public class PacketStatusSendEvent extends CancellableNMSPacketEvent implements PostTaskEvent
{
    private Runnable postTask;
    
    public PacketStatusSendEvent(final Object o, final NMSPacket nmsPacket) {
        super(o, nmsPacket);
    }
    
    @Override
    public boolean Vulcan_F(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (this.postTask != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw c(ex);
        }
        return false;
    }
    
    @Override
    public Runnable Vulcan_J(final Object[] array) {
        return this.postTask;
    }
    
    @Override
    public void Vulcan_G(@Vulcan_sl final Runnable postTask) {
        this.postTask = postTask;
    }
    
    @Override
    public void Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/event/PacketListenerAbstract;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: invokestatic    io/github/repooper/packetevents/event/impl/PostPlayerInjectEvent.Vulcan_f:()I
        //    22: istore          5
        //    24: aload_2        
        //    25: iload           5
        //    27: ifeq            100
        //    30: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedStatusAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    33: ifnull          92
        //    36: goto            43
        //    39: invokestatic    io/github/repooper/packetevents/event/impl/PacketStatusSendEvent.c:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    42: athrow         
        //    43: aload_2        
        //    44: iload           5
        //    46: ifeq            100
        //    49: goto            56
        //    52: invokestatic    io/github/repooper/packetevents/event/impl/PacketStatusSendEvent.c:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    55: athrow         
        //    56: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedStatusAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    59: aload_0        
        //    60: iconst_0       
        //    61: anewarray       Ljava/lang/Object;
        //    64: invokevirtual   io/github/repooper/packetevents/event/impl/PacketStatusSendEvent.Vulcan_p:([Ljava/lang/Object;)B
        //    67: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //    70: iconst_1       
        //    71: anewarray       Ljava/lang/Object;
        //    74: dup_x1         
        //    75: swap           
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan__:([Ljava/lang/Object;)Z
        //    82: ifeq            113
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/event/impl/PacketStatusSendEvent.c:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: aload_2        
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/event/impl/PacketStatusSendEvent.c:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_0        
        //   101: iconst_1       
        //   102: anewarray       Ljava/lang/Object;
        //   105: dup_x1         
        //   106: swap           
        //   107: iconst_0       
        //   108: swap           
        //   109: aastore        
        //   110: invokevirtual   io/github/repooper/packetevents/event/PacketListenerAbstract.Vulcan_W:([Ljava/lang/Object;)V
        //   113: return         
        //    StackMapTable: 00 09 FF 00 27 00 05 07 00 02 07 00 1B 07 00 28 04 01 00 01 07 00 11 03 48 07 00 11 43 07 00 28 5F 07 00 11 03 43 07 00 11 43 07 00 28 0C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  24     36     39     43     Ljava/lang/RuntimeException;
        //  30     49     52     56     Ljava/lang/RuntimeException;
        //  43     85     88     92     Ljava/lang/RuntimeException;
        //  56     93     96     100    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0043:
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
    
    private static RuntimeException c(final RuntimeException ex) {
        return ex;
    }
}
