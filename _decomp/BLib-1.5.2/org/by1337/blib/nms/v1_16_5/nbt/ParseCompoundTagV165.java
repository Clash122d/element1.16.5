// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.nbt;

import net.minecraft.server.v1_16_R3.NBTTagList;
import org.by1337.blib.nbt.impl.ListNBT;
import net.minecraft.server.v1_16_R3.NBTTagString;
import org.by1337.blib.nbt.impl.StringNBT;
import net.minecraft.server.v1_16_R3.NBTTagShort;
import org.by1337.blib.nbt.impl.ShortNBT;
import net.minecraft.server.v1_16_R3.NBTTagLong;
import org.by1337.blib.nbt.impl.LongNBT;
import net.minecraft.server.v1_16_R3.NBTTagInt;
import org.by1337.blib.nbt.impl.IntNBT;
import net.minecraft.server.v1_16_R3.NBTTagFloat;
import org.by1337.blib.nbt.impl.FloatNBT;
import net.minecraft.server.v1_16_R3.NBTTagDouble;
import org.by1337.blib.nbt.impl.DoubleNBT;
import net.minecraft.server.v1_16_R3.NBTTagByte;
import org.by1337.blib.nbt.impl.ByteNBT;
import net.minecraft.server.v1_16_R3.NBTTagLongArray;
import org.by1337.blib.nbt.impl.LongArrNBT;
import net.minecraft.server.v1_16_R3.NBTTagIntArray;
import org.by1337.blib.nbt.impl.IntArrNBT;
import net.minecraft.server.v1_16_R3.NBTTagByteArray;
import org.by1337.blib.nbt.impl.ByteArrNBT;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.nbt.NBT;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import net.minecraft.server.v1_16_R3.NBTBase;
import org.bukkit.craftbukkit.v1_16_R3.persistence.CraftPersistentDataContainer;
import org.bukkit.persistence.PersistentDataContainer;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.minecraft.server.v1_16_R3.WorldNBTStorage;
import org.by1337.blib.nbt.ParseCompoundTag;

public class ParseCompoundTagV165 implements ParseCompoundTag
{
    private final WorldNBTStorage worldNBTStorage;
    
    public ParseCompoundTagV165() {
        this.worldNBTStorage = ((CraftServer)Bukkit.getServer()).getServer().worldNBTStorage;
    }
    
    @NotNull
    @Override
    public CompoundTag copy(@NotNull final ItemStack itemStack) {
        final net.minecraft.server.v1_16_R3.ItemStack nmsItem = CraftItemStack.asNMSCopy(itemStack);
        final NBTTagCompound nmsTags = new NBTTagCompound();
        nmsItem.save(nmsTags);
        final CompoundTag compoundTag = new CompoundTag();
        this.copyAsApiType(nmsTags, compoundTag);
        return compoundTag;
    }
    
    @NotNull
    @Override
    public CompoundTag pdcToCompoundTag(@NotNull final PersistentDataContainer persistentDataContainer) {
        if (persistentDataContainer instanceof final CraftPersistentDataContainer pdc) {
            return (CompoundTag)this.convertFromNms((NBTBase)pdc.toTagCompound());
        }
        return new CompoundTag();
    }
    
    @NotNull
    @Override
    public ItemStack create(@NotNull final CompoundTag compoundTag) {
        final NBTTagCompound nms = new NBTTagCompound();
        this.copyAsNms(compoundTag, nms);
        return CraftItemStack.asBukkitCopy(net.minecraft.server.v1_16_R3.ItemStack.a(nms));
    }
    
    @Override
    public CompletableFuture<CompoundTag> readOfflinePlayerData(@NotNull final UUID player) {
        return CompletableFuture.supplyAsync(() -> this.applyIfNotNull(this.worldNBTStorage.getPlayerData(player.toString()), nbt -> this.convertFromNms((NBTBase)nbt)));
    }
    
    @Nullable
    private <T, R> R applyIfNotNull(@Nullable final T raw, final Function<T, R> function) {
        return (raw == null) ? null : function.apply(raw);
    }
    
    @Override
    public Object toNMS(@NotNull final NBT nbt) {
        return this.convert(nbt);
    }
    
    @Override
    public NBT fromNMS(@NotNull final Object nmsObj) {
        return this.convertFromNms((NBTBase)nmsObj);
    }
    
    private void copyAsNms(final CompoundTag compoundTag, final NBTTagCompound nms) {
        for (final Map.Entry<String, NBT> entry : compoundTag.entrySet()) {
            final NBT nbt = entry.getValue();
            final String key = entry.getKey();
            nms.set(key, this.convert(nbt));
        }
    }
    
    private NBTBase convert(final NBT nbt) {
        if (nbt instanceof final ByteArrNBT byteArrNBT) {
            return (NBTBase)new NBTTagByteArray(byteArrNBT.getValue());
        }
        if (nbt instanceof final IntArrNBT intArrNBT) {
            return (NBTBase)new NBTTagIntArray(intArrNBT.getValue());
        }
        if (nbt instanceof final LongArrNBT longArrNBT) {
            return (NBTBase)new NBTTagLongArray(longArrNBT.getValue());
        }
        if (nbt instanceof final ByteNBT byteNBT) {
            return (NBTBase)NBTTagByte.a(byteNBT.getValue());
        }
        if (nbt instanceof final DoubleNBT doubleNBT) {
            return (NBTBase)NBTTagDouble.a(doubleNBT.getValue());
        }
        if (nbt instanceof final FloatNBT floatNBT) {
            return (NBTBase)NBTTagFloat.a(floatNBT.getValue());
        }
        if (nbt instanceof final IntNBT intNBT) {
            return (NBTBase)NBTTagInt.a(intNBT.getValue());
        }
        if (nbt instanceof final LongNBT longNBT) {
            return (NBTBase)NBTTagLong.a(longNBT.getValue());
        }
        if (nbt instanceof final ShortNBT shortNBT) {
            return (NBTBase)NBTTagShort.a(shortNBT.getValue());
        }
        if (nbt instanceof final StringNBT stringNBT) {
            return (NBTBase)NBTTagString.a(stringNBT.getValue());
        }
        if (nbt instanceof CompoundTag) {
            final NBTTagCompound subNms = new NBTTagCompound();
            this.copyAsNms((CompoundTag)nbt, subNms);
            return (NBTBase)subNms;
        }
        if (!(nbt instanceof ListNBT)) {
            throw new UnsupportedOperationException("Unsupported tag type: " + nbt.getClass().getSimpleName());
        }
        final ListNBT listNBT = (ListNBT)nbt;
        final NBTTagList listTag = new NBTTagList();
        for (final NBT element : listNBT.getList()) {
            listTag.add((Object)this.convert(element));
        }
        return (NBTBase)listTag;
    }
    
    private void copyAsApiType(final NBTTagCompound nms, final CompoundTag compoundTag) {
        for (final String key : nms.getKeys()) {
            final NBTBase tag = nms.get(key);
            compoundTag.putTag(key, this.convertFromNms(tag));
        }
    }
    
    private NBT convertFromNms(final NBTBase tag) {
        if (tag instanceof final NBTTagByteArray byteTags) {
            return new ByteArrNBT(byteTags.getBytes());
        }
        if (tag instanceof final NBTTagIntArray intTags) {
            return new IntArrNBT(intTags.getInts());
        }
        if (tag instanceof final NBTTagLongArray longTags) {
            return new LongArrNBT(longTags.getLongs());
        }
        if (tag instanceof final NBTTagByte byteTag) {
            return ByteNBT.valueOf(byteTag.asByte());
        }
        if (tag instanceof final NBTTagCompound nmsTags) {
            final CompoundTag compoundTag1 = new CompoundTag();
            this.copyAsApiType(nmsTags, compoundTag1);
            return compoundTag1;
        }
        if (tag instanceof final NBTTagDouble doubleTag) {
            return new DoubleNBT(doubleTag.asDouble());
        }
        if (tag instanceof final NBTTagFloat floatTag) {
            return new FloatNBT(floatTag.asFloat());
        }
        if (tag instanceof final NBTTagInt intTag) {
            return IntNBT.valueOf(intTag.asInt());
        }
        if (tag instanceof final NBTTagLong longTag) {
            return LongNBT.valueOf(longTag.asLong());
        }
        if (tag instanceof final NBTTagShort shortTag) {
            return ShortNBT.valueOf(shortTag.asShort());
        }
        if (tag instanceof final NBTTagString stringTag) {
            return new StringNBT(stringTag.asString());
        }
        if (!(tag instanceof NBTTagList)) {
            throw new UnsupportedOperationException("Unsupported tag type: " + tag.getClass().getSimpleName());
        }
        final NBTTagList listTag = (NBTTagList)tag;
        final ListNBT listNBT = new ListNBT();
        for (final NBTBase value : listTag) {
            listNBT.add(this.convertFromNms(value));
        }
        return listNBT;
    }
}
