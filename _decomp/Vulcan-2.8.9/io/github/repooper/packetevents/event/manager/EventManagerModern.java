// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.manager;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.HashSet;
import io.github.repooper.packetevents.event.PacketListenerAbstract;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

class EventManagerModern
{
    private final Map listenersMap;
    private static final long a;
    
    EventManagerModern() {
        this.listenersMap = new ConcurrentHashMap();
    }
    
    public void Vulcan_q(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/event/PacketEvent;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/event/manager/EventManagerModern.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          77025885800780
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          130312052442177
        //    37: lxor           
        //    38: lstore          7
        //    40: pop2           
        //    41: invokestatic    io/github/repooper/packetevents/event/manager/PEEventManager.Vulcan_G:()Z
        //    44: getstatic       io/github/repooper/packetevents/event/PacketListenerPriority.LOWEST:Lio/github/repooper/packetevents/event/PacketListenerPriority;
        //    47: invokevirtual   io/github/repooper/packetevents/event/PacketListenerPriority.Vulcan_z:()B
        //    50: iconst_1       
        //    51: isub           
        //    52: i2b            
        //    53: istore          10
        //    55: getstatic       io/github/repooper/packetevents/event/PacketListenerPriority.LOWEST:Lio/github/repooper/packetevents/event/PacketListenerPriority;
        //    58: invokevirtual   io/github/repooper/packetevents/event/PacketListenerPriority.Vulcan_z:()B
        //    61: istore          11
        //    63: istore          9
        //    65: iload           11
        //    67: getstatic       io/github/repooper/packetevents/event/PacketListenerPriority.MONITOR:Lio/github/repooper/packetevents/event/PacketListenerPriority;
        //    70: invokevirtual   io/github/repooper/packetevents/event/PacketListenerPriority.Vulcan_z:()B
        //    73: if_icmpgt       306
        //    76: aload_0        
        //    77: getfield        io/github/repooper/packetevents/event/manager/EventManagerModern.listenersMap:Ljava/util/Map;
        //    80: iload           11
        //    82: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //    85: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    90: checkcast       Ljava/util/HashSet;
        //    93: astore          12
        //    95: iload           9
        //    97: lload_3        
        //    98: lconst_0       
        //    99: lcmp           
        //   100: ifle            108
        //   103: ifeq            349
        //   106: iload           9
        //   108: lload_3        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: ifle            303
        //   114: ifeq            301
        //   117: goto            124
        //   120: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   123: athrow         
        //   124: aload           12
        //   126: ifnull          288
        //   129: goto            136
        //   132: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   135: athrow         
        //   136: aload           12
        //   138: invokevirtual   java/util/HashSet.iterator:()Ljava/util/Iterator;
        //   141: astore          13
        //   143: aload           13
        //   145: invokeinterface java/util/Iterator.hasNext:()Z
        //   150: ifeq            288
        //   153: aload           13
        //   155: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   160: checkcast       Lio/github/repooper/packetevents/event/PacketListenerAbstract;
        //   163: astore          14
        //   165: aload_2        
        //   166: aload           14
        //   168: lload           5
        //   170: iconst_2       
        //   171: anewarray       Ljava/lang/Object;
        //   174: dup_x2         
        //   175: dup_x2         
        //   176: pop            
        //   177: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   180: iconst_1       
        //   181: swap           
        //   182: aastore        
        //   183: dup_x1         
        //   184: swap           
        //   185: iconst_0       
        //   186: swap           
        //   187: aastore        
        //   188: invokevirtual   io/github/repooper/packetevents/event/PacketEvent.Vulcan_K:([Ljava/lang/Object;)V
        //   191: iload           9
        //   193: ifeq            301
        //   196: goto            222
        //   199: astore          15
        //   201: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   204: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_l:()Lorg/bukkit/plugin/Plugin;
        //   207: invokeinterface org/bukkit/plugin/Plugin.getLogger:()Ljava/util/logging/Logger;
        //   212: getstatic       java/util/logging/Level.SEVERE:Ljava/util/logging/Level;
        //   215: ldc             "PacketEvents found an exception while calling a packet listener."
        //   217: aload           15
        //   219: invokevirtual   java/util/logging/Logger.log:(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
        //   222: aload_2        
        //   223: instanceof      Lio/github/repooper/packetevents/event/eventtypes/CancellableEvent;
        //   226: iload           9
        //   228: lload_3        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: iflt            251
        //   234: ifeq            249
        //   237: ifeq            283
        //   240: goto            247
        //   243: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   246: athrow         
        //   247: iload           11
        //   249: iload           9
        //   251: lload_3        
        //   252: lconst_0       
        //   253: lcmp           
        //   254: iflt            262
        //   257: ifeq            281
        //   260: iload           10
        //   262: if_icmple       283
        //   265: goto            272
        //   268: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   271: athrow         
        //   272: iload           11
        //   274: goto            281
        //   277: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   280: athrow         
        //   281: istore          10
        //   283: iload           9
        //   285: ifne            143
        //   288: iload           11
        //   290: iconst_1       
        //   291: iadd           
        //   292: i2b            
        //   293: lload_3        
        //   294: lconst_0       
        //   295: lcmp           
        //   296: ifle            303
        //   299: istore          11
        //   301: iload           9
        //   303: ifne            65
        //   306: getstatic       io/github/repooper/packetevents/event/manager/PEEventManager.EVENT_MANAGER_LEGACY:Lio/github/repooper/packetevents/event/manager/EventManagerLegacy;
        //   309: lload           7
        //   311: aload_2        
        //   312: iload           10
        //   314: iconst_3       
        //   315: anewarray       Ljava/lang/Object;
        //   318: dup_x1         
        //   319: swap           
        //   320: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   323: iconst_2       
        //   324: swap           
        //   325: aastore        
        //   326: dup_x1         
        //   327: swap           
        //   328: iconst_1       
        //   329: swap           
        //   330: aastore        
        //   331: dup_x2         
        //   332: dup_x2         
        //   333: pop            
        //   334: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   337: iconst_0       
        //   338: swap           
        //   339: aastore        
        //   340: invokevirtual   io/github/repooper/packetevents/event/manager/EventManagerLegacy.Vulcan_L:([Ljava/lang/Object;)V
        //   343: lload_3        
        //   344: lconst_0       
        //   345: lcmp           
        //   346: ifle            349
        //   349: return         
        //    StackMapTable: 00 18 FF 00 41 00 09 07 00 02 07 00 36 07 00 18 04 04 04 01 01 01 00 00 FF 00 2A 00 0A 07 00 02 07 00 36 07 00 18 04 04 04 01 01 01 07 00 47 00 01 01 4B 07 00 16 03 47 07 00 16 03 FC 00 06 07 00 50 FF 00 37 00 0C 07 00 02 07 00 36 07 00 18 04 04 04 01 01 01 07 00 47 07 00 50 07 00 59 00 01 07 00 16 16 54 07 00 16 03 41 01 FF 00 01 00 0C 07 00 02 07 00 36 07 00 18 04 04 04 01 01 01 07 00 47 07 00 50 07 00 59 00 02 01 01 FF 00 0A 00 0C 07 00 02 07 00 36 07 00 18 04 04 04 01 01 01 07 00 47 07 00 50 07 00 59 00 02 01 01 45 07 00 16 03 44 07 00 16 43 01 01 F9 00 04 0C 41 01 FA 00 02 2A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  106    129    132    136    Ljava/lang/Exception;
        //  95     117    120    124    Ljava/lang/Exception;
        //  165    191    199    222    Ljava/lang/Exception;
        //  222    240    243    247    Ljava/lang/Exception;
        //  249    265    268    272    Ljava/lang/Exception;
        //  260    274    277    281    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0108:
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
    
    public synchronized void Vulcan_n(final Object[] array) {
        final long longValue = (long)array[0];
        final PacketListenerAbstract e = (PacketListenerAbstract)array[1];
        final long n = EventManagerModern.a ^ longValue;
        final byte vulcan_z = e.Vulcan_s(new Object[0]).Vulcan_z();
        final boolean vulcan_G = PEEventManager.Vulcan_G();
        HashSet set = this.listenersMap.get(vulcan_z);
        final boolean b = vulcan_G;
        Label_0114: {
            Label_0090: {
                try {
                    final HashSet set2 = set;
                    if (!b) {
                        break Label_0114;
                    }
                    if (set2 != null) {
                        break Label_0090;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                set = new HashSet();
            }
            set.add(e);
            this.listenersMap.put(vulcan_z, set);
        }
        int vulcan_K;
        final int n2 = vulcan_K = (b ? 1 : 0);
        if (n >= 0L) {
            if (n2 != 0) {
                return;
            }
            vulcan_K = AbstractCheck.Vulcan_K();
        }
        int n3 = vulcan_K;
        AbstractCheck.Vulcan_y(++n3);
    }
    
    public synchronized void Vulcan_P(final Object[] array) {
        final long longValue = (long)array[0];
        final PacketListenerAbstract[] array2 = (PacketListenerAbstract[])array[1];
        final long l = EventManagerModern.a ^ longValue ^ 0x470D32243EA6L;
        final boolean vulcan_F = PEEventManager.Vulcan_F();
        final PacketListenerAbstract[] array3 = array2;
        final boolean b = vulcan_F;
        final int length = array3.length;
        int i = 0;
        while (i < length) {
            this.Vulcan_n(new Object[] { l, array3[i] });
            ++i;
            if (b) {
                break;
            }
        }
    }
    
    public synchronized void Vulcan_j(final Object[] array) {
        final PacketListenerAbstract o = (PacketListenerAbstract)array[0];
        final long n = EventManagerModern.a ^ (long)array[1];
        final byte vulcan_z = o.Vulcan_s(new Object[0]).Vulcan_z();
        final boolean vulcan_G = PEEventManager.Vulcan_G();
        final HashSet set = this.listenersMap.get(vulcan_z);
        final boolean b = vulcan_G;
        HashSet set2 = null;
        Label_0083: {
            try {
                set2 = set;
                if (!b) {
                    break Label_0083;
                }
                if (set2 == null) {
                    return;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
        }
        set2.remove(o);
    }
    
    public synchronized void Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final PacketListenerAbstract[] array2 = (PacketListenerAbstract[])array[1];
        final long l = EventManagerModern.a ^ longValue ^ 0x3FE58B109333L;
        final boolean vulcan_F = PEEventManager.Vulcan_F();
        final PacketListenerAbstract[] array3 = array2;
        final boolean b = vulcan_F;
        final int length = array3.length;
        int i = 0;
        while (i < length) {
            this.Vulcan_j(new Object[] { array3[i], l });
            ++i;
            if (b) {
                break;
            }
        }
    }
    
    public synchronized void Vulcan_m(final Object[] array) {
        this.listenersMap.clear();
    }
    
    static {
        a = Vulcan_a.a(-1023283886637423553L, 8877997688506429845L, MethodHandles.lookup().lookupClass()).a(45211364507664L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
