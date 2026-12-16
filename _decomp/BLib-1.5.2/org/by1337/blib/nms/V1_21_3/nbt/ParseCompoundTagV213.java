// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.V1_21_3.nbt;

import net.minecraft.nbt.ListTag;
import org.by1337.blib.nbt.impl.ListNBT;
import net.minecraft.nbt.StringTag;
import org.by1337.blib.nbt.impl.StringNBT;
import net.minecraft.nbt.ShortTag;
import org.by1337.blib.nbt.impl.ShortNBT;
import net.minecraft.nbt.LongTag;
import org.by1337.blib.nbt.impl.LongNBT;
import net.minecraft.nbt.IntTag;
import org.by1337.blib.nbt.impl.IntNBT;
import net.minecraft.nbt.FloatTag;
import org.by1337.blib.nbt.impl.FloatNBT;
import net.minecraft.nbt.DoubleTag;
import org.by1337.blib.nbt.impl.DoubleNBT;
import net.minecraft.nbt.ByteTag;
import org.by1337.blib.nbt.impl.ByteNBT;
import net.minecraft.nbt.LongArrayTag;
import org.by1337.blib.nbt.impl.LongArrNBT;
import net.minecraft.nbt.IntArrayTag;
import org.by1337.blib.nbt.impl.IntArrNBT;
import net.minecraft.nbt.ByteArrayTag;
import org.by1337.blib.nbt.impl.ByteArrNBT;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import java.io.IOException;
import java.util.logging.Level;
import org.by1337.blib.nbt.MojangNbtReader;
import java.io.File;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import java.util.Iterator;
import java.util.Map;
import org.by1337.blib.nbt.NBT;
import org.bukkit.craftbukkit.persistence.CraftPersistentDataContainer;
import org.bukkit.persistence.PersistentDataContainer;
import net.minecraft.nbt.Tag;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.MinecraftServer;
import org.bukkit.craftbukkit.inventory.CraftItemStack;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.CraftServer;
import net.minecraft.world.level.storage.PlayerDataStorage;
import org.by1337.blib.nbt.ParseCompoundTag;

public class ParseCompoundTagV213 implements ParseCompoundTag
{
    private final PlayerDataStorage worldNBTStorage;
    
    public ParseCompoundTagV213() {
        this.worldNBTStorage = ((CraftServer)Bukkit.getServer()).getServer().playerDataStorage;
    }
    
    @Override
    public CompoundTag copy(@NotNull final ItemStack itemStack) {
        final net.minecraft.world.item.ItemStack nmsItem = CraftItemStack.asNMSCopy(itemStack);
        final net.minecraft.nbt.CompoundTag nmsTags = (net.minecraft.nbt.CompoundTag)nmsItem.save((HolderLookup.Provider)MinecraftServer.getServer().registryAccess());
        final CompoundTag compoundTag = new CompoundTag();
        this.copyAsApiType(nmsTags, compoundTag);
        return compoundTag;
    }
    
    @NotNull
    @Override
    public ItemStack create(final CompoundTag compoundTag) {
        final net.minecraft.nbt.CompoundTag nms = new net.minecraft.nbt.CompoundTag();
        this.copyAsNms(compoundTag, nms);
        return CraftItemStack.asBukkitCopy((net.minecraft.world.item.ItemStack)net.minecraft.world.item.ItemStack.parse((HolderLookup.Provider)MinecraftServer.getServer().registryAccess(), (Tag)nms).get());
    }
    
    @NotNull
    @Override
    public CompoundTag pdcToCompoundTag(@NotNull final PersistentDataContainer persistentDataContainer) {
        if (persistentDataContainer instanceof final CraftPersistentDataContainer pdc) {
            return (CompoundTag)this.convertFromNms((Tag)pdc.toTagCompound());
        }
        return new CompoundTag();
    }
    
    @Override
    public Object toNMS(@NotNull final NBT nbt) {
        return this.convert(nbt);
    }
    
    @Override
    public NBT fromNMS(@NotNull final Object nmsObj) {
        return this.convertFromNms((Tag)nmsObj);
    }
    
    private void copyAsNms(final CompoundTag compoundTag, final net.minecraft.nbt.CompoundTag nms) {
        for (final Map.Entry<String, NBT> entry : compoundTag.entrySet()) {
            final NBT nbt = entry.getValue();
            final String key = entry.getKey();
            nms.put(key, this.convert(nbt));
        }
    }
    
    @Override
    public CompletableFuture<CompoundTag> readOfflinePlayerData(@NotNull final UUID player) {
        return CompletableFuture.supplyAsync(() -> {
            final File file = new File(this.worldNBTStorage.getPlayerDir(), player.toString() + ".dat");
            if (!file.exists() || !file.isFile()) {
                return null;
            }
            else {
                try {
                    return MojangNbtReader.readCompressed(file);
                }
                catch (final IOException e) {
                    Bukkit.getLogger().log(Level.WARNING, "Failed to load player data for " + String.valueOf(player), (Throwable)e);
                    return null;
                }
            }
        });
    }
    
    @Nullable
    private <T, R> R applyIfNotNull(@Nullable final T raw, final Function<T, R> function) {
        if (raw == null) {
            return null;
        }
        return function.apply(raw);
    }
    
    private Tag convert(final NBT nbt) {
        if (nbt instanceof final ByteArrNBT byteArrNBT) {
            return (Tag)new ByteArrayTag(byteArrNBT.getValue());
        }
        if (nbt instanceof final IntArrNBT intArrNBT) {
            return (Tag)new IntArrayTag(intArrNBT.getValue());
        }
        if (nbt instanceof final LongArrNBT longArrNBT) {
            return (Tag)new LongArrayTag(longArrNBT.getValue());
        }
        if (nbt instanceof final ByteNBT byteNBT) {
            return (Tag)ByteTag.valueOf(byteNBT.getValue());
        }
        if (nbt instanceof final DoubleNBT doubleNBT) {
            return (Tag)DoubleTag.valueOf(doubleNBT.getValue());
        }
        if (nbt instanceof final FloatNBT floatNBT) {
            return (Tag)FloatTag.valueOf(floatNBT.getValue());
        }
        if (nbt instanceof final IntNBT intNBT) {
            return (Tag)IntTag.valueOf(intNBT.getValue());
        }
        if (nbt instanceof final LongNBT longNBT) {
            return (Tag)LongTag.valueOf(longNBT.getValue());
        }
        if (nbt instanceof final ShortNBT shortNBT) {
            return (Tag)ShortTag.valueOf(shortNBT.getValue());
        }
        if (nbt instanceof final StringNBT stringNBT) {
            return (Tag)StringTag.valueOf(stringNBT.getValue());
        }
        if (nbt instanceof CompoundTag) {
            final net.minecraft.nbt.CompoundTag subNms = new net.minecraft.nbt.CompoundTag();
            this.copyAsNms((CompoundTag)nbt, subNms);
            return (Tag)subNms;
        }
        if (nbt instanceof final ListNBT listNBT) {
            final ListTag listTag = new ListTag();
            for (final NBT element : listNBT.getList()) {
                listTag.add((Object)this.convert(element));
            }
            return (Tag)listTag;
        }
        throw new UnsupportedOperationException("Unsupported tag type: " + nbt.getClass().getSimpleName());
    }
    
    private void copyAsApiType(final net.minecraft.nbt.CompoundTag nms, final CompoundTag compoundTag) {
        for (final String key : nms.getAllKeys()) {
            final Tag tag = nms.get(key);
            compoundTag.putTag(key, this.convertFromNms(tag));
        }
    }
    
    private NBT convertFromNms(final Tag tag) {
        if (tag instanceof final ByteArrayTag byteTags) {
            return new ByteArrNBT(byteTags.getAsByteArray());
        }
        if (tag instanceof final IntArrayTag intTags) {
            return new IntArrNBT(intTags.getAsIntArray());
        }
        if (tag instanceof final LongArrayTag longTags) {
            return new LongArrNBT(longTags.getAsLongArray());
        }
        if (tag instanceof final ByteTag byteTag) {
            return ByteNBT.valueOf(byteTag.getAsByte());
        }
        if (tag instanceof final net.minecraft.nbt.CompoundTag nmsTags) {
            final CompoundTag compoundTag1 = new CompoundTag();
            this.copyAsApiType(nmsTags, compoundTag1);
            return compoundTag1;
        }
        if (tag instanceof final DoubleTag doubleTag) {
            return new DoubleNBT(doubleTag.getAsDouble());
        }
        if (tag instanceof final FloatTag floatTag) {
            return new FloatNBT(floatTag.getAsFloat());
        }
        if (tag instanceof final IntTag intTag) {
            return IntNBT.valueOf(intTag.getAsInt());
        }
        if (tag instanceof final LongTag longTag) {
            return LongNBT.valueOf(longTag.getAsLong());
        }
        if (tag instanceof final ShortTag shortTag) {
            return ShortNBT.valueOf(shortTag.getAsShort());
        }
        if (tag instanceof final StringTag stringTag) {
            return new StringNBT(stringTag.getAsString());
        }
        if (tag instanceof final ListTag listTag) {
            final ListNBT listNBT = new ListNBT();
            for (final Tag value : listTag) {
                listNBT.add(this.convertFromNms(value));
            }
            return listNBT;
        }
        throw new UnsupportedOperationException("Unsupported tag type: " + tag.getClass().getSimpleName());
    }
}
