// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.io.OutputStream;
import java.io.FileOutputStream;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.NotNull;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.nbt.NBTCompressedStreamTools;
import net.minecraft.nbt.NBTReadLimiter;
import java.io.FileInputStream;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import net.minecraft.nbt.NBTTagCompound;

@Implementation.CyclicDependency(type = INBTIO.class, version = Version.v1_20_R3)
public class NbtIo_v1_20_R3 implements INBTIO<NBTTagCompound>
{
    @Override
    public NBTTagCompound read(final FileInputStream inputStream) throws IOException {
        try (inputStream) {
            return NBTCompressedStreamTools.a((InputStream)inputStream, NBTReadLimiter.a());
        }
    }
    
    @Override
    public void save(@NotNull final NBTTagCompound nbt, final FileOutputStream outputStream) throws IOException {
        try (outputStream) {
            NBTCompressedStreamTools.a(nbt, (OutputStream)outputStream);
        }
    }
}
