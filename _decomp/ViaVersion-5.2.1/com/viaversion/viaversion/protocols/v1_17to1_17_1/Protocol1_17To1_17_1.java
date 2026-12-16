// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_17to1_17_1;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.StringType;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ServerboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_17to1_17_1.packet.ClientboundPackets1_17_1;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ClientboundPackets1_17;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_17To1_17_1 extends AbstractProtocol<ClientboundPackets1_17, ClientboundPackets1_17_1, ServerboundPackets1_17, ServerboundPackets1_17>
{
    private static final StringType PAGE_STRING_TYPE;
    private static final StringType TITLE_STRING_TYPE;
    
    public Protocol1_17To1_17_1() {
        super(ClientboundPackets1_17.class, ClientboundPackets1_17_1.class, ServerboundPackets1_17.class, ServerboundPackets1_17.class);
    }
    
    @Override
    protected void registerPackets() {
        ((Protocol<ClientboundPackets1_17, ClientboundPackets1_17_1, SM, SU>)this).registerClientbound(ClientboundPackets1_17.REMOVE_ENTITY, ClientboundPackets1_17_1.REMOVE_ENTITIES, wrapper -> {
            final int entityId = wrapper.read((Type<Integer>)Types.VAR_INT);
            wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, new int[] { entityId });
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_17, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_17.CONTAINER_SET_SLOT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.create(Types.VAR_INT, 0);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_17, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_17.CONTAINER_SET_CONTENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.create(Types.VAR_INT, 0);
                this.handler(wrapper -> {
                    wrapper.write(Types.ITEM1_13_2_ARRAY, (Item[])(Object)wrapper.read((Type<T>)Types.ITEM1_13_2_SHORT_ARRAY));
                    wrapper.write(Types.ITEM1_13_2, null);
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_17>)this).registerServerbound(ServerboundPackets1_17.CONTAINER_CLICK, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.read(Types.VAR_INT);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_17>)this).registerServerbound(ServerboundPackets1_17.EDIT_BOOK, wrapper -> {
            final CompoundTag tag = new CompoundTag();
            final Item item = new DataItem(942, (byte)1, tag);
            wrapper.write(Types.ITEM1_13_2, item);
            final int slot = wrapper.read((Type<Integer>)Types.VAR_INT);
            final int pages = wrapper.read((Type<Integer>)Types.VAR_INT);
            final ListTag pagesTag = new ListTag<StringTag>((Class<T>)StringTag.class);
            for (int i = 0; i < pages; ++i) {
                final String page = wrapper.read((Type<String>)Protocol1_17To1_17_1.PAGE_STRING_TYPE);
                if (i < 200) {
                    pagesTag.add(new StringTag(page));
                }
            }
            if (pagesTag.isEmpty()) {
                pagesTag.add(new StringTag(""));
            }
            tag.put("pages", pagesTag);
            if (wrapper.read((Type<Boolean>)Types.BOOLEAN)) {
                final String title = wrapper.read((Type<String>)Protocol1_17To1_17_1.TITLE_STRING_TYPE);
                tag.put("title", new StringTag(title));
                tag.put("author", new StringTag(wrapper.user().getProtocolInfo().getUsername()));
                wrapper.write(Types.BOOLEAN, true);
            }
            else {
                wrapper.write(Types.BOOLEAN, false);
            }
            wrapper.write(Types.VAR_INT, slot);
        });
    }
    
    static {
        PAGE_STRING_TYPE = new StringType(8192);
        TITLE_STRING_TYPE = new StringType(128);
    }
}
