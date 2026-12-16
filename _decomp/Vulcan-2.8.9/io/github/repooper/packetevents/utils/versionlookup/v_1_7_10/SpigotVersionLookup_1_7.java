// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.versionlookup.v_1_7_10;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

public class SpigotVersionLookup_1_7
{
    private static Method getPlayerVersionMethod;
    private static int[] Vulcan_n;
    private static final long a;
    
    public static int Vulcan_h(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/entity/Player;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/utils/versionlookup/v_1_7_10/SpigotVersionLookup_1_7.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          62525577905197
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/utils/versionlookup/v_1_7_10/SpigotVersionLookup_1_7.Vulcan_j:()[I
        //    37: astore          6
        //    39: getstatic       io/github/repooper/packetevents/utils/versionlookup/v_1_7_10/SpigotVersionLookup_1_7.getPlayerVersionMethod:Ljava/lang/reflect/Method;
        //    42: aload           6
        //    44: ifnull          118
        //    47: ifnonnull       94
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/utils/versionlookup/v_1_7_10/SpigotVersionLookup_1_7.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //    56: athrow         
        //    57: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.networkManagerClass:Ljava/lang/Class;
        //    60: ldc             "getVersion"
        //    62: iconst_0       
        //    63: anewarray       Ljava/lang/Class;
        //    66: swap           
        //    67: dup_x2         
        //    68: pop            
        //    69: dup2_x1        
        //    70: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //    73: swap           
        //    74: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //    77: putstatic       io/github/repooper/packetevents/utils/versionlookup/v_1_7_10/SpigotVersionLookup_1_7.getPlayerVersionMethod:Ljava/lang/reflect/Method;
        //    80: goto            94
        //    83: invokestatic    io/github/repooper/packetevents/utils/versionlookup/v_1_7_10/SpigotVersionLookup_1_7.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //    86: athrow         
        //    87: astore          7
        //    89: aload           7
        //    91: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //    94: lload           4
        //    96: aload_3        
        //    97: iconst_2       
        //    98: anewarray       Ljava/lang/Object;
        //   101: dup_x1         
        //   102: swap           
        //   103: iconst_1       
        //   104: swap           
        //   105: aastore        
        //   106: dup_x2         
        //   107: dup_x2         
        //   108: pop            
        //   109: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   112: iconst_0       
        //   113: swap           
        //   114: aastore        
        //   115: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_j:([Ljava/lang/Object;)Ljava/lang/Object;
        //   118: astore          7
        //   120: getstatic       io/github/repooper/packetevents/utils/versionlookup/v_1_7_10/SpigotVersionLookup_1_7.getPlayerVersionMethod:Ljava/lang/reflect/Method;
        //   123: aload           7
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   132: checkcast       Ljava/lang/Integer;
        //   135: invokevirtual   java/lang/Integer.intValue:()I
        //   138: ireturn        
        //   139: astore          8
        //   141: aload           8
        //   143: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   146: iconst_m1      
        //   147: ireturn        
        //    StackMapTable: 00 07 FF 00 35 00 05 07 00 2B 04 07 00 19 04 07 00 2C 00 01 07 00 13 03 59 07 00 15 43 07 00 13 06 57 07 00 04 FF 00 14 00 06 07 00 2B 04 07 00 19 04 07 00 2C 07 00 04 00 01 07 00 5B
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  39     50     53     57     Ljava/lang/NoSuchMethodException;
        //  57     80     87     94     Ljava/lang/NoSuchMethodException;
        //  47     83     83     87     Ljava/lang/IllegalAccessException;
        //  120    138    139    148    Ljava/lang/IllegalAccessException;
        //  120    138    139    148    Ljava/lang/reflect/InvocationTargetException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0057:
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
        a = Vulcan_a.a(-5743896848364538256L, -8455483866944125204L, MethodHandles.lookup().lookupClass()).a(37124827339935L);
        final int[] array = new int[2];
        SpigotVersionLookup_1_7.getPlayerVersionMethod = null;
        Vulcan_y(array);
    }
    
    public static void Vulcan_y(final int[] vulcan_n) {
        SpigotVersionLookup_1_7.Vulcan_n = vulcan_n;
    }
    
    public static int[] Vulcan_j() {
        return SpigotVersionLookup_1_7.Vulcan_n;
    }
    
    private static ReflectiveOperationException a(final ReflectiveOperationException ex) {
        return ex;
    }
}
