// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketTypeClasses$Login$Server
{
    private static String PREFIX;
    public static Class CUSTOM_PAYLOAD;
    public static Class DISCONNECT;
    public static Class ENCRYPTION_BEGIN;
    public static Class SUCCESS;
    public static Class SET_COMPRESSION;
    private static final long a;
    
    public static void Vulcan_S(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:J
        //    15: lload_1        
        //    16: lxor           
        //    17: lstore_1       
        //    18: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses.Vulcan_p:()Z
        //    21: istore_3       
        //    22: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    25: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //    28: iconst_0       
        //    29: anewarray       Ljava/lang/Object;
        //    32: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    35: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    38: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    41: ifeq            66
        //    44: ldc             "net.minecraft.network.protocol.login."
        //    46: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.PREFIX:Ljava/lang/String;
        //    49: iload_3        
        //    50: lload_1        
        //    51: lconst_0       
        //    52: lcmp           
        //    53: iflt            98
        //    56: ifeq            79
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_p:()Ljava/lang/String;
        //    69: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.PREFIX:Ljava/lang/String;
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    82: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //    85: iconst_0       
        //    86: anewarray       Ljava/lang/Object;
        //    89: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    92: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_13:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    95: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    98: lload_1        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: ifle            305
        //   104: iload_3        
        //   105: ifne            305
        //   108: ifeq            161
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: new             Ljava/lang/StringBuilder;
        //   121: dup            
        //   122: invokespecial   java/lang/StringBuilder.<init>:()V
        //   125: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.PREFIX:Ljava/lang/String;
        //   128: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   131: ldc             "PacketLoginOutCustomPayload"
        //   133: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   136: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   139: iconst_1       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_0       
        //   146: swap           
        //   147: aastore        
        //   148: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   151: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.CUSTOM_PAYLOAD:Ljava/lang/Class;
        //   154: goto            161
        //   157: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: new             Ljava/lang/StringBuilder;
        //   164: dup            
        //   165: invokespecial   java/lang/StringBuilder.<init>:()V
        //   168: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.PREFIX:Ljava/lang/String;
        //   171: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   174: ldc             "PacketLoginOutDisconnect"
        //   176: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   179: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   182: iconst_1       
        //   183: anewarray       Ljava/lang/Object;
        //   186: dup_x1         
        //   187: swap           
        //   188: iconst_0       
        //   189: swap           
        //   190: aastore        
        //   191: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   194: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.DISCONNECT:Ljava/lang/Class;
        //   197: new             Ljava/lang/StringBuilder;
        //   200: dup            
        //   201: invokespecial   java/lang/StringBuilder.<init>:()V
        //   204: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.PREFIX:Ljava/lang/String;
        //   207: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   210: ldc             "PacketLoginOutEncryptionBegin"
        //   212: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   215: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   218: iconst_1       
        //   219: anewarray       Ljava/lang/Object;
        //   222: dup_x1         
        //   223: swap           
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   230: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.ENCRYPTION_BEGIN:Ljava/lang/Class;
        //   233: lload_1        
        //   234: lconst_0       
        //   235: lcmp           
        //   236: iflt            279
        //   239: new             Ljava/lang/StringBuilder;
        //   242: dup            
        //   243: invokespecial   java/lang/StringBuilder.<init>:()V
        //   246: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.PREFIX:Ljava/lang/String;
        //   249: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   252: ldc             "PacketLoginOutSuccess"
        //   254: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   257: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   260: iconst_1       
        //   261: anewarray       Ljava/lang/Object;
        //   264: dup_x1         
        //   265: swap           
        //   266: iconst_0       
        //   267: swap           
        //   268: aastore        
        //   269: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   272: iload_3        
        //   273: ifne            354
        //   276: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.SUCCESS:Ljava/lang/Class;
        //   279: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   282: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //   285: iconst_0       
        //   286: anewarray       Ljava/lang/Object;
        //   289: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   292: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_7_10:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   295: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   298: goto            305
        //   301: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   304: athrow         
        //   305: lload_1        
        //   306: lconst_0       
        //   307: lcmp           
        //   308: ifle            360
        //   311: ifeq            357
        //   314: new             Ljava/lang/StringBuilder;
        //   317: dup            
        //   318: invokespecial   java/lang/StringBuilder.<init>:()V
        //   321: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.PREFIX:Ljava/lang/String;
        //   324: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   327: ldc             "PacketLoginOutSetCompression"
        //   329: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   332: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   335: iconst_1       
        //   336: anewarray       Ljava/lang/Object;
        //   339: dup_x1         
        //   340: swap           
        //   341: iconst_0       
        //   342: swap           
        //   343: aastore        
        //   344: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   347: goto            354
        //   350: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   353: athrow         
        //   354: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.SET_COMPRESSION:Ljava/lang/Class;
        //   357: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   360: lload_1        
        //   361: lconst_0       
        //   362: lcmp           
        //   363: iflt            370
        //   366: ifne            392
        //   369: iload_3        
        //   370: ifeq            388
        //   373: goto            380
        //   376: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   379: athrow         
        //   380: iconst_0       
        //   381: goto            389
        //   384: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Login$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: iconst_1       
        //   389: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses.Vulcan_T:(Z)V
        //   392: return         
        //    StackMapTable: 00 17 FF 00 3E 00 03 07 00 45 04 01 00 01 07 00 17 03 48 07 00 17 03 52 01 4F 07 00 17 03 66 07 00 17 03 FB 00 75 55 07 00 17 43 01 6C 07 00 17 43 07 00 78 02 42 01 49 01 45 07 00 17 03 43 07 00 17 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  22     59     62     66     Ljava/lang/RuntimeException;
        //  44     72     75     79     Ljava/lang/RuntimeException;
        //  79     111    114    118    Ljava/lang/RuntimeException;
        //  108    154    157    161    Ljava/lang/RuntimeException;
        //  161    298    301    305    Ljava/lang/RuntimeException;
        //  305    347    350    354    Ljava/lang/RuntimeException;
        //  357    373    376    380    Ljava/lang/RuntimeException;
        //  369    384    384    388    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0370:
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
        a = Vulcan_a.a(2347869092016008910L, -5459978725447035036L, MethodHandles.lookup().lookupClass()).a(276324529452360L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
