// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.inventory;

import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
import net.minecraft.server.v1_16_R3.MojangsonParser;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.inventory.ItemStackSerialize;

public class ItemStackSerializeV1_16_5 implements ItemStackSerialize
{
    @NotNull
    @Override
    public String serialize(@NotNull final ItemStack itemStack) throws IllegalArgumentException {
        try {
            final net.minecraft.server.v1_16_R3.ItemStack i = CraftItemStack.asNMSCopy(itemStack);
            final NBTTagCompound itemTag = new NBTTagCompound();
            i.save(itemTag);
            final String serialize = itemTag.toString();
            return new String(Base64.getEncoder().encode(serialize.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        }
        catch (final Exception var5) {
            throw new IllegalArgumentException("Failed to serialize ItemStack", var5);
        }
    }
    
    @NotNull
    @Override
    public ItemStack deserialize(@NotNull final String data) throws IllegalArgumentException {
        try {
            return CraftItemStack.asBukkitCopy(net.minecraft.server.v1_16_R3.ItemStack.a(MojangsonParser.parse(new String(Base64.getDecoder().decode(data.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8))));
        }
        catch (final Exception var3) {
            throw new IllegalArgumentException("Failed to deserialize ItemStack", var3);
        }
    }
    
    @NotNull
    @Override
    public String serializeAndCompress(@NotNull final ItemStack itemStack) throws IllegalArgumentException {
        try {
            final net.minecraft.server.v1_16_R3.ItemStack i = CraftItemStack.asNMSCopy(itemStack);
            final NBTTagCompound itemTag = new NBTTagCompound();
            i.save(itemTag);
            return this.compress(itemTag.toString());
        }
        catch (final Exception var4) {
            throw new IllegalArgumentException("Failed to serialize ItemStack", var4);
        }
    }
    
    @NotNull
    @Override
    public ItemStack decompressAndDeserialize(@NotNull final String data) throws IllegalArgumentException {
        try {
            return CraftItemStack.asBukkitCopy(net.minecraft.server.v1_16_R3.ItemStack.a(MojangsonParser.parse(this.decompress(data))));
        }
        catch (final Exception var3) {
            throw new IllegalArgumentException("Failed to deserialize ItemStack", var3);
        }
    }
    
    @Override
    public String compress(final String raw) throws IOException {
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        String var4;
        try {
            final GZIPOutputStream gzipOutputStream = new GZIPOutputStream(outputStream);
            try {
                gzipOutputStream.write(raw.getBytes(StandardCharsets.UTF_8));
                gzipOutputStream.finish();
                var4 = new String(Base64.getEncoder().encode(outputStream.toByteArray()), StandardCharsets.UTF_8);
            }
            catch (final Throwable var5) {
                try {
                    gzipOutputStream.close();
                }
                catch (final Throwable var6) {
                    var5.addSuppressed(var6);
                }
                throw var5;
            }
            gzipOutputStream.close();
        }
        catch (final Throwable var7) {
            try {
                outputStream.close();
            }
            catch (final Throwable var8) {
                var7.addSuppressed(var8);
            }
            throw var7;
        }
        outputStream.close();
        return var4;
    }
    
    @Override
    public String decompress(final String raw) throws IOException {
        final ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(raw.getBytes(StandardCharsets.UTF_8)));
        String var7;
        try {
            final GZIPInputStream gzipInputStream = new GZIPInputStream(inputStream);
            try {
                final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                try {
                    final byte[] buffer = new byte[1024];
                    int bytesRead;
                    while ((bytesRead = gzipInputStream.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, bytesRead);
                    }
                    var7 = outputStream.toString(StandardCharsets.UTF_8);
                }
                catch (final Throwable var8) {
                    try {
                        outputStream.close();
                    }
                    catch (final Throwable var9) {
                        var8.addSuppressed(var9);
                    }
                    throw var8;
                }
                outputStream.close();
            }
            catch (final Throwable var10) {
                try {
                    gzipInputStream.close();
                }
                catch (final Throwable var11) {
                    var10.addSuppressed(var11);
                }
                throw var10;
            }
            gzipInputStream.close();
        }
        catch (final Throwable var12) {
            try {
                inputStream.close();
            }
            catch (final Throwable var13) {
                var12.addSuppressed(var13);
            }
            throw var12;
        }
        inputStream.close();
        return var7;
    }
}
