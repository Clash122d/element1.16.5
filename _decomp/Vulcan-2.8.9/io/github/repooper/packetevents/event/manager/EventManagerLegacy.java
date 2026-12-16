// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.manager;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.event.annotation.PacketHandler;
import java.lang.reflect.Method;
import java.util.HashSet;
import io.github.repooper.packetevents.event.PacketListener;
import io.github.repooper.packetevents.event.eventtypes.CancellableEvent;
import io.github.repooper.packetevents.event.PacketEvent;
import java.util.HashMap;
import java.util.Map;

@Deprecated
class EventManagerLegacy
{
    private final Map staticRegisteredMethods;
    private static final long a;
    
    EventManagerLegacy() {
        this.staticRegisteredMethods = new HashMap();
    }
    
    @Deprecated
    public void Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final PacketEvent packetEvent = (PacketEvent)array[1];
        ((Integer)array[2]).intValue();
        final long n = EventManagerLegacy.a ^ longValue;
        final int vulcan_F = PEEventManager.Vulcan_F() ? 1 : 0;
        byte b = 0;
        final byte b2 = (byte)vulcan_F;
        Label_0087: {
            boolean vulcan_D = false;
            Label_0064: {
                boolean b3;
                try {
                    b3 = (vulcan_D = (packetEvent instanceof CancellableEvent));
                    if (b2 != 0) {
                        break Label_0064;
                    }
                    if (b3) {
                        break Label_0064;
                    }
                    break Label_0087;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (!b3) {
                        break Label_0087;
                    }
                    vulcan_D = ((CancellableEvent)packetEvent).Vulcan_D(new Object[0]);
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            b = (byte)(vulcan_D ? 1 : 0);
        }
        final Iterator iterator = this.staticRegisteredMethods.keySet().iterator();
    Label_0440:
        while (true) {
            byte hasNext = (byte)(iterator.hasNext() ? 1 : 0);
            PacketEvent packetEvent5 = null;
        Label_0120_Outer:
            while (true) {
                Label_0405: {
                    PacketEvent packetEvent4 = null;
                    Label_0379: {
                        if (hasNext == 0) {
                            break Label_0379;
                        }
                        Object next = iterator.next();
                        while (true) {
                            final PacketListener obj = (PacketListener)next;
                            final HashSet set = this.staticRegisteredMethods.get(obj);
                            if (b2 != 0) {
                                break Label_0440;
                            }
                        Label_0368:
                            for (Method method : set) {
                                final Class<?> clazz = method.getParameterTypes()[0];
                                boolean b5;
                                final boolean b4 = (hasNext = (byte)((b5 = clazz.equals(PacketEvent.class)) ? 1 : 0)) != 0;
                                byte b6 = 0;
                                while (b6 == 0) {
                                    byte b7 = 0;
                                    Label_0365: {
                                        Label_0363: {
                                            Label_0234: {
                                                Label_0217: {
                                                    try {
                                                        b6 = b2;
                                                        if (n < 0L) {
                                                            continue Label_0120_Outer;
                                                        }
                                                        if (b6 != 0) {
                                                            break Label_0217;
                                                        }
                                                        if (!b4) {
                                                            break Label_0217;
                                                        }
                                                        break Label_0234;
                                                    }
                                                    catch (final IllegalAccessException ex3) {
                                                        throw a(ex3);
                                                    }
                                                    try {
                                                        if (b4) {
                                                            break Label_0234;
                                                        }
                                                        b5 = clazz.isInstance(packetEvent);
                                                    }
                                                    catch (final IllegalAccessException ex4) {
                                                        throw a(ex4);
                                                    }
                                                }
                                                if (!b5) {
                                                    break Label_0363;
                                                }
                                            }
                                            final PacketHandler packetHandler = method.getAnnotation(PacketHandler.class);
                                            try {
                                                method.invoke(obj, packetEvent);
                                            }
                                            catch (final IllegalAccessException | InvocationTargetException ex5) {
                                                ((Throwable)ex5).printStackTrace();
                                            }
                                            PacketEvent packetEvent3 = null;
                                            Label_0299: {
                                                PacketEvent packetEvent2;
                                                try {
                                                    packetEvent2 = (packetEvent3 = packetEvent);
                                                    if (b2 != 0) {
                                                        break Label_0299;
                                                    }
                                                    final boolean b8;
                                                    b7 = (byte)((b8 = (packetEvent2 instanceof CancellableEvent)) ? 1 : 0);
                                                    final long n2 = n;
                                                    final long n3 = 0L;
                                                    final long n4 = lcmp(n2, n3);
                                                    if (n4 <= 0) {
                                                        break Label_0365;
                                                    }
                                                    if (b8) {
                                                        break Label_0299;
                                                    }
                                                    break Label_0363;
                                                }
                                                catch (final IllegalAccessException ex6) {
                                                    throw a(ex6);
                                                }
                                                try {
                                                    final boolean b8;
                                                    b7 = (byte)((b8 = (packetEvent2 instanceof CancellableEvent)) ? 1 : 0);
                                                    final long n2 = n;
                                                    final long n3 = 0L;
                                                    final long n4 = lcmp(n2, n3);
                                                    if (n4 <= 0) {
                                                        break Label_0365;
                                                    }
                                                    if (!b8) {
                                                        break Label_0363;
                                                    }
                                                    packetEvent3 = packetEvent;
                                                }
                                                catch (final IllegalAccessException ex7) {
                                                    throw a(ex7);
                                                }
                                            }
                                            final CancellableEvent cancellableEvent = (CancellableEvent)packetEvent3;
                                            byte vulcan_U = 0;
                                            Label_0361: {
                                                try {
                                                    vulcan_U = packetHandler.Vulcan_U();
                                                    final byte b9 = b2;
                                                    if (n >= 0L && b9 != 0) {
                                                        break Label_0361;
                                                    }
                                                    if (vulcan_U < b9) {
                                                        break Label_0363;
                                                    }
                                                }
                                                catch (final IllegalAccessException ex8) {
                                                    throw a(ex8);
                                                }
                                                packetHandler.Vulcan_U();
                                                cancellableEvent.Vulcan_D(new Object[0]);
                                            }
                                            b = vulcan_U;
                                        }
                                        b7 = b2;
                                    }
                                    if (b7 != 0) {
                                        break Label_0368;
                                    }
                                    continue Label_0368;
                                }
                                continue Label_0120_Outer;
                            }
                            final byte b10 = hasNext = b2;
                            if (n <= 0L) {
                                continue Label_0120_Outer;
                            }
                            if (b10 == 0) {
                                continue Label_0440;
                            }
                            try {
                                packetEvent4 = (PacketEvent)(next = (packetEvent5 = packetEvent));
                                if (n <= 0L) {
                                    continue;
                                }
                                if (b2 != 0) {
                                    break;
                                }
                                final boolean b11 = packetEvent4 instanceof CancellableEvent;
                                if (b11) {
                                    break Label_0405;
                                }
                                break Label_0440;
                            }
                            catch (final IllegalAccessException ex9) {
                                throw a(ex9);
                            }
                            break;
                        }
                    }
                    try {
                        final boolean b11 = packetEvent4 instanceof CancellableEvent;
                        if (!b11) {
                            break Label_0440;
                        }
                        packetEvent5 = packetEvent;
                    }
                    catch (final IllegalAccessException ex10) {
                        throw a(ex10);
                    }
                }
                break;
            }
            ((CancellableEvent)packetEvent5).Vulcan_H(new Object[] { Boolean.valueOf((boolean)(b != 0)) });
            break;
        }
    }
    
    @Deprecated
    public void Vulcan_y(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/event/PacketListener;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/event/manager/PEEventManager.Vulcan_G:()Z
        //    29: new             Ljava/util/HashSet;
        //    32: dup            
        //    33: invokespecial   java/util/HashSet.<init>:()V
        //    36: astore          6
        //    38: istore          5
        //    40: aload           4
        //    42: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    45: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    48: astore          7
        //    50: aload           7
        //    52: arraylength    
        //    53: istore          8
        //    55: iconst_0       
        //    56: istore          9
        //    58: iload           9
        //    60: iload           8
        //    62: if_icmpge       215
        //    65: aload           7
        //    67: iload           9
        //    69: aaload         
        //    70: astore          10
        //    72: aload           10
        //    74: invokevirtual   java/lang/reflect/Method.isAccessible:()Z
        //    77: lload_2        
        //    78: lconst_0       
        //    79: lcmp           
        //    80: iflt            238
        //    83: iload           5
        //    85: ifeq            238
        //    88: iload           5
        //    90: lload_2        
        //    91: lconst_0       
        //    92: lcmp           
        //    93: ifle            138
        //    96: ifeq            136
        //    99: goto            106
        //   102: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   105: athrow         
        //   106: ifne            129
        //   109: goto            116
        //   112: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   115: athrow         
        //   116: aload           10
        //   118: iconst_1       
        //   119: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   122: goto            129
        //   125: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   128: athrow         
        //   129: aload           10
        //   131: ldc             Lio/github/repooper/packetevents/event/annotation/PacketHandler;.class
        //   133: invokevirtual   java/lang/reflect/Method.isAnnotationPresent:(Ljava/lang/Class;)Z
        //   136: iload           5
        //   138: lload_2        
        //   139: lconst_0       
        //   140: lcmp           
        //   141: ifle            172
        //   144: ifeq            170
        //   147: ifeq            207
        //   150: goto            157
        //   153: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   156: athrow         
        //   157: aload           10
        //   159: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   162: arraylength    
        //   163: goto            170
        //   166: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   169: athrow         
        //   170: iload           5
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: iflt            182
        //   178: ifeq            206
        //   181: iconst_1       
        //   182: if_icmpne       207
        //   185: goto            192
        //   188: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   191: athrow         
        //   192: aload           6
        //   194: aload           10
        //   196: invokevirtual   java/util/HashSet.add:(Ljava/lang/Object;)Z
        //   199: goto            206
        //   202: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   205: athrow         
        //   206: pop            
        //   207: iinc            9, 1
        //   210: iload           5
        //   212: ifne            58
        //   215: aload           6
        //   217: lload_2        
        //   218: lconst_0       
        //   219: lcmp           
        //   220: iflt            260
        //   223: iload           5
        //   225: ifeq            267
        //   228: invokevirtual   java/util/HashSet.isEmpty:()Z
        //   231: goto            238
        //   234: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   237: athrow         
        //   238: lload_2        
        //   239: lconst_0       
        //   240: lcmp           
        //   241: iflt            271
        //   244: ifne            268
        //   247: aload_0        
        //   248: getfield        io/github/repooper/packetevents/event/manager/EventManagerLegacy.staticRegisteredMethods:Ljava/util/Map;
        //   251: aload           4
        //   253: aload           6
        //   255: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   260: goto            267
        //   263: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   266: athrow         
        //   267: pop            
        //   268: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   271: lload_2        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: ifle            282
        //   277: ifne            304
        //   280: iload           5
        //   282: ifeq            300
        //   285: goto            292
        //   288: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   291: athrow         
        //   292: iconst_0       
        //   293: goto            301
        //   296: invokestatic    io/github/repooper/packetevents/event/manager/EventManagerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   299: athrow         
        //   300: iconst_1       
        //   301: invokestatic    io/github/repooper/packetevents/event/manager/PEEventManager.Vulcan_r:(Z)V
        //   304: return         
        //    StackMapTable: 00 23 FF 00 3A 00 09 07 00 02 07 00 33 04 07 00 51 01 07 00 57 07 00 94 01 01 00 00 FF 00 2B 00 0A 07 00 02 07 00 33 04 07 00 51 01 07 00 57 07 00 94 01 01 07 00 5A 00 01 07 00 86 43 01 45 07 00 86 03 48 07 00 86 03 46 01 FF 00 01 00 0A 07 00 02 07 00 33 04 07 00 51 01 07 00 57 07 00 94 01 01 07 00 5A 00 02 01 01 4E 07 00 86 03 48 07 00 86 43 01 FF 00 01 00 0A 07 00 02 07 00 33 04 07 00 51 01 07 00 57 07 00 94 01 01 07 00 5A 00 02 01 01 FF 00 09 00 0A 07 00 02 07 00 33 04 07 00 51 01 07 00 57 07 00 94 01 01 07 00 5A 00 02 01 01 45 07 00 86 03 49 07 00 86 43 01 00 FA 00 07 52 07 00 86 43 01 55 07 00 04 42 07 00 86 43 07 00 04 00 42 01 4A 01 45 07 00 86 03 43 07 00 86 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  72     99     102    106    Ljava/lang/RuntimeException;
        //  88     109    112    116    Ljava/lang/RuntimeException;
        //  106    122    125    129    Ljava/lang/RuntimeException;
        //  136    150    153    157    Ljava/lang/RuntimeException;
        //  147    163    166    170    Ljava/lang/RuntimeException;
        //  170    185    188    192    Ljava/lang/RuntimeException;
        //  181    199    202    206    Ljava/lang/RuntimeException;
        //  215    231    234    238    Ljava/lang/RuntimeException;
        //  238    260    263    267    Ljava/lang/RuntimeException;
        //  268    285    288    292    Ljava/lang/RuntimeException;
        //  280    296    296    300    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0106:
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
    
    @Deprecated
    public void Vulcan_J(final Object[] array) {
        final PacketListener[] array2 = (PacketListener[])array[0];
        final long l = EventManagerLegacy.a ^ (long)array[1] ^ 0x52C162F0F1A3L;
        final PacketListener[] array3 = array2;
        final boolean vulcan_F = PEEventManager.Vulcan_F();
        final int length = array3.length;
        int i = 0;
        final boolean b = vulcan_F;
        while (i < length) {
            this.Vulcan_y(new Object[] { l, array3[i] });
            ++i;
            if (b) {
                break;
            }
        }
    }
    
    @Deprecated
    public void Vulcan__(final Object[] array) {
        this.staticRegisteredMethods.remove(array[0]);
    }
    
    @Deprecated
    public void Vulcan_f(final Object[] array) {
        final long longValue = (long)array[0];
        final PacketListener[] array2 = (PacketListener[])array[1];
        final long n = EventManagerLegacy.a ^ longValue;
        final PacketListener[] array3 = array2;
        final int length = array3.length;
        final boolean vulcan_G = PEEventManager.Vulcan_G();
        int i = 0;
        final boolean b = vulcan_G;
        while (i < length) {
            this.Vulcan__(new Object[] { array3[i] });
            ++i;
            if (!b) {
                break;
            }
        }
    }
    
    @Deprecated
    public void Vulcan_x(final Object[] array) {
        this.staticRegisteredMethods.clear();
    }
    
    static {
        a = Vulcan_a.a(1991145371108081096L, -7783182052131536227L, MethodHandles.lookup().lookupClass()).a(274807207422125L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
