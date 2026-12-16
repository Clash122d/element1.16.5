// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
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
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.FieldAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;

public interface FieldRegistry
{
    FieldRegistry prepend(final LatentMatcher<? super FieldDescription> p0, final FieldAttributeAppender.Factory p1, @MaybeNull final Object p2, final Transformer<FieldDescription> p3);
    
    Compiled compile(final TypeDescription p0);
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Default implements FieldRegistry
    {
        private final List<Entry> entries;
        
        public Default() {
            this(Collections.emptyList());
        }
        
        private Default(final List<Entry> entries) {
            this.entries = entries;
        }
        
        public FieldRegistry prepend(final LatentMatcher<? super FieldDescription> matcher, final FieldAttributeAppender.Factory fieldAttributeAppenderFactory, @MaybeNull final Object defaultValue, final Transformer<FieldDescription> transformer) {
            final List<Entry> entries = new ArrayList<Entry>(this.entries.size() + 1);
            entries.add(new Entry(matcher, fieldAttributeAppenderFactory, defaultValue, transformer));
            entries.addAll(this.entries);
            return new Default(entries);
        }
        
        public FieldRegistry.Compiled compile(final TypeDescription instrumentedType) {
            final List<Compiled.Entry> entries = new ArrayList<Compiled.Entry>(this.entries.size());
            final Map<FieldAttributeAppender.Factory, FieldAttributeAppender> fieldAttributeAppenders = new HashMap<FieldAttributeAppender.Factory, FieldAttributeAppender>();
            for (final Entry entry : this.entries) {
                FieldAttributeAppender fieldAttributeAppender = fieldAttributeAppenders.get(entry.getFieldAttributeAppenderFactory());
                if (fieldAttributeAppender == null) {
                    fieldAttributeAppender = entry.getFieldAttributeAppenderFactory().make(instrumentedType);
                    fieldAttributeAppenders.put(entry.getFieldAttributeAppenderFactory(), fieldAttributeAppender);
                }
                entries.add(new Compiled.Entry(entry.resolve(instrumentedType), fieldAttributeAppender, entry.getDefaultValue(), entry.getTransformer()));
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
        protected static class Entry implements LatentMatcher<FieldDescription>
        {
            private final LatentMatcher<? super FieldDescription> matcher;
            private final FieldAttributeAppender.Factory fieldAttributeAppenderFactory;
            @MaybeNull
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            private final Object defaultValue;
            private final Transformer<FieldDescription> transformer;
            
            protected Entry(final LatentMatcher<? super FieldDescription> matcher, final FieldAttributeAppender.Factory fieldAttributeAppenderFactory, @MaybeNull final Object defaultValue, final Transformer<FieldDescription> transformer) {
                this.matcher = matcher;
                this.fieldAttributeAppenderFactory = fieldAttributeAppenderFactory;
                this.defaultValue = defaultValue;
                this.transformer = transformer;
            }
            
            protected FieldAttributeAppender.Factory getFieldAttributeAppenderFactory() {
                return this.fieldAttributeAppenderFactory;
            }
            
            @MaybeNull
            protected Object getDefaultValue() {
                return this.defaultValue;
            }
            
            protected Transformer<FieldDescription> getTransformer() {
                return this.transformer;
            }
            
            public ElementMatcher<? super FieldDescription> resolve(final TypeDescription typeDescription) {
                return this.matcher.resolve(typeDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                if (this == o) {
                    return true;
                }
                if (o == null) {
                    return false;
                }
                if (this.getClass() != o.getClass()) {
                    return false;
                }
                if (!this.matcher.equals(((Entry)o).matcher)) {
                    return false;
                }
                if (!this.fieldAttributeAppenderFactory.equals(((Entry)o).fieldAttributeAppenderFactory)) {
                    return false;
                }
                final Object defaultValue = this.defaultValue;
                final Object defaultValue2 = ((Entry)o).defaultValue;
                final Object o3;
                final Object o2 = o3 = defaultValue;
                if (defaultValue2 != null) {
                    if (o3 != null) {
                        if (!o2.equals(defaultValue2)) {
                            return false;
                        }
                        return this.transformer.equals(((Entry)o).transformer);
                    }
                }
                else if (o3 == null) {
                    return this.transformer.equals(((Entry)o).transformer);
                }
                return false;
            }
            
            @Override
            public int hashCode() {
                final int n = ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.fieldAttributeAppenderFactory.hashCode()) * 31;
                final Object defaultValue = this.defaultValue;
                if (defaultValue != null) {
                    final int n2 = n + defaultValue.hashCode();
                }
                return n * 31 + this.transformer.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Compiled implements FieldRegistry.Compiled
        {
            private final TypeDescription instrumentedType;
            private final List<Entry> entries;
            
            protected Compiled(final TypeDescription instrumentedType, final List<Entry> entries) {
                this.instrumentedType = instrumentedType;
                this.entries = entries;
            }
            
            public TypeWriter.FieldPool.Record target(final FieldDescription fieldDescription) {
                for (final Entry entry : this.entries) {
                    if (entry.matches(fieldDescription)) {
                        return entry.bind(this.instrumentedType, fieldDescription);
                    }
                }
                return new TypeWriter.FieldPool.Record.ForImplicitField(fieldDescription);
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
            protected static class Entry implements ElementMatcher<FieldDescription>
            {
                private final ElementMatcher<? super FieldDescription> matcher;
                private final FieldAttributeAppender fieldAttributeAppender;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final Object defaultValue;
                private final Transformer<FieldDescription> transformer;
                
                protected Entry(final ElementMatcher<? super FieldDescription> matcher, final FieldAttributeAppender fieldAttributeAppender, @MaybeNull final Object defaultValue, final Transformer<FieldDescription> transformer) {
                    this.matcher = matcher;
                    this.fieldAttributeAppender = fieldAttributeAppender;
                    this.defaultValue = defaultValue;
                    this.transformer = transformer;
                }
                
                protected TypeWriter.FieldPool.Record bind(final TypeDescription instrumentedType, final FieldDescription fieldDescription) {
                    return new TypeWriter.FieldPool.Record.ForExplicitField(this.fieldAttributeAppender, this.defaultValue, this.transformer.transform(instrumentedType, fieldDescription));
                }
                
                public boolean matches(@MaybeNull final FieldDescription target) {
                    return this.matcher.matches(target);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (o == null) {
                        return false;
                    }
                    if (this.getClass() != o.getClass()) {
                        return false;
                    }
                    if (!this.matcher.equals(((Entry)o).matcher)) {
                        return false;
                    }
                    if (!this.fieldAttributeAppender.equals(((Entry)o).fieldAttributeAppender)) {
                        return false;
                    }
                    final Object defaultValue = this.defaultValue;
                    final Object defaultValue2 = ((Entry)o).defaultValue;
                    final Object o3;
                    final Object o2 = o3 = defaultValue;
                    if (defaultValue2 != null) {
                        if (o3 != null) {
                            if (!o2.equals(defaultValue2)) {
                                return false;
                            }
                            return this.transformer.equals(((Entry)o).transformer);
                        }
                    }
                    else if (o3 == null) {
                        return this.transformer.equals(((Entry)o).transformer);
                    }
                    return false;
                }
                
                @Override
                public int hashCode() {
                    final int n = ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.fieldAttributeAppender.hashCode()) * 31;
                    final Object defaultValue = this.defaultValue;
                    if (defaultValue != null) {
                        final int n2 = n + defaultValue.hashCode();
                    }
                    return n * 31 + this.transformer.hashCode();
                }
            }
        }
    }
    
    public interface Compiled extends TypeWriter.FieldPool
    {
        public enum NoOp implements Compiled
        {
            INSTANCE;
            
            public Record target(final FieldDescription fieldDescription) {
                return new Record.ForImplicitField(fieldDescription);
            }
        }
    }
}
