// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.rewriter.ItemRewriter;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrim;
import com.viaversion.viaversion.util.Unit;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrimMaterial;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.api.minecraft.item.data.DamageResistant;
import com.viaversion.viaversion.api.minecraft.item.data.FoodProperties1_21_2;
import com.viaversion.viaversion.api.minecraft.item.data.PotionEffect;
import com.viaversion.viaversion.api.minecraft.item.data.Consumable1_21_2;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.minecraft.item.data.Instrument1_21_2;
import com.viaversion.viaversion.api.minecraft.item.data.Instrument1_20_5;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.libs.fastutil.ints.IntList;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.nbt.tag.ListTag;
import java.util.Collections;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.viaversion.libs.fastutil.ints.IntArrayList;
import com.viaversion.viaversion.api.minecraft.item.data.Enchantments;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.minecraft.item.data.FoodProperties1_20_5;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.Mappings;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import java.util.stream.Stream;
import com.viaversion.viaversion.api.data.FullMappings;
import java.util.Iterator;
import java.util.List;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.minecraft.ChunkPosition;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.BundleStateTracker;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.ChunkLoadTracker;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_20_2;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import java.util.function.Function;
import java.util.Objects;
import java.util.Arrays;
import java.util.Set;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import java.util.ArrayList;
import com.viaversion.viaversion.util.Limit;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPackets1_21_2;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPackets1_21;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.types.version.Types1_21_2;
import com.viaversion.viaversion.api.type.types.version.Types1_21;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.Protocol1_21To1_21_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPacket1_21_2;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPacket1_21;
import com.viaversion.viaversion.rewriter.StructuredItemRewriter;

public final class BlockItemPacketRewriter1_21_2 extends StructuredItemRewriter<ClientboundPacket1_21, ServerboundPacket1_21_2, Protocol1_21To1_21_2>
{
    private static final int RECIPE_NOTIFICATION_FLAG = 1;
    private static final int RECIPE_HIGHLIGHT_FLAG = 2;
    private static final int RECIPE_INIT = 0;
    private static final int RECIPE_ADD = 1;
    private static final int RECIPE_REMOVE = 2;
    
    public BlockItemPacketRewriter1_21_2(final Protocol1_21To1_21_2 protocol) {
        super(protocol, Types1_21.ITEM, Types1_21.ITEM_ARRAY, Types1_21_2.ITEM, Types1_21_2.ITEM_ARRAY, Types1_21.ITEM_COST, Types1_21.OPTIONAL_ITEM_COST, Types1_21_2.ITEM_COST, Types1_21_2.OPTIONAL_ITEM_COST);
    }
    
    public void registerPackets() {
        final BlockRewriter<ClientboundPacket1_21> blockRewriter = BlockRewriter.for1_20_2((Protocol<ClientboundPacket1_21, ?, ?, ?>)this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_21.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_21.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate1_20(ClientboundPackets1_21.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelEvent1_21(ClientboundPackets1_21.LEVEL_EVENT, 2001);
        blockRewriter.registerBlockEntityData(ClientboundPackets1_21.BLOCK_ENTITY_DATA);
        ((ItemRewriter<ClientboundPackets1_21, S, T>)this).registerAdvancements1_20_3(ClientboundPackets1_21.UPDATE_ADVANCEMENTS);
        ((ItemRewriter<ClientboundPackets1_21, S, T>)this).registerSetEquipment(ClientboundPackets1_21.SET_EQUIPMENT);
        ((ItemRewriter<ClientboundPackets1_21, S, T>)this).registerMerchantOffers1_20_5(ClientboundPackets1_21.MERCHANT_OFFERS);
        ((ItemRewriter<C, ServerboundPackets1_21_2, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_21_2.SET_CREATIVE_MODE_SLOT);
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.COOLDOWN, wrapper -> {
            final MappingData mappingData = ((Protocol1_21To1_21_2)this.protocol).getMappingData();
            final int itemId = wrapper.read((Type<Integer>)Types.VAR_INT);
            final int mappedItemId = mappingData.getNewItemId(itemId);
            wrapper.write(Types.STRING, mappingData.getFullItemMappings().mappedIdentifier(mappedItemId));
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.CONTAINER_SET_CONTENT, wrapper -> {
            this.updateContainerId(wrapper);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final Item[] items = wrapper.read(this.itemArrayType());
            wrapper.write(this.mappedItemArrayType(), items);
            for (int i = 0; i < items.length; ++i) {
                items[i] = this.handleItemToClient(wrapper.user(), items[i]);
            }
            this.passthroughClientboundItem(wrapper);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.CONTAINER_SET_SLOT, wrapper -> {
            this.updateContainerId(wrapper);
            final int containerId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
            if (containerId == -1) {
                wrapper.setPacketType(ClientboundPackets1_21_2.SET_CURSOR_ITEM);
                wrapper.resetReader();
                wrapper.read((Type<Object>)Types.VAR_INT);
                wrapper.read((Type<Object>)Types.VAR_INT);
                wrapper.read((Type<Object>)Types.SHORT);
            }
            else if (containerId == -2) {
                wrapper.setPacketType(ClientboundPackets1_21_2.SET_PLAYER_INVENTORY);
                wrapper.resetReader();
                wrapper.read((Type<Object>)Types.VAR_INT);
                wrapper.read((Type<Object>)Types.VAR_INT);
                wrapper.write(Types.VAR_INT, (int)wrapper.read((Type<Short>)Types.SHORT));
            }
            else {
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
                wrapper.passthrough((Type<Object>)Types.SHORT);
            }
            this.passthroughClientboundItem(wrapper);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.CONTAINER_CLOSE, this::updateContainerId);
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.CONTAINER_SET_DATA, this::updateContainerId);
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.HORSE_SCREEN_OPEN, this::updateContainerId);
        ((Protocol<ClientboundPackets1_21, ClientboundPackets1_21_2, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.SET_CARRIED_ITEM, ClientboundPackets1_21_2.SET_HELD_SLOT);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.CONTAINER_CLOSE, this::updateContainerIdServerbound);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.CONTAINER_CLICK, wrapper -> {
            this.updateContainerIdServerbound(wrapper);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.SHORT);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int length = Limit.max(wrapper.passthrough((Type<Integer>)Types.VAR_INT), 128), j = 0; j < length; ++j) {
                wrapper.passthrough((Type<Object>)Types.SHORT);
                this.passthroughServerboundItem(wrapper);
            }
            this.passthroughServerboundItem(wrapper);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.PLACE_GHOST_RECIPE, wrapper -> {
            this.updateContainerId(wrapper);
            final String recipeKey = wrapper.read(Types.STRING);
            final RecipeRewriter1_21_2.Recipe recipe = wrapper.user().get(RecipeRewriter1_21_2.class).recipe(recipeKey);
            if (recipe == null) {
                wrapper.cancel();
                return;
            }
            else {
                wrapper.write(Types.VAR_INT, recipe.recipeDisplayId());
                recipe.writeRecipeDisplay(wrapper);
                return;
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.PLACE_RECIPE, wrapper -> {
            this.updateContainerIdServerbound(wrapper);
            this.convertServerboundRecipeDisplayId(wrapper);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.RECIPE_BOOK_SEEN_RECIPE, this::convertServerboundRecipeDisplayId);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.USE_ITEM_ON, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough(Types.BLOCK_POSITION1_14);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.read((Type<Object>)Types.BOOLEAN);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.EXPLODE, wrapper -> {
            final int centerX = (int)Math.floor(wrapper.passthrough((Type<Double>)Types.DOUBLE));
            final int centerY = (int)Math.floor(wrapper.passthrough((Type<Double>)Types.DOUBLE));
            final int centerZ = (int)Math.floor(wrapper.passthrough((Type<Double>)Types.DOUBLE));
            final float power = wrapper.read((Type<Float>)Types.FLOAT);
            final List<BlockPosition> affectedBlocks = new ArrayList<BlockPosition>();
            for (int blocks = wrapper.read((Type<Integer>)Types.VAR_INT), k = 0; k < blocks; ++k) {
                final int x = centerX + wrapper.read((Type<Byte>)Types.BYTE);
                final int y = centerY + wrapper.read((Type<Byte>)Types.BYTE);
                final int z = centerZ + wrapper.read((Type<Byte>)Types.BYTE);
                affectedBlocks.add(new BlockPosition(x, y, z));
            }
            final float knockbackX = wrapper.read((Type<Float>)Types.FLOAT);
            final float knockbackY = wrapper.read((Type<Float>)Types.FLOAT);
            final float knockbackZ = wrapper.read((Type<Float>)Types.FLOAT);
            if (knockbackX != 0.0f || knockbackY != 0.0f || knockbackZ != 0.0f) {
                wrapper.write(Types.BOOLEAN, true);
                wrapper.write(Types.DOUBLE, (double)knockbackX);
                wrapper.write(Types.DOUBLE, (double)knockbackY);
                wrapper.write(Types.DOUBLE, (double)knockbackZ);
            }
            else {
                wrapper.write(Types.BOOLEAN, false);
            }
            final int blockInteractionMode = wrapper.read((Type<Integer>)Types.VAR_INT);
            if (blockInteractionMode == 1 || blockInteractionMode == 2) {
                affectedBlocks.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final BlockPosition affectedBlock = iterator.next();
                    final PacketWrapper blockUpdate = PacketWrapper.create(ClientboundPackets1_21_2.BLOCK_UPDATE, wrapper.user());
                    blockUpdate.write(Types.BLOCK_POSITION1_14, affectedBlock);
                    blockUpdate.write(Types.VAR_INT, 0);
                    blockUpdate.send(Protocol1_21To1_21_2.class);
                }
            }
            final Particle smallExplosionParticle = wrapper.read((Type<Particle>)Types1_21.PARTICLE);
            final Particle largeExplosionParticle = wrapper.read((Type<Particle>)Types1_21.PARTICLE);
            if (power >= 2.0f && blockInteractionMode != 0) {
                ((Protocol1_21To1_21_2)this.protocol).getParticleRewriter().rewriteParticle(wrapper.user(), largeExplosionParticle);
                wrapper.write(Types1_21_2.PARTICLE, largeExplosionParticle);
            }
            else {
                ((Protocol1_21To1_21_2)this.protocol).getParticleRewriter().rewriteParticle(wrapper.user(), smallExplosionParticle);
                wrapper.write(Types1_21_2.PARTICLE, smallExplosionParticle);
            }
            ((Protocol1_21To1_21_2)this.protocol).getSoundRewriter().soundHolderHandler().handle(wrapper);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.UPDATE_RECIPES, wrapper -> {
            final FullMappings recipeSerializerMappings = ((Protocol1_21To1_21_2)this.protocol).getMappingData().getRecipeSerializerMappings();
            final RecipeRewriter1_21_2 rewriter = new RecipeRewriter1_21_2((Protocol<ClientboundPacket1_21, ?, ?, ?>)this.protocol);
            wrapper.user().put(rewriter);
            for (int size = wrapper.read((Type<Integer>)Types.VAR_INT), l = 0; l < size; ++l) {
                final String recipeIdentifier = wrapper.read(Types.STRING);
                final int serializerTypeId = wrapper.read((Type<Integer>)Types.VAR_INT);
                final String serializerTypeIdentifier = recipeSerializerMappings.identifier(serializerTypeId);
                rewriter.setCurrentRecipeIdentifier(recipeIdentifier);
                rewriter.handleRecipeType(wrapper, serializerTypeIdentifier);
            }
            rewriter.finalizeRecipes();
            rewriter.writeUpdateRecipeInputs(wrapper);
            return;
        });
        ((Protocol<ClientboundPackets1_21, ClientboundPackets1_21_2, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.RECIPE, ClientboundPackets1_21_2.RECIPE_BOOK_ADD, wrapper -> {
            final int state = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final PacketWrapper settingsPacket = wrapper.create(ClientboundPackets1_21_2.RECIPE_BOOK_SETTINGS);
            for (int m = 0; m < 8; ++m) {
                settingsPacket.write((Type<Object>)Types.BOOLEAN, wrapper.read((Type<T>)Types.BOOLEAN));
            }
            settingsPacket.send(Protocol1_21To1_21_2.class);
            final String[] recipes = wrapper.read(Types.STRING_ARRAY);
            Set<String> toHighlight = Set.of();
            if (state == 0) {
                final String[] highlightRecipes = wrapper.read(Types.STRING_ARRAY);
                toHighlight = Set.of(highlightRecipes);
            }
            final RecipeRewriter1_21_2 recipeRewriter = wrapper.user().get(RecipeRewriter1_21_2.class);
            if (recipeRewriter == null) {
                ((Protocol1_21To1_21_2)this.protocol).getLogger().severe("Recipes not yet sent for recipe add packet");
                wrapper.cancel();
                return;
            }
            else {
                wrapper.clearPacket();
                if (state == 2) {
                    wrapper.setPacketType(ClientboundPackets1_21_2.RECIPE_BOOK_REMOVE);
                    final int[] ids = new int[recipes.length];
                    int i2 = 0;
                    while (i2 < recipes.length) {
                        final String recipeKey2 = recipes[i2];
                        final RecipeRewriter1_21_2.Recipe recipe2 = recipeRewriter.recipe(recipeKey2);
                        if (recipe2 == null) {
                            ((Protocol1_21To1_21_2)this.protocol).getLogger().severe("Recipe not found for key " + recipeKey2);
                            wrapper.cancel();
                            return;
                        }
                        else {
                            ids[i2] = recipe2.index();
                            ++i2;
                        }
                    }
                    wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, ids);
                    return;
                }
                else {
                    int size2 = recipes.length;
                    wrapper.write(Types.VAR_INT, size2);
                    final String[] array;
                    int n = 0;
                    for (int length2 = array.length; n < length2; ++n) {
                        final String recipeKey3 = array[n];
                        final RecipeRewriter1_21_2.Recipe recipe3 = recipeRewriter.recipe(recipeKey3);
                        if (recipe3 == null) {
                            --size2;
                        }
                        else {
                            wrapper.write(Types.VAR_INT, recipe3.index());
                            wrapper.write(Types.VAR_INT, recipe3.recipeDisplayId());
                            recipe3.writeRecipeDisplay(wrapper);
                            wrapper.write(Types.OPTIONAL_VAR_INT, (recipe3.group() != -1) ? Integer.valueOf(recipe3.group()) : null);
                            wrapper.write(Types.VAR_INT, recipe3.category());
                            final Item[][] ingredients = recipe3.ingredients();
                            if (ingredients != null) {
                                wrapper.write(Types.BOOLEAN, true);
                                HolderSet ingredient = null;
                                Arrays.stream(ingredients).filter(ingredient -> ingredient.length > 0);
                                final RecipeRewriter1_21_2 obj;
                                Objects.requireNonNull(obj);
                                final Stream<Item[]> stream;
                                final List<HolderSet> filteredIngredients = stream.map((Function<? super Item[], ? extends HolderSet>)obj::toHolderSet).toList();
                                wrapper.write(Types.VAR_INT, filteredIngredients.size());
                                filteredIngredients.iterator();
                                final Iterator iterator2;
                                while (iterator2.hasNext()) {
                                    ingredient = iterator2.next();
                                    wrapper.write(Types.HOLDER_SET, ingredient);
                                }
                            }
                            else {
                                wrapper.write(Types.BOOLEAN, false);
                            }
                            byte flags = 0;
                            if (state == 1) {
                                if (recipe3.showNotification()) {
                                    flags |= 0x1;
                                }
                                flags |= 0x2;
                            }
                            else if (toHighlight.contains(recipeKey3)) {
                                flags |= 0x2;
                            }
                            wrapper.write(Types.BYTE, flags);
                        }
                    }
                    wrapper.set(Types.VAR_INT, 0, size2);
                    wrapper.write(Types.BOOLEAN, state == 0);
                    return;
                }
            }
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.LEVEL_CHUNK_WITH_LIGHT, wrapper -> {
            final Chunk chunk = blockRewriter.handleChunk1_19(wrapper, ChunkType1_20_2::new);
            final Mappings blockEntityMappings = ((Protocol1_21To1_21_2)this.protocol).getMappingData().getBlockEntityMappings();
            if (blockEntityMappings != null) {
                final List<BlockEntity> blockEntities = chunk.blockEntities();
                for (int i3 = 0; i3 < blockEntities.size(); ++i3) {
                    final BlockEntity blockEntity = blockEntities.get(i3);
                    final int id = blockEntity.typeId();
                    final int mappedId = blockEntityMappings.getNewIdOrDefault(id, id);
                    if (id != mappedId) {
                        blockEntities.set(i3, blockEntity.withTypeId(mappedId));
                    }
                }
            }
            final ChunkLoadTracker chunkLoadTracker = wrapper.user().get(ChunkLoadTracker.class);
            if (chunkLoadTracker == null) {
                return;
            }
            else {
                if (chunkLoadTracker.isChunkLoaded(chunk.getX(), chunk.getZ())) {
                    final boolean isBundling = wrapper.user().get(BundleStateTracker.class).isBundling();
                    if (!isBundling) {
                        final PacketWrapper bundleStart = wrapper.create(ClientboundPackets1_21_2.BUNDLE_DELIMITER);
                        bundleStart.send(Protocol1_21To1_21_2.class);
                    }
                    final PacketWrapper forgetLevelChunk = wrapper.create(ClientboundPackets1_21_2.FORGET_LEVEL_CHUNK);
                    forgetLevelChunk.write(Types.CHUNK_POSITION, new ChunkPosition(chunk.getX(), chunk.getZ()));
                    forgetLevelChunk.send(Protocol1_21To1_21_2.class);
                    wrapper.send(Protocol1_21To1_21_2.class);
                    wrapper.cancel();
                    if (!isBundling) {
                        final PacketWrapper bundleEnd = wrapper.create(ClientboundPackets1_21_2.BUNDLE_DELIMITER);
                        bundleEnd.send(Protocol1_21To1_21_2.class);
                    }
                }
                else {
                    chunkLoadTracker.addChunk(chunk.getX(), chunk.getZ());
                }
                return;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.FORGET_LEVEL_CHUNK, wrapper -> {
            final ChunkPosition chunkPosition = wrapper.passthrough(Types.CHUNK_POSITION);
            final ChunkLoadTracker chunkLoadTracker2 = wrapper.user().get(ChunkLoadTracker.class);
            if (chunkLoadTracker2 != null) {
                chunkLoadTracker2.removeChunk(chunkPosition.chunkX(), chunkPosition.chunkZ());
            }
        });
    }
    
    private void convertServerboundRecipeDisplayId(final PacketWrapper wrapper) {
        final int recipeDisplayId = wrapper.read((Type<Integer>)Types.VAR_INT);
        final RecipeRewriter1_21_2.Recipe recipe = wrapper.user().get(RecipeRewriter1_21_2.class).recipe(recipeDisplayId);
        if (recipe == null) {
            wrapper.cancel();
            return;
        }
        wrapper.write(Types.STRING, recipe.identifier());
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item.isEmpty()) {
            return item;
        }
        super.handleItemToClient(connection, item);
        final StructuredDataContainer data = item.dataContainer();
        final FoodProperties1_20_5 food = data.get(StructuredDataKey.FOOD1_21);
        if (food != null && food.usingConvertsTo() != null) {
            this.handleItemToClient(connection, food.usingConvertsTo());
        }
        updateItemData(item);
        final Enchantments enchantments = data.get(StructuredDataKey.ENCHANTMENTS);
        if (enchantments != null && enchantments.size() != 0) {
            final IntList enchantmentIds = new IntArrayList();
            enchantments.enchantments().int2IntEntrySet().removeIf(entry -> {
                if (entry.getIntValue() == 0) {
                    enchantmentIds.add(entry.getIntKey());
                    return true;
                }
                else {
                    return false;
                }
            });
            if (!enchantmentIds.isEmpty()) {
                final IntArrayTag enchantmentIdsTag = new IntArrayTag(enchantmentIds.toIntArray());
                this.saveTag(this.createCustomTag(item), enchantmentIdsTag, "0_enchants");
            }
            if (enchantments.size() == 0 && !data.has(StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE)) {
                data.set(StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE, true);
                this.saveTag(this.createCustomTag(item), new ByteTag(true), "remove_glint");
            }
        }
        final int identifier = item.identifier();
        if (identifier == 952 || identifier == 1147 || identifier == 1039 || identifier == 1203 || identifier == 1200 || identifier == 1204 || identifier == 1202) {
            final Tag itemName = data.get(StructuredDataKey.ITEM_NAME);
            if (itemName != null && !data.has(StructuredDataKey.CUSTOM_NAME)) {
                final CompoundTag name = new CompoundTag();
                name.putBoolean("italic", false);
                name.putString("text", "");
                name.put("extra", new ListTag<Object>(Collections.singletonList(itemName)));
                data.set(StructuredDataKey.CUSTOM_NAME, name);
                this.saveTag(this.createCustomTag(item), new ByteTag(true), "remove_custom_name");
            }
        }
        return item;
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item.isEmpty()) {
            return item;
        }
        super.handleItemToServer(connection, item);
        downgradeItemData(item);
        final StructuredDataContainer dataContainer = item.dataContainer();
        final CompoundTag customData = dataContainer.get(StructuredDataKey.CUSTOM_DATA);
        if (customData == null) {
            return item;
        }
        if (customData.remove(this.nbtTagName("remove_custom_name")) != null) {
            dataContainer.remove(StructuredDataKey.CUSTOM_NAME);
            this.removeCustomTag(dataContainer, customData);
        }
        final IntArrayTag emptyEnchantments = customData.getIntArrayTag(this.nbtTagName("0_enchants"));
        if (emptyEnchantments != null) {
            Enchantments enchantments = dataContainer.get(StructuredDataKey.ENCHANTMENTS);
            if (enchantments == null) {
                enchantments = new Enchantments(true);
                dataContainer.set(StructuredDataKey.ENCHANTMENTS, enchantments);
            }
            for (final int enchantmentId : emptyEnchantments.getValue()) {
                enchantments.enchantments().put(enchantmentId, 0);
            }
            customData.remove(this.nbtTagName("0_enchants"));
            if (customData.remove(this.nbtTagName("remove_glint")) != null) {
                dataContainer.remove(StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE);
            }
            this.removeCustomTag(dataContainer, customData);
        }
        return item;
    }
    
    private void updateContainerId(final PacketWrapper wrapper) {
        final short containerId = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
        final int intId = (byte)containerId;
        wrapper.write(Types.VAR_INT, intId);
    }
    
    private void updateContainerIdServerbound(final PacketWrapper wrapper) {
        final int containerId = wrapper.read((Type<Integer>)Types.VAR_INT);
        wrapper.write(Types.UNSIGNED_BYTE, (short)containerId);
    }
    
    public static void updateItemData(final Item item) {
        final StructuredDataContainer dataContainer = item.dataContainer();
        dataContainer.replace(StructuredDataKey.INSTRUMENT1_20_5, StructuredDataKey.INSTRUMENT1_21_2, instrument -> {
            if (instrument.hasId()) {
                return Holder.of(instrument.id());
            }
            else {
                final Instrument1_20_5 value = instrument.value();
                new Instrument1_21_2(value.soundEvent(), value.useDuration() / 20.0f, value.range(), new StringTag(""));
                final Instrument1_21_2 value2;
                return (Holder<Object>)Holder.of(value2);
            }
        });
        dataContainer.replace(StructuredDataKey.FOOD1_21, StructuredDataKey.FOOD1_21_2, food -> {
            final Holder<SoundEvent> sound = Holder.of(new SoundEvent("minecraft:entity.generic.eat", null));
            final Consumable1_21_2.ConsumeEffect<?>[] consumeEffects = new Consumable1_21_2.ConsumeEffect[food.possibleEffects().length];
            for (int i = 0; i < consumeEffects.length; ++i) {
                final FoodProperties1_20_5.FoodEffect effect = food.possibleEffects()[i];
                new Consumable1_21_2.ApplyStatusEffects(new PotionEffect[] { effect.effect() }, effect.probability());
                final Consumable1_21_2.ApplyStatusEffects applyStatusEffects2;
                final Consumable1_21_2.ApplyStatusEffects applyStatusEffects = applyStatusEffects2;
                consumeEffects[i] = new Consumable1_21_2.ConsumeEffect<Object>(0, Consumable1_21_2.ApplyStatusEffects.TYPE, applyStatusEffects);
            }
            dataContainer.set(StructuredDataKey.CONSUMABLE1_21_2, new Consumable1_21_2(food.eatSeconds(), 1, sound, true, consumeEffects));
            if (food.usingConvertsTo() != null) {
                dataContainer.set(StructuredDataKey.USE_REMAINDER1_21_2, food.usingConvertsTo());
            }
            return new FoodProperties1_21_2(food.nutrition(), food.saturationModifier(), food.canAlwaysEat());
        });
        dataContainer.replaceKey(StructuredDataKey.CONTAINER1_21, StructuredDataKey.CONTAINER1_21_2);
        dataContainer.replaceKey(StructuredDataKey.CHARGED_PROJECTILES1_21, StructuredDataKey.CHARGED_PROJECTILES1_21_2);
        dataContainer.replaceKey(StructuredDataKey.BUNDLE_CONTENTS1_21, StructuredDataKey.BUNDLE_CONTENTS1_21_2);
        dataContainer.replaceKey(StructuredDataKey.POTION_CONTENTS1_20_5, StructuredDataKey.POTION_CONTENTS1_21_2);
        dataContainer.replace(StructuredDataKey.FIRE_RESISTANT, StructuredDataKey.DAMAGE_RESISTANT, fireResistant -> new DamageResistant("minecraft:is_fire"));
        dataContainer.replace(StructuredDataKey.LOCK, tag -> {
            final String lock = ((StringTag)tag).getValue();
            final CompoundTag predicateTag = new CompoundTag();
            final CompoundTag itemComponentsTag = new CompoundTag();
            predicateTag.put("components", itemComponentsTag);
            itemComponentsTag.putString("custom_name", ComponentUtil.plainToJson(lock).toString());
            return predicateTag;
        });
        dataContainer.replace(StructuredDataKey.TRIM1_20_5, StructuredDataKey.TRIM1_21_2, trim -> {
            if (trim.material().isDirect()) {
                trim.material().value().overrideArmorMaterials().clear();
            }
            return trim;
        });
    }
    
    public static void downgradeItemData(final Item item) {
        final StructuredDataContainer dataContainer = item.dataContainer();
        dataContainer.replace(StructuredDataKey.LOCK, StructuredDataKey.LOCK, lock -> {
            final CompoundTag predicateTag = (CompoundTag)lock;
            final CompoundTag itemComponentsTag = predicateTag.getCompoundTag("components");
            if (itemComponentsTag != null) {
                final StringTag customName = TagUtil.getNamespacedStringTag(itemComponentsTag, "custom_name");
                return new StringTag(SerializerVersion.V1_20_5.toComponent(customName.getValue()).asUnformattedString());
            }
            else {
                return null;
            }
        });
        dataContainer.replace(StructuredDataKey.INSTRUMENT1_21_2, StructuredDataKey.INSTRUMENT1_20_5, instrument -> {
            if (instrument.hasId()) {
                return Holder.of(instrument.id());
            }
            else {
                final Instrument1_21_2 value = instrument.value();
                return (Holder<Object>)Holder.of(new Instrument1_20_5(value.soundEvent(), (int)(value.useDuration() * 20.0f), value.range()));
            }
        });
        dataContainer.replace(StructuredDataKey.FOOD1_21_2, StructuredDataKey.FOOD1_21, food -> {
            final Consumable1_21_2 consumableData = dataContainer.get(StructuredDataKey.CONSUMABLE1_21_2);
            final Item useRemainderData = dataContainer.get(StructuredDataKey.USE_REMAINDER1_21_2);
            final float eatSeconds = (consumableData != null) ? consumableData.consumeSeconds() : 1.6f;
            final ArrayList<FoodProperties1_20_5.FoodEffect> foodEffects = new ArrayList<FoodProperties1_20_5.FoodEffect>();
            if (consumableData != null) {
                consumableData.consumeEffects();
                final Consumable1_21_2.ConsumeEffect[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final Consumable1_21_2.ConsumeEffect consumeEffect = array[i];
                    final Object patt33257$temp = consumeEffect.value();
                    if (patt33257$temp instanceof final Consumable1_21_2.ApplyStatusEffects applyStatusEffects) {
                        applyStatusEffects.effects();
                        final PotionEffect[] array2;
                        int j = 0;
                        for (int length2 = array2.length; j < length2; ++j) {
                            final PotionEffect effect = array2[j];
                            foodEffects.add(new FoodProperties1_20_5.FoodEffect(effect, applyStatusEffects.probability()));
                        }
                    }
                }
            }
            return new FoodProperties1_20_5(food.nutrition(), food.saturationModifier(), food.canAlwaysEat(), eatSeconds, useRemainderData, foodEffects.toArray(new FoodProperties1_20_5.FoodEffect[0]));
        });
        dataContainer.replace(StructuredDataKey.TRIM1_21_2, StructuredDataKey.TRIM1_20_5, trim -> {
            if (trim.material().isDirect()) {
                trim.material().value().overrideArmorMaterials().clear();
            }
            return trim;
        });
        dataContainer.replaceKey(StructuredDataKey.CONTAINER1_21_2, StructuredDataKey.CONTAINER1_21);
        dataContainer.replaceKey(StructuredDataKey.CHARGED_PROJECTILES1_21_2, StructuredDataKey.CHARGED_PROJECTILES1_21);
        dataContainer.replaceKey(StructuredDataKey.BUNDLE_CONTENTS1_21_2, StructuredDataKey.BUNDLE_CONTENTS1_21);
        dataContainer.replaceKey(StructuredDataKey.POTION_CONTENTS1_21_2, StructuredDataKey.POTION_CONTENTS1_20_5);
        dataContainer.replace(StructuredDataKey.DAMAGE_RESISTANT, StructuredDataKey.FIRE_RESISTANT, damageResistant -> {
            if (Key.stripMinecraftNamespace(damageResistant.typesTagKey()).equals("is_fire")) {
                return Unit.INSTANCE;
            }
            else {
                return null;
            }
        });
        dataContainer.remove(StructuredDataKey.REPAIRABLE);
        dataContainer.remove(StructuredDataKey.ENCHANTABLE);
        dataContainer.remove(StructuredDataKey.CONSUMABLE1_21_2);
        dataContainer.remove(StructuredDataKey.USE_REMAINDER1_21_2);
        dataContainer.remove(StructuredDataKey.USE_COOLDOWN);
        dataContainer.remove(StructuredDataKey.ITEM_MODEL);
        dataContainer.remove(StructuredDataKey.EQUIPPABLE);
        dataContainer.remove(StructuredDataKey.GLIDER);
        dataContainer.remove(StructuredDataKey.TOOLTIP_STYLE);
        dataContainer.remove(StructuredDataKey.DEATH_PROTECTION);
    }
}
