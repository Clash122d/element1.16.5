// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard.io;

import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Iterator;
import com.sk89q.jnbt.ListTag;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.jnbt.IntArrayTag;
import com.sk89q.jnbt.StringTag;
import java.util.Map;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.visitor.Order;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.fastasyncworldedit.core.internal.io.FaweOutputStream;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.io.DataOutput;
import java.io.InputStream;
import net.jpountz.lz4.LZ4BlockInputStream;
import java.io.ByteArrayInputStream;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.fastasyncworldedit.core.util.IOUtil;
import java.util.List;
import com.fastasyncworldedit.core.jnbt.streamer.IntValueReader;
import java.util.Arrays;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import java.util.ArrayList;
import java.io.DataOutputStream;
import java.io.OutputStream;
import net.jpountz.lz4.LZ4BlockOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.google.common.base.Preconditions;
import com.sk89q.jnbt.NBTOutputStream;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardWriter;

public class FastSchematicWriter implements ClipboardWriter
{
    private static final int CURRENT_VERSION = 2;
    private static final int MAX_SIZE = 65535;
    private final NBTOutputStream outputStream;
    private boolean brokenEntities;
    
    public FastSchematicWriter(final NBTOutputStream outputStream) {
        this.brokenEntities = false;
        Preconditions.checkNotNull((Object)outputStream);
        this.outputStream = outputStream;
    }
    
    public void setBrokenEntities(final boolean brokenEntities) {
        this.brokenEntities = brokenEntities;
    }
    
    @Override
    public void write(final Clipboard clipboard) throws IOException {
        clipboard.flush();
        this.write2(clipboard);
    }
    
    private void write2(final Clipboard clipboard) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface com/sk89q/worldedit/extent/clipboard/Clipboard.getRegion:()Lcom/sk89q/worldedit/regions/Region;
        //     6: astore_2        /* region */
        //     7: aload_1         /* clipboard */
        //     8: invokeinterface com/sk89q/worldedit/extent/clipboard/Clipboard.getOrigin:()Lcom/sk89q/worldedit/math/BlockVector3;
        //    13: astore_3        /* origin */
        //    14: aload_2         /* region */
        //    15: invokeinterface com/sk89q/worldedit/regions/Region.getMinimumPoint:()Lcom/sk89q/worldedit/math/BlockVector3;
        //    20: astore          min
        //    22: aload           min
        //    24: aload_3         /* origin */
        //    25: invokevirtual   com/sk89q/worldedit/math/BlockVector3.subtract:(Lcom/sk89q/worldedit/math/BlockVector3;)Lcom/sk89q/worldedit/math/BlockVector3;
        //    28: astore          offset
        //    30: aload_2         /* region */
        //    31: invokeinterface com/sk89q/worldedit/regions/Region.getWidth:()I
        //    36: istore          width
        //    38: aload_2         /* region */
        //    39: invokeinterface com/sk89q/worldedit/regions/Region.getHeight:()I
        //    44: istore          height
        //    46: aload_2         /* region */
        //    47: invokeinterface com/sk89q/worldedit/regions/Region.getLength:()I
        //    52: istore          length
        //    54: iload           width
        //    56: ldc             65535
        //    58: if_icmple       71
        //    61: new             Ljava/lang/IllegalArgumentException;
        //    64: dup            
        //    65: ldc             "Width of region too large for a .schematic"
        //    67: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    70: athrow         
        //    71: iload           height
        //    73: ldc             65535
        //    75: if_icmple       88
        //    78: new             Ljava/lang/IllegalArgumentException;
        //    81: dup            
        //    82: ldc             "Height of region too large for a .schematic"
        //    84: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    87: athrow         
        //    88: iload           length
        //    90: ldc             65535
        //    92: if_icmple       105
        //    95: new             Ljava/lang/IllegalArgumentException;
        //    98: dup            
        //    99: ldc             "Length of region too large for a .schematic"
        //   101: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   104: athrow         
        //   105: aload_0         /* this */
        //   106: getfield        com/fastasyncworldedit/core/extent/clipboard/io/FastSchematicWriter.outputStream:Lcom/sk89q/jnbt/NBTOutputStream;
        //   109: invokevirtual   com/sk89q/jnbt/NBTOutputStream.getOutputStream:()Ljava/io/DataOutput;
        //   112: astore          rawStream
        //   114: aload_0         /* this */
        //   115: getfield        com/fastasyncworldedit/core/extent/clipboard/io/FastSchematicWriter.outputStream:Lcom/sk89q/jnbt/NBTOutputStream;
        //   118: ldc             "Schematic"
        //   120: aload_0         /* this */
        //   121: iload           width
        //   123: iload           height
        //   125: iload           length
        //   127: aload           min
        //   129: aload           offset
        //   131: aload_1         /* clipboard */
        //   132: aload           rawStream
        //   134: invokedynamic   BootstrapMethod #0, write:(Lcom/fastasyncworldedit/core/extent/clipboard/io/FastSchematicWriter;IIILcom/sk89q/worldedit/math/BlockVector3;Lcom/sk89q/worldedit/math/BlockVector3;Lcom/sk89q/worldedit/extent/clipboard/Clipboard;Ljava/io/DataOutput;)Lcom/sk89q/jnbt/NBTOutputStream$LazyWrite;
        //   139: invokevirtual   com/sk89q/jnbt/NBTOutputStream.writeLazyCompoundTag:(Ljava/lang/String;Lcom/sk89q/jnbt/NBTOutputStream$LazyWrite;)V
        //   142: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    MethodParameters:
        //  Name       Flags  
        //  ---------  -----
        //  clipboard  
        //    StackMapTable: 00 03 FF 00 47 00 09 07 00 02 07 00 36 07 00 47 07 00 4C 07 00 4C 07 00 4C 01 01 01 00 00 10 10
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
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
    
    private void writeBiomes(final Clipboard clipboard, final NBTOutputStream out) throws IOException {
        final ByteArrayOutputStream biomesCompressed = new ByteArrayOutputStream();
        final DataOutputStream biomesOut = new DataOutputStream(new LZ4BlockOutputStream(biomesCompressed));
        final List<Integer> paletteList = new ArrayList<Integer>();
        final int[] palette = new int[BiomeTypes.getMaxId() + 1];
        Arrays.fill(palette, Integer.MAX_VALUE);
        final int[] paletteMax = { 0 };
        final IntValueReader task = new IntValueReader() {
            @Override
            public void applyInt(final int index, final int ordinal) {
                try {
                    int value = palette[ordinal];
                    if (value == Integer.MAX_VALUE) {
                        final int size = paletteMax[0]++;
                        value = (palette[ordinal] = size);
                        paletteList.add(ordinal);
                    }
                    IOUtil.writeVarInt(biomesOut, value);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        };
        final BlockVector3 min = clipboard.getMinimumPoint();
        final int width = clipboard.getRegion().getWidth();
        final int length = clipboard.getRegion().getLength();
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        int z = 0;
        int i = 0;
        while (z < length) {
            final int z2 = min.getBlockZ() + z;
            for (int x = 0; x < width; ++x, ++i) {
                final int x2 = min.getBlockX() + x;
                final BiomeType biome = clipboard.getBiome(mutable.setComponents(x2, min.getY(), z2));
                task.applyInt(i, biome.getInternalId());
            }
            ++z;
        }
        biomesOut.close();
        out.writeNamedTag("BiomePaletteMax", paletteMax[0]);
        out.writeLazyCompoundTag("BiomePalette", out12 -> {
            for (int j = 0; j < paletteList.size(); ++j) {
                final int ordinal = paletteList.get(j);
                final BiomeType state = BiomeTypes.get(ordinal);
                out12.writeNamedTag(state.getId(), j);
            }
            return;
        });
        out.writeNamedTagName("BiomeData", 7);
        out.writeInt(biomesOut.size());
        try (final LZ4BlockInputStream in = new LZ4BlockInputStream(new ByteArrayInputStream(biomesCompressed.toByteArray()))) {
            IOUtil.copy(in, (DataOutput)out);
        }
    }
    
    @Override
    public void close() throws IOException {
        this.outputStream.close();
    }
}
