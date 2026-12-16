// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.inventory;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Inventory", type = 'B', complexType = "Move", description = "Moved while clicking in inventory.")
public class InventoryB extends AbstractCheck
{
    private static String[] Vulcan_O;
    private static final String[] d;
    
    public InventoryB(final Vulcan_eR vulcan_eR) {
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          101805075176407
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          127598532482992
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          39406033756708
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_z:()[Ljava/lang/String;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           11
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_S:([Ljava/lang/Object;)Z
        //    75: ifeq            571
        //    78: aload_0        
        //    79: getfield        me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    82: iconst_0       
        //    83: anewarray       Ljava/lang/Object;
        //    86: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //    96: dstore          14
        //    98: aload_0        
        //    99: getfield        me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   102: iconst_0       
        //   103: anewarray       Ljava/lang/Object;
        //   106: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   109: iconst_0       
        //   110: anewarray       Ljava/lang/Object;
        //   113: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)D
        //   116: dstore          16
        //   118: dload           14
        //   120: dload           16
        //   122: dcmpl          
        //   123: aload           13
        //   125: lload_2        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: iflt            159
        //   131: ifnonnull       157
        //   134: ifle            176
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: dload           14
        //   146: ldc2_w          0.2
        //   149: dcmpl          
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: aload           13
        //   159: ifnonnull       173
        //   162: ifle            176
        //   165: goto            172
        //   168: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: iconst_1       
        //   173: goto            177
        //   176: iconst_0       
        //   177: istore          18
        //   179: aload_0        
        //   180: bipush          27
        //   182: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   185: dup            
        //   186: iconst_0       
        //   187: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   190: aastore        
        //   191: dup            
        //   192: iconst_1       
        //   193: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   196: aastore        
        //   197: dup            
        //   198: iconst_2       
        //   199: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   202: aastore        
        //   203: dup            
        //   204: iconst_3       
        //   205: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   208: aastore        
        //   209: dup            
        //   210: iconst_4       
        //   211: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   214: aastore        
        //   215: dup            
        //   216: iconst_5       
        //   217: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   220: aastore        
        //   221: dup            
        //   222: bipush          6
        //   224: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   227: aastore        
        //   228: dup            
        //   229: bipush          7
        //   231: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   234: aastore        
        //   235: dup            
        //   236: bipush          8
        //   238: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   241: aastore        
        //   242: dup            
        //   243: bipush          9
        //   245: getstatic       me/frep/vulcan/spigot/Vulcan_D.ICE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   248: aastore        
        //   249: dup            
        //   250: bipush          10
        //   252: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   255: aastore        
        //   256: dup            
        //   257: bipush          11
        //   259: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   262: aastore        
        //   263: dup            
        //   264: bipush          12
        //   266: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   269: aastore        
        //   270: dup            
        //   271: bipush          13
        //   273: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   276: aastore        
        //   277: dup            
        //   278: bipush          14
        //   280: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   283: aastore        
        //   284: dup            
        //   285: bipush          15
        //   287: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   290: aastore        
        //   291: dup            
        //   292: bipush          16
        //   294: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   297: aastore        
        //   298: dup            
        //   299: bipush          17
        //   301: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   304: aastore        
        //   305: dup            
        //   306: bipush          18
        //   308: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   311: aastore        
        //   312: dup            
        //   313: bipush          19
        //   315: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   318: aastore        
        //   319: dup            
        //   320: bipush          20
        //   322: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   325: aastore        
        //   326: dup            
        //   327: bipush          21
        //   329: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   332: aastore        
        //   333: dup            
        //   334: bipush          22
        //   336: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   339: aastore        
        //   340: dup            
        //   341: bipush          23
        //   343: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   346: aastore        
        //   347: dup            
        //   348: bipush          24
        //   350: getstatic       me/frep/vulcan/spigot/Vulcan_D.HIGH_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   353: aastore        
        //   354: dup            
        //   355: bipush          25
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   360: aastore        
        //   361: dup            
        //   362: bipush          26
        //   364: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   367: aastore        
        //   368: lload           7
        //   370: iconst_2       
        //   371: anewarray       Ljava/lang/Object;
        //   374: dup_x2         
        //   375: dup_x2         
        //   376: pop            
        //   377: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   380: iconst_1       
        //   381: swap           
        //   382: aastore        
        //   383: dup_x1         
        //   384: swap           
        //   385: iconst_0       
        //   386: swap           
        //   387: aastore        
        //   388: invokevirtual   me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_H:([Ljava/lang/Object;)Z
        //   391: istore          19
        //   393: iload           18
        //   395: aload           13
        //   397: lload_2        
        //   398: lconst_0       
        //   399: lcmp           
        //   400: iflt            420
        //   403: ifnonnull       418
        //   406: ifeq            556
        //   409: goto            416
        //   412: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   415: athrow         
        //   416: iload           19
        //   418: aload           13
        //   420: ifnonnull       482
        //   423: ifne            556
        //   426: goto            433
        //   429: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   432: athrow         
        //   433: aload_0        
        //   434: aload           13
        //   436: lload_2        
        //   437: lconst_0       
        //   438: lcmp           
        //   439: ifle            542
        //   442: ifnonnull       486
        //   445: goto            452
        //   448: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   451: athrow         
        //   452: lload           9
        //   454: iconst_1       
        //   455: anewarray       Ljava/lang/Object;
        //   458: dup_x2         
        //   459: dup_x2         
        //   460: pop            
        //   461: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   464: iconst_0       
        //   465: swap           
        //   466: aastore        
        //   467: invokevirtual   me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_p:([Ljava/lang/Object;)D
        //   470: aload_0        
        //   471: getfield        me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_A:D
        //   474: dcmpl          
        //   475: goto            482
        //   478: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   481: athrow         
        //   482: ifle            571
        //   485: aload_0        
        //   486: new             Ljava/lang/StringBuilder;
        //   489: dup            
        //   490: invokespecial   java/lang/StringBuilder.<init>:()V
        //   493: getstatic       me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.d:[Ljava/lang/String;
        //   496: iconst_0       
        //   497: aaload         
        //   498: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   501: dload           14
        //   503: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   506: getstatic       me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.d:[Ljava/lang/String;
        //   509: iconst_1       
        //   510: aaload         
        //   511: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   514: dload           16
        //   516: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   519: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   522: lload           5
        //   524: iconst_2       
        //   525: anewarray       Ljava/lang/Object;
        //   528: dup_x2         
        //   529: dup_x2         
        //   530: pop            
        //   531: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   534: iconst_1       
        //   535: swap           
        //   536: aastore        
        //   537: dup_x1         
        //   538: swap           
        //   539: iconst_0       
        //   540: swap           
        //   541: aastore        
        //   542: invokevirtual   me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_s:([Ljava/lang/Object;)V
        //   545: lload_2        
        //   546: lconst_0       
        //   547: lcmp           
        //   548: iflt            564
        //   551: aload           13
        //   553: ifnull          571
        //   556: aload_0        
        //   557: iconst_0       
        //   558: anewarray       Ljava/lang/Object;
        //   561: invokevirtual   me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_f:([Ljava/lang/Object;)V
        //   564: goto            571
        //   567: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   570: athrow         
        //   571: return         
        //    StackMapTable: 00 1A FF 00 8C 00 0B 07 00 02 07 00 4C 04 07 00 21 04 04 04 04 07 00 4D 03 03 00 01 07 00 19 03 48 07 00 19 43 01 FF 00 01 00 0B 07 00 02 07 00 4C 04 07 00 21 04 04 04 04 07 00 4D 03 03 00 02 01 07 00 4D 48 07 00 19 03 40 01 02 40 01 FF 00 EA 00 0D 07 00 02 07 00 4C 04 07 00 21 04 04 04 04 07 00 4D 03 03 01 01 00 01 07 00 19 03 41 01 FF 00 01 00 0D 07 00 02 07 00 4C 04 07 00 21 04 04 04 04 07 00 4D 03 03 01 01 00 02 01 07 00 4D 48 07 00 19 03 4E 07 00 19 43 07 00 02 59 07 00 19 43 01 43 07 00 02 FF 00 37 00 0D 07 00 02 07 00 4C 04 07 00 21 04 04 04 04 07 00 4D 03 03 01 01 00 02 07 00 02 07 00 4C 0D 07 42 07 00 19 FF 00 03 00 09 07 00 02 07 00 4C 04 07 00 21 04 04 04 04 07 00 4D 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  118    137    140    144    Ljava/lang/RuntimeException;
        //  134    150    153    157    Ljava/lang/RuntimeException;
        //  157    165    168    172    Ljava/lang/RuntimeException;
        //  393    409    412    416    Ljava/lang/RuntimeException;
        //  418    426    429    433    Ljava/lang/RuntimeException;
        //  423    445    448    452    Ljava/lang/RuntimeException;
        //  433    475    478    482    Ljava/lang/RuntimeException;
        //  486    564    567    571    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0433:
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
    
    public static void Vulcan_V(final String[] vulcan_O) {
        InventoryB.Vulcan_O = vulcan_O;
    }
    
    public static String[] Vulcan_z() {
        return InventoryB.Vulcan_O;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] d2 = new String[2];
        final String[] array = null;
        int n = 0;
        Vulcan_V(array);
        final String s;
        final int length = (s = "\u001e4EH\\*nG\rZ=HOI6Q\u0016%HdgO").length();
        int char1 = 8;
        int index = -1;
        Label_0026: {
            break Label_0026;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 125);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0196: {
                        if (length2 > 1) {
                            break Label_0196;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 7;
                                case 1 -> 44;
                                case 2 -> 84;
                                case 3 -> 65;
                                case 4 -> 64;
                                case 5 -> 15;
                                default -> 73;
                            }));
                            ++n5;
                        } while (n2 == 0);
                    }
                    if (length2 > n5) {
                        continue;
                    }
                    break;
                }
                d2[n++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        d = d2;
    }
}
