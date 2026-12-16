// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.plain;

import net.kyori.adventure.util.Buildable;
import net.kyori.adventure.text.Component;
import java.util.Objects;
import net.kyori.adventure.text.flattener.ComponentFlattener;

final class PlainComponentSerializerImpl
{
    static final class BuilderImpl implements PlainComponentSerializer.Builder
    {
        private ComponentFlattener flattener;
        
        BuilderImpl() {
            this.flattener = ((Buildable<R, ComponentFlattener.Builder>)ComponentFlattener.basic()).toBuilder().unknownMapper(comp -> {
                new UnsupportedOperationException("Don't know how to turn " + comp.getClass().getSimpleName() + " into a string");
                throw;
            }).build();
        }
        
        BuilderImpl(final ComponentFlattener flattener) {
            this.flattener = flattener;
        }
        
        @Override
        public PlainComponentSerializer.Builder flattener(final ComponentFlattener flattener) {
            this.flattener = Objects.requireNonNull(flattener, "flattener");
            return this;
        }
        
        @Override
        public PlainComponentSerializer build() {
            return new PlainComponentSerializer(this.flattener);
        }
    }
}
