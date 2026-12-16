// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.serialization;

import org.by1337.blib.inventory.ItemStackSerialize;
import java.util.Objects;
import org.by1337.blib.BLib;
import org.by1337.blib.chat.ChatColor;
import blib.com.mojang.serialization.DynamicOps;
import org.bukkit.Bukkit;
import blib.com.mojang.datafixers.util.Function3;
import blib.com.mojang.datafixers.util.Function6;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.serialization.codecs.RecordCodecBuilder;
import org.by1337.blib.text.MessageFormatter;
import blib.com.mojang.serialization.DataResult;
import java.util.function.Function;
import java.util.Optional;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.potion.PotionType;
import org.bukkit.EntityEffect;
import org.bukkit.entity.EntityType;
import org.bukkit.DyeColor;
import org.bukkit.block.Biome;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.NamespacedKey;
import blib.com.mojang.serialization.codecs.PrimitiveCodec;
import org.bukkit.block.data.BlockData;
import org.bukkit.Color;
import blib.com.mojang.serialization.Codec;

public class BukkitCodecs
{
    public static final Codec<Color> COLOR;
    public static final Codec<BlockData> BLOCK_DATA;
    public static final PrimitiveCodec<NamespacedKey> NAMESPACED_KEY;
    public static final Codec<Enchantment> ENCHANTMENT;
    public static final Codec<Vector> VECTOR;
    public static final PrimitiveCodec<World> WORLD;
    public static final Codec<Location> LOCATION;
    public static final PrimitiveCodec<ItemStack> ITEM_STACK;
    public static final PrimitiveCodec<Material> MATERIAL;
    public static final PrimitiveCodec<Biome> BIOME;
    public static final PrimitiveCodec<DyeColor> DYE_COLOR;
    public static final PrimitiveCodec<EntityType> ENTITY_TYPE;
    public static final PrimitiveCodec<EntityEffect> ENTITY_EFFECT;
    public static final PrimitiveCodec<PotionType> POTION_TYPE;
    public static final PrimitiveCodec<ItemFlag> ITEM_FLAG;
    public static final PrimitiveCodec<InventoryType> INVENTORY_TYPE;
    
    private static Location createLoc(final Optional<World> world, final double x, final double y, final double z, final float yaw, final float pitch) {
        return new Location((World)world.orElse(null), x, y, z, yaw, pitch);
    }
    
    public static <T extends Enum<T>> PrimitiveCodec<T> createEnumCodec(final Class<T> type) {
        return DefaultCodecs.createEnumCodec(type);
    }
    
    private static <T, E> DataResult<E> tryMap(final T val, final Function<? super T, ? extends E> mapper, final String errorMsg) {
        try {
            return DataResult.success((E)mapper.apply(val));
        }
        catch (final Throwable t) {
            return DataResult.error(() -> MessageFormatter.apply(errorMsg, val, t.getMessage()));
        }
    }
    
    static {
        COLOR = new PrimitiveCodec<Color>() {
            @Override
            public <T> DataResult<Color> read(final DynamicOps<T> ops, final T t) {
                return ops.getStringValue(t).map(s -> ChatColor.fromHex(s).toBukkitColor());
            }
            
            @Override
            public <T> T write(final DynamicOps<T> ops, final Color color) {
                return ops.createString(ChatColor.toHex(color));
            }
        };
        BLOCK_DATA = Codec.STRING.comapFlatMap(s -> tryMap(s, (Function<? super String, ?>)Bukkit::createBlockData, "Not a valid block data: {} {}"), (Function<? super BlockData, ?>)BlockData::getAsString);
        NAMESPACED_KEY = new PrimitiveCodec<NamespacedKey>() {
            @Override
            public <T> DataResult<NamespacedKey> read(final DynamicOps<T> ops, final T t) {
                return ops.getStringValue(t).map(s -> s.contains(":") ? NamespacedKey.fromString(s) : NamespacedKey.minecraft(s));
            }
            
            @Override
            public <T> T write(final DynamicOps<T> ops, final NamespacedKey namespacedKey) {
                return ops.createString(namespacedKey.toString());
            }
        };
        ENCHANTMENT = new PrimitiveCodec<Enchantment>() {
            @Override
            public <T> DataResult<Enchantment> read(final DynamicOps<T> ops, final T t) {
                return BukkitCodecs.NAMESPACED_KEY.read(ops, t).map((Function<? super NamespacedKey, ? extends Enchantment>)Enchantment::getByKey);
            }
            
            @Override
            public <T> T write(final DynamicOps<T> ops, final Enchantment enchantment) {
                return ops.createString(enchantment.getKey().toString());
            }
        };
        VECTOR = RecordCodecBuilder.create(instance -> instance.group(Codec.DOUBLE.fieldOf("x").forGetter(Vector::getX), Codec.DOUBLE.fieldOf("y").forGetter(Vector::getY), Codec.DOUBLE.fieldOf("z").forGetter(Vector::getZ)).apply(instance, Vector::new));
        WORLD = new PrimitiveCodec<World>() {
            @Override
            public <T> DataResult<World> read(final DynamicOps<T> ops, final T t) {
                return ops.getStringValue(t).map((Function<? super String, ? extends World>)Bukkit::getWorld);
            }
            
            @Override
            public <T> T write(final DynamicOps<T> ops, final World world) {
                return ops.createString(world.getName());
            }
        };
        LOCATION = RecordCodecBuilder.create(instance -> instance.group(Codec.optionalField("world", BukkitCodecs.WORLD, true).forGetter(loc -> Optional.ofNullable(loc.getWorld())), Codec.DOUBLE.fieldOf("x").forGetter(Location::getX), Codec.DOUBLE.fieldOf("y").forGetter(Location::getY), Codec.DOUBLE.fieldOf("z").forGetter(Location::getZ), Codec.FLOAT.fieldOf("pitch").forGetter(Location::getPitch), Codec.FLOAT.fieldOf("yaw").forGetter(Location::getYaw)).apply(instance, BukkitCodecs::createLoc));
        ITEM_STACK = new PrimitiveCodec<ItemStack>() {
            @Override
            public <T> DataResult<ItemStack> read(final DynamicOps<T> ops, final T t) {
                final DataResult<String> stringValue = ops.getStringValue(t);
                final ItemStackSerialize itemStackSerialize = BLib.getApi().getItemStackSerialize();
                Objects.requireNonNull(itemStackSerialize);
                return (DataResult<ItemStack>)stringValue.map((Function<? super String, ?>)itemStackSerialize::deserialize);
            }
            
            @Override
            public <T> T write(final DynamicOps<T> ops, final ItemStack itemStack) {
                return ops.createString(BLib.getApi().getItemStackSerialize().serialize(itemStack));
            }
        };
        MATERIAL = DefaultCodecs.createAnyEnumCodec(Material.class);
        BIOME = DefaultCodecs.createAnyEnumCodec(Biome.class);
        DYE_COLOR = DefaultCodecs.createAnyEnumCodec(DyeColor.class);
        ENTITY_TYPE = DefaultCodecs.createAnyEnumCodec(EntityType.class);
        ENTITY_EFFECT = DefaultCodecs.createAnyEnumCodec(EntityEffect.class);
        POTION_TYPE = DefaultCodecs.createAnyEnumCodec(PotionType.class);
        ITEM_FLAG = DefaultCodecs.createAnyEnumCodec(ItemFlag.class);
        INVENTORY_TYPE = DefaultCodecs.createAnyEnumCodec(InventoryType.class);
    }
}
