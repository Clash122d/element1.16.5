// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.Via;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ServerboundPackets1_14;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.Protocol1_13_2To1_14;

public class PlayerPacketRewriter1_14
{
    public static void register(final Protocol1_13_2To1_14 protocol) {
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.OPEN_SIGN_EDITOR, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8, Types.BLOCK_POSITION1_14);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)protocol).registerServerbound(ServerboundPackets1_14.BLOCK_ENTITY_TAG_QUERY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_8);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)protocol).registerServerbound(ServerboundPackets1_14.EDIT_BOOK, wrapper -> {
            final Item item = wrapper.passthrough(Types.ITEM1_13_2);
            protocol.getItemRewriter().handleItemToServer(wrapper.user(), item);
            if (item == null) {
                return;
            }
            else {
                final CompoundTag tag = item.tag();
                if (tag == null) {
                    return;
                }
                else {
                    final ListTag<StringTag> pages = tag.getListTag("pages", StringTag.class);
                    if (pages == null) {
                        final ListTag<StringTag> pages2 = new ListTag<StringTag>(StringTag.class);
                        pages2.add(new StringTag());
                        tag.put("pages", pages2);
                        return;
                    }
                    else {
                        if (Via.getConfig().isTruncate1_14Books() && pages.size() > 50) {
                            pages.setValue(pages.getValue().subList(0, 50));
                        }
                        return;
                    }
                }
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)protocol).registerServerbound(ServerboundPackets1_14.PLAYER_ACTION, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_8);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)protocol).registerServerbound(ServerboundPackets1_14.RECIPE_BOOK_UPDATE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int type = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (type == 0) {
                        wrapper.passthrough(Types.STRING);
                    }
                    else if (type == 1) {
                        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                        wrapper.read((Type<Object>)Types.BOOLEAN);
                        wrapper.read((Type<Object>)Types.BOOLEAN);
                        wrapper.read((Type<Object>)Types.BOOLEAN);
                        wrapper.read((Type<Object>)Types.BOOLEAN);
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)protocol).registerServerbound(ServerboundPackets1_14.SET_COMMAND_BLOCK, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_8);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)protocol).registerServerbound(ServerboundPackets1_14.SET_STRUCTURE_BLOCK, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_8);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)protocol).registerServerbound(ServerboundPackets1_14.SIGN_UPDATE, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_8);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)protocol).registerServerbound(ServerboundPackets1_14.USE_ITEM_ON, wrapper -> {
            final int hand = wrapper.read((Type<Integer>)Types.VAR_INT);
            final BlockPosition position = wrapper.read(Types.BLOCK_POSITION1_14);
            final int face = wrapper.read((Type<Integer>)Types.VAR_INT);
            final float x = wrapper.read((Type<Float>)Types.FLOAT);
            final float y = wrapper.read((Type<Float>)Types.FLOAT);
            final float z = wrapper.read((Type<Float>)Types.FLOAT);
            wrapper.read((Type<Object>)Types.BOOLEAN);
            wrapper.write(Types.BLOCK_POSITION1_8, position);
            wrapper.write(Types.VAR_INT, face);
            wrapper.write(Types.VAR_INT, hand);
            wrapper.write(Types.FLOAT, x);
            wrapper.write(Types.FLOAT, y);
            wrapper.write(Types.FLOAT, z);
        });
    }
}
