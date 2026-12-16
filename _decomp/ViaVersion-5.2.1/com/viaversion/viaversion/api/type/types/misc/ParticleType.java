// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.Iterator;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.Particle;

public class ParticleType extends DynamicType<Particle>
{
    public ParticleType() {
        super(Particle.class);
    }
    
    @Override
    public void write(final ByteBuf buffer, final Particle object) {
        Types.VAR_INT.writePrimitive(buffer, object.id());
        for (final Particle.ParticleData<?> data : object.getArguments()) {
            data.write(buffer);
        }
    }
    
    @Override
    public Particle read(final ByteBuf buffer) {
        final int type = Types.VAR_INT.readPrimitive(buffer);
        final Particle particle = new Particle(type);
        this.readData(buffer, particle);
        return particle;
    }
    
    @Override
    protected FullMappings mappings(final Protocol<?, ?, ?, ?> protocol) {
        return protocol.getMappingData().getParticleMappings();
    }
    
    public static DataReader<Particle> itemHandler(final Type<Item> itemType) {
        return (buf, particle) -> particle.add(itemType, itemType.read(buf));
    }
    
    public static final class Readers
    {
        public static final DataReader<Particle> BLOCK;
        public static final DataReader<Particle> ITEM1_13;
        public static final DataReader<Particle> ITEM1_13_2;
        public static final DataReader<Particle> DUST;
        public static final DataReader<Particle> DUST1_21_2;
        public static final DataReader<Particle> DUST_TRANSITION;
        public static final DataReader<Particle> DUST_TRANSITION1_21_2;
        public static final DataReader<Particle> VIBRATION;
        public static final DataReader<Particle> VIBRATION1_19;
        public static final DataReader<Particle> VIBRATION1_20_3;
        public static final DataReader<Particle> SCULK_CHARGE;
        public static final DataReader<Particle> SHRIEK;
        public static final DataReader<Particle> COLOR;
        public static final DataReader<Particle> TRAIL1_21_2;
        public static final DataReader<Particle> TRAIL1_21_4;
        
        public static DataReader<Particle> item(final Type<Item> item) {
            return (buf, particle) -> particle.add(item, item.read(buf));
        }
        
        static {
            BLOCK = ((buf, particle) -> particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf)));
            ITEM1_13 = ParticleType.itemHandler(Types.ITEM1_13);
            ITEM1_13_2 = ParticleType.itemHandler(Types.ITEM1_13_2);
            DUST = ((buf, particle) -> {
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                return;
            });
            DUST1_21_2 = ((buf, particle) -> {
                particle.add(Types.INT, Types.INT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                return;
            });
            DUST_TRANSITION = ((buf, particle) -> {
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                return;
            });
            DUST_TRANSITION1_21_2 = ((buf, particle) -> {
                particle.add(Types.INT, Types.INT.readPrimitive(buf));
                particle.add(Types.INT, Types.INT.readPrimitive(buf));
                particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                return;
            });
            VIBRATION = ((buf, particle) -> {
                particle.add(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_14.read(buf));
                final String resourceLocation = Types.STRING.read(buf);
                particle.add(Types.STRING, resourceLocation);
                final String resourceLocation2 = Key.stripMinecraftNamespace(resourceLocation);
                if (resourceLocation2.equals("block")) {
                    particle.add(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_14.read(buf));
                }
                else if (resourceLocation2.equals("entity")) {
                    particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf));
                }
                else {
                    Via.getPlatform().getLogger().warning("Unknown vibration path position source type: " + resourceLocation2);
                }
                particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf));
                return;
            });
            VIBRATION1_19 = ((buf, particle) -> {
                final String resourceLocation3 = Types.STRING.read(buf);
                particle.add(Types.STRING, resourceLocation3);
                final String resourceLocation4 = Key.stripMinecraftNamespace(resourceLocation3);
                if (resourceLocation4.equals("block")) {
                    particle.add(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_14.read(buf));
                }
                else if (resourceLocation4.equals("entity")) {
                    particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf));
                    particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                }
                else {
                    Via.getPlatform().getLogger().warning("Unknown vibration path position source type: " + resourceLocation4);
                }
                particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf));
                return;
            });
            VIBRATION1_20_3 = ((buf, particle) -> {
                final int sourceTypeId = Types.VAR_INT.readPrimitive(buf);
                particle.add(Types.VAR_INT, sourceTypeId);
                if (sourceTypeId == 0) {
                    particle.add(Types.BLOCK_POSITION1_14, Types.BLOCK_POSITION1_14.read(buf));
                }
                else if (sourceTypeId == 1) {
                    particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf));
                    particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf));
                }
                else {
                    Via.getPlatform().getLogger().warning("Unknown vibration path position source type: " + sourceTypeId);
                }
                particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf));
                return;
            });
            SCULK_CHARGE = ((buf, particle) -> particle.add(Types.FLOAT, Types.FLOAT.readPrimitive(buf)));
            SHRIEK = ((buf, particle) -> particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf)));
            COLOR = ((buf, particle) -> particle.add(Types.INT, Types.INT.readPrimitive(buf)));
            TRAIL1_21_2 = ((buf, particle) -> {
                particle.add(Types.DOUBLE, Types.DOUBLE.readPrimitive(buf));
                particle.add(Types.DOUBLE, Types.DOUBLE.readPrimitive(buf));
                particle.add(Types.DOUBLE, Types.DOUBLE.readPrimitive(buf));
                particle.add(Types.INT, Types.INT.readPrimitive(buf));
                return;
            });
            TRAIL1_21_4 = ((buf, particle) -> {
                particle.add(Types.DOUBLE, Types.DOUBLE.readPrimitive(buf));
                particle.add(Types.DOUBLE, Types.DOUBLE.readPrimitive(buf));
                particle.add(Types.DOUBLE, Types.DOUBLE.readPrimitive(buf));
                particle.add(Types.INT, Types.INT.readPrimitive(buf));
                particle.add(Types.VAR_INT, Types.VAR_INT.readPrimitive(buf));
            });
        }
    }
}
