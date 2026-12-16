// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.invalid;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Invalid", type = 'I', complexType = "Invalid Y movement", description = "Impossible Y change.")
public class InvalidI extends AbstractCheck
{
    private static final String[] b;
    
    public InvalidI(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          99927444616179
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          73311158974746
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          73208193498323
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          101805075176407
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          127598532482992
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidJ.Vulcan_J:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           9
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnonnull       110
        //    85: ifeq            1568
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_i:([Ljava/lang/Object;)Z
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload           15
        //   112: ifnonnull       184
        //   115: ifne            1568
        //   118: goto            125
        //   121: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: aload_0        
        //   126: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   129: aload           15
        //   131: lload_3        
        //   132: lconst_0       
        //   133: lcmp           
        //   134: ifle            196
        //   137: ifnonnull       192
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: iconst_0       
        //   148: anewarray       Ljava/lang/Object;
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   154: lload           7
        //   156: iconst_2       
        //   157: anewarray       Ljava/lang/Object;
        //   160: dup_x2         
        //   161: dup_x2         
        //   162: pop            
        //   163: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   166: iconst_1       
        //   167: swap           
        //   168: aastore        
        //   169: dup_x1         
        //   170: swap           
        //   171: iconst_0       
        //   172: swap           
        //   173: aastore        
        //   174: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_E:([Ljava/lang/Object;)Z
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: ifeq            188
        //   187: return         
        //   188: aload_0        
        //   189: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   192: iconst_0       
        //   193: anewarray       Ljava/lang/Object;
        //   196: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   199: iconst_0       
        //   200: anewarray       Ljava/lang/Object;
        //   203: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   206: dstore          16
        //   208: aload_0        
        //   209: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   212: iconst_0       
        //   213: anewarray       Ljava/lang/Object;
        //   216: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   219: iconst_0       
        //   220: anewarray       Ljava/lang/Object;
        //   223: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   226: istore          18
        //   228: aload_0        
        //   229: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   239: iconst_0       
        //   240: anewarray       Ljava/lang/Object;
        //   243: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)I
        //   246: aload           15
        //   248: ifnonnull       271
        //   251: bipush          20
        //   253: if_icmpge       274
        //   256: goto            263
        //   259: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   262: athrow         
        //   263: iconst_1       
        //   264: goto            271
        //   267: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: goto            275
        //   274: iconst_0       
        //   275: istore          19
        //   277: aload_0        
        //   278: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   281: iconst_0       
        //   282: anewarray       Ljava/lang/Object;
        //   285: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   288: iconst_0       
        //   289: anewarray       Ljava/lang/Object;
        //   292: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //   295: aload           15
        //   297: ifnonnull       320
        //   300: bipush          40
        //   302: if_icmpge       323
        //   305: goto            312
        //   308: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   311: athrow         
        //   312: iconst_1       
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: goto            324
        //   323: iconst_0       
        //   324: istore          20
        //   326: aload_0        
        //   327: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   330: iconst_0       
        //   331: anewarray       Ljava/lang/Object;
        //   334: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   337: iconst_0       
        //   338: anewarray       Ljava/lang/Object;
        //   341: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   344: aload           15
        //   346: ifnonnull       369
        //   349: bipush          100
        //   351: if_icmpge       372
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: iconst_1       
        //   362: goto            369
        //   365: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   368: athrow         
        //   369: goto            373
        //   372: iconst_0       
        //   373: istore          21
        //   375: aload_0        
        //   376: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   379: iconst_0       
        //   380: anewarray       Ljava/lang/Object;
        //   383: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   386: iconst_0       
        //   387: anewarray       Ljava/lang/Object;
        //   390: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Z:([Ljava/lang/Object;)I
        //   393: aload           15
        //   395: ifnonnull       418
        //   398: bipush          30
        //   400: if_icmpge       421
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: iconst_1       
        //   411: goto            418
        //   414: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   417: athrow         
        //   418: goto            422
        //   421: iconst_0       
        //   422: istore          22
        //   424: aload_0        
        //   425: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   428: iconst_0       
        //   429: anewarray       Ljava/lang/Object;
        //   432: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   435: iconst_0       
        //   436: anewarray       Ljava/lang/Object;
        //   439: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_td:([Ljava/lang/Object;)I
        //   442: aload           15
        //   444: ifnonnull       468
        //   447: sipush          200
        //   450: if_icmpge       471
        //   453: goto            460
        //   456: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   459: athrow         
        //   460: iconst_1       
        //   461: goto            468
        //   464: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   467: athrow         
        //   468: goto            472
        //   471: iconst_0       
        //   472: istore          23
        //   474: aload_0        
        //   475: iconst_1       
        //   476: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   479: dup            
        //   480: iconst_0       
        //   481: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREBALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   484: aastore        
        //   485: lload           11
        //   487: iconst_2       
        //   488: anewarray       Ljava/lang/Object;
        //   491: dup_x2         
        //   492: dup_x2         
        //   493: pop            
        //   494: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   497: iconst_1       
        //   498: swap           
        //   499: aastore        
        //   500: dup_x1         
        //   501: swap           
        //   502: iconst_0       
        //   503: swap           
        //   504: aastore        
        //   505: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_H:([Ljava/lang/Object;)Z
        //   508: istore          24
        //   510: aload_0        
        //   511: iconst_1       
        //   512: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   515: dup            
        //   516: iconst_0       
        //   517: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   520: aastore        
        //   521: lload           11
        //   523: iconst_2       
        //   524: anewarray       Ljava/lang/Object;
        //   527: dup_x2         
        //   528: dup_x2         
        //   529: pop            
        //   530: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   533: iconst_1       
        //   534: swap           
        //   535: aastore        
        //   536: dup_x1         
        //   537: swap           
        //   538: iconst_0       
        //   539: swap           
        //   540: aastore        
        //   541: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_H:([Ljava/lang/Object;)Z
        //   544: istore          25
        //   546: aload_0        
        //   547: bipush          31
        //   549: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   552: dup            
        //   553: iconst_0       
        //   554: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   557: aastore        
        //   558: dup            
        //   559: iconst_1       
        //   560: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   563: aastore        
        //   564: dup            
        //   565: iconst_2       
        //   566: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   569: aastore        
        //   570: dup            
        //   571: iconst_3       
        //   572: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   575: aastore        
        //   576: dup            
        //   577: iconst_4       
        //   578: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   581: aastore        
        //   582: dup            
        //   583: iconst_5       
        //   584: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   587: aastore        
        //   588: dup            
        //   589: bipush          6
        //   591: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   594: aastore        
        //   595: dup            
        //   596: bipush          7
        //   598: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   601: aastore        
        //   602: dup            
        //   603: bipush          8
        //   605: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   608: aastore        
        //   609: dup            
        //   610: bipush          9
        //   612: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   615: aastore        
        //   616: dup            
        //   617: bipush          10
        //   619: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   622: aastore        
        //   623: dup            
        //   624: bipush          11
        //   626: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   629: aastore        
        //   630: dup            
        //   631: bipush          12
        //   633: getstatic       me/frep/vulcan/spigot/Vulcan_D.WALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   636: aastore        
        //   637: dup            
        //   638: bipush          13
        //   640: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   643: aastore        
        //   644: dup            
        //   645: bipush          14
        //   647: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   650: aastore        
        //   651: dup            
        //   652: bipush          15
        //   654: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   657: aastore        
        //   658: dup            
        //   659: bipush          16
        //   661: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   664: aastore        
        //   665: dup            
        //   666: bipush          17
        //   668: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   671: aastore        
        //   672: dup            
        //   673: bipush          18
        //   675: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   678: aastore        
        //   679: dup            
        //   680: bipush          19
        //   682: getstatic       me/frep/vulcan/spigot/Vulcan_D.TURTLE_EGG:Lme/frep/vulcan/spigot/Vulcan_D;
        //   685: aastore        
        //   686: dup            
        //   687: bipush          20
        //   689: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   692: aastore        
        //   693: dup            
        //   694: bipush          21
        //   696: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   699: aastore        
        //   700: dup            
        //   701: bipush          22
        //   703: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   706: aastore        
        //   707: dup            
        //   708: bipush          23
        //   710: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   713: aastore        
        //   714: dup            
        //   715: bipush          24
        //   717: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   720: aastore        
        //   721: dup            
        //   722: bipush          25
        //   724: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   727: aastore        
        //   728: dup            
        //   729: bipush          26
        //   731: getstatic       me/frep/vulcan/spigot/Vulcan_D.MYTHIC_MOB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   734: aastore        
        //   735: dup            
        //   736: bipush          27
        //   738: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   741: aastore        
        //   742: dup            
        //   743: bipush          28
        //   745: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   748: aastore        
        //   749: dup            
        //   750: bipush          29
        //   752: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   755: aastore        
        //   756: dup            
        //   757: bipush          30
        //   759: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   762: aastore        
        //   763: lload           11
        //   765: iconst_2       
        //   766: anewarray       Ljava/lang/Object;
        //   769: dup_x2         
        //   770: dup_x2         
        //   771: pop            
        //   772: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   775: iconst_1       
        //   776: swap           
        //   777: aastore        
        //   778: dup_x1         
        //   779: swap           
        //   780: iconst_0       
        //   781: swap           
        //   782: aastore        
        //   783: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_H:([Ljava/lang/Object;)Z
        //   786: istore          26
        //   788: ldc2_w          1.25
        //   791: dstore          27
        //   793: iload           22
        //   795: aload           15
        //   797: lload_3        
        //   798: lconst_0       
        //   799: lcmp           
        //   800: ifle            828
        //   803: ifnonnull       826
        //   806: ifeq            824
        //   809: goto            816
        //   812: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   815: athrow         
        //   816: dload           27
        //   818: ldc2_w          0.4000000059604645
        //   821: dadd           
        //   822: dstore          27
        //   824: iload           24
        //   826: aload           15
        //   828: lload_3        
        //   829: lconst_0       
        //   830: lcmp           
        //   831: iflt            891
        //   834: ifnonnull       889
        //   837: ifeq            855
        //   840: goto            847
        //   843: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   846: athrow         
        //   847: dload           27
        //   849: ldc2_w          0.5
        //   852: dadd           
        //   853: dstore          27
        //   855: aload_0        
        //   856: iconst_1       
        //   857: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   860: dup            
        //   861: iconst_0       
        //   862: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   865: aastore        
        //   866: lload           11
        //   868: iconst_2       
        //   869: anewarray       Ljava/lang/Object;
        //   872: dup_x2         
        //   873: dup_x2         
        //   874: pop            
        //   875: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   878: iconst_1       
        //   879: swap           
        //   880: aastore        
        //   881: dup_x1         
        //   882: swap           
        //   883: iconst_0       
        //   884: swap           
        //   885: aastore        
        //   886: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_H:([Ljava/lang/Object;)Z
        //   889: aload           15
        //   891: lload_3        
        //   892: lconst_0       
        //   893: lcmp           
        //   894: ifle            954
        //   897: ifnonnull       952
        //   900: ifeq            918
        //   903: goto            910
        //   906: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   909: athrow         
        //   910: dload           27
        //   912: ldc2_w          0.125
        //   915: dadd           
        //   916: dstore          27
        //   918: aload_0        
        //   919: iconst_1       
        //   920: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   923: dup            
        //   924: iconst_0       
        //   925: getstatic       me/frep/vulcan/spigot/Vulcan_D.SKULL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   928: aastore        
        //   929: lload           11
        //   931: iconst_2       
        //   932: anewarray       Ljava/lang/Object;
        //   935: dup_x2         
        //   936: dup_x2         
        //   937: pop            
        //   938: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   941: iconst_1       
        //   942: swap           
        //   943: aastore        
        //   944: dup_x1         
        //   945: swap           
        //   946: iconst_0       
        //   947: swap           
        //   948: aastore        
        //   949: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_H:([Ljava/lang/Object;)Z
        //   952: aload           15
        //   954: lload_3        
        //   955: lconst_0       
        //   956: lcmp           
        //   957: iflt            1001
        //   960: ifnonnull       999
        //   963: ifeq            981
        //   966: goto            973
        //   969: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   972: athrow         
        //   973: dload           27
        //   975: ldc2_w          0.1
        //   978: dadd           
        //   979: dstore          27
        //   981: aload_0        
        //   982: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   985: iconst_0       
        //   986: anewarray       Ljava/lang/Object;
        //   989: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   992: iconst_0       
        //   993: anewarray       Ljava/lang/Object;
        //   996: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yj:([Ljava/lang/Object;)Z
        //   999: aload           15
        //  1001: lload_3        
        //  1002: lconst_0       
        //  1003: lcmp           
        //  1004: ifle            1048
        //  1007: ifnonnull       1046
        //  1010: ifeq            1028
        //  1013: goto            1020
        //  1016: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1019: athrow         
        //  1020: dload           27
        //  1022: ldc2_w          0.3
        //  1025: dadd           
        //  1026: dstore          27
        //  1028: aload_0        
        //  1029: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1032: iconst_0       
        //  1033: anewarray       Ljava/lang/Object;
        //  1036: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1039: iconst_0       
        //  1040: anewarray       Ljava/lang/Object;
        //  1043: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tM:([Ljava/lang/Object;)I
        //  1046: aload           15
        //  1048: lload_3        
        //  1049: lconst_0       
        //  1050: lcmp           
        //  1051: iflt            1097
        //  1054: ifnonnull       1095
        //  1057: bipush          20
        //  1059: if_icmpge       1077
        //  1062: goto            1069
        //  1065: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1068: athrow         
        //  1069: dload           27
        //  1071: ldc2_w          0.15000000596046448
        //  1074: dadd           
        //  1075: dstore          27
        //  1077: aload_0        
        //  1078: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1081: iconst_0       
        //  1082: anewarray       Ljava/lang/Object;
        //  1085: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1088: iconst_0       
        //  1089: anewarray       Ljava/lang/Object;
        //  1092: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)Z
        //  1095: aload           15
        //  1097: lload_3        
        //  1098: lconst_0       
        //  1099: lcmp           
        //  1100: iflt            1180
        //  1103: ifnonnull       1178
        //  1106: ifeq            1144
        //  1109: goto            1116
        //  1112: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1115: athrow         
        //  1116: dload           27
        //  1118: aload_0        
        //  1119: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1122: iconst_0       
        //  1123: anewarray       Ljava/lang/Object;
        //  1126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1129: iconst_0       
        //  1130: anewarray       Ljava/lang/Object;
        //  1133: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //  1136: i2f            
        //  1137: ldc             0.125
        //  1139: fmul           
        //  1140: f2d            
        //  1141: dadd           
        //  1142: dstore          27
        //  1144: aload_0        
        //  1145: iconst_1       
        //  1146: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1149: dup            
        //  1150: iconst_0       
        //  1151: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1154: aastore        
        //  1155: lload           11
        //  1157: iconst_2       
        //  1158: anewarray       Ljava/lang/Object;
        //  1161: dup_x2         
        //  1162: dup_x2         
        //  1163: pop            
        //  1164: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1167: iconst_1       
        //  1168: swap           
        //  1169: aastore        
        //  1170: dup_x1         
        //  1171: swap           
        //  1172: iconst_0       
        //  1173: swap           
        //  1174: aastore        
        //  1175: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_H:([Ljava/lang/Object;)Z
        //  1178: aload           15
        //  1180: lload_3        
        //  1181: lconst_0       
        //  1182: lcmp           
        //  1183: iflt            1211
        //  1186: ifnonnull       1209
        //  1189: ifeq            1207
        //  1192: goto            1199
        //  1195: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1198: athrow         
        //  1199: dload           27
        //  1201: ldc2_w          0.25
        //  1204: dadd           
        //  1205: dstore          27
        //  1207: iload           18
        //  1209: aload           15
        //  1211: lload_3        
        //  1212: lconst_0       
        //  1213: lcmp           
        //  1214: iflt            1244
        //  1217: ifnonnull       1242
        //  1220: ifle            1553
        //  1223: goto            1230
        //  1226: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1229: athrow         
        //  1230: dload           16
        //  1232: dload           27
        //  1234: dcmpl          
        //  1235: goto            1242
        //  1238: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1241: athrow         
        //  1242: aload           15
        //  1244: lload_3        
        //  1245: lconst_0       
        //  1246: lcmp           
        //  1247: ifle            1267
        //  1250: ifnonnull       1265
        //  1253: ifle            1553
        //  1256: goto            1263
        //  1259: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1262: athrow         
        //  1263: iload           19
        //  1265: aload           15
        //  1267: lload_3        
        //  1268: lconst_0       
        //  1269: lcmp           
        //  1270: ifle            1290
        //  1273: ifnonnull       1288
        //  1276: ifne            1553
        //  1279: goto            1286
        //  1282: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1285: athrow         
        //  1286: iload           26
        //  1288: aload           15
        //  1290: lload_3        
        //  1291: lconst_0       
        //  1292: lcmp           
        //  1293: ifle            1313
        //  1296: ifnonnull       1311
        //  1299: ifne            1553
        //  1302: goto            1309
        //  1305: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1308: athrow         
        //  1309: iload           20
        //  1311: aload           15
        //  1313: lload_3        
        //  1314: lconst_0       
        //  1315: lcmp           
        //  1316: iflt            1336
        //  1319: ifnonnull       1334
        //  1322: ifne            1553
        //  1325: goto            1332
        //  1328: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1331: athrow         
        //  1332: iload           21
        //  1334: aload           15
        //  1336: lload_3        
        //  1337: lconst_0       
        //  1338: lcmp           
        //  1339: ifle            1359
        //  1342: ifnonnull       1357
        //  1345: ifne            1553
        //  1348: goto            1355
        //  1351: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1354: athrow         
        //  1355: iload           23
        //  1357: aload           15
        //  1359: lload_3        
        //  1360: lconst_0       
        //  1361: lcmp           
        //  1362: iflt            1388
        //  1365: ifnonnull       1380
        //  1368: ifne            1553
        //  1371: goto            1378
        //  1374: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1377: athrow         
        //  1378: iload           25
        //  1380: lload_3        
        //  1381: lconst_0       
        //  1382: lcmp           
        //  1383: ifle            1450
        //  1386: aload           15
        //  1388: ifnonnull       1450
        //  1391: ifeq            1553
        //  1394: goto            1401
        //  1397: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1400: athrow         
        //  1401: aload_0        
        //  1402: aload           15
        //  1404: lload_3        
        //  1405: lconst_0       
        //  1406: lcmp           
        //  1407: iflt            1539
        //  1410: ifnonnull       1483
        //  1413: goto            1420
        //  1416: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1419: athrow         
        //  1420: lload           13
        //  1422: iconst_1       
        //  1423: anewarray       Ljava/lang/Object;
        //  1426: dup_x2         
        //  1427: dup_x2         
        //  1428: pop            
        //  1429: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1432: iconst_0       
        //  1433: swap           
        //  1434: aastore        
        //  1435: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_p:([Ljava/lang/Object;)D
        //  1438: aload_0        
        //  1439: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_A:D
        //  1442: dcmpl          
        //  1443: goto            1450
        //  1446: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1449: athrow         
        //  1450: lload_3        
        //  1451: lconst_0       
        //  1452: lcmp           
        //  1453: iflt            1465
        //  1456: ifgt            1475
        //  1459: dload           16
        //  1461: ldc2_w          2.5
        //  1464: dcmpl          
        //  1465: ifle            1568
        //  1468: goto            1475
        //  1471: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1474: athrow         
        //  1475: aload_0        
        //  1476: goto            1483
        //  1479: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1482: athrow         
        //  1483: new             Ljava/lang/StringBuilder;
        //  1486: dup            
        //  1487: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1490: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.b:[Ljava/lang/String;
        //  1493: iconst_0       
        //  1494: aaload         
        //  1495: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1498: dload           16
        //  1500: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1503: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.b:[Ljava/lang/String;
        //  1506: iconst_1       
        //  1507: aaload         
        //  1508: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1511: dload           27
        //  1513: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1516: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1519: lload           5
        //  1521: iconst_2       
        //  1522: anewarray       Ljava/lang/Object;
        //  1525: dup_x2         
        //  1526: dup_x2         
        //  1527: pop            
        //  1528: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1531: iconst_1       
        //  1532: swap           
        //  1533: aastore        
        //  1534: dup_x1         
        //  1535: swap           
        //  1536: iconst_0       
        //  1537: swap           
        //  1538: aastore        
        //  1539: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_s:([Ljava/lang/Object;)V
        //  1542: lload_3        
        //  1543: lconst_0       
        //  1544: lcmp           
        //  1545: ifle            1561
        //  1548: aload           15
        //  1550: ifnull          1568
        //  1553: aload_0        
        //  1554: iconst_0       
        //  1555: anewarray       Ljava/lang/Object;
        //  1558: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.Vulcan_f:([Ljava/lang/Object;)V
        //  1561: goto            1568
        //  1564: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1567: athrow         
        //  1568: return         
        //    StackMapTable: 00 80 FF 00 5B 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 01 07 00 18 03 4A 07 00 18 43 01 4A 07 00 18 03 51 07 00 18 43 07 00 4B 60 07 00 18 43 01 03 43 07 00 4B FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 02 07 00 4B 07 00 3C FF 00 3E 00 0C 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0D 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0E 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 21 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 01 53 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 01 07 00 18 03 07 41 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 61 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 61 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 51 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 51 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 50 07 00 18 03 07 51 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 1B 61 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 41 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 07 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 45 07 00 18 03 43 07 00 18 43 07 00 02 FF 00 37 00 15 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 01 03 00 02 07 00 02 07 00 3C 0D 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     103    106    110    Ljava/lang/RuntimeException;
        //  110    118    121    125    Ljava/lang/RuntimeException;
        //  115    140    143    147    Ljava/lang/RuntimeException;
        //  125    177    180    184    Ljava/lang/RuntimeException;
        //  228    256    259    263    Ljava/lang/RuntimeException;
        //  251    264    267    271    Ljava/lang/RuntimeException;
        //  277    305    308    312    Ljava/lang/RuntimeException;
        //  300    313    316    320    Ljava/lang/RuntimeException;
        //  326    354    357    361    Ljava/lang/RuntimeException;
        //  349    362    365    369    Ljava/lang/RuntimeException;
        //  375    403    406    410    Ljava/lang/RuntimeException;
        //  398    411    414    418    Ljava/lang/RuntimeException;
        //  424    453    456    460    Ljava/lang/RuntimeException;
        //  447    461    464    468    Ljava/lang/RuntimeException;
        //  793    809    812    816    Ljava/lang/RuntimeException;
        //  826    840    843    847    Ljava/lang/RuntimeException;
        //  889    903    906    910    Ljava/lang/RuntimeException;
        //  952    966    969    973    Ljava/lang/RuntimeException;
        //  999    1013   1016   1020   Ljava/lang/RuntimeException;
        //  1046   1062   1065   1069   Ljava/lang/RuntimeException;
        //  1095   1109   1112   1116   Ljava/lang/RuntimeException;
        //  1178   1192   1195   1199   Ljava/lang/RuntimeException;
        //  1209   1223   1226   1230   Ljava/lang/RuntimeException;
        //  1220   1235   1238   1242   Ljava/lang/RuntimeException;
        //  1242   1256   1259   1263   Ljava/lang/RuntimeException;
        //  1265   1279   1282   1286   Ljava/lang/RuntimeException;
        //  1288   1302   1305   1309   Ljava/lang/RuntimeException;
        //  1311   1325   1328   1332   Ljava/lang/RuntimeException;
        //  1334   1348   1351   1355   Ljava/lang/RuntimeException;
        //  1357   1371   1374   1378   Ljava/lang/RuntimeException;
        //  1380   1394   1397   1401   Ljava/lang/RuntimeException;
        //  1391   1413   1416   1420   Ljava/lang/RuntimeException;
        //  1401   1443   1446   1450   Ljava/lang/RuntimeException;
        //  1450   1468   1471   1475   Ljava/lang/RuntimeException;
        //  1459   1476   1479   1483   Ljava/lang/RuntimeException;
        //  1483   1561   1564   1568   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0125:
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
        final int length = (s = "HP\u0010D=m,\u0007\fY\u0015]5@,").length();
        int char1 = 7;
        int index = -1;
        Label_0023: {
            break Label_0023;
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
                                case 0 -> 21;
                                case 1 -> 12;
                                case 2 -> 69;
                                case 3 -> 9;
                                case 4 -> 101;
                                case 5 -> 13;
                                default -> 40;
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
