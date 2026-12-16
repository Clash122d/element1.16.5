// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class StatisticsRewriter<C extends ClientboundPacketType>
{
    private static final int CUSTOM_STATS_CATEGORY = 8;
    private final Protocol<C, ?, ?, ?> protocol;
    
    public StatisticsRewriter(final Protocol<C, ?, ?, ?> protocol) {
        this.protocol = protocol;
    }
    
    public void register(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            int newSize;
            final int size = newSize = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            for (int i = 0; i < size; ++i) {
                final int categoryId = wrapper.read((Type<Integer>)Types.VAR_INT);
                int statisticId = wrapper.read((Type<Integer>)Types.VAR_INT);
                final int value = wrapper.read((Type<Integer>)Types.VAR_INT);
                if (categoryId == 8 && this.protocol.getMappingData().getStatisticsMappings() != null) {
                    statisticId = this.protocol.getMappingData().getStatisticsMappings().getNewId(statisticId);
                    if (statisticId == -1) {
                        --newSize;
                        continue;
                    }
                }
                else {
                    final RegistryType type = this.getRegistryTypeForStatistic(categoryId);
                    final IdRewriteFunction statisticsRewriter;
                    if (type != null && (statisticsRewriter = this.getRewriter(type)) != null) {
                        statisticId = statisticsRewriter.rewrite(statisticId);
                    }
                }
                wrapper.write(Types.VAR_INT, categoryId);
                wrapper.write(Types.VAR_INT, statisticId);
                wrapper.write(Types.VAR_INT, value);
            }
            if (newSize != size) {
                wrapper.set(Types.VAR_INT, 0, newSize);
            }
        });
    }
    
    protected IdRewriteFunction getRewriter(final RegistryType type) {
        return switch (type) {
            case BLOCK -> (this.protocol.getMappingData().getBlockMappings() != null) ? (id -> this.protocol.getMappingData().getNewBlockId(id)) : null;
            case ITEM -> (this.protocol.getMappingData().getItemMappings() != null) ? (id -> this.protocol.getMappingData().getNewItemId(id)) : null;
            case ENTITY -> (this.protocol.getEntityRewriter() != null) ? (id -> this.protocol.getEntityRewriter().newEntityId(id)) : null;
            default -> throw new IllegalArgumentException("Unknown registry type in statistics packet: " + type);
        };
    }
    
    public RegistryType getRegistryTypeForStatistic(final int statisticsId) {
        return switch (statisticsId) {
            case 0 -> RegistryType.BLOCK;
            case 1,  2,  3,  4,  5 -> RegistryType.ITEM;
            case 6,  7 -> RegistryType.ENTITY;
            default -> null;
        };
    }
}
