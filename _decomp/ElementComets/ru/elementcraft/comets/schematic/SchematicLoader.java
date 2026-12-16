// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.schematic;

import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.comets.factory.assisted.simple.SchematicFactory;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\f""" }, d2 = { "Lru/elementcraft/comets/schematic/SchematicLoader;", "", "plugin", "Lorg/bukkit/plugin/Plugin;", "schematicFactory", "Lru/elementcraft/comets/factory/assisted/simple/SchematicFactory;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lru/elementcraft/comets/factory/assisted/simple/SchematicFactory;)V", "load", "Lru/elementcraft/comets/schematic/Schematic;", "schematicFileName", "", "element-comets" })
public final class SchematicLoader
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final SchematicFactory schematicFactory;
    
    @Inject
    public SchematicLoader(@NotNull final Plugin plugin, @NotNull final SchematicFactory schematicFactory) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)schematicFactory, "schematicFactory");
        this.plugin = plugin;
        this.schematicFactory = schematicFactory;
    }
    
    @NotNull
    public final Schematic load(@NotNull final String schematicFileName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "schematicFileName"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Ljava/io/File;
        //     9: dup            
        //    10: aload_0         /* this */
        //    11: getfield        ru/elementcraft/comets/schematic/SchematicLoader.plugin:Lorg/bukkit/plugin/Plugin;
        //    14: invokeinterface org/bukkit/plugin/Plugin.getDataFolder:()Ljava/io/File;
        //    19: getstatic       java/io/File.separator:Ljava/lang/String;
        //    22: getstatic       java/io/File.separator:Ljava/lang/String;
        //    25: aload_1         /* schematicFileName */
        //    26: invokedynamic   BootstrapMethod #0, makeConcatWithConstants:(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //    31: invokespecial   java/io/File.<init>:(Ljava/lang/String;)V
        //    34: astore_2        /* file */
        //    35: aload_2         /* file */
        //    36: invokevirtual   java/io/File.exists:()Z
        //    39: ifne            67
        //    42: aload_1         /* schematicFileName */
        //    43: ldc             ".schematic"
        //    45: iconst_0       
        //    46: iconst_2       
        //    47: aconst_null    
        //    48: invokestatic    kotlin/text/StringsKt.endsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //    51: ifne            67
        //    54: aload_0         /* this */
        //    55: aload_1         /* schematicFileName */
        //    56: invokedynamic   BootstrapMethod #1, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //    61: invokevirtual   ru/elementcraft/comets/schematic/SchematicLoader.load:(Ljava/lang/String;)Lru/elementcraft/comets/schematic/Schematic;
        //    64: goto            207
        //    67: aload_2         /* file */
        //    68: invokestatic    com/sk89q/worldedit/extent/clipboard/io/ClipboardFormats.findByFile:(Ljava/io/File;)Lcom/sk89q/worldedit/extent/clipboard/io/ClipboardFormat;
        //    71: astore_3        /* format */
        //    72: aload_3         /* format */
        //    73: ifnull          190
        //    76: aload_3         /* format */
        //    77: new             Ljava/io/FileInputStream;
        //    80: dup            
        //    81: aload_2         /* file */
        //    82: invokespecial   java/io/FileInputStream.<init>:(Ljava/io/File;)V
        //    85: checkcast       Ljava/io/InputStream;
        //    88: invokeinterface com/sk89q/worldedit/extent/clipboard/io/ClipboardFormat.getReader:(Ljava/io/InputStream;)Lcom/sk89q/worldedit/extent/clipboard/io/ClipboardReader;
        //    93: checkcast       Ljava/io/Closeable;
        //    96: astore          5
        //    98: aconst_null    
        //    99: astore          6
        //   101: nop            
        //   102: aload           5
        //   104: checkcast       Lcom/sk89q/worldedit/extent/clipboard/io/ClipboardReader;
        //   107: astore          it
        //   109: iconst_0       
        //   110: istore          $i$a$-use-SchematicLoader$load$clipboard$1
        //   112: aload           it
        //   114: invokeinterface com/sk89q/worldedit/extent/clipboard/io/ClipboardReader.read:()Lcom/sk89q/worldedit/extent/clipboard/Clipboard;
        //   119: astore          null
        //   121: aload           5
        //   123: aload           6
        //   125: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   128: aload           7
        //   130: goto            154
        //   133: astore          8
        //   135: aload           8
        //   137: astore          6
        //   139: aload           8
        //   141: athrow         
        //   142: astore          8
        //   144: aload           5
        //   146: aload           6
        //   148: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   151: aload           8
        //   153: athrow         
        //   154: astore          clipboard
        //   156: aload           clipboard
        //   158: ifnull          173
        //   161: aload_0         /* this */
        //   162: getfield        ru/elementcraft/comets/schematic/SchematicLoader.schematicFactory:Lru/elementcraft/comets/factory/assisted/simple/SchematicFactory;
        //   165: aload           clipboard
        //   167: invokeinterface ru/elementcraft/comets/factory/assisted/simple/SchematicFactory.create:(Lcom/sk89q/worldedit/extent/clipboard/Clipboard;)Lru/elementcraft/comets/schematic/Schematic;
        //   172: areturn        
        //   173: new             Ljava/lang/IllegalArgumentException;
        //   176: dup            
        //   177: aload_2         /* file */
        //   178: invokevirtual   java/io/File.getName:()Ljava/lang/String;
        //   181: invokedynamic   BootstrapMethod #2, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   186: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   189: athrow         
        //   190: new             Ljava/lang/IllegalArgumentException;
        //   193: dup            
        //   194: aload_2         /* file */
        //   195: invokevirtual   java/io/File.getName:()Ljava/lang/String;
        //   198: invokedynamic   BootstrapMethod #3, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   203: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   206: athrow         
        //   207: areturn        
        //    MethodParameters:
        //  Name               Flags  
        //  -----------------  -----
        //  schematicFileName  
        //    StackMapTable: 00 07 FC 00 43 07 00 34 FF 00 41 00 07 07 00 02 07 00 83 07 00 34 07 00 6F 00 07 00 75 05 00 01 07 00 31 FF 00 08 00 07 07 00 02 07 00 83 07 00 34 07 00 6F 00 07 00 75 07 00 31 00 01 07 00 31 FF 00 0B 00 09 07 00 02 07 00 83 07 00 34 07 00 6F 00 07 00 75 05 07 00 85 01 00 01 07 00 85 FF 00 12 00 09 07 00 02 07 00 83 07 00 34 07 00 6F 07 00 85 07 00 75 05 07 00 85 01 00 00 FF 00 10 00 04 07 00 02 07 00 83 07 00 34 07 00 6F 00 00 FF 00 10 00 03 07 00 02 07 00 83 07 00 34 00 01 07 00 9A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  101    121    133    142    Ljava/lang/Throwable;
        //  101    121    142    154    Any
        //  133    142    142    154    Any
        //  142    144    142    154    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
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
}
