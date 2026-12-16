// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.antilevitation;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Anti Levitation", type = 'A', complexType = "Ignore", description = "Ignored Levitation effect.")
public class AntiLevitationA extends AbstractCheck
{
    private static AbstractCheck[] Vulcan_G;
    private static final String[] b;
    
    public AntiLevitationA(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          73208193498323
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnonnull       105
        //    80: ifeq            1159
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: lload_2        
        //   108: lconst_0       
        //   109: lcmp           
        //   110: iflt            142
        //   113: ifnonnull       140
        //   116: ifne            1159
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //   133: goto            140
        //   136: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload           13
        //   142: ifnonnull       198
        //   145: ifne            201
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload_0        
        //   156: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   159: aload           13
        //   161: lload_2        
        //   162: lconst_0       
        //   163: lcmp           
        //   164: ifle            210
        //   167: ifnonnull       206
        //   170: goto            177
        //   173: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   176: athrow         
        //   177: iconst_0       
        //   178: anewarray       Ljava/lang/Object;
        //   181: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   184: iconst_0       
        //   185: anewarray       Ljava/lang/Object;
        //   188: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tV:([Ljava/lang/Object;)I
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: ifge            202
        //   201: return         
        //   202: aload_0        
        //   203: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   206: iconst_0       
        //   207: anewarray       Ljava/lang/Object;
        //   210: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   213: iconst_0       
        //   214: anewarray       Ljava/lang/Object;
        //   217: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   220: dstore          14
        //   222: aload_0        
        //   223: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   226: iconst_0       
        //   227: anewarray       Ljava/lang/Object;
        //   230: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   233: iconst_0       
        //   234: anewarray       Ljava/lang/Object;
        //   237: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //   240: istore          16
        //   242: aload_0        
        //   243: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   246: iconst_0       
        //   247: anewarray       Ljava/lang/Object;
        //   250: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   253: iconst_0       
        //   254: anewarray       Ljava/lang/Object;
        //   257: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   260: istore          17
        //   262: aload_0        
        //   263: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   266: iconst_0       
        //   267: anewarray       Ljava/lang/Object;
        //   270: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   273: iconst_0       
        //   274: anewarray       Ljava/lang/Object;
        //   277: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:([Ljava/lang/Object;)Z
        //   280: istore          18
        //   282: aload_0        
        //   283: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   286: iconst_0       
        //   287: anewarray       Ljava/lang/Object;
        //   290: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   293: iconst_0       
        //   294: anewarray       Ljava/lang/Object;
        //   297: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pE:([Ljava/lang/Object;)Z
        //   300: istore          19
        //   302: iload           18
        //   304: aload           13
        //   306: lload_2        
        //   307: lconst_0       
        //   308: lcmp           
        //   309: ifle            329
        //   312: ifnonnull       327
        //   315: ifeq            419
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   324: athrow         
        //   325: iload           17
        //   327: aload           13
        //   329: ifnonnull       416
        //   332: ifne            415
        //   335: goto            342
        //   338: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   341: athrow         
        //   342: dload           14
        //   344: dconst_0       
        //   345: dcmpg          
        //   346: aload           13
        //   348: ifnonnull       416
        //   351: goto            358
        //   354: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   357: athrow         
        //   358: iflt            415
        //   361: goto            368
        //   364: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   367: athrow         
        //   368: iload           19
        //   370: aload           13
        //   372: lload_2        
        //   373: lconst_0       
        //   374: lcmp           
        //   375: iflt            402
        //   378: ifnonnull       400
        //   381: goto            388
        //   384: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: ifne            419
        //   391: goto            398
        //   394: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   397: athrow         
        //   398: iload           16
        //   400: aload           13
        //   402: ifnonnull       416
        //   405: ifeq            419
        //   408: goto            415
        //   411: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   414: athrow         
        //   415: iconst_1       
        //   416: goto            420
        //   419: iconst_0       
        //   420: istore          20
        //   422: aload_0        
        //   423: bipush          35
        //   425: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   428: dup            
        //   429: iconst_0       
        //   430: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   433: aastore        
        //   434: dup            
        //   435: iconst_1       
        //   436: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   439: aastore        
        //   440: dup            
        //   441: iconst_2       
        //   442: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   445: aastore        
        //   446: dup            
        //   447: iconst_3       
        //   448: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   451: aastore        
        //   452: dup            
        //   453: iconst_4       
        //   454: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   457: aastore        
        //   458: dup            
        //   459: iconst_5       
        //   460: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   463: aastore        
        //   464: dup            
        //   465: bipush          6
        //   467: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   470: aastore        
        //   471: dup            
        //   472: bipush          7
        //   474: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   477: aastore        
        //   478: dup            
        //   479: bipush          8
        //   481: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   484: aastore        
        //   485: dup            
        //   486: bipush          9
        //   488: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   491: aastore        
        //   492: dup            
        //   493: bipush          10
        //   495: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   498: aastore        
        //   499: dup            
        //   500: bipush          11
        //   502: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   505: aastore        
        //   506: dup            
        //   507: bipush          12
        //   509: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   512: aastore        
        //   513: dup            
        //   514: bipush          13
        //   516: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED_CHUNK_LOAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   519: aastore        
        //   520: dup            
        //   521: bipush          14
        //   523: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   526: aastore        
        //   527: dup            
        //   528: bipush          15
        //   530: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   533: aastore        
        //   534: dup            
        //   535: bipush          16
        //   537: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   540: aastore        
        //   541: dup            
        //   542: bipush          17
        //   544: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   547: aastore        
        //   548: dup            
        //   549: bipush          18
        //   551: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   554: aastore        
        //   555: dup            
        //   556: bipush          19
        //   558: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   561: aastore        
        //   562: dup            
        //   563: bipush          20
        //   565: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   568: aastore        
        //   569: dup            
        //   570: bipush          21
        //   572: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   575: aastore        
        //   576: dup            
        //   577: bipush          22
        //   579: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   582: aastore        
        //   583: dup            
        //   584: bipush          23
        //   586: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   589: aastore        
        //   590: dup            
        //   591: bipush          24
        //   593: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   596: aastore        
        //   597: dup            
        //   598: bipush          25
        //   600: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   603: aastore        
        //   604: dup            
        //   605: bipush          26
        //   607: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   610: aastore        
        //   611: dup            
        //   612: bipush          27
        //   614: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   617: aastore        
        //   618: dup            
        //   619: bipush          28
        //   621: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   624: aastore        
        //   625: dup            
        //   626: bipush          29
        //   628: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   631: aastore        
        //   632: dup            
        //   633: bipush          30
        //   635: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   638: aastore        
        //   639: dup            
        //   640: bipush          31
        //   642: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   645: aastore        
        //   646: dup            
        //   647: bipush          32
        //   649: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   652: aastore        
        //   653: dup            
        //   654: bipush          33
        //   656: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE_GATE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   659: aastore        
        //   660: dup            
        //   661: bipush          34
        //   663: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   666: aastore        
        //   667: lload           9
        //   669: iconst_2       
        //   670: anewarray       Ljava/lang/Object;
        //   673: dup_x2         
        //   674: dup_x2         
        //   675: pop            
        //   676: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   679: iconst_1       
        //   680: swap           
        //   681: aastore        
        //   682: dup_x1         
        //   683: swap           
        //   684: iconst_0       
        //   685: swap           
        //   686: aastore        
        //   687: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_H:([Ljava/lang/Object;)Z
        //   690: aload           13
        //   692: ifnonnull       946
        //   695: ifne            945
        //   698: goto            705
        //   701: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   704: athrow         
        //   705: aload_0        
        //   706: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   709: iconst_0       
        //   710: anewarray       Ljava/lang/Object;
        //   713: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   716: iconst_0       
        //   717: anewarray       Ljava/lang/Object;
        //   720: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //   723: aload           13
        //   725: ifnonnull       946
        //   728: goto            735
        //   731: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   734: athrow         
        //   735: ifne            945
        //   738: goto            745
        //   741: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   744: athrow         
        //   745: aload_0        
        //   746: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   749: iconst_0       
        //   750: anewarray       Ljava/lang/Object;
        //   753: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   756: iconst_0       
        //   757: anewarray       Ljava/lang/Object;
        //   760: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yr:([Ljava/lang/Object;)Z
        //   763: aload           13
        //   765: ifnonnull       946
        //   768: goto            775
        //   771: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   774: athrow         
        //   775: ifne            945
        //   778: goto            785
        //   781: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   784: athrow         
        //   785: aload_0        
        //   786: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   789: iconst_0       
        //   790: anewarray       Ljava/lang/Object;
        //   793: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   796: iconst_0       
        //   797: anewarray       Ljava/lang/Object;
        //   800: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   803: aload           13
        //   805: ifnonnull       946
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: ifne            945
        //   818: goto            825
        //   821: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   824: athrow         
        //   825: aload_0        
        //   826: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   829: iconst_0       
        //   830: anewarray       Ljava/lang/Object;
        //   833: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   836: iconst_0       
        //   837: anewarray       Ljava/lang/Object;
        //   840: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yv:([Ljava/lang/Object;)Z
        //   843: aload           13
        //   845: ifnonnull       946
        //   848: goto            855
        //   851: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   854: athrow         
        //   855: ifne            945
        //   858: goto            865
        //   861: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   864: athrow         
        //   865: aload_0        
        //   866: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   869: iconst_0       
        //   870: anewarray       Ljava/lang/Object;
        //   873: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   876: iconst_0       
        //   877: anewarray       Ljava/lang/Object;
        //   880: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ps:([Ljava/lang/Object;)Z
        //   883: aload           13
        //   885: ifnonnull       946
        //   888: goto            895
        //   891: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   894: athrow         
        //   895: ifne            945
        //   898: goto            905
        //   901: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   904: athrow         
        //   905: aload_0        
        //   906: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   909: iconst_0       
        //   910: anewarray       Ljava/lang/Object;
        //   913: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   916: iconst_0       
        //   917: anewarray       Ljava/lang/Object;
        //   920: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yb:([Ljava/lang/Object;)Z
        //   923: aload           13
        //   925: ifnonnull       946
        //   928: goto            935
        //   931: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   934: athrow         
        //   935: ifeq            949
        //   938: goto            945
        //   941: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   944: athrow         
        //   945: iconst_1       
        //   946: goto            950
        //   949: iconst_0       
        //   950: istore          21
        //   952: iload           20
        //   954: aload           13
        //   956: lload_2        
        //   957: lconst_0       
        //   958: lcmp           
        //   959: ifle            979
        //   962: ifnonnull       977
        //   965: ifeq            1144
        //   968: goto            975
        //   971: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   974: athrow         
        //   975: iload           21
        //   977: aload           13
        //   979: ifnonnull       1041
        //   982: ifne            1144
        //   985: goto            992
        //   988: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   991: athrow         
        //   992: aload_0        
        //   993: aload           13
        //   995: lload_2        
        //   996: lconst_0       
        //   997: lcmp           
        //   998: iflt            1130
        //  1001: ifnonnull       1045
        //  1004: goto            1011
        //  1007: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1010: athrow         
        //  1011: lload           11
        //  1013: iconst_1       
        //  1014: anewarray       Ljava/lang/Object;
        //  1017: dup_x2         
        //  1018: dup_x2         
        //  1019: pop            
        //  1020: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1023: iconst_0       
        //  1024: swap           
        //  1025: aastore        
        //  1026: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_p:([Ljava/lang/Object;)D
        //  1029: aload_0        
        //  1030: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_A:D
        //  1033: dcmpl          
        //  1034: goto            1041
        //  1037: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1040: athrow         
        //  1041: ifle            1159
        //  1044: aload_0        
        //  1045: new             Ljava/lang/StringBuilder;
        //  1048: dup            
        //  1049: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1052: getstatic       me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.b:[Ljava/lang/String;
        //  1055: iconst_2       
        //  1056: aaload         
        //  1057: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1060: dload           14
        //  1062: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1065: getstatic       me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.b:[Ljava/lang/String;
        //  1068: iconst_1       
        //  1069: aaload         
        //  1070: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1073: iload           17
        //  1075: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //  1078: getstatic       me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.b:[Ljava/lang/String;
        //  1081: iconst_0       
        //  1082: aaload         
        //  1083: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1086: aload_0        
        //  1087: getfield        me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1090: iconst_0       
        //  1091: anewarray       Ljava/lang/Object;
        //  1094: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1097: iconst_0       
        //  1098: anewarray       Ljava/lang/Object;
        //  1101: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tV:([Ljava/lang/Object;)I
        //  1104: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1107: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1110: lload           5
        //  1112: iconst_2       
        //  1113: anewarray       Ljava/lang/Object;
        //  1116: dup_x2         
        //  1117: dup_x2         
        //  1118: pop            
        //  1119: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1122: iconst_1       
        //  1123: swap           
        //  1124: aastore        
        //  1125: dup_x1         
        //  1126: swap           
        //  1127: iconst_0       
        //  1128: swap           
        //  1129: aastore        
        //  1130: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_s:([Ljava/lang/Object;)V
        //  1133: lload_2        
        //  1134: lconst_0       
        //  1135: lcmp           
        //  1136: ifle            1152
        //  1139: aload           13
        //  1141: ifnull          1159
        //  1144: aload_0        
        //  1145: iconst_0       
        //  1146: anewarray       Ljava/lang/Object;
        //  1149: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.Vulcan_f:([Ljava/lang/Object;)V
        //  1152: goto            1159
        //  1155: invokestatic    me/frep/vulcan/spigot/check/impl/movement/antilevitation/AntiLevitationA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1158: athrow         
        //  1159: return         
        //    StackMapTable: 00 55 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 00 01 07 00 1A 03 4A 07 00 1A 43 01 50 07 00 1A 03 49 07 00 1A 43 01 FF 00 01 00 09 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 00 02 01 07 00 3B 48 07 00 1A 03 51 07 00 1A 43 07 00 4D 50 07 00 1A 43 01 02 00 43 07 00 4D FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 00 02 07 00 4D 07 00 3A FF 00 6E 00 0E 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 03 01 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 03 01 01 01 01 00 02 01 07 00 3B 48 07 00 1A 03 4B 07 00 1A 43 01 45 07 00 1A 03 4F 07 00 1A 43 01 45 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 03 01 01 01 01 00 02 01 07 00 3B 48 07 00 1A 03 40 01 02 40 01 FF 01 18 00 0F 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 03 01 01 01 01 01 00 01 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 40 01 02 40 01 FF 00 14 00 10 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 03 01 01 01 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 10 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 03 01 01 01 01 01 01 00 02 01 07 00 3B 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FF 00 54 00 10 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 03 01 01 01 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 07 00 3B 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    119    122    126    Ljava/lang/RuntimeException;
        //  116    133    136    140    Ljava/lang/RuntimeException;
        //  140    148    151    155    Ljava/lang/RuntimeException;
        //  145    170    173    177    Ljava/lang/RuntimeException;
        //  155    191    194    198    Ljava/lang/RuntimeException;
        //  302    318    321    325    Ljava/lang/RuntimeException;
        //  327    335    338    342    Ljava/lang/RuntimeException;
        //  332    351    354    358    Ljava/lang/RuntimeException;
        //  342    361    364    368    Ljava/lang/RuntimeException;
        //  358    381    384    388    Ljava/lang/RuntimeException;
        //  368    391    394    398    Ljava/lang/RuntimeException;
        //  400    408    411    415    Ljava/lang/RuntimeException;
        //  422    698    701    705    Ljava/lang/RuntimeException;
        //  695    728    731    735    Ljava/lang/RuntimeException;
        //  705    738    741    745    Ljava/lang/RuntimeException;
        //  735    768    771    775    Ljava/lang/RuntimeException;
        //  745    778    781    785    Ljava/lang/RuntimeException;
        //  775    808    811    815    Ljava/lang/RuntimeException;
        //  785    818    821    825    Ljava/lang/RuntimeException;
        //  815    848    851    855    Ljava/lang/RuntimeException;
        //  825    858    861    865    Ljava/lang/RuntimeException;
        //  855    888    891    895    Ljava/lang/RuntimeException;
        //  865    898    901    905    Ljava/lang/RuntimeException;
        //  895    928    931    935    Ljava/lang/RuntimeException;
        //  905    938    941    945    Ljava/lang/RuntimeException;
        //  952    968    971    975    Ljava/lang/RuntimeException;
        //  977    985    988    992    Ljava/lang/RuntimeException;
        //  982    1004   1007   1011   Ljava/lang/RuntimeException;
        //  992    1034   1037   1041   Ljava/lang/RuntimeException;
        //  1045   1152   1155   1159   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0155:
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
    
    public static void Vulcan_t(final AbstractCheck[] vulcan_G) {
        AntiLevitationA.Vulcan_G = vulcan_G;
    }
    
    public static AbstractCheck[] Vulcan_t() {
        return AntiLevitationA.Vulcan_G;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[3];
        int n = 0;
        final AbstractCheck[] array = null;
        final String s;
        final int length = (s = "\u0010afA}h\u0014Yey\f\n\u0010oevcn\u0007^d6\u0007TegEpXO").length();
        Vulcan_t(array);
        int char1 = 11;
        int index = -1;
        Label_0027: {
            break Label_0027;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 91);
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
                                case 0 -> 107;
                                case 1 -> 91;
                                case 2 -> 80;
                                case 3 -> 106;
                                case 4 -> 74;
                                case 5 -> 90;
                                default -> 41;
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
