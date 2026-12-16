// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class SoundRewriter<C extends ClientboundPacketType>
{
    protected final Protocol<C, ?, ?, ?> protocol;
    protected final IdRewriteFunction idRewriter;
    
    public SoundRewriter(final Protocol<C, ?, ?, ?> protocol) {
        this.protocol = protocol;
        this.idRewriter = (id -> protocol.getMappingData().getSoundMappings().getNewId(id));
    }
    
    public SoundRewriter(final Protocol<C, ?, ?, ?> protocol, final IdRewriteFunction idRewriter) {
        this.protocol = protocol;
        this.idRewriter = idRewriter;
    }
    
    public void registerSound(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.getSoundHandler().handle(wrapper);
        });
    }
    
    public void registerSound1_19_3(final C packetType) {
        this.protocol.registerClientbound(packetType, this.soundHolderHandler());
    }
    
    public PacketHandler soundHolderHandler() {
        return wrapper -> {
            Holder<SoundEvent> soundEventHolder = wrapper.read((Type<Holder<SoundEvent>>)Types.SOUND_EVENT);
            if (soundEventHolder.isDirect()) {
                wrapper.write((Type<Object>)Types.SOUND_EVENT, soundEventHolder);
            }
            else {
                final int mappedId = this.idRewriter.rewrite(soundEventHolder.id());
                if (mappedId == -1) {
                    wrapper.cancel();
                }
                else {
                    if (mappedId != soundEventHolder.id()) {
                        soundEventHolder = Holder.of(mappedId);
                    }
                    wrapper.write((Type<Object>)Types.SOUND_EVENT, soundEventHolder);
                }
            }
        };
    }
    
    public PacketHandler getSoundHandler() {
        return wrapper -> {
            final int soundId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
            final int mappedId = this.idRewriter.rewrite(soundId);
            if (mappedId == -1) {
                wrapper.cancel();
            }
            else if (soundId != mappedId) {
                wrapper.set(Types.VAR_INT, 0, mappedId);
            }
        };
    }
}
