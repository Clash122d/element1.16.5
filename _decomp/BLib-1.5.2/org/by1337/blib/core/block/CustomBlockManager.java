// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.block;

import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.nbt.NbtType;
import java.util.Iterator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import org.by1337.blib.nbt.NbtByteBuffer;
import org.by1337.blib.nbt.DefaultNbtByteBuffer;
import java.io.File;
import org.by1337.blib.core.BLib;
import org.by1337.blib.nbt.NBT;
import org.by1337.blib.block.custom.data.CustomBlockData;
import org.by1337.blib.world.BlockPosition;
import org.by1337.blib.util.Pair;
import java.util.List;
import org.by1337.blib.block.custom.registry.WorldRegistry;
import org.by1337.blib.nbt.impl.ListNBT;

public class CustomBlockManager
{
    public void save() {
        final ListNBT listNBT = new ListNBT();
        for (final List<Pair<BlockPosition, CustomBlockData>> value : WorldRegistry.CUSTOM_BLOCK_REGISTRY.getAll().values()) {
            for (final Pair<BlockPosition, CustomBlockData> pair : value) {
                listNBT.add(pair.getRight().getData());
            }
        }
        try {
            final File file = new File(BLib.getInstance().getDataFolder(), "customBlocks.bnbt");
            final DefaultNbtByteBuffer buffer = new DefaultNbtByteBuffer();
            listNBT.write(buffer);
            Files.write(file.toPath(), buffer.toByteArray(), new OpenOption[0]);
        }
        catch (final IOException e) {
            org.by1337.blib.BLib.getApi().getMessage().error("Failed to save custom blocks!", e);
        }
    }
    
    public void load() {
        try {
            final File file = new File(BLib.getInstance().getDataFolder(), "customBlocks.bnbt");
            if (!file.exists()) {
                return;
            }
            final DefaultNbtByteBuffer buffer = new DefaultNbtByteBuffer(Files.readAllBytes(file.toPath()));
            final ListNBT listNBT = (ListNBT)NbtType.LIST.read(buffer);
            for (final NBT nbt : listNBT) {
                final CompoundTag compoundTag = (CompoundTag)nbt;
                final CustomBlockData data = new CustomBlockData(compoundTag);
                WorldRegistry.CUSTOM_BLOCK_REGISTRY.add(data.getWorld(), data.getBlockX(), data.getBlockY(), data.getBlockZ(), data);
            }
        }
        catch (final IOException e) {
            org.by1337.blib.BLib.getApi().getMessage().error("Failed to load custom blocks!", e);
        }
    }
}
