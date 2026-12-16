// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.reference;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import java.lang.reflect.Type;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Queue;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.QueueFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;

public enum GenericTypeAwareAssigner implements Assigner
{
    INSTANCE;
    
    public StackManipulation assign(final TypeDescription.Generic source, final TypeDescription.Generic target, final Typing typing) {
        if (source.isPrimitive() || target.isPrimitive()) {
            return source.equals(target) ? StackManipulation.Trivial.INSTANCE : StackManipulation.Illegal.INSTANCE;
        }
        if (source.accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(target))) {
            return StackManipulation.Trivial.INSTANCE;
        }
        if (typing.isDynamic()) {
            return source.asErasure().isAssignableTo(target.asErasure()) ? StackManipulation.Trivial.INSTANCE : TypeCasting.to(target);
        }
        return StackManipulation.Illegal.INSTANCE;
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class IsAssignableToVisitor implements TypeDescription.Generic.Visitor<Boolean>
    {
        private final TypeDescription.Generic typeDescription;
        private final boolean polymorphic;
        
        public IsAssignableToVisitor(final TypeDescription.Generic typeDescription) {
            this(typeDescription, true);
        }
        
        protected IsAssignableToVisitor(final TypeDescription.Generic typeDescription, final boolean polymorphic) {
            this.typeDescription = typeDescription;
            this.polymorphic = polymorphic;
        }
        
        public Boolean onGenericArray(final TypeDescription.Generic genericArray) {
            return this.typeDescription.accept((TypeDescription.Generic.Visitor<Boolean>)new OfGenericArray(genericArray, this.polymorphic));
        }
        
        public Boolean onWildcard(final TypeDescription.Generic wildcard) {
            return this.typeDescription.accept((TypeDescription.Generic.Visitor<Boolean>)new OfWildcard(wildcard));
        }
        
        public Boolean onParameterizedType(final TypeDescription.Generic parameterizedType) {
            return this.typeDescription.accept((TypeDescription.Generic.Visitor<Boolean>)new OfParameterizedType(parameterizedType, this.polymorphic));
        }
        
        public Boolean onTypeVariable(final TypeDescription.Generic typeVariable) {
            if (typeVariable.getTypeVariableSource().isInferrable()) {
                throw new UnsupportedOperationException("Assignability checks for type variables declared by methods are not currently supported");
            }
            if (typeVariable.equals(this.typeDescription)) {
                return true;
            }
            if (this.polymorphic) {
                final Queue<TypeDescription.Generic> candidates = QueueFactory.make((Collection<? extends TypeDescription.Generic>)typeVariable.getUpperBounds());
                while (!candidates.isEmpty()) {
                    final TypeDescription.Generic candidate = candidates.remove();
                    if (candidate.accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(this.typeDescription))) {
                        return true;
                    }
                    if (!candidate.getSort().isTypeVariable()) {
                        continue;
                    }
                    candidates.addAll((Collection<?>)candidate.getUpperBounds());
                }
                return false;
            }
            return false;
        }
        
        public Boolean onNonGenericType(final TypeDescription.Generic typeDescription) {
            return this.typeDescription.accept((TypeDescription.Generic.Visitor<Boolean>)new OfNonGenericType(typeDescription, this.polymorphic));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.polymorphic == ((IsAssignableToVisitor)o).polymorphic && this.typeDescription.equals(((IsAssignableToVisitor)o).typeDescription));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + (this.polymorphic ? 1 : 0);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected abstract static class OfManifestType implements TypeDescription.Generic.Visitor<Boolean>
        {
            protected final TypeDescription.Generic typeDescription;
            protected final boolean polymorphic;
            
            protected OfManifestType(final TypeDescription.Generic typeDescription, final boolean polymorphic) {
                this.typeDescription = typeDescription;
                this.polymorphic = polymorphic;
            }
            
            public Boolean onWildcard(final TypeDescription.Generic wildcard) {
                for (final TypeDescription.Generic upperBound : wildcard.getUpperBounds()) {
                    if (!this.typeDescription.accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(upperBound))) {
                        return false;
                    }
                }
                for (final TypeDescription.Generic lowerBound : wildcard.getLowerBounds()) {
                    if (!lowerBound.accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(this.typeDescription))) {
                        return false;
                    }
                }
                return true;
            }
            
            public Boolean onTypeVariable(final TypeDescription.Generic typeVariable) {
                if (typeVariable.getTypeVariableSource().isInferrable()) {
                    throw new UnsupportedOperationException("Assignability checks for type variables declared by methods arel not currently supported");
                }
                return false;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.polymorphic == ((OfManifestType)o).polymorphic && this.typeDescription.equals(((OfManifestType)o).typeDescription));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + (this.polymorphic ? 1 : 0);
            }
        }
        
        protected abstract static class OfSimpleType extends OfManifestType
        {
            protected OfSimpleType(final TypeDescription.Generic typeDescription, final boolean polymorphic) {
                super(typeDescription, polymorphic);
            }
            
            public Boolean onParameterizedType(final TypeDescription.Generic parameterizedType) {
                final Queue<TypeDescription.Generic> candidates = QueueFactory.make((Collection<? extends TypeDescription.Generic>)Collections.singleton(this.typeDescription));
                final Set<TypeDescription> previous = new HashSet<TypeDescription>(Collections.singleton(this.typeDescription.asErasure()));
                do {
                    final TypeDescription.Generic candidate = candidates.remove();
                    if (candidate.asErasure().equals(parameterizedType.asErasure())) {
                        if (candidate.getSort().isNonGeneric()) {
                            return true;
                        }
                        final TypeList.Generic source = candidate.getTypeArguments();
                        final TypeList.Generic target = parameterizedType.getTypeArguments();
                        final int size = target.size();
                        if (source.size() != size) {
                            return false;
                        }
                        for (int index = 0; index < size; ++index) {
                            if (!source.get(index).accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(target.get(index), false))) {
                                return false;
                            }
                        }
                        final TypeDescription.Generic ownerType = parameterizedType.getOwnerType();
                        return ownerType == null || ownerType.accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(ownerType));
                    }
                    else {
                        if (!this.polymorphic) {
                            continue;
                        }
                        final TypeDescription.Generic superClass = candidate.getSuperClass();
                        if (superClass != null && previous.add(superClass.asErasure())) {
                            candidates.add(superClass);
                        }
                        for (final TypeDescription.Generic anInterface : candidate.getInterfaces()) {
                            if (previous.add(anInterface.asErasure())) {
                                candidates.add(anInterface);
                            }
                        }
                    }
                } while (!candidates.isEmpty());
                return false;
            }
            
            public Boolean onNonGenericType(final TypeDescription.Generic typeDescription) {
                return this.polymorphic ? this.typeDescription.asErasure().isAssignableTo(typeDescription.asErasure()) : this.typeDescription.asErasure().equals(typeDescription.asErasure());
            }
        }
        
        protected static class OfGenericArray extends OfManifestType
        {
            protected OfGenericArray(final TypeDescription.Generic typeDescription, final boolean polymorphic) {
                super(typeDescription, polymorphic);
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            public Boolean onGenericArray(final TypeDescription.Generic genericArray) {
                TypeDescription.Generic source;
                TypeDescription.Generic target;
                for (source = this.typeDescription.getComponentType(), target = genericArray.getComponentType(); source.getSort().isGenericArray() && target.getSort().isGenericArray(); source = source.getComponentType(), target = target.getComponentType()) {}
                return !source.getSort().isGenericArray() && !target.getSort().isGenericArray() && source.accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(target));
            }
            
            public Boolean onParameterizedType(final TypeDescription.Generic parameterizedType) {
                return false;
            }
            
            public Boolean onNonGenericType(final TypeDescription.Generic typeDescription) {
                return this.polymorphic ? this.typeDescription.asErasure().isAssignableTo(typeDescription.asErasure()) : this.typeDescription.asErasure().equals(typeDescription.asErasure());
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class OfWildcard implements TypeDescription.Generic.Visitor<Boolean>
        {
            private final TypeDescription.Generic wildcard;
            
            protected OfWildcard(final TypeDescription.Generic wildcard) {
                this.wildcard = wildcard;
            }
            
            public Boolean onGenericArray(final TypeDescription.Generic genericArray) {
                return false;
            }
            
            public Boolean onWildcard(final TypeDescription.Generic wildcard) {
                boolean hasUpperBounds = false;
                boolean hasLowerBounds = false;
                for (final TypeDescription.Generic target : wildcard.getUpperBounds()) {
                    for (final TypeDescription.Generic source : this.wildcard.getUpperBounds()) {
                        if (!source.accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(target))) {
                            return false;
                        }
                    }
                    hasUpperBounds = (hasUpperBounds || !target.represents(Object.class));
                }
                for (final TypeDescription.Generic target : wildcard.getLowerBounds()) {
                    for (final TypeDescription.Generic source : this.wildcard.getLowerBounds()) {
                        if (!target.accept((TypeDescription.Generic.Visitor<Boolean>)new IsAssignableToVisitor(source))) {
                            return false;
                        }
                    }
                    hasLowerBounds = true;
                }
                if (hasUpperBounds) {
                    return this.wildcard.getLowerBounds().isEmpty();
                }
                if (hasLowerBounds) {
                    final TypeList.Generic upperBounds = this.wildcard.getUpperBounds();
                    return upperBounds.size() == 0 || (upperBounds.size() == 1 && ((FilterableList<TypeDescription.Generic, S>)upperBounds).getOnly().represents(Object.class));
                }
                return true;
            }
            
            public Boolean onParameterizedType(final TypeDescription.Generic parameterizedType) {
                return false;
            }
            
            public Boolean onTypeVariable(final TypeDescription.Generic typeVariable) {
                return false;
            }
            
            public Boolean onNonGenericType(final TypeDescription.Generic typeDescription) {
                return false;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.wildcard.equals(((OfWildcard)o).wildcard));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.wildcard.hashCode();
            }
        }
        
        protected static class OfParameterizedType extends OfSimpleType
        {
            protected OfParameterizedType(final TypeDescription.Generic typeDescription, final boolean polymorphic) {
                super(typeDescription, polymorphic);
            }
            
            public Boolean onGenericArray(final TypeDescription.Generic genericArray) {
                return false;
            }
        }
        
        protected static class OfNonGenericType extends OfSimpleType
        {
            protected OfNonGenericType(final TypeDescription.Generic typeDescription, final boolean polymorphic) {
                super(typeDescription, polymorphic);
            }
            
            public Boolean onGenericArray(final TypeDescription.Generic genericArray) {
                return this.polymorphic ? this.typeDescription.asErasure().isAssignableTo(genericArray.asErasure()) : this.typeDescription.asErasure().equals(genericArray.asErasure());
            }
        }
    }
}
