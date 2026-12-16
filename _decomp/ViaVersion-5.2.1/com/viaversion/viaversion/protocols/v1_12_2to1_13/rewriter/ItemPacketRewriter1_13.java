// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.MappingData1_13;
import java.util.Iterator;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.SpawnEggMappings1_13;
import com.google.common.primitives.Ints;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.BlockIdData;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.util.IdAndData;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.List;
import com.google.common.base.Joiner;
import java.util.Locale;
import com.viaversion.viaversion.util.Key;
import java.util.ArrayList;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.SoundSource1_12_2;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_12to1_12_1.packet.ClientboundPackets1_12_1;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_13 extends ItemRewriter<ClientboundPackets1_12_1, ServerboundPackets1_13, Protocol1_12_2To1_13>
{
    public ItemPacketRewriter1_13(final Protocol1_12_2To1_13 protocol) {
        super(protocol, Types.ITEM1_8, Types.ITEM1_8_SHORT_ARRAY, Types.ITEM1_13, Types.ITEM1_13_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.CONTAINER_SET_SLOT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types.ITEM1_8, Types.ITEM1_13);
                this.handler(wrapper -> ItemPacketRewriter1_13.this.handleItemToClient(wrapper.user(), wrapper.get(Types.ITEM1_13, 0)));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.CONTAINER_SET_CONTENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.ITEM1_8_SHORT_ARRAY, Types.ITEM1_13_SHORT_ARRAY);
                this.handler(wrapper -> {
                    final Item[] array;
                    final Item[] items = array = wrapper.get(Types.ITEM1_13_SHORT_ARRAY, 0);
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final Item item = array[i];
                        ItemPacketRewriter1_13.this.handleItemToClient(wrapper.user(), item);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.CONTAINER_SET_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.handler(wrapper -> {
                    final short property = wrapper.get((Type<Short>)Types.SHORT, 0);
                    if (property >= 4 && property <= 6) {
                        wrapper.set(Types.SHORT, 1, (short)((Protocol1_12_2To1_13)ItemPacketRewriter1_13.this.protocol).getMappingData().getEnchantmentMappings().getNewId(wrapper.get((Type<Short>)Types.SHORT, 1)));
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.CUSTOM_PAYLOAD, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handlerSoftFail(wrapper -> {
                    final String channel = wrapper.get(Types.STRING, 0);
                    if (channel.equals("MC|StopSound")) {
                        final String originalSource = wrapper.read(Types.STRING);
                        final String originalSound = wrapper.read(Types.STRING);
                        wrapper.clearPacket();
                        wrapper.setPacketType(ClientboundPackets1_13.STOP_SOUND);
                        byte flags = 0;
                        wrapper.write(Types.BYTE, flags);
                        if (!originalSource.isEmpty()) {
                            flags |= 0x1;
                            Optional<SoundSource1_12_2> finalSource = SoundSource1_12_2.findBySource(originalSource);
                            if (finalSource.isEmpty()) {
                                if (!Via.getConfig().isSuppressConversionWarnings()) {
                                    Protocol1_12_2To1_13.LOGGER.warning("Could not handle unknown sound source " + originalSource + " falling back to default: master");
                                }
                                finalSource = Optional.of(SoundSource1_12_2.MASTER);
                            }
                            wrapper.write(Types.VAR_INT, finalSource.get().getId());
                        }
                        if (!originalSound.isEmpty()) {
                            flags |= 0x2;
                            wrapper.write(Types.STRING, originalSound);
                        }
                        wrapper.set(Types.BYTE, 0, flags);
                    }
                    else {
                        String channel2;
                        if (channel.equals("MC|TrList")) {
                            channel2 = "minecraft:trader_list";
                            ItemPacketRewriter1_13.this.handleTradeList(wrapper);
                        }
                        else {
                            final String old = channel;
                            channel2 = ItemPacketRewriter1_13.getNewPluginChannelId(channel);
                            if (channel2 == null) {
                                if (!Via.getConfig().isSuppressConversionWarnings()) {
                                    ((Protocol1_12_2To1_13)ItemPacketRewriter1_13.this.protocol).getLogger().warning("Ignoring clientbound plugin message with channel: " + old);
                                }
                                wrapper.cancel();
                                return;
                            }
                            else if (channel2.equals("minecraft:register") || channel2.equals("minecraft:unregister")) {
                                final String[] channels = new String(wrapper.read(Types.REMAINING_BYTES), StandardCharsets.UTF_8).split("\u0000");
                                final ArrayList rewrittenChannels = new ArrayList<String>();
                                final String[] array;
                                int i = 0;
                                for (int length = array.length; i < length; ++i) {
                                    final String s = array[i];
                                    final String rewritten = ItemPacketRewriter1_13.getNewPluginChannelId(s);
                                    if (rewritten != null) {
                                        rewrittenChannels.add(rewritten);
                                    }
                                    else if (!Via.getConfig().isSuppressConversionWarnings()) {
                                        ((Protocol1_12_2To1_13)ItemPacketRewriter1_13.this.protocol).getLogger().warning("Ignoring plugin channel in clientbound " + Key.stripMinecraftNamespace(channel2).toUpperCase(Locale.ROOT) + ": " + s);
                                    }
                                }
                                if (!rewrittenChannels.isEmpty()) {
                                    wrapper.write(Types.REMAINING_BYTES, Joiner.on('\0').join((Iterable)rewrittenChannels).getBytes(StandardCharsets.UTF_8));
                                }
                                else {
                                    wrapper.cancel();
                                    return;
                                }
                            }
                        }
                        wrapper.set(Types.STRING, 0, channel2);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.SET_EQUIPPED_ITEM, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.ITEM1_8, Types.ITEM1_13);
                this.handler(wrapper -> ItemPacketRewriter1_13.this.handleItemToClient(wrapper.user(), wrapper.get(Types.ITEM1_13, 0)));
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)this.protocol).registerServerbound(ServerboundPackets1_13.CONTAINER_CLICK, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.ITEM1_13, Types.ITEM1_8);
                this.handler(wrapper -> ItemPacketRewriter1_13.this.handleItemToServer(wrapper.user(), wrapper.get(Types.ITEM1_8, 0)));
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)this.protocol).registerServerbound(ServerboundPackets1_13.CUSTOM_PAYLOAD, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final String old;
                    final String channel = old = wrapper.get(Types.STRING, 0);
                    final String channel2 = ItemPacketRewriter1_13.getOldPluginChannelId(channel);
                    if (channel2 == null) {
                        if (Via.getManager().isDebug()) {
                            ((Protocol1_12_2To1_13)ItemPacketRewriter1_13.this.protocol).getLogger().warning("Ignoring serverbound plugin message with channel: " + old);
                        }
                        wrapper.cancel();
                    }
                    else {
                        if (channel2.equals("REGISTER") || channel2.equals("UNREGISTER")) {
                            final String[] channels = new String(wrapper.read(Types.SERVERBOUND_CUSTOM_PAYLOAD_DATA), StandardCharsets.UTF_8).split("\u0000");
                            final ArrayList<String> rewrittenChannels = new ArrayList<String>();
                            final String[] array;
                            int i = 0;
                            for (int length = array.length; i < length; ++i) {
                                final String s = array[i];
                                final String rewritten = ItemPacketRewriter1_13.getOldPluginChannelId(s);
                                if (rewritten != null) {
                                    rewrittenChannels.add(rewritten);
                                }
                                else if (Via.getManager().isDebug()) {
                                    ((Protocol1_12_2To1_13)ItemPacketRewriter1_13.this.protocol).getLogger().warning("Ignoring plugin channel in serverbound " + channel2 + ": " + s);
                                }
                            }
                            wrapper.write(Types.SERVERBOUND_CUSTOM_PAYLOAD_DATA, Joiner.on('\0').join((Iterable)rewrittenChannels).getBytes(StandardCharsets.UTF_8));
                        }
                        wrapper.set(Types.STRING, 0, channel2);
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)this.protocol).registerServerbound(ServerboundPackets1_13.SET_CREATIVE_MODE_SLOT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.SHORT);
                this.map(Types.ITEM1_13, Types.ITEM1_8);
                this.handler(wrapper -> ItemPacketRewriter1_13.this.handleItemToServer(wrapper.user(), wrapper.get(Types.ITEM1_8, 0)));
            }
        });
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        CompoundTag tag = item.tag();
        final int originalId = item.identifier() << 16 | (item.data() & 0xFFFF);
        int rawId = IdAndData.toRawData(item.identifier(), item.data());
        if (isDamageable(item.identifier())) {
            if (tag == null) {
                item.setTag(tag = new CompoundTag());
            }
            tag.put("Damage", new IntTag(item.data()));
        }
        if (item.identifier() == 358) {
            if (tag == null) {
                item.setTag(tag = new CompoundTag());
            }
            tag.put("map", new IntTag(item.data()));
        }
        if (tag != null) {
            final boolean banner = item.identifier() == 425;
            if (banner || item.identifier() == 442) {
                final CompoundTag blockEntityTag = tag.getCompoundTag("BlockEntityTag");
                if (blockEntityTag != null) {
                    final NumberTag baseTag = blockEntityTag.getNumberTag("Base");
                    if (baseTag != null) {
                        if (banner) {
                            rawId = 6800 + baseTag.asInt();
                        }
                        blockEntityTag.putInt("Base", 15 - baseTag.asInt());
                    }
                    final ListTag<CompoundTag> patternsTag = blockEntityTag.getListTag("Patterns", CompoundTag.class);
                    if (patternsTag != null) {
                        for (final CompoundTag pattern : patternsTag) {
                            final NumberTag colorTag = pattern.getNumberTag("Color");
                            if (colorTag == null) {
                                continue;
                            }
                            pattern.putInt("Color", 15 - colorTag.asInt());
                        }
                    }
                }
            }
            final CompoundTag display = tag.getCompoundTag("display");
            if (display != null) {
                final StringTag name = display.getStringTag("Name");
                if (name != null) {
                    display.putString(this.nbtTagName("Name"), name.getValue());
                    name.setValue(ComponentUtil.legacyToJsonString(name.getValue(), true));
                }
            }
            final ListTag<CompoundTag> ench = tag.getListTag("ench", CompoundTag.class);
            if (ench != null) {
                final ListTag<CompoundTag> enchantments = new ListTag<CompoundTag>(CompoundTag.class);
                for (CompoundTag enchEntry : ench) {
                    final short oldId = enchEntry.getShort("id", (short)0);
                    final CompoundTag enchantmentEntry = new CompoundTag();
                    String newId = (String)Protocol1_12_2To1_13.MAPPINGS.getOldEnchantmentsIds().get((Object)oldId);
                    if (newId == null) {
                        newId = "viaversion:legacy/" + oldId;
                    }
                    enchantmentEntry.putString("id", newId);
                    enchantmentEntry.putShort("lvl", enchEntry.getShort("lvl", (short)0));
                    enchantments.add(enchantmentEntry);
                }
                tag.remove("ench");
                tag.put("Enchantments", enchantments);
            }
            final ListTag<CompoundTag> storedEnch = tag.getListTag("StoredEnchantments", CompoundTag.class);
            if (storedEnch != null) {
                final ListTag<CompoundTag> newStoredEnch = new ListTag<CompoundTag>(CompoundTag.class);
                for (CompoundTag enchEntry2 : storedEnch) {
                    final NumberTag idTag = enchEntry2.getNumberTag("id");
                    if (idTag == null) {
                        continue;
                    }
                    final CompoundTag enchantmentEntry2 = new CompoundTag();
                    final short oldId2 = idTag.asShort();
                    String newId2 = (String)Protocol1_12_2To1_13.MAPPINGS.getOldEnchantmentsIds().get((Object)oldId2);
                    if (newId2 == null) {
                        newId2 = "viaversion:legacy/" + oldId2;
                    }
                    enchantmentEntry2.putString("id", newId2);
                    final NumberTag levelTag = enchEntry2.getNumberTag("lvl");
                    if (levelTag != null) {
                        enchantmentEntry2.putShort("lvl", levelTag.asShort());
                    }
                    newStoredEnch.add(enchantmentEntry2);
                }
                tag.put("StoredEnchantments", newStoredEnch);
            }
            final ListTag<?> canPlaceOnTag = tag.getListTag("CanPlaceOn");
            if (canPlaceOnTag != null) {
                final ListTag<StringTag> newCanPlaceOn = new ListTag<StringTag>(StringTag.class);
                tag.put(this.nbtTagName("CanPlaceOn"), canPlaceOnTag.copy());
                for (final Tag oldTag : canPlaceOnTag) {
                    final Object value = oldTag.getValue();
                    String oldId3 = Key.stripMinecraftNamespace(value.toString());
                    final String numberConverted = BlockIdData.numberIdToString.get(Ints.tryParse(oldId3));
                    if (numberConverted != null) {
                        oldId3 = numberConverted;
                    }
                    final String[] newValues = BlockIdData.blockIdMapping.get(oldId3.toLowerCase(Locale.ROOT));
                    if (newValues != null) {
                        for (final String newValue : newValues) {
                            newCanPlaceOn.add(new StringTag(newValue));
                        }
                    }
                    else {
                        newCanPlaceOn.add(new StringTag(oldId3.toLowerCase(Locale.ROOT)));
                    }
                }
                tag.put("CanPlaceOn", newCanPlaceOn);
            }
            final ListTag<?> canDestroyTag = tag.getListTag("CanDestroy");
            if (canDestroyTag != null) {
                final ListTag<StringTag> newCanDestroy = new ListTag<StringTag>(StringTag.class);
                tag.put(this.nbtTagName("CanDestroy"), canDestroyTag.copy());
                for (final Tag oldTag2 : canDestroyTag) {
                    final Object value2 = oldTag2.getValue();
                    String oldId4 = Key.stripMinecraftNamespace(value2.toString());
                    final String numberConverted2 = BlockIdData.numberIdToString.get(Ints.tryParse(oldId4));
                    if (numberConverted2 != null) {
                        oldId4 = numberConverted2;
                    }
                    final String[] newValues2 = BlockIdData.blockIdMapping.get(oldId4.toLowerCase(Locale.ROOT));
                    if (newValues2 != null) {
                        for (final String newValue2 : newValues2) {
                            newCanDestroy.add(new StringTag(newValue2));
                        }
                    }
                    else {
                        newCanDestroy.add(new StringTag(oldId4.toLowerCase(Locale.ROOT)));
                    }
                }
                tag.put("CanDestroy", newCanDestroy);
            }
            if (item.identifier() == 383) {
                final CompoundTag entityTag = tag.getCompoundTag("EntityTag");
                if (entityTag != null) {
                    final StringTag idTag2 = entityTag.getStringTag("id");
                    if (idTag2 != null) {
                        rawId = SpawnEggMappings1_13.getSpawnEggId(idTag2.getValue());
                        if (rawId == -1) {
                            rawId = 25100288;
                        }
                        else {
                            entityTag.remove("id");
                            if (entityTag.isEmpty()) {
                                tag.remove("EntityTag");
                            }
                        }
                    }
                    else {
                        rawId = 25100288;
                    }
                }
                else {
                    rawId = 25100288;
                }
            }
            if (tag.isEmpty()) {
                item.setTag(tag = null);
            }
        }
        if (Protocol1_12_2To1_13.MAPPINGS.getItemMappings().getNewId(rawId) == -1) {
            if (!isDamageable(item.identifier()) && item.identifier() != 358) {
                if (tag == null) {
                    item.setTag(tag = new CompoundTag());
                }
                tag.put(this.nbtTagName(), new IntTag(originalId));
            }
            if (item.identifier() == 31 && item.data() == 0) {
                rawId = IdAndData.toRawData(32);
            }
            else if (Protocol1_12_2To1_13.MAPPINGS.getItemMappings().getNewId(IdAndData.removeData(rawId)) != -1) {
                rawId = IdAndData.removeData(rawId);
            }
            else {
                if (!Via.getConfig().isSuppressConversionWarnings()) {
                    ((Protocol1_12_2To1_13)this.protocol).getLogger().warning("Failed to get new item for " + item.identifier());
                }
                rawId = 16;
            }
        }
        item.setIdentifier(Protocol1_12_2To1_13.MAPPINGS.getItemMappings().getNewId(rawId));
        item.setData((short)0);
        return item;
    }
    
    public static String getNewPluginChannelId(final String old) {
        return switch (old) {
            case "MC|TrList" -> "minecraft:trader_list";
            case "MC|Brand" -> "minecraft:brand";
            case "MC|BOpen" -> "minecraft:book_open";
            case "MC|DebugPath" -> "minecraft:debug/paths";
            case "MC|DebugNeighborsUpdate" -> "minecraft:debug/neighbors_update";
            case "REGISTER" -> "minecraft:register";
            case "UNREGISTER" -> "minecraft:unregister";
            case "BungeeCord" -> "bungeecord:main";
            case "bungeecord:main" -> null;
            default -> {
                final String mappedChannel = (String)Protocol1_12_2To1_13.MAPPINGS.getChannelMappings().get((Object)old);
                yield (mappedChannel != null) ? mappedChannel : MappingData1_13.validateNewChannel(old);
            }
        };
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        Integer rawId = null;
        boolean gotRawIdFromTag = false;
        CompoundTag tag = item.tag();
        if (tag != null) {
            final NumberTag viaTag = tag.getNumberTag(this.nbtTagName());
            if (viaTag != null) {
                rawId = viaTag.asInt();
                tag.remove(this.nbtTagName());
                gotRawIdFromTag = true;
            }
        }
        if (rawId == null) {
            final int oldId = Protocol1_12_2To1_13.MAPPINGS.getItemMappings().inverse().getNewId(item.identifier());
            if (oldId != -1) {
                final Optional<String> eggEntityId = SpawnEggMappings1_13.getEntityId(oldId);
                if (eggEntityId.isPresent()) {
                    rawId = 25100288;
                    if (tag == null) {
                        item.setTag(tag = new CompoundTag());
                    }
                    if (!tag.contains("EntityTag")) {
                        final CompoundTag entityTag = new CompoundTag();
                        entityTag.put("id", new StringTag(eggEntityId.get()));
                        tag.put("EntityTag", entityTag);
                    }
                }
                else {
                    rawId = (IdAndData.getId(oldId) << 16 | (oldId & 0xF));
                }
            }
        }
        if (rawId == null) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                ((Protocol1_12_2To1_13)this.protocol).getLogger().warning("Failed to get old item for " + item.identifier());
            }
            rawId = 65536;
        }
        item.setIdentifier((short)(rawId >> 16));
        item.setData((short)(rawId & 0xFFFF));
        if (tag != null) {
            if (isDamageable(item.identifier())) {
                final NumberTag damageTag = tag.getNumberTag("Damage");
                if (damageTag != null) {
                    if (!gotRawIdFromTag) {
                        item.setData(damageTag.asShort());
                    }
                    tag.remove("Damage");
                }
            }
            if (item.identifier() == 358) {
                final NumberTag mapTag = tag.getNumberTag("map");
                if (mapTag != null) {
                    if (!gotRawIdFromTag) {
                        item.setData(mapTag.asShort());
                    }
                    tag.remove("map");
                }
            }
            if (item.identifier() == 442 || item.identifier() == 425) {
                final CompoundTag blockEntityTag = tag.getCompoundTag("BlockEntityTag");
                if (blockEntityTag != null) {
                    final NumberTag baseTag = blockEntityTag.getNumberTag("Base");
                    if (baseTag != null) {
                        blockEntityTag.putInt("Base", 15 - baseTag.asInt());
                    }
                    final ListTag<CompoundTag> patternsTag = blockEntityTag.getListTag("Patterns", CompoundTag.class);
                    if (patternsTag != null) {
                        for (final CompoundTag pattern : patternsTag) {
                            final NumberTag colorTag = pattern.getNumberTag("Color");
                            pattern.putInt("Color", 15 - colorTag.asInt());
                        }
                    }
                }
            }
            final CompoundTag display = tag.getCompoundTag("display");
            if (display != null) {
                final StringTag name = display.getStringTag("Name");
                if (name != null) {
                    final Tag via = display.remove(this.nbtTagName("Name"));
                    name.setValue((via instanceof StringTag) ? ((String)via.getValue()) : ComponentUtil.jsonToLegacy(name.getValue()));
                }
            }
            final ListTag<CompoundTag> enchantments = tag.getListTag("Enchantments", CompoundTag.class);
            if (enchantments != null) {
                final ListTag<CompoundTag> ench = new ListTag<CompoundTag>(CompoundTag.class);
                for (final CompoundTag enchantmentEntry : enchantments) {
                    final StringTag idTag = enchantmentEntry.getStringTag("id");
                    if (idTag == null) {
                        continue;
                    }
                    final CompoundTag enchEntry = new CompoundTag();
                    final String newId = idTag.getValue();
                    Short oldId2 = (Short)Protocol1_12_2To1_13.MAPPINGS.getOldEnchantmentsIds().inverse().get((Object)newId);
                    if (oldId2 == null && newId.startsWith("viaversion:legacy/")) {
                        oldId2 = Short.valueOf(newId.substring(18));
                    }
                    if (oldId2 == null) {
                        continue;
                    }
                    enchEntry.putShort("id", oldId2);
                    enchEntry.putShort("lvl", enchantmentEntry.getShort("lvl", (short)0));
                    ench.add(enchEntry);
                }
                tag.remove("Enchantments");
                tag.put("ench", ench);
            }
            final ListTag<CompoundTag> storedEnch = tag.getListTag("StoredEnchantments", CompoundTag.class);
            if (storedEnch != null) {
                final ListTag<CompoundTag> newStoredEnch = new ListTag<CompoundTag>(CompoundTag.class);
                for (final CompoundTag enchantmentEntry2 : storedEnch) {
                    final StringTag idTag2 = enchantmentEntry2.getStringTag("id");
                    if (idTag2 == null) {
                        continue;
                    }
                    final CompoundTag enchEntry2 = new CompoundTag();
                    final String newId2 = idTag2.getValue();
                    Short oldId3 = (Short)Protocol1_12_2To1_13.MAPPINGS.getOldEnchantmentsIds().inverse().get((Object)newId2);
                    if (oldId3 == null && newId2.startsWith("viaversion:legacy/")) {
                        oldId3 = Short.valueOf(newId2.substring(18));
                    }
                    if (oldId3 == null) {
                        continue;
                    }
                    enchEntry2.putShort("id", oldId3);
                    final NumberTag levelTag = enchantmentEntry2.getNumberTag("lvl");
                    if (levelTag != null) {
                        enchEntry2.putShort("lvl", levelTag.asShort());
                    }
                    newStoredEnch.add(enchEntry2);
                }
                tag.put("StoredEnchantments", newStoredEnch);
            }
            if (tag.getListTag(this.nbtTagName("CanPlaceOn")) != null) {
                tag.put("CanPlaceOn", tag.remove(this.nbtTagName("CanPlaceOn")));
            }
            else if (tag.getListTag("CanPlaceOn") != null) {
                final ListTag<?> old = tag.getListTag("CanPlaceOn");
                final ListTag<StringTag> newCanPlaceOn = new ListTag<StringTag>(StringTag.class);
                for (final Tag oldTag : old) {
                    final Object value = oldTag.getValue();
                    final String[] newValues = BlockIdData.fallbackReverseMapping.get((value instanceof String) ? Key.stripMinecraftNamespace((String)value) : null);
                    if (newValues != null) {
                        for (final String newValue : newValues) {
                            newCanPlaceOn.add(new StringTag(newValue));
                        }
                    }
                    else {
                        newCanPlaceOn.add(new StringTag(value.toString()));
                    }
                }
                tag.put("CanPlaceOn", newCanPlaceOn);
            }
            if (tag.getListTag(this.nbtTagName("CanDestroy")) != null) {
                tag.put("CanDestroy", tag.remove(this.nbtTagName("CanDestroy")));
            }
            else if (tag.getListTag("CanDestroy") != null) {
                final ListTag<?> old = tag.getListTag("CanDestroy");
                final ListTag<StringTag> newCanDestroy = new ListTag<StringTag>(StringTag.class);
                for (final Tag oldTag : old) {
                    final Object value = oldTag.getValue();
                    final String[] newValues = BlockIdData.fallbackReverseMapping.get((value instanceof String) ? Key.stripMinecraftNamespace((String)value) : null);
                    if (newValues != null) {
                        for (final String newValue : newValues) {
                            newCanDestroy.add(new StringTag(newValue));
                        }
                    }
                    else {
                        newCanDestroy.add(new StringTag(oldTag.getValue().toString()));
                    }
                }
                tag.put("CanDestroy", newCanDestroy);
            }
        }
        return item;
    }
    
    public static String getOldPluginChannelId(String newId) {
        newId = MappingData1_13.validateNewChannel(newId);
        if (newId == null) {
            return null;
        }
        final String s = newId;
        return switch (s) {
            case "minecraft:trader_list" -> "MC|TrList";
            case "minecraft:book_open" -> "MC|BOpen";
            case "minecraft:debug/paths" -> "MC|DebugPath";
            case "minecraft:debug/neighbors_update" -> "MC|DebugNeighborsUpdate";
            case "minecraft:register" -> "REGISTER";
            case "minecraft:unregister" -> "UNREGISTER";
            case "minecraft:brand" -> "MC|Brand";
            case "bungeecord:main" -> "BungeeCord";
            default -> {
                final String mappedChannel = (String)Protocol1_12_2To1_13.MAPPINGS.getChannelMappings().inverse().get((Object)newId);
                yield (mappedChannel != null) ? mappedChannel : ((newId.length() > 20) ? newId.substring(0, 20) : newId);
            }
        };
    }
    
    public static boolean isDamageable(final int id) {
        return (id >= 256 && id <= 259) || id == 261 || (id >= 267 && id <= 279) || (id >= 283 && id <= 286) || (id >= 290 && id <= 294) || (id >= 298 && id <= 317) || id == 346 || id == 359 || id == 398 || id == 442 || id == 443;
    }
}
