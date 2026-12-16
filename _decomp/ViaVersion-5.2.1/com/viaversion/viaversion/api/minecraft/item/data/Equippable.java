// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.Holder;

record Equippable(int equipmentSlot, Holder<SoundEvent> soundEvent, String model, String cameraOverlay, HolderSet allowedEntities, boolean dispensable, boolean swappable, boolean damageOnHurt) {
    public static final Type<Equippable> TYPE;
    
    public Equippable rewrite(final Int2IntFunction soundIdRewriter) {
        final Holder<SoundEvent> soundEvent = this.soundEvent.updateId(soundIdRewriter);
        return (soundEvent == this.soundEvent) ? this : new Equippable(this.equipmentSlot, soundEvent, this.model, this.cameraOverlay, this.allowedEntities, this.dispensable, this.swappable, this.damageOnHurt);
    }
    
    static {
        TYPE = new Type<Equippable>() {
            @Override
            public Equippable read(final ByteBuf buffer) {
                final int equipmentSlot = Types.VAR_INT.readPrimitive(buffer);
                final Holder<SoundEvent> soundEvent = Types.SOUND_EVENT.read(buffer);
                final String model = Types.OPTIONAL_STRING.read(buffer);
                final String cameraOverlay = Types.OPTIONAL_STRING.read(buffer);
                final HolderSet allowedEntities = Types.OPTIONAL_HOLDER_SET.read(buffer);
                final boolean dispensable = buffer.readBoolean();
                final boolean swappable = buffer.readBoolean();
                final boolean damageOnHurt = buffer.readBoolean();
                return new Equippable(equipmentSlot, soundEvent, model, cameraOverlay, allowedEntities, dispensable, swappable, damageOnHurt);
            }
            
            @Override
            public void write(final ByteBuf buffer, final Equippable value) {
                Types.VAR_INT.writePrimitive(buffer, value.equipmentSlot());
                Types.SOUND_EVENT.write(buffer, value.soundEvent());
                Types.OPTIONAL_STRING.write(buffer, value.model());
                Types.OPTIONAL_STRING.write(buffer, value.cameraOverlay());
                Types.OPTIONAL_HOLDER_SET.write(buffer, value.allowedEntities());
                buffer.writeBoolean(value.dispensable());
                buffer.writeBoolean(value.swappable());
                buffer.writeBoolean(value.damageOnHurt());
            }
        };
    }
}
