// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.V1_21_4.inventory;

import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.MinecraftServer;
import net.minecraft.nbt.CompoundTag;
import org.bukkit.craftbukkit.inventory.CraftItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.inventory.ItemStackSerialize;

public class ItemStackSerializeV1_21_4 implements ItemStackSerialize
{
    @NotNull
    @Override
    public String serialize(@NotNull final ItemStack itemStack) throws IllegalArgumentException {
        try {
            final net.minecraft.world.item.ItemStack item = CraftItemStack.asNMSCopy(itemStack);
            final CompoundTag tag = (CompoundTag)item.save((HolderLookup.Provider)MinecraftServer.getServer().registryAccess());
            final String serialize = tag.toString();
            return new String(Base64.getEncoder().encode(serialize.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Failed to serialize ItemStack", e);
        }
    }
    
    @NotNull
    @Override
    public ItemStack deserialize(@NotNull final String data) throws IllegalArgumentException {
        try {
            return CraftItemStack.asBukkitCopy((net.minecraft.world.item.ItemStack)net.minecraft.world.item.ItemStack.parse((HolderLookup.Provider)MinecraftServer.getServer().registryAccess(), (Tag)TagParser.parseTag(new String(Base64.getDecoder().decode(data.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8))).get());
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Failed to deserialize ItemStack", e);
        }
    }
    
    @NotNull
    @Override
    public String serializeAndCompress(@NotNull final ItemStack itemStack) throws IllegalArgumentException {
        try {
            final net.minecraft.world.item.ItemStack item = CraftItemStack.asNMSCopy(itemStack);
            final CompoundTag tag = new CompoundTag();
            item.save((HolderLookup.Provider)MinecraftServer.getServer().registryAccess(), (Tag)tag);
            return this.compress(tag.toString());
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Failed to serialize ItemStack", e);
        }
    }
    
    @NotNull
    @Override
    public ItemStack decompressAndDeserialize(@NotNull final String data) throws IllegalArgumentException {
        try {
            return CraftItemStack.asBukkitCopy((net.minecraft.world.item.ItemStack)net.minecraft.world.item.ItemStack.parse((HolderLookup.Provider)MinecraftServer.getServer().registryAccess(), (Tag)TagParser.parseTag(this.decompress(data))).get());
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Failed to deserialize ItemStack", e);
        }
    }
    
    @Override
    public String compress(final String raw) throws IOException {
        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final GZIPOutputStream gzipOutputStream = new GZIPOutputStream(outputStream)) {
            gzipOutputStream.write(raw.getBytes(StandardCharsets.UTF_8));
            gzipOutputStream.finish();
            return new String(Base64.getEncoder().encode(outputStream.toByteArray()), StandardCharsets.UTF_8);
        }
    }
    
    @Override
    public String decompress(final String raw) throws IOException {
        final ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(raw.getBytes(StandardCharsets.UTF_8)));
        try (final GZIPInputStream gzipInputStream = new GZIPInputStream(inputStream)) {
            try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                final byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = gzipInputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                return outputStream.toString(StandardCharsets.UTF_8);
            }
            inputStream.close();
        }
        catch (final Throwable t3) {
            try {
                inputStream.close();
            }
            catch (final Throwable exception3) {
                t3.addSuppressed(exception3);
            }
            throw t3;
        }
    }
}
