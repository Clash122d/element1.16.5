// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entity;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;

public class WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook extends WrappedPacketOutEntity
{
    private static final long d;
    
    public WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook(final int n, final double n2, final double n3, final double n4, final float n5, final float n6, final boolean b) {
        super(n, n2, n3, n4, n5, n6, b, false);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x0L;
        final int[] vulcan_F = WrappedPacketOutEntity.Vulcan_F();
        super.Vulcan_a(new Object[] { l });
        final int[] array2 = vulcan_F;
        try {
            Label_0158: {
                Label_0073: {
                    try {
                        if (array2 == null) {
                            break Label_0158;
                        }
                        final int n = 0;
                        final Object[] array4;
                        final Object[] array3 = array4 = new Object[n];
                        final long n2 = longValue;
                        final long n3 = 0L;
                        final long n4 = lcmp(n2, n3);
                        if (n4 <= 0) {
                            break Label_0158;
                        }
                        final boolean b = WrappedPacketOutEntity.Vulcan_m(array4);
                        if (b) {
                            break Label_0073;
                        }
                        break Label_0158;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n = 0;
                        final Object[] array4;
                        final Object[] array3 = array4 = new Object[n];
                        final long n2 = longValue;
                        final long n3 = 0L;
                        final long n4 = lcmp(n2, n3);
                        if (n4 <= 0) {
                            break Label_0158;
                        }
                        final boolean b = WrappedPacketOutEntity.Vulcan_m(array4);
                        if (!b) {
                            break Label_0158;
                        }
                        WrappedPacketOutEntity.Vulcan_p(new Object[] { PacketTypeClasses$Play$Server.REL_ENTITY_MOVE_LOOK.getConstructor(Integer.TYPE, Short.TYPE, Short.TYPE, Short.TYPE, Byte.TYPE, Byte.TYPE, Boolean.TYPE) });
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue > 0L) {
                        if (array2 == null) {
                            final Object[] array3 = { PacketTypeClasses$Play$Server.REL_ENTITY_MOVE_LOOK.getConstructor((Class[])new Class[0]) };
                            WrappedPacketOutEntity.Vulcan_p(array3);
                        }
                    }
                }
                catch (final NoSuchMethodException ex3) {
                    throw a(ex3);
                }
            }
        }
        catch (final NoSuchMethodException ex4) {
            ex4.printStackTrace();
        }
    }
    
    @Override
    public Object asNMSPacket() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          36161382494868
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          135008978981059
        //    13: lxor           
        //    14: lstore_3       
        //    15: dup2           
        //    16: ldc2_w          6158871830164
        //    19: lxor           
        //    20: lstore          5
        //    22: dup2           
        //    23: ldc2_w          68685329128041
        //    26: lxor           
        //    27: lstore          7
        //    29: dup2           
        //    30: ldc2_w          73559331380176
        //    33: lxor           
        //    34: lstore          9
        //    36: dup2           
        //    37: ldc2_w          10722699759086
        //    40: lxor           
        //    41: lstore          11
        //    43: dup2           
        //    44: ldc2_w          294985216223
        //    47: lxor           
        //    48: lstore          13
        //    50: dup2           
        //    51: ldc2_w          11263339741650
        //    54: lxor           
        //    55: lstore          15
        //    57: dup2           
        //    58: ldc2_w          14144030667849
        //    61: lxor           
        //    62: lstore          17
        //    64: dup2           
        //    65: ldc2_w          44119092200128
        //    68: lxor           
        //    69: lstore          19
        //    71: dup2           
        //    72: ldc2_w          122082152501040
        //    75: lxor           
        //    76: lstore          21
        //    78: dup2           
        //    79: ldc2_w          19928139833289
        //    82: lxor           
        //    83: lstore          23
        //    85: dup2           
        //    86: ldc2_w          49728696263501
        //    89: lxor           
        //    90: lstore          25
        //    92: dup2           
        //    93: ldc2_w          115705678260307
        //    96: lxor           
        //    97: lstore          27
        //    99: dup2           
        //   100: ldc2_w          131260499948812
        //   103: lxor           
        //   104: lstore          29
        //   106: dup2           
        //   107: ldc2_w          119361657791521
        //   110: lxor           
        //   111: lstore          31
        //   113: dup2           
        //   114: ldc2_w          126335735149933
        //   117: lxor           
        //   118: lstore          33
        //   120: pop2           
        //   121: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //   124: astore          35
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_m:([Ljava/lang/Object;)Z
        //   133: aload           35
        //   135: ifnull          184
        //   138: ifeq            412
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: aload_0        
        //   149: lload           25
        //   151: iconst_1       
        //   152: anewarray       Ljava/lang/Object;
        //   155: dup_x2         
        //   156: dup_x2         
        //   157: pop            
        //   158: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   161: iconst_0       
        //   162: swap           
        //   163: aastore        
        //   164: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_t:([Ljava/lang/Object;)D
        //   167: iconst_0       
        //   168: anewarray       Ljava/lang/Object;
        //   171: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_g:([Ljava/lang/Object;)D
        //   174: dmul           
        //   175: d2i            
        //   176: i2s            
        //   177: goto            184
        //   180: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   183: athrow         
        //   184: istore          37
        //   186: aload_0        
        //   187: lload           13
        //   189: iconst_1       
        //   190: anewarray       Ljava/lang/Object;
        //   193: dup_x2         
        //   194: dup_x2         
        //   195: pop            
        //   196: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   199: iconst_0       
        //   200: swap           
        //   201: aastore        
        //   202: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_n:([Ljava/lang/Object;)D
        //   205: iconst_0       
        //   206: anewarray       Ljava/lang/Object;
        //   209: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_g:([Ljava/lang/Object;)D
        //   212: dmul           
        //   213: d2i            
        //   214: i2s            
        //   215: istore          38
        //   217: aload_0        
        //   218: lload           15
        //   220: iconst_1       
        //   221: anewarray       Ljava/lang/Object;
        //   224: dup_x2         
        //   225: dup_x2         
        //   226: pop            
        //   227: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   230: iconst_0       
        //   231: swap           
        //   232: aastore        
        //   233: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_N:([Ljava/lang/Object;)D
        //   236: iconst_0       
        //   237: anewarray       Ljava/lang/Object;
        //   240: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_g:([Ljava/lang/Object;)D
        //   243: dmul           
        //   244: d2i            
        //   245: i2s            
        //   246: istore          39
        //   248: aload_0        
        //   249: lload           31
        //   251: iconst_1       
        //   252: anewarray       Ljava/lang/Object;
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   261: iconst_0       
        //   262: swap           
        //   263: aastore        
        //   264: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_K:([Ljava/lang/Object;)F
        //   267: ldc             0.7111111
        //   269: fmul           
        //   270: f2i            
        //   271: i2b            
        //   272: istore          40
        //   274: aload_0        
        //   275: lload_3        
        //   276: iconst_1       
        //   277: anewarray       Ljava/lang/Object;
        //   280: dup_x2         
        //   281: dup_x2         
        //   282: pop            
        //   283: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   286: iconst_0       
        //   287: swap           
        //   288: aastore        
        //   289: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_R:([Ljava/lang/Object;)F
        //   292: ldc             0.7111111
        //   294: fmul           
        //   295: f2i            
        //   296: i2b            
        //   297: istore          41
        //   299: iconst_0       
        //   300: anewarray       Ljava/lang/Object;
        //   303: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_B:([Ljava/lang/Object;)Ljava/lang/reflect/Constructor;
        //   306: bipush          7
        //   308: anewarray       Ljava/lang/Object;
        //   311: dup            
        //   312: iconst_0       
        //   313: aload_0        
        //   314: lload           9
        //   316: iconst_1       
        //   317: anewarray       Ljava/lang/Object;
        //   320: dup_x2         
        //   321: dup_x2         
        //   322: pop            
        //   323: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   326: iconst_0       
        //   327: swap           
        //   328: aastore        
        //   329: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_M:([Ljava/lang/Object;)I
        //   332: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   335: aastore        
        //   336: dup            
        //   337: iconst_1       
        //   338: iload           37
        //   340: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   343: aastore        
        //   344: dup            
        //   345: iconst_2       
        //   346: iload           38
        //   348: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   351: aastore        
        //   352: dup            
        //   353: iconst_3       
        //   354: iload           39
        //   356: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   359: aastore        
        //   360: dup            
        //   361: iconst_4       
        //   362: iload           40
        //   364: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //   367: aastore        
        //   368: dup            
        //   369: iconst_5       
        //   370: iload           41
        //   372: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //   375: aastore        
        //   376: dup            
        //   377: bipush          6
        //   379: aload_0        
        //   380: lload           33
        //   382: iconst_1       
        //   383: anewarray       Ljava/lang/Object;
        //   386: dup_x2         
        //   387: dup_x2         
        //   388: pop            
        //   389: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   392: iconst_0       
        //   393: swap           
        //   394: aastore        
        //   395: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan__:([Ljava/lang/Object;)Z
        //   398: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   401: aastore        
        //   402: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   405: astore          36
        //   407: aload           35
        //   409: ifnonnull       901
        //   412: iconst_0       
        //   413: anewarray       Ljava/lang/Object;
        //   416: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_B:([Ljava/lang/Object;)Ljava/lang/reflect/Constructor;
        //   419: iconst_0       
        //   420: anewarray       Ljava/lang/Object;
        //   423: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   426: astore          36
        //   428: new             Lio/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook;
        //   431: dup            
        //   432: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   435: dup            
        //   436: aload           36
        //   438: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   441: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   444: astore          37
        //   446: aload           37
        //   448: aload_0        
        //   449: lload           9
        //   451: iconst_1       
        //   452: anewarray       Ljava/lang/Object;
        //   455: dup_x2         
        //   456: dup_x2         
        //   457: pop            
        //   458: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   461: iconst_0       
        //   462: swap           
        //   463: aastore        
        //   464: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_M:([Ljava/lang/Object;)I
        //   467: lload           19
        //   469: iconst_2       
        //   470: anewarray       Ljava/lang/Object;
        //   473: dup_x2         
        //   474: dup_x2         
        //   475: pop            
        //   476: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   479: iconst_1       
        //   480: swap           
        //   481: aastore        
        //   482: dup_x1         
        //   483: swap           
        //   484: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   487: iconst_0       
        //   488: swap           
        //   489: aastore        
        //   490: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_p:([Ljava/lang/Object;)V
        //   493: aload           37
        //   495: aload_0        
        //   496: lload           25
        //   498: iconst_1       
        //   499: anewarray       Ljava/lang/Object;
        //   502: dup_x2         
        //   503: dup_x2         
        //   504: pop            
        //   505: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   508: iconst_0       
        //   509: swap           
        //   510: aastore        
        //   511: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_t:([Ljava/lang/Object;)D
        //   514: lload           23
        //   516: iconst_2       
        //   517: anewarray       Ljava/lang/Object;
        //   520: dup_x2         
        //   521: dup_x2         
        //   522: pop            
        //   523: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   526: iconst_1       
        //   527: swap           
        //   528: aastore        
        //   529: dup_x2         
        //   530: dup_x2         
        //   531: pop            
        //   532: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   535: iconst_0       
        //   536: swap           
        //   537: aastore        
        //   538: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_b:([Ljava/lang/Object;)V
        //   541: aload           37
        //   543: aload_0        
        //   544: lload           13
        //   546: iconst_1       
        //   547: anewarray       Ljava/lang/Object;
        //   550: dup_x2         
        //   551: dup_x2         
        //   552: pop            
        //   553: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   556: iconst_0       
        //   557: swap           
        //   558: aastore        
        //   559: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_n:([Ljava/lang/Object;)D
        //   562: lload           29
        //   564: dup2_x2        
        //   565: pop2           
        //   566: iconst_2       
        //   567: anewarray       Ljava/lang/Object;
        //   570: dup_x2         
        //   571: dup_x2         
        //   572: pop            
        //   573: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   576: iconst_1       
        //   577: swap           
        //   578: aastore        
        //   579: dup_x2         
        //   580: dup_x2         
        //   581: pop            
        //   582: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   585: iconst_0       
        //   586: swap           
        //   587: aastore        
        //   588: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_h:([Ljava/lang/Object;)V
        //   591: aload           37
        //   593: aload_0        
        //   594: lload           15
        //   596: iconst_1       
        //   597: anewarray       Ljava/lang/Object;
        //   600: dup_x2         
        //   601: dup_x2         
        //   602: pop            
        //   603: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   606: iconst_0       
        //   607: swap           
        //   608: aastore        
        //   609: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_N:([Ljava/lang/Object;)D
        //   612: lload           21
        //   614: iconst_2       
        //   615: anewarray       Ljava/lang/Object;
        //   618: dup_x2         
        //   619: dup_x2         
        //   620: pop            
        //   621: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   624: iconst_1       
        //   625: swap           
        //   626: aastore        
        //   627: dup_x2         
        //   628: dup_x2         
        //   629: pop            
        //   630: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   633: iconst_0       
        //   634: swap           
        //   635: aastore        
        //   636: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_V:([Ljava/lang/Object;)V
        //   639: aload           37
        //   641: aload_0        
        //   642: lload           31
        //   644: iconst_1       
        //   645: anewarray       Ljava/lang/Object;
        //   648: dup_x2         
        //   649: dup_x2         
        //   650: pop            
        //   651: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   654: iconst_0       
        //   655: swap           
        //   656: aastore        
        //   657: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_K:([Ljava/lang/Object;)F
        //   660: lload           27
        //   662: dup2_x1        
        //   663: pop2           
        //   664: iconst_2       
        //   665: anewarray       Ljava/lang/Object;
        //   668: dup_x1         
        //   669: swap           
        //   670: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   673: iconst_1       
        //   674: swap           
        //   675: aastore        
        //   676: dup_x2         
        //   677: dup_x2         
        //   678: pop            
        //   679: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   682: iconst_0       
        //   683: swap           
        //   684: aastore        
        //   685: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_o:([Ljava/lang/Object;)V
        //   688: aload           37
        //   690: aload_0        
        //   691: lload_3        
        //   692: iconst_1       
        //   693: anewarray       Ljava/lang/Object;
        //   696: dup_x2         
        //   697: dup_x2         
        //   698: pop            
        //   699: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   702: iconst_0       
        //   703: swap           
        //   704: aastore        
        //   705: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_R:([Ljava/lang/Object;)F
        //   708: lload           5
        //   710: dup2_x1        
        //   711: pop2           
        //   712: iconst_2       
        //   713: anewarray       Ljava/lang/Object;
        //   716: dup_x1         
        //   717: swap           
        //   718: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   721: iconst_1       
        //   722: swap           
        //   723: aastore        
        //   724: dup_x2         
        //   725: dup_x2         
        //   726: pop            
        //   727: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   730: iconst_0       
        //   731: swap           
        //   732: aastore        
        //   733: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_j:([Ljava/lang/Object;)V
        //   736: aload           37
        //   738: aload           35
        //   740: ifnull          903
        //   743: aload_0        
        //   744: lload           33
        //   746: iconst_1       
        //   747: anewarray       Ljava/lang/Object;
        //   750: dup_x2         
        //   751: dup_x2         
        //   752: pop            
        //   753: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   756: iconst_0       
        //   757: swap           
        //   758: aastore        
        //   759: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan__:([Ljava/lang/Object;)Z
        //   762: lload           17
        //   764: dup2_x1        
        //   765: pop2           
        //   766: iconst_2       
        //   767: anewarray       Ljava/lang/Object;
        //   770: dup_x1         
        //   771: swap           
        //   772: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   775: iconst_1       
        //   776: swap           
        //   777: aastore        
        //   778: dup_x2         
        //   779: dup_x2         
        //   780: pop            
        //   781: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   784: iconst_0       
        //   785: swap           
        //   786: aastore        
        //   787: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_y:([Ljava/lang/Object;)V
        //   790: iconst_0       
        //   791: anewarray       Ljava/lang/Object;
        //   794: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_C:([Ljava/lang/Object;)Z
        //   797: ifeq            901
        //   800: goto            807
        //   803: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   806: athrow         
        //   807: aload           37
        //   809: aload           35
        //   811: ifnull          903
        //   814: goto            821
        //   817: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   820: athrow         
        //   821: lload           11
        //   823: iconst_1       
        //   824: iconst_2       
        //   825: anewarray       Ljava/lang/Object;
        //   828: dup_x1         
        //   829: swap           
        //   830: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   833: iconst_1       
        //   834: swap           
        //   835: aastore        
        //   836: dup_x2         
        //   837: dup_x2         
        //   838: pop            
        //   839: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   842: iconst_0       
        //   843: swap           
        //   844: aastore        
        //   845: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_Q:([Ljava/lang/Object;)V
        //   848: iconst_0       
        //   849: anewarray       Ljava/lang/Object;
        //   852: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_x:([Ljava/lang/Object;)Z
        //   855: ifeq            901
        //   858: goto            865
        //   861: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   864: athrow         
        //   865: aload           37
        //   867: lload           7
        //   869: iconst_1       
        //   870: iconst_2       
        //   871: anewarray       Ljava/lang/Object;
        //   874: dup_x1         
        //   875: swap           
        //   876: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   879: iconst_1       
        //   880: swap           
        //   881: aastore        
        //   882: dup_x2         
        //   883: dup_x2         
        //   884: pop            
        //   885: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   888: iconst_0       
        //   889: swap           
        //   890: aastore        
        //   891: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.Vulcan_c:([Ljava/lang/Object;)V
        //   894: goto            901
        //   897: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   900: athrow         
        //   901: aload           36
        //   903: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   906: ifeq            922
        //   909: iconst_3       
        //   910: newarray        I
        //   912: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_m:([I)V
        //   915: goto            922
        //   918: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   921: athrow         
        //   922: areturn        
        //    StackMapTable: 00 10 FF 00 90 00 13 07 00 02 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 2F 00 01 07 00 59 03 5F 07 00 59 43 01 FB 00 E3 FF 01 86 00 15 07 00 02 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 2F 07 00 21 07 00 02 00 01 07 00 59 03 49 07 00 59 43 07 00 02 67 07 00 59 03 5F 07 00 59 FA 00 03 41 07 00 21 4E 07 00 59 43 07 00 21
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  126    141    144    148    Ljava/lang/Exception;
        //  138    177    180    184    Ljava/lang/Exception;
        //  446    800    803    807    Ljava/lang/Exception;
        //  743    814    817    821    Ljava/lang/Exception;
        //  807    858    861    865    Ljava/lang/Exception;
        //  821    894    897    901    Ljava/lang/Exception;
        //  903    915    918    922    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0807:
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
        d = Vulcan_a.a(6564564317516936211L, -234791683670219144L, MethodHandles.lookup().lookupClass()).a(29657019190237L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
