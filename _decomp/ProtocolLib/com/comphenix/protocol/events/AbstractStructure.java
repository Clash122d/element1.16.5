// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.events;

import com.comphenix.protocol.wrappers.nbt.NbtFactory;
import com.comphenix.protocol.wrappers.nbt.NbtCompound;
import java.lang.reflect.Array;
import java.util.function.Supplier;
import java.util.ArrayList;
import com.comphenix.protocol.wrappers.WrappedMessageSignature;
import com.comphenix.protocol.wrappers.WrappedSaltedSignature;
import com.comphenix.protocol.wrappers.Either;
import com.comphenix.protocol.wrappers.WrappedLevelChunkData;
import com.comphenix.protocol.wrappers.WrappedRemoteChatSessionData;
import com.comphenix.protocol.wrappers.WrappedProfilePublicKey;
import java.time.Instant;
import com.comphenix.protocol.wrappers.MovingObjectPositionBlock;
import com.comphenix.protocol.wrappers.Pair;
import org.bukkit.inventory.MerchantRecipe;
import com.comphenix.protocol.wrappers.CustomPacketPayloadWrapper;
import com.comphenix.protocol.wrappers.MinecraftKey;
import com.comphenix.protocol.wrappers.WrappedNumberFormat;
import com.comphenix.protocol.wrappers.WrappedTeamParameters;
import java.util.Optional;
import org.bukkit.Sound;
import com.comphenix.protocol.wrappers.WrappedRegistry;
import com.comphenix.protocol.utility.MinecraftVersion;
import org.bukkit.potion.PotionEffectType;
import com.comphenix.protocol.wrappers.WrappedParticle;
import java.util.EnumSet;
import java.util.Set;
import com.comphenix.protocol.wrappers.WrappedEnumEntityUseAction;
import com.comphenix.protocol.wrappers.EnumWrappers;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.wrappers.PlayerInfoData;
import com.comphenix.protocol.wrappers.WrappedServerPing;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.comphenix.protocol.wrappers.MultiBlockChangeInfo;
import com.comphenix.protocol.wrappers.WrappedBlockData;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import org.bukkit.Material;
import com.comphenix.protocol.wrappers.WrappedDataValue;
import com.comphenix.protocol.wrappers.WrappedWatchableObject;
import com.comphenix.protocol.wrappers.WrappedAttribute;
import org.bukkit.util.Vector;
import java.util.Collection;
import com.comphenix.protocol.wrappers.nbt.NbtBase;
import com.comphenix.protocol.wrappers.ChunkCoordIntPair;
import com.comphenix.protocol.wrappers.WrappedRegistrable;
import org.jetbrains.annotations.NotNull;
import com.comphenix.protocol.wrappers.BlockPosition;
import org.bukkit.entity.EntityType;
import com.google.common.base.Preconditions;
import org.bukkit.entity.Entity;
import javax.annotation.Nonnull;
import org.bukkit.World;
import com.comphenix.protocol.wrappers.WrappedDataWatcher;
import org.bukkit.WorldType;
import com.comphenix.protocol.wrappers.WrappedStatistic;
import java.util.Map;
import java.util.List;
import com.comphenix.protocol.reflect.EquivalentConverter;
import com.comphenix.protocol.wrappers.Converters;
import com.comphenix.protocol.wrappers.BukkitConverters;
import com.comphenix.protocol.utility.MinecraftReflection;
import org.bukkit.inventory.ItemStack;
import com.comphenix.protocol.utility.StreamSerializer;
import java.util.UUID;
import org.apache.commons.lang.Validate;
import com.comphenix.protocol.reflect.StructureModifier;

public abstract class AbstractStructure
{
    protected transient Object handle;
    protected transient StructureModifier<Object> structureModifier;
    
    protected AbstractStructure() {
    }
    
    protected AbstractStructure(final Object handle, final StructureModifier<Object> modifier) {
        Validate.notNull(handle, "handle cannot be null");
        Validate.notNull((Object)modifier, "modifier cannot be null");
        this.handle = handle;
        this.structureModifier = modifier;
    }
    
    public Object getHandle() {
        return this.handle;
    }
    
    public StructureModifier<Object> getModifier() {
        return this.structureModifier;
    }
    
    public <T> StructureModifier<T> getSpecificModifier(final Class<T> primitiveType) {
        return this.structureModifier.withType(primitiveType);
    }
    
    public StructureModifier<Byte> getBytes() {
        return this.structureModifier.withType(Byte.TYPE);
    }
    
    public StructureModifier<Boolean> getBooleans() {
        return this.structureModifier.withType(Boolean.TYPE);
    }
    
    public StructureModifier<Short> getShorts() {
        return this.structureModifier.withType(Short.TYPE);
    }
    
    public StructureModifier<Integer> getIntegers() {
        return this.structureModifier.withType(Integer.TYPE);
    }
    
    public StructureModifier<Long> getLongs() {
        return this.structureModifier.withType(Long.TYPE);
    }
    
    public StructureModifier<Float> getFloat() {
        return this.structureModifier.withType(Float.TYPE);
    }
    
    public StructureModifier<Double> getDoubles() {
        return this.structureModifier.withType(Double.TYPE);
    }
    
    public StructureModifier<String> getStrings() {
        return this.structureModifier.withType(String.class);
    }
    
    public StructureModifier<UUID> getUUIDs() {
        return this.structureModifier.withType(UUID.class);
    }
    
    public StructureModifier<String[]> getStringArrays() {
        return this.structureModifier.withType(String[].class);
    }
    
    public StructureModifier<byte[]> getByteArrays() {
        return this.structureModifier.withType(byte[].class);
    }
    
    public StreamSerializer getByteArraySerializer() {
        return new StreamSerializer();
    }
    
    public StructureModifier<int[]> getIntegerArrays() {
        return this.structureModifier.withType(int[].class);
    }
    
    public StructureModifier<short[]> getShortArrays() {
        return this.structureModifier.withType(short[].class);
    }
    
    public StructureModifier<ItemStack> getItemModifier() {
        return this.structureModifier.withType(MinecraftReflection.getItemStackClass(), BukkitConverters.getItemStackConverter());
    }
    
    public StructureModifier<ItemStack[]> getItemArrayModifier() {
        return this.structureModifier.withType(MinecraftReflection.getItemStackArrayClass(), Converters.ignoreNull((EquivalentConverter<ItemStack[]>)new ItemStackArrayConverter()));
    }
    
    public StructureModifier<List<ItemStack>> getItemListModifier() {
        return this.structureModifier.withType(List.class, BukkitConverters.getListConverter(BukkitConverters.getItemStackConverter()));
    }
    
    public StructureModifier<Map<WrappedStatistic, Integer>> getStatisticMaps() {
        return this.getMaps(BukkitConverters.getWrappedStatisticConverter(), (EquivalentConverter<Integer>)Converters.passthrough((Class<V>)Integer.class));
    }
    
    public StructureModifier<WorldType> getWorldTypeModifier() {
        return this.structureModifier.withType(MinecraftReflection.getWorldTypeClass(), BukkitConverters.getWorldTypeConverter());
    }
    
    public StructureModifier<WrappedDataWatcher> getDataWatcherModifier() {
        return this.structureModifier.withType(MinecraftReflection.getDataWatcherClass(), BukkitConverters.getDataWatcherConverter());
    }
    
    public StructureModifier<Entity> getEntityModifier(@Nonnull final World world) {
        Preconditions.checkNotNull((Object)world, (Object)"world cannot be NULL.");
        return this.structureModifier.withType(Integer.TYPE, BukkitConverters.getEntityConverter(world));
    }
    
    public StructureModifier<Entity> getEntityModifier(@Nonnull final PacketEvent event) {
        Preconditions.checkNotNull((Object)event, (Object)"event cannot be NULL.");
        return this.getEntityModifier(event.getPlayer().getWorld());
    }
    
    public StructureModifier<EntityType> getEntityTypeModifier() {
        return this.structureModifier.withType(MinecraftReflection.getEntityTypes(), BukkitConverters.getEntityTypeConverter());
    }
    
    public StructureModifier<BlockPosition> getBlockPositionModifier() {
        return this.structureModifier.withType(MinecraftReflection.getBlockPositionClass(), BlockPosition.getConverter());
    }
    
    public StructureModifier<WrappedRegistrable> getRegistrableModifier(@NotNull final Class<?> registrableClass) {
        return this.structureModifier.withType(registrableClass, BukkitConverters.getWrappedRegistrable(registrableClass));
    }
    
    public StructureModifier<WrappedRegistrable> getBlockEntityTypeModifier() {
        return this.getRegistrableModifier(MinecraftReflection.getBlockEntityTypeClass());
    }
    
    public StructureModifier<ChunkCoordIntPair> getChunkCoordIntPairs() {
        return this.structureModifier.withType(MinecraftReflection.getChunkCoordIntPair(), ChunkCoordIntPair.getConverter());
    }
    
    public StructureModifier<NbtBase<?>> getNbtModifier() {
        return this.structureModifier.withType(MinecraftReflection.getNBTBaseClass(), BukkitConverters.getNbtConverter());
    }
    
    public StructureModifier<List<NbtBase<?>>> getListNbtModifier() {
        return this.structureModifier.withType(Collection.class, BukkitConverters.getListConverter(BukkitConverters.getNbtConverter()));
    }
    
    public StructureModifier<Vector> getVectors() {
        return this.structureModifier.withType(MinecraftReflection.getVec3DClass(), BukkitConverters.getVectorConverter());
    }
    
    public StructureModifier<List<WrappedAttribute>> getAttributeCollectionModifier() {
        return this.structureModifier.withType(Collection.class, BukkitConverters.getListConverter(BukkitConverters.getWrappedAttributeConverter()));
    }
    
    public StructureModifier<List<BlockPosition>> getBlockPositionCollectionModifier() {
        return this.structureModifier.withType(Collection.class, BukkitConverters.getListConverter(BlockPosition.getConverter()));
    }
    
    public StructureModifier<List<WrappedWatchableObject>> getWatchableCollectionModifier() {
        return this.structureModifier.withType(Collection.class, BukkitConverters.getListConverter(BukkitConverters.getWatchableObjectConverter()));
    }
    
    public StructureModifier<List<WrappedDataValue>> getDataValueCollectionModifier() {
        return this.structureModifier.withType(Collection.class, BukkitConverters.getListConverter(BukkitConverters.getDataValueConverter()));
    }
    
    public StructureModifier<Material> getBlocks() {
        return this.structureModifier.withType(MinecraftReflection.getBlockClass(), BukkitConverters.getBlockConverter());
    }
    
    public StructureModifier<WrappedGameProfile> getGameProfiles() {
        return this.structureModifier.withType(MinecraftReflection.getGameProfileClass(), BukkitConverters.getWrappedGameProfileConverter());
    }
    
    public StructureModifier<WrappedBlockData> getBlockData() {
        return this.structureModifier.withType(MinecraftReflection.getIBlockDataClass(), BukkitConverters.getWrappedBlockDataConverter());
    }
    
    public StructureModifier<WrappedBlockData[]> getBlockDataArrays() {
        return this.structureModifier.withType(MinecraftReflection.getArrayClass(MinecraftReflection.getIBlockDataClass()), Converters.array(MinecraftReflection.getIBlockDataClass(), BukkitConverters.getWrappedBlockDataConverter()));
    }
    
    public StructureModifier<MultiBlockChangeInfo[]> getMultiBlockChangeInfoArrays() {
        final ChunkCoordIntPair chunk = this.getChunkCoordIntPairs().read(0);
        return this.structureModifier.withType(MinecraftReflection.getMultiBlockChangeInfoArrayClass(), Converters.array(MinecraftReflection.getMultiBlockChangeInfoClass(), MultiBlockChangeInfo.getConverter(chunk)));
    }
    
    public StructureModifier<WrappedChatComponent> getChatComponents() {
        return this.structureModifier.withType(MinecraftReflection.getIChatBaseComponentClass(), BukkitConverters.getWrappedChatComponentConverter());
    }
    
    public StructureModifier<WrappedChatComponent[]> getChatComponentArrays() {
        return this.structureModifier.withType(ComponentArrayConverter.getGenericType(), Converters.ignoreNull((EquivalentConverter<WrappedChatComponent[]>)new ComponentArrayConverter()));
    }
    
    public StructureModifier<WrappedServerPing> getServerPings() {
        return this.structureModifier.withType(MinecraftReflection.getServerPingClass(), BukkitConverters.getWrappedServerPingConverter());
    }
    
    public StructureModifier<List<PlayerInfoData>> getPlayerInfoDataLists() {
        return this.structureModifier.withType(Collection.class, BukkitConverters.getListConverter(PlayerInfoData.getConverter()));
    }
    
    public StructureModifier<PacketType.Protocol> getProtocols() {
        return this.structureModifier.withType(EnumWrappers.getProtocolClass(), EnumWrappers.getProtocolConverter());
    }
    
    public StructureModifier<EnumWrappers.ClientCommand> getClientCommands() {
        return this.structureModifier.withType(EnumWrappers.getClientCommandClass(), EnumWrappers.getClientCommandConverter());
    }
    
    public StructureModifier<EnumWrappers.ChatVisibility> getChatVisibilities() {
        return this.structureModifier.withType(EnumWrappers.getChatVisibilityClass(), EnumWrappers.getChatVisibilityConverter());
    }
    
    public StructureModifier<EnumWrappers.Difficulty> getDifficulties() {
        return this.structureModifier.withType(EnumWrappers.getDifficultyClass(), EnumWrappers.getDifficultyConverter());
    }
    
    public StructureModifier<EnumWrappers.EntityUseAction> getEntityUseActions() {
        return this.structureModifier.withType(EnumWrappers.getEntityUseActionClass(), EnumWrappers.getEntityUseActionConverter());
    }
    
    public StructureModifier<WrappedEnumEntityUseAction> getEnumEntityUseActions() {
        return this.structureModifier.withType(MinecraftReflection.getEnumEntityUseActionClass(), WrappedEnumEntityUseAction.CONVERTER);
    }
    
    public StructureModifier<EnumWrappers.NativeGameMode> getGameModes() {
        return this.structureModifier.withType(EnumWrappers.getGameModeClass(), EnumWrappers.getGameModeConverter());
    }
    
    public StructureModifier<EnumWrappers.ResourcePackStatus> getResourcePackStatus() {
        return this.structureModifier.withType(EnumWrappers.getResourcePackStatusClass(), EnumWrappers.getResourcePackStatusConverter());
    }
    
    public StructureModifier<EnumWrappers.PlayerInfoAction> getPlayerInfoAction() {
        return this.structureModifier.withType(EnumWrappers.getPlayerInfoActionClass(), EnumWrappers.getPlayerInfoActionConverter());
    }
    
    public StructureModifier<Set<EnumWrappers.PlayerInfoAction>> getPlayerInfoActions() {
        return this.structureModifier.withType(EnumSet.class, (EquivalentConverter<Set<EnumWrappers.PlayerInfoAction>>)Converters.collection(EnumWrappers.getPlayerInfoActionConverter(), generic -> EnumSet.noneOf(EnumWrappers.PlayerInfoAction.class), specific -> EnumWrappers.createEmptyEnumSet(EnumWrappers.getPlayerInfoActionClass())));
    }
    
    public StructureModifier<EnumWrappers.TitleAction> getTitleActions() {
        return this.structureModifier.withType(EnumWrappers.getTitleActionClass(), EnumWrappers.getTitleActionConverter());
    }
    
    public StructureModifier<EnumWrappers.WorldBorderAction> getWorldBorderActions() {
        return this.structureModifier.withType(EnumWrappers.getWorldBorderActionClass(), EnumWrappers.getWorldBorderActionConverter());
    }
    
    public StructureModifier<EnumWrappers.CombatEventType> getCombatEvents() {
        return this.structureModifier.withType(EnumWrappers.getCombatEventTypeClass(), EnumWrappers.getCombatEventTypeConverter());
    }
    
    public StructureModifier<EnumWrappers.PlayerDigType> getPlayerDigTypes() {
        return this.structureModifier.withType(EnumWrappers.getPlayerDigTypeClass(), EnumWrappers.getPlayerDiggingActionConverter());
    }
    
    public StructureModifier<EnumWrappers.PlayerAction> getPlayerActions() {
        return this.structureModifier.withType(EnumWrappers.getPlayerActionClass(), EnumWrappers.getEntityActionConverter());
    }
    
    public StructureModifier<EnumWrappers.ScoreboardAction> getScoreboardActions() {
        return this.structureModifier.withType(EnumWrappers.getScoreboardActionClass(), EnumWrappers.getUpdateScoreActionConverter());
    }
    
    public StructureModifier<EnumWrappers.Particle> getParticles() {
        return this.structureModifier.withType(EnumWrappers.getParticleClass(), EnumWrappers.getParticleConverter());
    }
    
    public StructureModifier<WrappedParticle> getNewParticles() {
        return (StructureModifier<WrappedParticle>)this.structureModifier.withType(MinecraftReflection.getParticleParam(), BukkitConverters.getParticleConverter());
    }
    
    public StructureModifier<PotionEffectType> getEffectTypes() {
        if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
            return this.getHolders(MinecraftReflection.getMobEffectListClass(), BukkitConverters.getEffectTypeConverter());
        }
        return this.structureModifier.withType(MinecraftReflection.getMobEffectListClass(), BukkitConverters.getEffectTypeConverter());
    }
    
    public StructureModifier<EnumWrappers.SoundCategory> getSoundCategories() {
        return this.structureModifier.withType(EnumWrappers.getSoundCategoryClass(), EnumWrappers.getSoundCategoryConverter());
    }
    
    public <T> StructureModifier<T> getHolders(final Class<?> genericType, final EquivalentConverter<T> converter) {
        Preconditions.checkNotNull((Object)genericType, (Object)"genericType cannot be null");
        Preconditions.checkNotNull((Object)converter, (Object)"converter cannot be null");
        final Class<?> holderClass = MinecraftReflection.getHolderClass();
        final WrappedRegistry registry = WrappedRegistry.getRegistry(genericType);
        if (registry == null) {
            throw new IllegalArgumentException("No registry found for " + genericType);
        }
        return this.structureModifier.withParamType(holderClass, (EquivalentConverter<T>)Converters.ignoreNull((EquivalentConverter<R>)Converters.holder((EquivalentConverter<T>)converter, registry)), genericType);
    }
    
    public StructureModifier<Sound> getSoundEffects() {
        if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
            return this.getHolders(MinecraftReflection.getSoundEffectClass(), BukkitConverters.getSoundConverter());
        }
        return this.structureModifier.withType(MinecraftReflection.getSoundEffectClass(), BukkitConverters.getSoundConverter());
    }
    
    public StructureModifier<EnumWrappers.ItemSlot> getItemSlots() {
        return this.structureModifier.withType(EnumWrappers.getItemSlotClass(), EnumWrappers.getItemSlotConverter());
    }
    
    public StructureModifier<EnumWrappers.Hand> getHands() {
        return this.structureModifier.withType(EnumWrappers.getHandClass(), EnumWrappers.getHandConverter());
    }
    
    public StructureModifier<EnumWrappers.Direction> getDirections() {
        return this.structureModifier.withType(EnumWrappers.getDirectionClass(), EnumWrappers.getDirectionConverter());
    }
    
    public StructureModifier<EnumWrappers.ChatType> getChatTypes() {
        return this.structureModifier.withType(EnumWrappers.getChatTypeClass(), EnumWrappers.getChatTypeConverter());
    }
    
    public StructureModifier<EnumWrappers.DisplaySlot> getDisplaySlots() {
        return this.structureModifier.withType(EnumWrappers.getDisplaySlotClass(), EnumWrappers.getDisplaySlotConverter());
    }
    
    public StructureModifier<EnumWrappers.RenderType> getRenderTypes() {
        return this.structureModifier.withType(EnumWrappers.getRenderTypeClass(), EnumWrappers.getRenderTypeConverter());
    }
    
    public StructureModifier<EnumWrappers.ChatFormatting> getChatFormattings() {
        return this.structureModifier.withType(EnumWrappers.getChatFormattingClass(), EnumWrappers.getChatFormattingConverter());
    }
    
    public StructureModifier<Optional<WrappedTeamParameters>> getOptionalTeamParameters() {
        return this.getOptionals(BukkitConverters.getWrappedTeamParametersConverter());
    }
    
    public StructureModifier<WrappedNumberFormat> getNumberFormats() {
        return this.structureModifier.withType(MinecraftReflection.getNumberFormatClass().orElse(null), BukkitConverters.getWrappedNumberFormatConverter());
    }
    
    public StructureModifier<MinecraftKey> getMinecraftKeys() {
        return this.structureModifier.withType(MinecraftReflection.getMinecraftKeyClass(), MinecraftKey.getConverter());
    }
    
    public StructureModifier<CustomPacketPayloadWrapper> getCustomPacketPayloads() {
        return this.structureModifier.withType(CustomPacketPayloadWrapper.getCustomPacketPayloadClass(), CustomPacketPayloadWrapper.getConverter());
    }
    
    @Deprecated
    public StructureModifier<Integer> getDimensions() {
        if (MinecraftVersion.NETHER_UPDATE.atOrAbove() && !MinecraftVersion.NETHER_UPDATE_2.atOrAbove()) {
            return this.structureModifier.withParamType(MinecraftReflection.getResourceKey(), BukkitConverters.getDimensionIDConverter(), MinecraftReflection.getDimensionManager());
        }
        return this.structureModifier.withType(MinecraftReflection.getDimensionManager(), BukkitConverters.getDimensionIDConverter());
    }
    
    public StructureModifier<World> getDimensionTypes() {
        return this.structureModifier.withType(MinecraftReflection.getDimensionManager(), BukkitConverters.getDimensionConverter());
    }
    
    public StructureModifier<List<MerchantRecipe>> getMerchantRecipeLists() {
        return this.structureModifier.withType(MinecraftReflection.getMerchantRecipeList(), BukkitConverters.getMerchantRecipeListConverter());
    }
    
    public StructureModifier<List<Pair<EnumWrappers.ItemSlot, ItemStack>>> getSlotStackPairLists() {
        return this.getLists(BukkitConverters.getPairConverter(EnumWrappers.getItemSlotConverter(), BukkitConverters.getItemStackConverter()));
    }
    
    public StructureModifier<MovingObjectPositionBlock> getMovingBlockPositions() {
        return this.structureModifier.withType(MovingObjectPositionBlock.getNmsClass(), MovingObjectPositionBlock.getConverter());
    }
    
    public StructureModifier<World> getWorldKeys() {
        return this.structureModifier.withParamType(MinecraftReflection.getResourceKey(), BukkitConverters.getWorldKeyConverter(), MinecraftReflection.getNmsWorldClass());
    }
    
    public StructureModifier<BlockPosition> getSectionPositions() {
        return this.structureModifier.withType(MinecraftReflection.getSectionPosition(), BukkitConverters.getSectionPositionConverter());
    }
    
    public StructureModifier<Integer> getGameStateIDs() {
        return this.structureModifier.withType(MinecraftReflection.getGameStateClass(), BukkitConverters.getGameStateConverter());
    }
    
    public StructureModifier<List<Integer>> getIntLists() {
        return this.structureModifier.withType(List.class, BukkitConverters.getListConverter(MinecraftReflection.getIntArrayListClass(), (EquivalentConverter<Integer>)Converters.passthrough((Class<T>)Integer.TYPE)));
    }
    
    public StructureModifier<List<UUID>> getUUIDLists() {
        return this.structureModifier.withType(List.class, BukkitConverters.getListConverter((EquivalentConverter<UUID>)Converters.passthrough((Class<T>)UUID.class)));
    }
    
    public StructureModifier<Instant> getInstants() {
        return this.structureModifier.withType(Instant.class);
    }
    
    public StructureModifier<WrappedProfilePublicKey> getProfilePublicKeys() {
        return this.structureModifier.withType(MinecraftReflection.getProfilePublicKeyClass(), BukkitConverters.getWrappedProfilePublicKeyConverter());
    }
    
    public StructureModifier<WrappedProfilePublicKey.WrappedProfileKeyData> getProfilePublicKeyData() {
        return this.structureModifier.withType(MinecraftReflection.getProfilePublicKeyDataClass(), BukkitConverters.getWrappedPublicKeyDataConverter());
    }
    
    public StructureModifier<WrappedRemoteChatSessionData> getRemoteChatSessionData() {
        return this.structureModifier.withType(MinecraftReflection.getRemoteChatSessionDataClass(), BukkitConverters.getWrappedRemoteChatSessionDataConverter());
    }
    
    public StructureModifier<WrappedLevelChunkData.ChunkData> getLevelChunkData() {
        return this.structureModifier.withType(MinecraftReflection.getLevelChunkPacketDataClass(), BukkitConverters.getWrappedChunkDataConverter());
    }
    
    public StructureModifier<WrappedLevelChunkData.LightData> getLightUpdateData() {
        return this.structureModifier.withType(MinecraftReflection.getLightUpdatePacketDataClass(), BukkitConverters.getWrappedLightDataConverter());
    }
    
    public StructureModifier<Either<byte[], WrappedSaltedSignature>> getLoginSignatures() {
        return this.getEithers((EquivalentConverter<byte[]>)Converters.passthrough((Class<L>)byte[].class), BukkitConverters.getWrappedSignatureConverter());
    }
    
    public StructureModifier<WrappedSaltedSignature> getSignatures() {
        return this.structureModifier.withType(MinecraftReflection.getSaltedSignatureClass(), BukkitConverters.getWrappedSignatureConverter());
    }
    
    public StructureModifier<WrappedMessageSignature> getMessageSignatures() {
        return this.structureModifier.withType(MinecraftReflection.getMessageSignatureClass(), BukkitConverters.getWrappedMessageSignatureConverter());
    }
    
    public StructureModifier<EnumWrappers.ClientIntent> getClientIntents() {
        return this.structureModifier.withType(EnumWrappers.getClientIntentClass(), EnumWrappers.getClientIntentConverter());
    }
    
    public <L, R> StructureModifier<Either<L, R>> getEithers(final EquivalentConverter<L> leftConverter, final EquivalentConverter<R> rightConverter) {
        return this.structureModifier.withType(com.mojang.datafixers.util.Either.class, BukkitConverters.getEitherConverter(leftConverter, rightConverter));
    }
    
    public <K, V> StructureModifier<Map<K, V>> getMaps(final EquivalentConverter<K> keyConverter, final EquivalentConverter<V> valConverter) {
        return this.structureModifier.withType(Map.class, BukkitConverters.getMapConverter(keyConverter, valConverter));
    }
    
    public <E> StructureModifier<Set<E>> getSets(final EquivalentConverter<E> converter) {
        return this.structureModifier.withType(Set.class, BukkitConverters.getSetConverter(converter));
    }
    
    public <E> StructureModifier<List<E>> getLists(final EquivalentConverter<E> converter) {
        return this.structureModifier.withType(List.class, BukkitConverters.getListConverter(converter));
    }
    
    public <T extends Enum<T>> StructureModifier<T> getEnumModifier(final Class<T> enumClass, final Class<?> nmsClass) {
        return this.structureModifier.withType(nmsClass, new EnumWrappers.EnumConverter<T>(nmsClass, enumClass));
    }
    
    public <T extends Enum<T>> StructureModifier<T> getEnumModifier(final Class<T> enumClass, final int index) {
        return this.getEnumModifier(enumClass, this.structureModifier.getField(index).getType());
    }
    
    public <T> StructureModifier<Optional<T>> getOptionals(final EquivalentConverter<T> converter) {
        return this.structureModifier.withType(Optional.class, Converters.optional(converter));
    }
    
    public StructureModifier<Iterable<PacketContainer>> getPacketBundles() {
        return this.structureModifier.withType(Iterable.class, Converters.iterable(BukkitConverters.getPacketContainerConverter(), (Supplier<List<PacketContainer>>)ArrayList::new, (Supplier<List<?>>)ArrayList::new));
    }
    
    private static class ItemStackArrayConverter implements EquivalentConverter<ItemStack[]>
    {
        final EquivalentConverter<ItemStack> stackConverter;
        
        private ItemStackArrayConverter() {
            this.stackConverter = BukkitConverters.getItemStackConverter();
        }
        
        @Override
        public Object getGeneric(final ItemStack[] specific) {
            final Class<?> nmsStack = MinecraftReflection.getItemStackClass();
            final Object[] result = (Object[])Array.newInstance(nmsStack, specific.length);
            for (int i = 0; i < result.length; ++i) {
                result[i] = this.stackConverter.getGeneric(specific[i]);
            }
            return result;
        }
        
        @Override
        public ItemStack[] getSpecific(final Object generic) {
            final Object[] input = (Object[])generic;
            final ItemStack[] result = new ItemStack[input.length];
            for (int i = 0; i < result.length; ++i) {
                result[i] = this.stackConverter.getSpecific(input[i]);
            }
            return result;
        }
        
        @Override
        public Class<ItemStack[]> getSpecificType() {
            return ItemStack[].class;
        }
    }
    
    private static class LegacyComponentConverter implements EquivalentConverter<WrappedChatComponent[]>
    {
        final EquivalentConverter<WrappedChatComponent> componentConverter;
        
        private LegacyComponentConverter() {
            this.componentConverter = BukkitConverters.getWrappedChatComponentConverter();
        }
        
        @Override
        public Object getGeneric(final WrappedChatComponent[] specific) {
            final Class<?> nmsComponent = MinecraftReflection.getIChatBaseComponentClass();
            final Object[] result = (Object[])Array.newInstance(nmsComponent, specific.length);
            for (int i = 0; i < result.length; ++i) {
                result[i] = this.componentConverter.getGeneric(specific[i]);
            }
            return result;
        }
        
        @Override
        public WrappedChatComponent[] getSpecific(final Object generic) {
            final Object[] input = (Object[])generic;
            final WrappedChatComponent[] result = new WrappedChatComponent[input.length];
            for (int i = 0; i < result.length; ++i) {
                result[i] = this.componentConverter.getSpecific(input[i]);
            }
            return result;
        }
        
        @Override
        public Class<WrappedChatComponent[]> getSpecificType() {
            return WrappedChatComponent[].class;
        }
    }
    
    private static class NBTComponentConverter implements EquivalentConverter<WrappedChatComponent[]>
    {
        private final EquivalentConverter<NbtBase<?>> nbtConverter;
        private static final int LINES = 4;
        
        private NBTComponentConverter() {
            this.nbtConverter = BukkitConverters.getNbtConverter();
        }
        
        @Override
        public WrappedChatComponent[] getSpecific(final Object generic) {
            final NbtBase<?> nbtBase = this.nbtConverter.getSpecific(generic);
            final NbtCompound compound = (NbtCompound)nbtBase;
            final WrappedChatComponent[] components = new WrappedChatComponent[4];
            for (int i = 0; i < 4; ++i) {
                if (compound.containsKey("Text" + (i + 1))) {
                    components[i] = WrappedChatComponent.fromJson(compound.getString("Text" + (i + 1)));
                }
                else {
                    components[i] = WrappedChatComponent.fromText("");
                }
            }
            return components;
        }
        
        @Override
        public Object getGeneric(final WrappedChatComponent[] specific) {
            final NbtCompound compound = NbtFactory.ofCompound("");
            for (int i = 0; i < 4; ++i) {
                WrappedChatComponent component;
                if (i < specific.length && specific[i] != null) {
                    component = specific[i];
                }
                else {
                    component = WrappedChatComponent.fromText("");
                }
                compound.put("Text" + (i + 1), component.getJson());
            }
            return this.nbtConverter.getGeneric(compound);
        }
        
        @Override
        public Class<WrappedChatComponent[]> getSpecificType() {
            return WrappedChatComponent[].class;
        }
    }
    
    private static class ComponentArrayConverter implements EquivalentConverter<WrappedChatComponent[]>
    {
        private static final EquivalentConverter<WrappedChatComponent[]> DELEGATE;
        
        @Override
        public WrappedChatComponent[] getSpecific(final Object generic) {
            return ComponentArrayConverter.DELEGATE.getSpecific(generic);
        }
        
        @Override
        public Object getGeneric(final WrappedChatComponent[] specific) {
            return ComponentArrayConverter.DELEGATE.getGeneric(specific);
        }
        
        @Override
        public Class<WrappedChatComponent[]> getSpecificType() {
            return ComponentArrayConverter.DELEGATE.getSpecificType();
        }
        
        public static Class<?> getGenericType() {
            if (ComponentArrayConverter.DELEGATE instanceof NBTComponentConverter) {
                return MinecraftReflection.getNBTCompoundClass();
            }
            return MinecraftReflection.getIChatBaseComponentArrayClass();
        }
        
        static {
            if (MinecraftReflection.signUpdateExists()) {
                DELEGATE = new LegacyComponentConverter();
            }
            else {
                DELEGATE = new NBTComponentConverter();
            }
        }
    }
}
