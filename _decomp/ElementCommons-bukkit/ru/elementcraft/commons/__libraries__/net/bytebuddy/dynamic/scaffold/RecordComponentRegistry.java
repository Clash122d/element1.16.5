// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.Transformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.RecordComponentAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;

public interface RecordComponentRegistry
{
    RecordComponentRegistry prepend(final LatentMatcher<? super RecordComponentDescription> p0, final RecordComponentAttributeAppender.Factory p1, final Transformer<RecordComponentDescription> p2);
    
    Compiled compile(final TypeDescription p0);
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Default implements RecordComponentRegistry
    {
        private final List<Entry> entries;
        
        public Default() {
            this(Collections.emptyList());
        }
        
        private Default(final List<Entry> entries) {
            this.entries = entries;
        }
        
        public RecordComponentRegistry prepend(final LatentMatcher<? super RecordComponentDescription> matcher, final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory, final Transformer<RecordComponentDescription> transformer) {
            final List<Entry> entries = new ArrayList<Entry>(this.entries.size() + 1);
            entries.add(new Entry(matcher, recordComponentAttributeAppenderFactory, transformer));
            entries.addAll(this.entries);
            return new Default(entries);
        }
        
        public RecordComponentRegistry.Compiled compile(final TypeDescription instrumentedType) {
            final List<Compiled.Entry> entries = new ArrayList<Compiled.Entry>(this.entries.size());
            final Map<RecordComponentAttributeAppender.Factory, RecordComponentAttributeAppender> recordComponentAttributeAppenders = new HashMap<RecordComponentAttributeAppender.Factory, RecordComponentAttributeAppender>();
            for (final Entry entry : this.entries) {
                RecordComponentAttributeAppender recordComponentAttributeAppender = recordComponentAttributeAppenders.get(entry.getRecordComponentAttributeAppender());
                if (recordComponentAttributeAppender == null) {
                    recordComponentAttributeAppender = entry.getRecordComponentAttributeAppender().make(instrumentedType);
                    recordComponentAttributeAppenders.put(entry.getRecordComponentAttributeAppender(), recordComponentAttributeAppender);
                }
                entries.add(new Compiled.Entry(entry.resolve(instrumentedType), recordComponentAttributeAppender, entry.getTransformer()));
            }
            return new Compiled(instrumentedType, entries);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.entries.equals(((Default)o).entries));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.entries.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Entry implements LatentMatcher<RecordComponentDescription>
        {
            private final LatentMatcher<? super RecordComponentDescription> matcher;
            private final RecordComponentAttributeAppender.Factory recordComponentAttributeAppender;
            private final Transformer<RecordComponentDescription> transformer;
            
            protected Entry(final LatentMatcher<? super RecordComponentDescription> matcher, final RecordComponentAttributeAppender.Factory recordComponentAttributeAppender, final Transformer<RecordComponentDescription> transformer) {
                this.matcher = matcher;
                this.recordComponentAttributeAppender = recordComponentAttributeAppender;
                this.transformer = transformer;
            }
            
            protected RecordComponentAttributeAppender.Factory getRecordComponentAttributeAppender() {
                return this.recordComponentAttributeAppender;
            }
            
            protected Transformer<RecordComponentDescription> getTransformer() {
                return this.transformer;
            }
            
            public ElementMatcher<? super RecordComponentDescription> resolve(final TypeDescription typeDescription) {
                return this.matcher.resolve(typeDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Entry)o).matcher) && this.recordComponentAttributeAppender.equals(((Entry)o).recordComponentAttributeAppender) && this.transformer.equals(((Entry)o).transformer));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.recordComponentAttributeAppender.hashCode()) * 31 + this.transformer.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Compiled implements RecordComponentRegistry.Compiled
        {
            private final TypeDescription instrumentedType;
            private final List<Entry> entries;
            
            protected Compiled(final TypeDescription instrumentedType, final List<Entry> entries) {
                this.instrumentedType = instrumentedType;
                this.entries = entries;
            }
            
            public TypeWriter.RecordComponentPool.Record target(final RecordComponentDescription recordComponentDescription) {
                for (final Entry entry : this.entries) {
                    if (entry.matches(recordComponentDescription)) {
                        return entry.bind(this.instrumentedType, recordComponentDescription);
                    }
                }
                return new TypeWriter.RecordComponentPool.Record.ForImplicitRecordComponent(recordComponentDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Compiled)o).instrumentedType) && this.entries.equals(((Compiled)o).entries));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.entries.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Entry implements ElementMatcher<RecordComponentDescription>
            {
                private final ElementMatcher<? super RecordComponentDescription> matcher;
                private final RecordComponentAttributeAppender recordComponentAttributeAppender;
                private final Transformer<RecordComponentDescription> transformer;
                
                protected Entry(final ElementMatcher<? super RecordComponentDescription> matcher, final RecordComponentAttributeAppender recordComponentAttributeAppender, final Transformer<RecordComponentDescription> transformer) {
                    this.matcher = matcher;
                    this.recordComponentAttributeAppender = recordComponentAttributeAppender;
                    this.transformer = transformer;
                }
                
                protected TypeWriter.RecordComponentPool.Record bind(final TypeDescription instrumentedType, final RecordComponentDescription recordComponentDescription) {
                    return new TypeWriter.RecordComponentPool.Record.ForExplicitRecordComponent(this.recordComponentAttributeAppender, this.transformer.transform(instrumentedType, recordComponentDescription));
                }
                
                public boolean matches(@MaybeNull final RecordComponentDescription target) {
                    return this.matcher.matches(target);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Entry)o).matcher) && this.recordComponentAttributeAppender.equals(((Entry)o).recordComponentAttributeAppender) && this.transformer.equals(((Entry)o).transformer));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.recordComponentAttributeAppender.hashCode()) * 31 + this.transformer.hashCode();
                }
            }
        }
    }
    
    public interface Compiled extends TypeWriter.RecordComponentPool
    {
        public enum NoOp implements Compiled
        {
            INSTANCE;
            
            public Record target(final RecordComponentDescription recordComponentDescription) {
                return new Record.ForImplicitRecordComponent(recordComponentDescription);
            }
        }
    }
}
