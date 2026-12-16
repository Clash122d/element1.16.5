// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.fastplace;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Map;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Fast Place", type = 'A', complexType = "Delay", description = "Placing blocks too quickly.")
public class FastPlaceA extends AbstractCheck
{
    private final Map Vulcan_Q;
    private int Vulcan_p;
    private static String[] Vulcan_W;
    private static final long b;
    private static final String[] d;
    
    public FastPlaceA(final Vulcan_eR vulcan_eR) {
        final long n = FastPlaceA.b ^ 0x8FB23BCFF68L;
        final String[] vulcan_S = Vulcan_S();
        super(vulcan_eR);
        final String[] array = vulcan_S;
        this.Vulcan_Q = new HashMap();
        if (array == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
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
        //    36: ldc2_w          81541055647596
        //    39: lxor           
        //    40: lstore          9
        //    42: pop2           
        //    43: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_S:()[Ljava/lang/String;
        //    46: astore          11
        //    48: aload           4
        //    50: aload           11
        //    52: ifnull          106
        //    55: lload           9
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //    73: ifeq            658
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: aload           4
        //    85: iconst_0       
        //    86: anewarray       Ljava/lang/Object;
        //    89: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //    99: goto            106
        //   102: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   109: astore          12
        //   111: aload_0        
        //   112: iconst_2       
        //   113: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   116: dup            
        //   117: iconst_0       
        //   118: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   121: aastore        
        //   122: dup            
        //   123: iconst_1       
        //   124: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   127: aastore        
        //   128: lload           7
        //   130: iconst_2       
        //   131: anewarray       Ljava/lang/Object;
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   140: iconst_1       
        //   141: swap           
        //   142: aastore        
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_0       
        //   146: swap           
        //   147: aastore        
        //   148: invokevirtual   me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_H:([Ljava/lang/Object;)Z
        //   151: aload           11
        //   153: ifnull          194
        //   156: ifne            193
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: aload           12
        //   168: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   171: aload           11
        //   173: ifnull          194
        //   176: goto            183
        //   179: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: ifeq            197
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: iconst_1       
        //   194: goto            198
        //   197: iconst_0       
        //   198: istore          13
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   204: iconst_0       
        //   205: anewarray       Ljava/lang/Object;
        //   208: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   211: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   216: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   219: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   222: getstatic       me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.d:[Ljava/lang/String;
        //   225: iconst_2       
        //   226: aaload         
        //   227: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   230: aload           11
        //   232: lload_2        
        //   233: lconst_0       
        //   234: lcmp           
        //   235: iflt            261
        //   238: ifnull          259
        //   241: ifeq            252
        //   244: goto            251
        //   247: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   250: athrow         
        //   251: return         
        //   252: iconst_0       
        //   253: anewarray       Ljava/lang/Object;
        //   256: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   259: aload           11
        //   261: ifnull          340
        //   264: ifeq            338
        //   267: goto            274
        //   270: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   273: athrow         
        //   274: aload_0        
        //   275: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   278: iconst_0       
        //   279: anewarray       Ljava/lang/Object;
        //   282: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   285: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   290: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   295: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   298: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   301: getstatic       me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.d:[Ljava/lang/String;
        //   304: iconst_0       
        //   305: aaload         
        //   306: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   309: aload           11
        //   311: lload_2        
        //   312: lconst_0       
        //   313: lcmp           
        //   314: ifle            342
        //   317: ifnull          340
        //   320: goto            327
        //   323: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   326: athrow         
        //   327: ifeq            338
        //   330: goto            337
        //   333: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   336: athrow         
        //   337: return         
        //   338: iload           13
        //   340: aload           11
        //   342: lload_2        
        //   343: lconst_0       
        //   344: lcmp           
        //   345: iflt            392
        //   348: ifnull          390
        //   351: ifne            461
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: aload           12
        //   363: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   366: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   371: iconst_1       
        //   372: anewarray       Ljava/lang/Object;
        //   375: dup_x1         
        //   376: swap           
        //   377: iconst_0       
        //   378: swap           
        //   379: aastore        
        //   380: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jM:([Ljava/lang/Object;)Z
        //   383: goto            390
        //   386: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: aload           11
        //   392: lload_2        
        //   393: lconst_0       
        //   394: lcmp           
        //   395: iflt            442
        //   398: ifnull          440
        //   401: ifne            461
        //   404: goto            411
        //   407: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   410: athrow         
        //   411: aload           12
        //   413: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   416: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   421: iconst_1       
        //   422: anewarray       Ljava/lang/Object;
        //   425: dup_x1         
        //   426: swap           
        //   427: iconst_0       
        //   428: swap           
        //   429: aastore        
        //   430: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_Y:([Ljava/lang/Object;)Z
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: aload           11
        //   442: lload_2        
        //   443: lconst_0       
        //   444: lcmp           
        //   445: ifle            530
        //   448: ifnull          522
        //   451: ifeq            462
        //   454: goto            461
        //   457: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   460: athrow         
        //   461: return         
        //   462: aload_0        
        //   463: dup            
        //   464: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_p:I
        //   467: iconst_1       
        //   468: iadd           
        //   469: putfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_p:I
        //   472: aload_0        
        //   473: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_Q:Ljava/util/Map;
        //   476: aload_0        
        //   477: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_p:I
        //   480: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   483: invokestatic    java/lang/System.currentTimeMillis:()J
        //   486: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   489: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   494: pop            
        //   495: invokestatic    java/lang/System.currentTimeMillis:()J
        //   498: aload_0        
        //   499: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_Q:Ljava/util/Map;
        //   502: iconst_1       
        //   503: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   506: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   511: checkcast       Ljava/lang/Long;
        //   514: invokevirtual   java/lang/Long.longValue:()J
        //   517: lsub           
        //   518: ldc2_w          1000
        //   521: lcmp           
        //   522: lload_2        
        //   523: lconst_0       
        //   524: lcmp           
        //   525: iflt            577
        //   528: aload           11
        //   530: ifnull          577
        //   533: ifle            658
        //   536: goto            543
        //   539: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   542: athrow         
        //   543: aload_0        
        //   544: lload_2        
        //   545: lconst_0       
        //   546: lcmp           
        //   547: ifle            654
        //   550: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_Q:Ljava/util/Map;
        //   553: aload           11
        //   555: ifnull          648
        //   558: goto            565
        //   561: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   564: athrow         
        //   565: invokeinterface java/util/Map.size:()I
        //   570: goto            577
        //   573: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   576: athrow         
        //   577: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rE:I
        //   580: if_icmple       644
        //   583: aload_0        
        //   584: new             Ljava/lang/StringBuilder;
        //   587: dup            
        //   588: invokespecial   java/lang/StringBuilder.<init>:()V
        //   591: getstatic       me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.d:[Ljava/lang/String;
        //   594: iconst_1       
        //   595: aaload         
        //   596: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   599: aload_0        
        //   600: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_Q:Ljava/util/Map;
        //   603: invokeinterface java/util/Map.size:()I
        //   608: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   611: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   614: lload           5
        //   616: iconst_2       
        //   617: anewarray       Ljava/lang/Object;
        //   620: dup_x2         
        //   621: dup_x2         
        //   622: pop            
        //   623: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   626: iconst_1       
        //   627: swap           
        //   628: aastore        
        //   629: dup_x1         
        //   630: swap           
        //   631: iconst_0       
        //   632: swap           
        //   633: aastore        
        //   634: invokevirtual   me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_s:([Ljava/lang/Object;)V
        //   637: goto            644
        //   640: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   643: athrow         
        //   644: aload_0        
        //   645: getfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_Q:Ljava/util/Map;
        //   648: invokeinterface java/util/Map.clear:()V
        //   653: aload_0        
        //   654: iconst_0       
        //   655: putfield        me/frep/vulcan/spigot/check/impl/player/fastplace/FastPlaceA.Vulcan_p:I
        //   658: return         
        //    StackMapTable: 00 35 FF 00 4F 00 08 07 00 02 07 00 53 04 07 00 41 04 04 04 07 00 35 00 01 07 00 39 03 52 07 00 39 43 07 00 49 FF 00 37 00 09 07 00 02 07 00 53 04 07 00 41 04 04 04 07 00 35 07 00 62 00 01 07 00 39 03 4C 07 00 39 43 01 45 07 00 39 03 40 01 02 40 01 FF 00 30 00 0A 07 00 02 07 00 53 04 07 00 41 04 04 04 07 00 35 07 00 62 01 00 01 07 00 39 03 00 46 01 FF 00 01 00 0A 07 00 02 07 00 53 04 07 00 41 04 04 04 07 00 35 07 00 62 01 00 02 01 07 00 35 48 07 00 39 03 70 07 00 39 43 01 45 07 00 39 03 00 41 01 FF 00 01 00 0A 07 00 02 07 00 53 04 07 00 41 04 04 04 07 00 35 07 00 62 01 00 02 01 07 00 35 4E 07 00 39 03 58 07 00 39 43 01 FF 00 01 00 0A 07 00 02 07 00 53 04 07 00 41 04 04 04 07 00 35 07 00 62 01 00 02 01 07 00 35 4E 07 00 39 03 58 07 00 39 43 01 FF 00 01 00 0A 07 00 02 07 00 53 04 07 00 41 04 04 04 07 00 35 07 00 62 01 00 02 01 07 00 35 4E 07 00 39 03 00 7B 01 FF 00 07 00 0A 07 00 02 07 00 53 04 07 00 41 04 04 04 07 00 35 07 00 62 01 00 02 01 07 00 35 48 07 00 39 03 51 07 00 39 43 07 00 BF 47 07 00 39 43 01 7E 07 00 39 03 43 07 00 BF 45 07 00 02 F9 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  48     76     79     83     Ljava/lang/RuntimeException;
        //  55     99     102    106    Ljava/lang/RuntimeException;
        //  111    159    162    166    Ljava/lang/RuntimeException;
        //  156    176    179    183    Ljava/lang/RuntimeException;
        //  166    186    189    193    Ljava/lang/RuntimeException;
        //  200    244    247    251    Ljava/lang/RuntimeException;
        //  259    267    270    274    Ljava/lang/RuntimeException;
        //  264    320    323    327    Ljava/lang/RuntimeException;
        //  274    330    333    337    Ljava/lang/RuntimeException;
        //  340    354    357    361    Ljava/lang/RuntimeException;
        //  351    383    386    390    Ljava/lang/RuntimeException;
        //  390    404    407    411    Ljava/lang/RuntimeException;
        //  401    433    436    440    Ljava/lang/RuntimeException;
        //  440    454    457    461    Ljava/lang/RuntimeException;
        //  522    536    539    543    Ljava/lang/RuntimeException;
        //  533    558    561    565    Ljava/lang/RuntimeException;
        //  543    570    573    577    Ljava/lang/RuntimeException;
        //  577    637    640    644    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0166:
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
    
    public static void Vulcan_L(final String[] vulcan_W) {
        FastPlaceA.Vulcan_W = vulcan_W;
    }
    
    public static String[] Vulcan_S() {
        return FastPlaceA.Vulcan_W;
    }
    
    static {
        b = Vulcan_a.a(-142263779005731704L, 9045032718630219243L, MethodHandles.lookup().lookupClass()).a(65678269046744L);
        final String[] array = new String[2];
        final long n = FastPlaceA.b ^ 0x1233F81C6F2L;
        Vulcan_L(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[3];
        int n2 = 0;
        final String s;
        final int length = (s = "zQ\u0088\u007fv\u0080\u00e2|\b\u00c294\u00da\u008e\u00dc«j\bzQ\u0088\u007fv\u0080\u00e2|").length();
        int char1 = 8;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n2++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        d = d2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
