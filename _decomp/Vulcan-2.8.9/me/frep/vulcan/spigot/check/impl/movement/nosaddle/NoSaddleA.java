// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.nosaddle;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "No Saddle", type = 'A', complexType = "Spoof", description = "Controlling an entity without a saddle.")
public class NoSaddleA extends AbstractCheck
{
    private static String[] Vulcan_N;
    private static final String[] d;
    
    public NoSaddleA(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          118241852980247
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          127598532482992
        //    38: lxor           
        //    39: lstore          9
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_C:()[Ljava/lang/String;
        //    45: astore          11
        //    47: aload_2        
        //    48: lload           5
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_v:([Ljava/lang/Object;)Z
        //    66: aload           11
        //    68: ifnonnull       95
        //    71: ifeq            612
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: iconst_0       
        //    82: anewarray       Ljava/lang/Object;
        //    85: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload           11
        //    97: ifnonnull       130
        //   100: ifeq            111
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: return         
        //   111: aload_0        
        //   112: getfield        me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   122: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   127: instanceof      Lorg/bukkit/entity/Horse;
        //   130: istore          12
        //   132: aload_0        
        //   133: getfield        me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:([Ljava/lang/Object;)D
        //   150: dstore          13
        //   152: iload           12
        //   154: ifeq            612
        //   157: aload_0        
        //   158: getfield        me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   168: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   173: checkcast       Lorg/bukkit/entity/Horse;
        //   176: astore          15
        //   178: aload           15
        //   180: aload           11
        //   182: lload_3        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: ifle            205
        //   188: ifnonnull       203
        //   191: ifnull          223
        //   194: goto            201
        //   197: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: aload           15
        //   203: aload           11
        //   205: ifnonnull       230
        //   208: invokeinterface org/bukkit/entity/Horse.isLeashed:()Z
        //   213: ifeq            228
        //   216: goto            223
        //   219: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: return         
        //   224: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload           15
        //   230: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //   233: invokeinterface org/bukkit/entity/Horse.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //   238: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //   243: ldc2_w          2.25
        //   246: dmul           
        //   247: ldc2_w          0.1
        //   250: dadd           
        //   251: dstore          16
        //   253: aload           15
        //   255: invokeinterface org/bukkit/entity/Horse.getInventory:()Lorg/bukkit/inventory/HorseInventory;
        //   260: invokeinterface org/bukkit/inventory/HorseInventory.getSaddle:()Lorg/bukkit/inventory/ItemStack;
        //   265: astore          18
        //   267: dload           16
        //   269: dload           13
        //   271: dsub           
        //   272: dstore          19
        //   274: aload           18
        //   276: ifnonnull       345
        //   279: dload           19
        //   281: ldc2_w          0.3
        //   284: dcmpg          
        //   285: aload           11
        //   287: lload_3        
        //   288: lconst_0       
        //   289: lcmp           
        //   290: iflt            328
        //   293: ifnonnull       326
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: ifge            345
        //   306: goto            313
        //   309: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: dload           13
        //   315: ldc2_w          0.1
        //   318: dcmpl          
        //   319: goto            326
        //   322: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   325: athrow         
        //   326: aload           11
        //   328: ifnonnull       342
        //   331: ifle            345
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: iconst_1       
        //   342: goto            346
        //   345: iconst_0       
        //   346: istore          21
        //   348: aload_0        
        //   349: getfield        me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   352: iconst_0       
        //   353: anewarray       Ljava/lang/Object;
        //   356: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   359: iconst_0       
        //   360: anewarray       Ljava/lang/Object;
        //   363: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:([Ljava/lang/Object;)I
        //   366: istore          22
        //   368: iload           21
        //   370: aload           11
        //   372: lload_3        
        //   373: lconst_0       
        //   374: lcmp           
        //   375: iflt            395
        //   378: ifnonnull       393
        //   381: ifeq            597
        //   384: goto            391
        //   387: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   390: athrow         
        //   391: iload           22
        //   393: aload           11
        //   395: lload_3        
        //   396: lconst_0       
        //   397: lcmp           
        //   398: ifle            454
        //   401: ifnonnull       446
        //   404: iconst_5       
        //   405: if_icmple       597
        //   408: goto            415
        //   411: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   414: athrow         
        //   415: aload_0        
        //   416: lload           9
        //   418: iconst_1       
        //   419: anewarray       Ljava/lang/Object;
        //   422: dup_x2         
        //   423: dup_x2         
        //   424: pop            
        //   425: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   428: iconst_0       
        //   429: swap           
        //   430: aastore        
        //   431: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_p:([Ljava/lang/Object;)D
        //   434: aload_0        
        //   435: getfield        me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_A:D
        //   438: dcmpl          
        //   439: goto            446
        //   442: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   445: athrow         
        //   446: lload_3        
        //   447: lconst_0       
        //   448: lcmp           
        //   449: iflt            555
        //   452: aload           11
        //   454: ifnonnull       555
        //   457: ifle            612
        //   460: goto            467
        //   463: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: aload_0        
        //   468: new             Ljava/lang/StringBuilder;
        //   471: dup            
        //   472: invokespecial   java/lang/StringBuilder.<init>:()V
        //   475: getstatic       me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.d:[Ljava/lang/String;
        //   478: iconst_1       
        //   479: aaload         
        //   480: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   483: dload           19
        //   485: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   488: getstatic       me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.d:[Ljava/lang/String;
        //   491: iconst_0       
        //   492: aaload         
        //   493: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   496: dload           13
        //   498: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   501: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   504: lload           7
        //   506: iconst_2       
        //   507: anewarray       Ljava/lang/Object;
        //   510: dup_x2         
        //   511: dup_x2         
        //   512: pop            
        //   513: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   516: iconst_1       
        //   517: swap           
        //   518: aastore        
        //   519: dup_x1         
        //   520: swap           
        //   521: iconst_0       
        //   522: swap           
        //   523: aastore        
        //   524: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_s:([Ljava/lang/Object;)V
        //   527: aload           11
        //   529: lload_3        
        //   530: lconst_0       
        //   531: lcmp           
        //   532: iflt            594
        //   535: ifnonnull       586
        //   538: goto            545
        //   541: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   544: athrow         
        //   545: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_B:Z
        //   548: goto            555
        //   551: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   554: athrow         
        //   555: ifeq            612
        //   558: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   561: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   564: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   567: aload_0        
        //   568: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA;)Ljava/lang/Runnable;
        //   573: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   578: pop            
        //   579: goto            586
        //   582: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   585: athrow         
        //   586: lload_3        
        //   587: lconst_0       
        //   588: lcmp           
        //   589: ifle            605
        //   592: aload           11
        //   594: ifnull          612
        //   597: aload_0        
        //   598: iconst_0       
        //   599: anewarray       Ljava/lang/Object;
        //   602: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.Vulcan_f:([Ljava/lang/Object;)V
        //   605: goto            612
        //   608: invokestatic    me/frep/vulcan/spigot/check/impl/movement/nosaddle/NoSaddleA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   611: athrow         
        //   612: return         
        //    StackMapTable: 00 33 FF 00 4D 00 08 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 00 01 07 00 19 03 49 07 00 19 43 01 4A 07 00 19 03 00 52 01 FF 00 42 00 0B 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 01 03 07 00 53 00 01 07 00 19 03 41 07 00 53 FF 00 01 00 0B 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 01 03 07 00 53 00 02 07 00 53 07 00 38 4D 07 00 19 03 40 07 00 19 03 41 07 00 53 FF 00 44 00 0E 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 01 03 07 00 53 03 07 00 83 03 00 01 07 00 19 43 01 45 07 00 19 03 48 07 00 19 43 01 FF 00 01 00 0E 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 01 03 07 00 53 03 07 00 83 03 00 02 01 07 00 38 48 07 00 19 03 40 01 02 40 01 FF 00 28 00 10 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 01 03 07 00 53 03 07 00 83 03 01 01 00 01 07 00 19 03 41 01 FF 00 01 00 10 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 01 03 07 00 53 03 07 00 83 03 01 01 00 02 01 07 00 38 4F 07 00 19 03 5A 07 00 19 43 01 FF 00 07 00 10 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 01 03 07 00 53 03 07 00 83 03 01 01 00 02 01 07 00 38 48 07 00 19 03 F7 00 49 07 00 19 03 45 07 00 19 43 01 5A 07 00 19 03 47 07 00 38 02 07 42 07 00 19 FF 00 03 00 08 07 00 02 07 00 37 07 00 21 04 04 04 04 07 00 38 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     74     77     81     Ljava/lang/RuntimeException;
        //  71     88     91     95     Ljava/lang/RuntimeException;
        //  95     103    106    110    Ljava/lang/RuntimeException;
        //  178    194    197    201    Ljava/lang/RuntimeException;
        //  203    216    219    223    Ljava/lang/RuntimeException;
        //  208    224    224    228    Ljava/lang/RuntimeException;
        //  274    296    299    303    Ljava/lang/RuntimeException;
        //  279    306    309    313    Ljava/lang/RuntimeException;
        //  303    319    322    326    Ljava/lang/RuntimeException;
        //  326    334    337    341    Ljava/lang/RuntimeException;
        //  368    384    387    391    Ljava/lang/RuntimeException;
        //  393    408    411    415    Ljava/lang/RuntimeException;
        //  404    439    442    446    Ljava/lang/RuntimeException;
        //  446    460    463    467    Ljava/lang/RuntimeException;
        //  457    538    541    545    Ljava/lang/RuntimeException;
        //  467    548    551    555    Ljava/lang/RuntimeException;
        //  555    579    582    586    Ljava/lang/RuntimeException;
        //  586    605    608    612    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0303:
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
    
    private void lambda$handle$0() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    public static void Vulcan_s(final String[] vulcan_N) {
        NoSaddleA.Vulcan_N = vulcan_N;
    }
    
    public static String[] Vulcan_C() {
        return NoSaddleA.Vulcan_N;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] d2 = new String[2];
        final String[] array = null;
        int n = 0;
        Vulcan_s(array);
        final String s;
        final int length = (s = "\u0006\u0015SIrZ6|L\u0005B\u0018PC;").length();
        int char1 = 9;
        int index = -1;
        Label_0026: {
            break Label_0026;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 107);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0195: {
                        if (length2 > 1) {
                            break Label_0195;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 77;
                                case 1 -> 26;
                                case 2 -> 93;
                                case 3 -> 78;
                                case 4 -> 109;
                                case 5 -> 80;
                                default -> 5;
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
