// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import com.viaversion.viaversion.api.type.Type;
import java.util.ArrayList;
import java.util.List;
import com.viaversion.viaversion.util.IdHolder;

public final class Particle implements IdHolder
{
    private final List<ParticleData<?>> arguments;
    private int id;
    
    public Particle(final int id) {
        this.arguments = new ArrayList<ParticleData<?>>(4);
        this.id = id;
    }
    
    @Override
    public int id() {
        return this.id;
    }
    
    public void setId(final int id) {
        this.id = id;
    }
    
    public <T> ParticleData<T> getArgument(final int index) {
        return (ParticleData)this.arguments.get(index);
    }
    
    public <T> ParticleData<T> removeArgument(final int index) {
        return (ParticleData)this.arguments.remove(index);
    }
    
    public List<ParticleData<?>> getArguments() {
        return this.arguments;
    }
    
    public <T> void add(final Type<T> type, final T value) {
        this.arguments.add(new ParticleData<Object>((Type<Object>)type, value));
    }
    
    public <T> void add(final int index, final Type<T> type, final T value) {
        this.arguments.add(index, new ParticleData<Object>((Type<Object>)type, value));
    }
    
    public <T> void set(final int index, final Type<T> type, final T value) {
        this.arguments.set(index, new ParticleData<Object>((Type<Object>)type, value));
    }
    
    public Particle copy() {
        final Particle particle = new Particle(this.id);
        for (final ParticleData<?> argument : this.arguments) {
            particle.arguments.add(argument.copy());
        }
        return particle;
    }
    
    @Override
    public String toString() {
        return "Particle{arguments=" + this.arguments + ", id=" + this.id;
    }
    
    public static final class ParticleData<T>
    {
        private final Type<T> type;
        private T value;
        
        public ParticleData(final Type<T> type, final T value) {
            this.type = type;
            this.value = value;
        }
        
        public Type<T> getType() {
            return this.type;
        }
        
        public T getValue() {
            return this.value;
        }
        
        public void setValue(final T value) {
            this.value = value;
        }
        
        public void write(final ByteBuf buf) {
            this.type.write(buf, this.value);
        }
        
        public void write(final PacketWrapper wrapper) {
            wrapper.write(this.type, this.value);
        }
        
        public ParticleData<T> copy() {
            final T value = this.value;
            if (value instanceof final Item item) {
                return new ParticleData<T>(this.type, (T)item.copy());
            }
            return new ParticleData<T>(this.type, this.value);
        }
        
        @Override
        public String toString() {
            return "ParticleData{type=" + this.type + ", value=" + this.value;
        }
    }
}
