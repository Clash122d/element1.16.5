// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface FieldLocator
{
    Resolution locate(final String p0);
    
    Resolution locate(final String p0, final TypeDescription p1);
    
    public enum NoOp implements FieldLocator, Factory
    {
        INSTANCE;
        
        public FieldLocator make(final TypeDescription typeDescription) {
            return this;
        }
        
        public Resolution locate(final String name) {
            return Resolution.Illegal.INSTANCE;
        }
        
        public Resolution locate(final String name, final TypeDescription type) {
            return Resolution.Illegal.INSTANCE;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class AbstractBase implements FieldLocator
    {
        protected final TypeDescription accessingType;
        
        protected AbstractBase(final TypeDescription accessingType) {
            this.accessingType = accessingType;
        }
        
        public Resolution locate(final String name) {
            final FieldList<?> candidates = this.locate(ElementMatchers.named(name).and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(this.accessingType)));
            return (candidates.size() == 1) ? new Resolution.Simple(candidates.getOnly()) : Resolution.Illegal.INSTANCE;
        }
        
        public Resolution locate(final String name, final TypeDescription type) {
            final FieldList<?> candidates = this.locate(ElementMatchers.named(name).and((ElementMatcher<? super Object>)ElementMatchers.fieldType(type)).and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(this.accessingType)));
            return (candidates.size() == 1) ? new Resolution.Simple(candidates.getOnly()) : Resolution.Illegal.INSTANCE;
        }
        
        protected abstract FieldList<?> locate(final ElementMatcher<? super FieldDescription> p0);
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.accessingType.equals(((AbstractBase)o).accessingType));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.accessingType.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForExactType extends AbstractBase
    {
        private final TypeDescription typeDescription;
        
        public ForExactType(final TypeDescription typeDescription) {
            this(typeDescription, typeDescription);
        }
        
        public ForExactType(final TypeDescription typeDescription, final TypeDescription accessingType) {
            super(accessingType);
            this.typeDescription = typeDescription;
        }
        
        @Override
        protected FieldList<?> locate(final ElementMatcher<? super FieldDescription> matcher) {
            return this.typeDescription.getDeclaredFields().filter(matcher);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForExactType)o).typeDescription)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.typeDescription.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Factory implements FieldLocator.Factory
        {
            private final TypeDescription typeDescription;
            
            public Factory(final TypeDescription typeDescription) {
                this.typeDescription = typeDescription;
            }
            
            public FieldLocator make(final TypeDescription typeDescription) {
                return new ForExactType(this.typeDescription, typeDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Factory)o).typeDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForClassHierarchy extends AbstractBase
    {
        private final TypeDescription typeDescription;
        
        public ForClassHierarchy(final TypeDescription typeDescription) {
            this(typeDescription, typeDescription);
        }
        
        public ForClassHierarchy(final TypeDescription typeDescription, final TypeDescription accessingType) {
            super(accessingType);
            this.typeDescription = typeDescription;
        }
        
        @Override
        protected FieldList<?> locate(final ElementMatcher<? super FieldDescription> matcher) {
            for (final TypeDefinition typeDefinition : this.typeDescription) {
                final FieldList<?> candidates = typeDefinition.getDeclaredFields().filter((ElementMatcher<? super Object>)matcher);
                if (!candidates.isEmpty()) {
                    return candidates;
                }
            }
            return new FieldList.Empty<Object>();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForClassHierarchy)o).typeDescription)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.typeDescription.hashCode();
        }
        
        public enum Factory implements FieldLocator.Factory
        {
            INSTANCE;
            
            public FieldLocator make(final TypeDescription typeDescription) {
                return new ForClassHierarchy(typeDescription);
            }
        }
    }
    
    public static class ForTopLevelType extends AbstractBase
    {
        protected ForTopLevelType(final TypeDescription typeDescription) {
            super(typeDescription);
        }
        
        @Override
        protected FieldList<?> locate(final ElementMatcher<? super FieldDescription> matcher) {
            return this.accessingType.getDeclaredFields().filter(matcher);
        }
        
        public enum Factory implements FieldLocator.Factory
        {
            INSTANCE;
            
            public FieldLocator make(final TypeDescription typeDescription) {
                return new ForTopLevelType(typeDescription);
            }
        }
    }
    
    public interface Resolution
    {
        boolean isResolved();
        
        FieldDescription getField();
        
        public enum Illegal implements Resolution
        {
            INSTANCE;
            
            public boolean isResolved() {
                return false;
            }
            
            public FieldDescription getField() {
                throw new IllegalStateException("Could not locate field");
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Simple implements Resolution
        {
            private final FieldDescription fieldDescription;
            
            protected Simple(final FieldDescription fieldDescription) {
                this.fieldDescription = fieldDescription;
            }
            
            public static Resolution ofBeanAccessor(final FieldLocator fieldLocator, final MethodDescription methodDescription) {
                String name;
                if (ElementMatchers.isSetter().matches(methodDescription)) {
                    name = methodDescription.getInternalName().substring(3);
                }
                else {
                    if (!ElementMatchers.isGetter().matches(methodDescription)) {
                        return Illegal.INSTANCE;
                    }
                    name = methodDescription.getInternalName().substring(methodDescription.getInternalName().startsWith("is") ? 2 : 3);
                }
                final Resolution resolution = fieldLocator.locate(Character.toLowerCase(name.charAt(0)) + name.substring(1));
                return resolution.isResolved() ? resolution : fieldLocator.locate(Character.toUpperCase(name.charAt(0)) + name.substring(1));
            }
            
            public boolean isResolved() {
                return true;
            }
            
            public FieldDescription getField() {
                return this.fieldDescription;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Simple)o).fieldDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }
        }
    }
    
    public interface Factory
    {
        FieldLocator make(final TypeDescription p0);
    }
}
