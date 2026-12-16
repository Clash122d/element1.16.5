// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'C', complexType = "Sprint", description = "Sprinting while bridging.")
public class ScaffoldC extends AbstractCheck
{
    private long Vulcan_J;
    private static final String[] b;
    
    public ScaffoldC(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          134294113324725
        //    24: lxor           
        //    25: dup2           
        //    26: bipush          32
        //    28: lushr          
        //    29: l2i            
        //    30: istore          5
        //    32: dup2           
        //    33: bipush          32
        //    35: lshl           
        //    36: bipush          40
        //    38: lushr          
        //    39: l2i            
        //    40: istore          6
        //    42: dup2           
        //    43: bipush          56
        //    45: lshl           
        //    46: bipush          56
        //    48: lushr          
        //    49: l2i            
        //    50: istore          7
        //    52: pop2           
        //    53: dup2           
        //    54: ldc2_w          99927444616179
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          101805075176407
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          127598532482992
        //    71: lxor           
        //    72: lstore          12
        //    74: dup2           
        //    75: ldc2_w          81541055647596
        //    78: lxor           
        //    79: lstore          14
        //    81: pop2           
        //    82: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_p:()Z
        //    85: istore          16
        //    87: aload_2        
        //    88: iload           16
        //    90: ifeq            143
        //    93: lload           14
        //    95: iconst_1       
        //    96: anewarray       Ljava/lang/Object;
        //    99: dup_x2         
        //   100: dup_x2         
        //   101: pop            
        //   102: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   105: iconst_0       
        //   106: swap           
        //   107: aastore        
        //   108: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   111: ifeq            609
        //   114: goto            121
        //   117: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: aload_2        
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   146: astore          17
        //   148: aload           17
        //   150: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   153: iload           16
        //   155: ifeq            214
        //   158: ifeq            169
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: return         
        //   169: iload           5
        //   171: iload           6
        //   173: aload           17
        //   175: iload           7
        //   177: i2b            
        //   178: iconst_4       
        //   179: anewarray       Ljava/lang/Object;
        //   182: dup_x1         
        //   183: swap           
        //   184: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   187: iconst_3       
        //   188: swap           
        //   189: aastore        
        //   190: dup_x1         
        //   191: swap           
        //   192: iconst_2       
        //   193: swap           
        //   194: aastore        
        //   195: dup_x1         
        //   196: swap           
        //   197: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   200: iconst_1       
        //   201: swap           
        //   202: aastore        
        //   203: dup_x1         
        //   204: swap           
        //   205: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   208: iconst_0       
        //   209: swap           
        //   210: aastore        
        //   211: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_S:([Ljava/lang/Object;)Z
        //   214: istore          18
        //   216: aload_0        
        //   217: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   220: iconst_0       
        //   221: anewarray       Ljava/lang/Object;
        //   224: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   227: iload           18
        //   229: iconst_1       
        //   230: anewarray       Ljava/lang/Object;
        //   233: dup_x1         
        //   234: swap           
        //   235: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   238: iconst_0       
        //   239: swap           
        //   240: aastore        
        //   241: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DK:([Ljava/lang/Object;)V
        //   244: invokestatic    java/lang/System.currentTimeMillis:()J
        //   247: aload_0        
        //   248: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_J:J
        //   251: lsub           
        //   252: lstore          19
        //   254: aload_0        
        //   255: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   258: iconst_0       
        //   259: anewarray       Ljava/lang/Object;
        //   262: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:([Ljava/lang/Object;)I
        //   272: istore          21
        //   274: aload_0        
        //   275: iconst_3       
        //   276: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   279: dup            
        //   280: iconst_0       
        //   281: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   284: aastore        
        //   285: dup            
        //   286: iconst_1       
        //   287: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   290: aastore        
        //   291: dup            
        //   292: iconst_2       
        //   293: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   296: aastore        
        //   297: lload           10
        //   299: iconst_2       
        //   300: anewarray       Ljava/lang/Object;
        //   303: dup_x2         
        //   304: dup_x2         
        //   305: pop            
        //   306: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   309: iconst_1       
        //   310: swap           
        //   311: aastore        
        //   312: dup_x1         
        //   313: swap           
        //   314: iconst_0       
        //   315: swap           
        //   316: aastore        
        //   317: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_H:([Ljava/lang/Object;)Z
        //   320: istore          22
        //   322: iload           18
        //   324: iload           16
        //   326: lload_3        
        //   327: lconst_0       
        //   328: lcmp           
        //   329: ifle            360
        //   332: ifeq            358
        //   335: ifeq            414
        //   338: goto            345
        //   341: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   344: athrow         
        //   345: lload           19
        //   347: ldc2_w          300
        //   350: lcmp           
        //   351: goto            358
        //   354: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   357: athrow         
        //   358: iload           16
        //   360: lload_3        
        //   361: lconst_0       
        //   362: lcmp           
        //   363: iflt            383
        //   366: ifeq            381
        //   369: ifge            414
        //   372: goto            379
        //   375: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   378: athrow         
        //   379: iload           21
        //   381: iload           16
        //   383: lload_3        
        //   384: lconst_0       
        //   385: lcmp           
        //   386: ifle            393
        //   389: ifeq            411
        //   392: iconst_5       
        //   393: if_icmple       414
        //   396: goto            403
        //   399: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   402: athrow         
        //   403: iconst_1       
        //   404: goto            411
        //   407: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   410: athrow         
        //   411: goto            415
        //   414: iconst_0       
        //   415: istore          23
        //   417: iload           23
        //   419: iload           16
        //   421: lload_3        
        //   422: lconst_0       
        //   423: lcmp           
        //   424: ifle            450
        //   427: ifeq            442
        //   430: ifeq            587
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: iload           22
        //   442: lload_3        
        //   443: lconst_0       
        //   444: lcmp           
        //   445: iflt            506
        //   448: iload           16
        //   450: ifeq            506
        //   453: ifne            587
        //   456: goto            463
        //   459: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   462: athrow         
        //   463: aload_0        
        //   464: iload           16
        //   466: ifeq            603
        //   469: goto            476
        //   472: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: lload           12
        //   478: iconst_1       
        //   479: anewarray       Ljava/lang/Object;
        //   482: dup_x2         
        //   483: dup_x2         
        //   484: pop            
        //   485: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   488: iconst_0       
        //   489: swap           
        //   490: aastore        
        //   491: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_p:([Ljava/lang/Object;)D
        //   494: aload_0        
        //   495: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_A:D
        //   498: dcmpl          
        //   499: goto            506
        //   502: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   505: athrow         
        //   506: lload_3        
        //   507: lconst_0       
        //   508: lcmp           
        //   509: ifle            577
        //   512: ifle            602
        //   515: aload_0        
        //   516: new             Ljava/lang/StringBuilder;
        //   519: dup            
        //   520: invokespecial   java/lang/StringBuilder.<init>:()V
        //   523: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.b:[Ljava/lang/String;
        //   526: iconst_0       
        //   527: aaload         
        //   528: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   531: iload           21
        //   533: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   536: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.b:[Ljava/lang/String;
        //   539: iconst_1       
        //   540: aaload         
        //   541: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   544: lload           19
        //   546: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   549: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   552: lload           8
        //   554: iconst_2       
        //   555: anewarray       Ljava/lang/Object;
        //   558: dup_x2         
        //   559: dup_x2         
        //   560: pop            
        //   561: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   564: iconst_1       
        //   565: swap           
        //   566: aastore        
        //   567: dup_x1         
        //   568: swap           
        //   569: iconst_0       
        //   570: swap           
        //   571: aastore        
        //   572: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_s:([Ljava/lang/Object;)V
        //   575: iload           16
        //   577: ifne            602
        //   580: goto            587
        //   583: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   586: athrow         
        //   587: aload_0        
        //   588: iconst_0       
        //   589: anewarray       Ljava/lang/Object;
        //   592: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_f:([Ljava/lang/Object;)V
        //   595: goto            602
        //   598: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   601: athrow         
        //   602: aload_0        
        //   603: invokestatic    java/lang/System.currentTimeMillis:()J
        //   606: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldC.Vulcan_J:J
        //   609: return         
        //    StackMapTable: 00 29 FF 00 75 00 0C 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 00 01 07 00 1A 03 51 07 00 1A 43 07 00 34 FF 00 14 00 0D 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 07 00 4E 00 01 07 00 1A 03 00 6C 01 FF 00 7E 00 11 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 07 00 4E 01 04 01 01 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 11 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 07 00 4E 01 04 01 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 11 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 07 00 4E 01 04 01 01 00 02 01 01 FF 00 09 00 11 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 07 00 4E 01 04 01 01 00 02 01 01 45 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 14 00 12 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 07 00 4E 01 04 01 01 01 00 01 07 00 1A 03 41 01 FF 00 07 00 12 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 07 00 4E 01 04 01 01 01 00 02 01 01 48 07 00 1A 03 48 07 00 1A 43 07 00 02 59 07 00 1A 43 01 F7 00 46 01 45 07 00 1A 03 4A 07 00 1A 03 40 07 00 02 FF 00 05 00 0C 07 00 02 07 00 3E 07 00 22 04 01 01 01 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  87     114    117    121    Ljava/lang/RuntimeException;
        //  93     136    139    143    Ljava/lang/RuntimeException;
        //  148    161    164    168    Ljava/lang/RuntimeException;
        //  322    338    341    345    Ljava/lang/RuntimeException;
        //  335    351    354    358    Ljava/lang/RuntimeException;
        //  358    372    375    379    Ljava/lang/RuntimeException;
        //  381    396    399    403    Ljava/lang/RuntimeException;
        //  392    404    407    411    Ljava/lang/RuntimeException;
        //  417    433    436    440    Ljava/lang/RuntimeException;
        //  442    456    459    463    Ljava/lang/RuntimeException;
        //  453    469    472    476    Ljava/lang/RuntimeException;
        //  463    499    502    506    Ljava/lang/RuntimeException;
        //  506    580    583    587    Ljava/lang/RuntimeException;
        //  515    595    598    602    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0393:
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
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "Ey.w\u0014}\u0007\u0011t(p\u00069&").length();
        int char1 = 6;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 57);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 8;
                                case 1 -> 41;
                                case 2 -> 116;
                                case 3 -> 37;
                                case 4 -> 94;
                                case 5 -> 121;
                                default -> 34;
                            }));
                            ++n5;
                        } while (n2 == 0);
                    }
                    if (length2 > n5) {
                        continue;
                    }
                    break;
                }
                b2[n++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
