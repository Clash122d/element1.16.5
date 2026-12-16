// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import java.util.HashMap;

class Vulcan_i
{
    private final HashMap Vulcan_J;
    final Vulcan_sK Vulcan_N;
    private static final long a;
    
    private Vulcan_i(final Vulcan_sK vulcan_N) {
        this.Vulcan_N = vulcan_N;
        this.Vulcan_J = new HashMap();
    }
    
    void Vulcan_D(final Object[] array) {
        final String key = (String)array[0];
        final long longValue = (long)array[1];
        final Object value = array[2];
        final long n = Vulcan_i.a ^ longValue;
        final String[] vulcan_j = Vulcan_sK.Vulcan_j();
        Label_0055: {
            Object o;
            try {
                o = value;
                if (vulcan_j == null) {
                    return;
                }
                if (o != null) {
                    break Label_0055;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (o != null) {
                    this.Vulcan_J.put(key, value);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
    }
    
    @Override
    public String toString() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          91545098926377
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_sK.Vulcan_j:()[Ljava/lang/String;
        //    11: new             Ljava/lang/StringBuilder;
        //    14: dup            
        //    15: invokespecial   java/lang/StringBuilder.<init>:()V
        //    18: astore          4
        //    20: astore_3       
        //    21: aload_0        
        //    22: getfield        me/frep/vulcan/spigot/Vulcan_i.Vulcan_J:Ljava/util/HashMap;
        //    25: invokevirtual   java/util/HashMap.entrySet:()Ljava/util/Set;
        //    28: astore          5
        //    30: aload           4
        //    32: ldc             "{"
        //    34: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    37: pop            
        //    38: iconst_0       
        //    39: istore          6
        //    41: aload           5
        //    43: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    48: astore          7
        //    50: aload           7
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            493
        //    60: aload           7
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: checkcast       Ljava/util/Map$Entry;
        //    70: astore          8
        //    72: aload           8
        //    74: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    79: astore          9
        //    81: aload           4
        //    83: aload_0        
        //    84: aload           8
        //    86: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    91: checkcast       Ljava/lang/String;
        //    94: iconst_1       
        //    95: anewarray       Ljava/lang/Object;
        //    98: dup_x1         
        //    99: swap           
        //   100: iconst_0       
        //   101: swap           
        //   102: aastore        
        //   103: invokespecial   me/frep/vulcan/spigot/Vulcan_i.Vulcan_C:([Ljava/lang/Object;)Ljava/lang/String;
        //   106: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   109: ldc             ":"
        //   111: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   114: aload_3        
        //   115: ifnull          495
        //   118: pop            
        //   119: aload           9
        //   121: instanceof      Ljava/lang/String;
        //   124: aload_3        
        //   125: ifnull          192
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: ifeq            180
        //   138: goto            145
        //   141: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: aload           4
        //   147: aload_0        
        //   148: aload           9
        //   150: invokestatic    java/lang/String.valueOf:(Ljava/lang/Object;)Ljava/lang/String;
        //   153: iconst_1       
        //   154: anewarray       Ljava/lang/Object;
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_0       
        //   160: swap           
        //   161: aastore        
        //   162: invokespecial   me/frep/vulcan/spigot/Vulcan_i.Vulcan_C:([Ljava/lang/Object;)Ljava/lang/String;
        //   165: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   168: pop            
        //   169: aload_3        
        //   170: ifnonnull       457
        //   173: goto            180
        //   176: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: aload           9
        //   182: instanceof      Ljava/lang/Integer;
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: aload_3        
        //   193: ifnull          243
        //   196: ifeq            231
        //   199: goto            206
        //   202: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: aload           4
        //   208: aload           9
        //   210: invokestatic    java/lang/String.valueOf:(Ljava/lang/Object;)Ljava/lang/String;
        //   213: invokestatic    java/lang/Integer.valueOf:(Ljava/lang/String;)Ljava/lang/Integer;
        //   216: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   219: pop            
        //   220: aload_3        
        //   221: ifnonnull       457
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: aload           9
        //   233: instanceof      Ljava/lang/Boolean;
        //   236: goto            243
        //   239: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   242: athrow         
        //   243: aload_3        
        //   244: ifnull          288
        //   247: ifeq            276
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: aload           4
        //   259: aload           9
        //   261: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   264: pop            
        //   265: aload_3        
        //   266: ifnonnull       457
        //   269: goto            276
        //   272: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   275: athrow         
        //   276: aload           9
        //   278: instanceof      Lme/frep/vulcan/spigot/Vulcan_i;
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: aload_3        
        //   289: ifnull          339
        //   292: ifeq            324
        //   295: goto            302
        //   298: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   301: athrow         
        //   302: aload           4
        //   304: aload           9
        //   306: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   309: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   312: pop            
        //   313: aload_3        
        //   314: ifnonnull       457
        //   317: goto            324
        //   320: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: aload           9
        //   326: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   329: invokevirtual   java/lang/Class.isArray:()Z
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: aload_3        
        //   340: ifnull          373
        //   343: ifeq            457
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: aload           4
        //   355: ldc             "["
        //   357: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   360: pop            
        //   361: aload           9
        //   363: invokestatic    java/lang/reflect/Array.getLength:(Ljava/lang/Object;)I
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: istore          10
        //   375: iconst_0       
        //   376: istore          11
        //   378: iload           11
        //   380: iload           10
        //   382: if_icmpge       449
        //   385: aload           4
        //   387: aload           9
        //   389: iload           11
        //   391: invokestatic    java/lang/reflect/Array.get:(Ljava/lang/Object;I)Ljava/lang/Object;
        //   394: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   397: aload_3        
        //   398: ifnull          433
        //   401: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   404: iload           11
        //   406: iload           10
        //   408: iconst_1       
        //   409: isub           
        //   410: aload_3        
        //   411: ifnull          471
        //   414: goto            421
        //   417: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   420: athrow         
        //   421: if_icmpeq       436
        //   424: goto            431
        //   427: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   430: athrow         
        //   431: ldc             ","
        //   433: goto            438
        //   436: ldc             ""
        //   438: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   441: pop            
        //   442: iinc            11, 1
        //   445: aload_3        
        //   446: ifnonnull       378
        //   449: aload           4
        //   451: ldc             "]"
        //   453: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   456: pop            
        //   457: aload           4
        //   459: iinc            6, 1
        //   462: iload           6
        //   464: aload           5
        //   466: invokeinterface java/util/Set.size:()I
        //   471: if_icmpne       483
        //   474: ldc             "}"
        //   476: goto            485
        //   479: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   482: athrow         
        //   483: ldc             ","
        //   485: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   488: pop            
        //   489: aload_3        
        //   490: ifnonnull       50
        //   493: aload           4
        //   495: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   498: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   501: ifne            518
        //   504: iconst_4       
        //   505: anewarray       Ljava/lang/String;
        //   508: invokestatic    me/frep/vulcan/spigot/Vulcan_sK.Vulcan_L:([Ljava/lang/String;)V
        //   511: goto            518
        //   514: invokestatic    me/frep/vulcan/spigot/Vulcan_i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   517: athrow         
        //   518: areturn        
        //    StackMapTable: 00 31 FF 00 32 00 07 07 00 02 04 07 00 2F 07 00 3C 07 00 49 01 07 00 4F 00 00 FF 00 50 00 09 07 00 02 04 07 00 2F 07 00 3C 07 00 49 01 07 00 4F 07 00 59 07 00 04 00 01 07 00 1B 43 01 45 07 00 1B 03 5E 07 00 1B 03 47 07 00 1B 43 01 49 07 00 1B 03 54 07 00 1B 03 47 07 00 1B 43 01 49 07 00 1B 03 4E 07 00 1B 03 47 07 00 1B 43 01 49 07 00 1B 03 51 07 00 1B 03 4A 07 00 1B 43 01 49 07 00 1B 03 4F 07 00 1B 43 01 FD 00 04 01 01 66 07 00 1B FF 00 03 00 0B 07 00 02 04 07 00 2F 07 00 3C 07 00 49 01 07 00 4F 07 00 59 07 00 04 01 01 00 03 07 00 3C 01 01 45 07 00 1B 43 07 00 3C FF 00 01 00 0B 07 00 02 04 07 00 2F 07 00 3C 07 00 49 01 07 00 4F 07 00 59 07 00 04 01 01 00 02 07 00 3C 07 00 1D 42 07 00 3C FF 00 01 00 0B 07 00 02 04 07 00 2F 07 00 3C 07 00 49 01 07 00 4F 07 00 59 07 00 04 01 01 00 02 07 00 3C 07 00 1D 0A F9 00 07 FF 00 0D 00 09 07 00 02 04 07 00 2F 07 00 3C 07 00 49 01 07 00 4F 07 00 59 07 00 04 00 03 07 00 3C 01 01 47 07 00 1B 43 07 00 3C FF 00 01 00 09 07 00 02 04 07 00 2F 07 00 3C 07 00 49 01 07 00 4F 07 00 59 07 00 04 00 02 07 00 3C 07 00 1D F9 00 07 41 07 00 3C 52 07 00 1B 43 07 00 1D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  81     128    131    135    Ljava/lang/RuntimeException;
        //  118    138    141    145    Ljava/lang/RuntimeException;
        //  135    173    176    180    Ljava/lang/RuntimeException;
        //  145    185    188    192    Ljava/lang/RuntimeException;
        //  192    199    202    206    Ljava/lang/RuntimeException;
        //  196    224    227    231    Ljava/lang/RuntimeException;
        //  206    236    239    243    Ljava/lang/RuntimeException;
        //  243    250    253    257    Ljava/lang/RuntimeException;
        //  247    269    272    276    Ljava/lang/RuntimeException;
        //  257    281    284    288    Ljava/lang/RuntimeException;
        //  288    295    298    302    Ljava/lang/RuntimeException;
        //  292    317    320    324    Ljava/lang/RuntimeException;
        //  302    332    335    339    Ljava/lang/RuntimeException;
        //  339    346    349    353    Ljava/lang/RuntimeException;
        //  343    366    369    373    Ljava/lang/RuntimeException;
        //  385    414    417    421    Ljava/lang/RuntimeException;
        //  401    424    427    431    Ljava/lang/RuntimeException;
        //  471    479    479    483    Ljava/lang/RuntimeException;
        //  495    511    514    518    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0135:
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
    
    private String Vulcan_C(final Object[] array) {
        return "\"" + (String)array[0] + "\"";
    }
    
    Vulcan_i(final Vulcan_sK vulcan_sK, final Vulcan_Qv vulcan_Qv) {
        this(vulcan_sK);
    }
    
    static {
        a = Vulcan_a.a(6964765800997295762L, 1599954936842700596L, MethodHandles.lookup().lookupClass()).a(70775615376846L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
