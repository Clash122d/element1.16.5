// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.io.OutputStream;
import java.io.FileOutputStream;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.NotNull;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.server.v1_15_R1.NBTCompressedStreamTools;
import java.io.FileInputStream;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import net.minecraft.server.v1_15_R1.NBTTagCompound;

@Implementation.CyclicDependency(type = INBTIO.class, version = Version.v1_15_R1)
public class NBTStreamTools_v1_15_R1 implements INBTIO<NBTTagCompound>
{
    @Override
    public NBTTagCompound read(final FileInputStream inputStream) throws IOException {
        try (inputStream) {
            return NBTCompressedStreamTools.a((InputStream)inputStream);
        }
    }
    
    @Override
    public void save(@NotNull final NBTTagCompound nbt, final FileOutputStream outputStream) throws IOException {
        try (outputStream) {
            NBTCompressedStreamTools.a(nbt, (OutputStream)outputStream);
        }
    }
}
