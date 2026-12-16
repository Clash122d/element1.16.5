// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.inventory;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Inventory", type = 'A', complexType = "Sprint", description = "Sprinting while clicking in inventory.")
public class InventoryA extends AbstractCheck
{
    private static final String b;
    
    public InventoryA(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          78848167488982
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          83192299572361
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          99927444616179
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          2106444011975
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          101805075176407
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          127598532482992
        //    59: lxor           
        //    60: lstore          15
        //    62: dup2           
        //    63: ldc2_w          39406033756708
        //    66: lxor           
        //    67: lstore          17
        //    69: pop2           
        //    70: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryB.Vulcan_z:()[Ljava/lang/String;
        //    73: astore          19
        //    75: aload_2        
        //    76: lload           17
        //    78: iconst_1       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x2         
        //    83: dup_x2         
        //    84: pop            
        //    85: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    88: iconst_0       
        //    89: swap           
        //    90: aastore        
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_S:([Ljava/lang/Object;)Z
        //    94: ifeq            613
        //    97: new             Lio/github/repooper/packetevents/packetwrappers/play/in/windowclick/WrappedPacketInWindowClick;
        //   100: dup            
        //   101: aload_2        
        //   102: iconst_0       
        //   103: anewarray       Ljava/lang/Object;
        //   106: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   109: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/windowclick/WrappedPacketInWindowClick.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   112: astore          20
        //   114: aload_0        
        //   115: getfield        me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   118: iconst_0       
        //   119: anewarray       Ljava/lang/Object;
        //   122: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:([Ljava/lang/Object;)I
        //   132: istore          21
        //   134: aload_0        
        //   135: getfield        me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   138: iconst_0       
        //   139: anewarray       Ljava/lang/Object;
        //   142: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   145: iconst_0       
        //   146: anewarray       Ljava/lang/Object;
        //   149: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   152: dstore          22
        //   154: aload_0        
        //   155: bipush          8
        //   157: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   160: dup            
        //   161: iconst_0       
        //   162: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   165: aastore        
        //   166: dup            
        //   167: iconst_1       
        //   168: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   171: aastore        
        //   172: dup            
        //   173: iconst_2       
        //   174: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   177: aastore        
        //   178: dup            
        //   179: iconst_3       
        //   180: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   183: aastore        
        //   184: dup            
        //   185: iconst_4       
        //   186: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   189: aastore        
        //   190: dup            
        //   191: iconst_5       
        //   192: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   195: aastore        
        //   196: dup            
        //   197: bipush          6
        //   199: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREWORK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   202: aastore        
        //   203: dup            
        //   204: bipush          7
        //   206: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   209: aastore        
        //   210: lload           13
        //   212: iconst_2       
        //   213: anewarray       Ljava/lang/Object;
        //   216: dup_x2         
        //   217: dup_x2         
        //   218: pop            
        //   219: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   222: iconst_1       
        //   223: swap           
        //   224: aastore        
        //   225: dup_x1         
        //   226: swap           
        //   227: iconst_0       
        //   228: swap           
        //   229: aastore        
        //   230: invokevirtual   me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_H:([Ljava/lang/Object;)Z
        //   233: istore          24
        //   235: iload           21
        //   237: aload           19
        //   239: lload_3        
        //   240: lconst_0       
        //   241: lcmp           
        //   242: ifle            274
        //   245: ifnonnull       272
        //   248: iconst_5       
        //   249: if_icmple       399
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: dload           22
        //   261: ldc2_w          0.25
        //   264: dcmpl          
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: aload           19
        //   274: lload_3        
        //   275: lconst_0       
        //   276: lcmp           
        //   277: iflt            331
        //   280: ifnonnull       329
        //   283: ifle            399
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload_0        
        //   294: getfield        me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   297: iconst_0       
        //   298: anewarray       Ljava/lang/Object;
        //   301: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   304: lload           5
        //   306: iconst_1       
        //   307: anewarray       Ljava/lang/Object;
        //   310: dup_x2         
        //   311: dup_x2         
        //   312: pop            
        //   313: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   316: iconst_0       
        //   317: swap           
        //   318: aastore        
        //   319: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Z
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: aload           19
        //   331: ifnonnull       396
        //   334: ifne            395
        //   337: goto            344
        //   340: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   343: athrow         
        //   344: aload_0        
        //   345: getfield        me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   348: iconst_0       
        //   349: anewarray       Ljava/lang/Object;
        //   352: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   355: lload           7
        //   357: iconst_1       
        //   358: anewarray       Ljava/lang/Object;
        //   361: dup_x2         
        //   362: dup_x2         
        //   363: pop            
        //   364: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   367: iconst_0       
        //   368: swap           
        //   369: aastore        
        //   370: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y5:([Ljava/lang/Object;)Z
        //   373: aload           19
        //   375: ifnonnull       396
        //   378: goto            385
        //   381: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   384: athrow         
        //   385: ifeq            399
        //   388: goto            395
        //   391: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   394: athrow         
        //   395: iconst_1       
        //   396: goto            400
        //   399: iconst_0       
        //   400: istore          25
        //   402: iload           25
        //   404: aload           19
        //   406: lload_3        
        //   407: lconst_0       
        //   408: lcmp           
        //   409: ifle            429
        //   412: ifnonnull       427
        //   415: ifeq            598
        //   418: goto            425
        //   421: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   424: athrow         
        //   425: iload           24
        //   427: aload           19
        //   429: lload_3        
        //   430: lconst_0       
        //   431: lcmp           
        //   432: iflt            477
        //   435: ifnonnull       475
        //   438: ifne            598
        //   441: goto            448
        //   444: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: aload           20
        //   450: lload           11
        //   452: iconst_1       
        //   453: anewarray       Ljava/lang/Object;
        //   456: dup_x2         
        //   457: dup_x2         
        //   458: pop            
        //   459: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   462: iconst_0       
        //   463: swap           
        //   464: aastore        
        //   465: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/windowclick/WrappedPacketInWindowClick.Vulcan_r:([Ljava/lang/Object;)I
        //   468: goto            475
        //   471: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   474: athrow         
        //   475: aload           19
        //   477: ifnonnull       539
        //   480: ifne            598
        //   483: goto            490
        //   486: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   489: athrow         
        //   490: aload_0        
        //   491: aload           19
        //   493: lload_3        
        //   494: lconst_0       
        //   495: lcmp           
        //   496: ifle            584
        //   499: ifnonnull       543
        //   502: goto            509
        //   505: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   508: athrow         
        //   509: lload           15
        //   511: iconst_1       
        //   512: anewarray       Ljava/lang/Object;
        //   515: dup_x2         
        //   516: dup_x2         
        //   517: pop            
        //   518: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   521: iconst_0       
        //   522: swap           
        //   523: aastore        
        //   524: invokevirtual   me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_p:([Ljava/lang/Object;)D
        //   527: aload_0        
        //   528: getfield        me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_A:D
        //   531: dcmpl          
        //   532: goto            539
        //   535: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   538: athrow         
        //   539: ifle            613
        //   542: aload_0        
        //   543: new             Ljava/lang/StringBuilder;
        //   546: dup            
        //   547: invokespecial   java/lang/StringBuilder.<init>:()V
        //   550: getstatic       me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.b:Ljava/lang/String;
        //   553: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   556: iload           21
        //   558: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   561: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   564: lload           9
        //   566: iconst_2       
        //   567: anewarray       Ljava/lang/Object;
        //   570: dup_x2         
        //   571: dup_x2         
        //   572: pop            
        //   573: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   576: iconst_1       
        //   577: swap           
        //   578: aastore        
        //   579: dup_x1         
        //   580: swap           
        //   581: iconst_0       
        //   582: swap           
        //   583: aastore        
        //   584: invokevirtual   me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_s:([Ljava/lang/Object;)V
        //   587: lload_3        
        //   588: lconst_0       
        //   589: lcmp           
        //   590: iflt            606
        //   593: aload           19
        //   595: ifnull          613
        //   598: aload_0        
        //   599: iconst_0       
        //   600: anewarray       Ljava/lang/Object;
        //   603: invokevirtual   me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.Vulcan_f:([Ljava/lang/Object;)V
        //   606: goto            613
        //   609: invokestatic    me/frep/vulcan/spigot/check/impl/player/inventory/InventoryA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   612: athrow         
        //   613: return         
        //    StackMapTable: 00 28 FF 00 FF 00 10 07 00 02 07 00 81 07 00 20 04 04 04 04 04 04 04 04 07 00 83 07 00 40 01 03 01 00 01 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 10 07 00 02 07 00 81 07 00 20 04 04 04 04 04 04 04 04 07 00 83 07 00 40 01 03 01 00 02 01 07 00 83 4E 07 00 18 03 5F 07 00 18 43 01 FF 00 01 00 10 07 00 02 07 00 81 07 00 20 04 04 04 04 04 04 04 04 07 00 83 07 00 40 01 03 01 00 02 01 07 00 83 48 07 00 18 03 64 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 14 00 11 07 00 02 07 00 81 07 00 20 04 04 04 04 04 04 04 04 07 00 83 07 00 40 01 03 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 11 07 00 02 07 00 81 07 00 20 04 04 04 04 04 04 04 04 07 00 83 07 00 40 01 03 01 01 00 02 01 07 00 83 4E 07 00 18 03 56 07 00 18 43 01 FF 00 01 00 11 07 00 02 07 00 81 07 00 20 04 04 04 04 04 04 04 04 07 00 83 07 00 40 01 03 01 01 00 02 01 07 00 83 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 28 00 11 07 00 02 07 00 81 07 00 20 04 04 04 04 04 04 04 04 07 00 83 07 00 40 01 03 01 01 00 02 07 00 02 07 00 81 0D 07 42 07 00 18 FF 00 03 00 0C 07 00 02 07 00 81 07 00 20 04 04 04 04 04 04 04 04 07 00 83 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  235    252    255    259    Ljava/lang/RuntimeException;
        //  248    265    268    272    Ljava/lang/RuntimeException;
        //  272    286    289    293    Ljava/lang/RuntimeException;
        //  283    322    325    329    Ljava/lang/RuntimeException;
        //  329    337    340    344    Ljava/lang/RuntimeException;
        //  334    378    381    385    Ljava/lang/RuntimeException;
        //  344    388    391    395    Ljava/lang/RuntimeException;
        //  402    418    421    425    Ljava/lang/RuntimeException;
        //  427    441    444    448    Ljava/lang/RuntimeException;
        //  438    468    471    475    Ljava/lang/RuntimeException;
        //  475    483    486    490    Ljava/lang/RuntimeException;
        //  480    502    505    509    Ljava/lang/RuntimeException;
        //  490    532    535    539    Ljava/lang/RuntimeException;
        //  543    606    609    613    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0344:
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
        int n3;
        int n2;
        final int n = n2 = (n3 = 47);
        final char[] charArray = "A#\u001eY\u0006w".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 26;
                        case 1 -> 101;
                        case 2 -> 82;
                        case 3 -> 29;
                        case 4 -> 90;
                        case 5 -> 101;
                        default -> 60;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
