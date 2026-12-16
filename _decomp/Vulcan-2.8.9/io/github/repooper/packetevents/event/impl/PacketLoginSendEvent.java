// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.impl;

import ac.vulcan.anticheat.Vulcan_sl;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.event.eventtypes.PostTaskEvent;
import io.github.repooper.packetevents.event.eventtypes.CancellableNMSPacketEvent;

public class PacketLoginSendEvent extends CancellableNMSPacketEvent implements PostTaskEvent
{
    private Runnable postTask;
    
    public PacketLoginSendEvent(final Object o, final NMSPacket nmsPacket) {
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
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: invokestatic    io/github/repooper/packetevents/event/impl/PostPlayerInjectEvent.Vulcan_g:()I
        //    23: istore          5
        //    25: aload           4
        //    27: iload           5
        //    29: ifne            104
        //    32: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedLoginAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    35: ifnull          95
        //    38: goto            45
        //    41: invokestatic    io/github/repooper/packetevents/event/impl/PacketLoginSendEvent.c:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    44: athrow         
        //    45: aload           4
        //    47: iload           5
        //    49: ifne            104
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/event/impl/PacketLoginSendEvent.c:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: getfield        io/github/repooper/packetevents/event/PacketListenerAbstract.serverSidedLoginAllowance:Lio/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom;
        //    62: aload_0        
        //    63: iconst_0       
        //    64: anewarray       Ljava/lang/Object;
        //    67: invokevirtual   io/github/repooper/packetevents/event/impl/PacketLoginSendEvent.Vulcan_p:([Ljava/lang/Object;)B
        //    70: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //    73: iconst_1       
        //    74: anewarray       Ljava/lang/Object;
        //    77: dup_x1         
        //    78: swap           
        //    79: iconst_0       
        //    80: swap           
        //    81: aastore        
        //    82: invokevirtual   io/github/repooper/packetevents/utils/immutableset/ImmutableSetCustom.Vulcan__:([Ljava/lang/Object;)Z
        //    85: ifeq            117
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/event/impl/PacketLoginSendEvent.c:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload           4
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/event/impl/PacketLoginSendEvent.c:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload_0        
        //   105: iconst_1       
        //   106: anewarray       Ljava/lang/Object;
        //   109: dup_x1         
        //   110: swap           
        //   111: iconst_0       
        //   112: swap           
        //   113: aastore        
        //   114: invokevirtual   io/github/repooper/packetevents/event/PacketListenerAbstract.Vulcan_J:([Ljava/lang/Object;)V
        //   117: return         
        //    StackMapTable: 00 09 FF 00 29 00 05 07 00 02 07 00 1B 04 07 00 28 01 00 01 07 00 11 03 49 07 00 11 43 07 00 28 5F 07 00 11 03 44 07 00 11 43 07 00 28 0C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  25     38     41     45     Ljava/lang/RuntimeException;
        //  32     52     55     59     Ljava/lang/RuntimeException;
        //  45     88     91     95     Ljava/lang/RuntimeException;
        //  59     97     100    104    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0045:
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
