// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice.OffsetMapping;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker.SimpleCollectionTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker.NoopCollectionTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.CollectionTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExtendedSelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker.SimpleFieldTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker.DirtyTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker.CompositeOwnerTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeOwner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice;

class CodeTemplates
{
    static class SetOwner
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_setOwner(@Advice.Argument(0) final String name, @Advice.Argument(1) final CompositeOwner tracker, @Advice.FieldValue(value = "$$_hibernate_compositeOwners", readOnly = false) CompositeOwnerTracker $$_hibernate_compositeOwners) {
            if ($$_hibernate_compositeOwners == null) {
                $$_hibernate_compositeOwners = new CompositeOwnerTracker();
            }
            $$_hibernate_compositeOwners.add(name, tracker);
        }
    }
    
    static class ClearOwner
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_setOwner(@Advice.Argument(0) final String name, @Advice.FieldValue(value = "$$_hibernate_compositeOwners", readOnly = false) final CompositeOwnerTracker $$_hibernate_compositeOwners) {
            if ($$_hibernate_compositeOwners != null) {
                $$_hibernate_compositeOwners.removeOwner(name);
            }
        }
    }
    
    static class TrackChange
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_trackChange(@Advice.Argument(0) final String name, @Advice.FieldValue(value = "$$_hibernate_tracker", readOnly = false) DirtyTracker $$_hibernate_tracker) {
            if ($$_hibernate_tracker == null) {
                $$_hibernate_tracker = new SimpleFieldTracker();
            }
            $$_hibernate_tracker.add(name);
        }
    }
    
    static class GetDirtyAttributes
    {
        @Advice.OnMethodExit
        static void $$_hibernate_getDirtyAttributes(@Advice.This final ExtendedSelfDirtinessTracker self, @Advice.Return(readOnly = false) String[] returned, @Advice.FieldValue(value = "$$_hibernate_tracker", readOnly = false) DirtyTracker $$_hibernate_tracker, @Advice.FieldValue(value = "$$_hibernate_collectionTracker", readOnly = false) final CollectionTracker $$_hibernate_collectionTracker) {
            if ($$_hibernate_collectionTracker == null) {
                returned = (($$_hibernate_tracker == null) ? ArrayHelper.EMPTY_STRING_ARRAY : $$_hibernate_tracker.get());
            }
            else {
                if ($$_hibernate_tracker == null) {
                    $$_hibernate_tracker = new SimpleFieldTracker();
                }
                self.$$_hibernate_getCollectionFieldDirtyNames($$_hibernate_tracker);
                returned = $$_hibernate_tracker.get();
            }
        }
    }
    
    static class GetDirtyAttributesWithoutCollections
    {
        @Advice.OnMethodExit
        static void $$_hibernate_getDirtyAttributes(@Advice.Return(readOnly = false) String[] returned, @Advice.FieldValue("$$_hibernate_tracker") final DirtyTracker $$_hibernate_tracker) {
            returned = (($$_hibernate_tracker == null) ? ArrayHelper.EMPTY_STRING_ARRAY : $$_hibernate_tracker.get());
        }
    }
    
    static class GetCollectionTrackerWithoutCollections
    {
        @Advice.OnMethodExit
        static void $$_hibernate_getCollectionTracker(@Advice.Return(readOnly = false) CollectionTracker returned) {
            returned = NoopCollectionTracker.INSTANCE;
        }
    }
    
    static class AreFieldsDirty
    {
        @Advice.OnMethodExit
        static void $$_hibernate_hasDirtyAttributes(@Advice.This final ExtendedSelfDirtinessTracker self, @Advice.Return(readOnly = false) boolean returned, @Advice.FieldValue(value = "$$_hibernate_tracker", readOnly = false) final DirtyTracker $$_hibernate_tracker) {
            returned = (($$_hibernate_tracker != null && !$$_hibernate_tracker.isEmpty()) || self.$$_hibernate_areCollectionFieldsDirty());
        }
    }
    
    static class AreFieldsDirtyWithoutCollections
    {
        @Advice.OnMethodExit
        static void $$_hibernate_hasDirtyAttributes(@Advice.Return(readOnly = false) boolean returned, @Advice.FieldValue("$$_hibernate_tracker") final DirtyTracker $$_hibernate_tracker) {
            returned = ($$_hibernate_tracker != null && !$$_hibernate_tracker.isEmpty());
        }
    }
    
    static class ClearDirtyAttributes
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_clearDirtyAttributes(@Advice.This final ExtendedSelfDirtinessTracker self, @Advice.FieldValue(value = "$$_hibernate_tracker", readOnly = false) final DirtyTracker $$_hibernate_tracker) {
            if ($$_hibernate_tracker != null) {
                $$_hibernate_tracker.clear();
            }
            self.$$_hibernate_clearDirtyCollectionNames();
        }
    }
    
    static class ClearDirtyAttributesWithoutCollections
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_clearDirtyAttributes(@Advice.FieldValue("$$_hibernate_tracker") final DirtyTracker $$_hibernate_tracker) {
            if ($$_hibernate_tracker != null) {
                $$_hibernate_tracker.clear();
            }
        }
    }
    
    static class SuspendDirtyTracking
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_suspendDirtyTracking(@Advice.Argument(0) final boolean suspend, @Advice.FieldValue(value = "$$_hibernate_tracker", readOnly = false) DirtyTracker $$_hibernate_tracker) {
            if ($$_hibernate_tracker == null) {
                $$_hibernate_tracker = new SimpleFieldTracker();
            }
            $$_hibernate_tracker.suspend(suspend);
        }
    }
    
    static class CollectionAreCollectionFieldsDirty
    {
        @Advice.OnMethodExit
        static void $$_hibernate_areCollectionFieldsDirty(@Advice.Return(readOnly = false) boolean returned, @FieldName final String fieldName, @FieldValue final Collection<?> collection, @Advice.FieldValue("$$_hibernate_collectionTracker") final CollectionTracker $$_hibernate_collectionTracker) {
            if (!returned && $$_hibernate_collectionTracker != null) {
                final int size = $$_hibernate_collectionTracker.getSize(fieldName);
                if (collection == null && size != -1) {
                    returned = true;
                }
                else if (collection != null && (!(collection instanceof PersistentCollection) || ((PersistentCollection)collection).wasInitialized()) && size != collection.size()) {
                    returned = true;
                }
            }
        }
    }
    
    static class MapAreCollectionFieldsDirty
    {
        @Advice.OnMethodExit
        static void $$_hibernate_areCollectionFieldsDirty(@Advice.Return(readOnly = false) boolean returned, @FieldName final String fieldName, @FieldValue final Map<?, ?> map, @Advice.FieldValue("$$_hibernate_collectionTracker") final CollectionTracker $$_hibernate_collectionTracker) {
            if (!returned && $$_hibernate_collectionTracker != null) {
                final int size = $$_hibernate_collectionTracker.getSize(fieldName);
                if (map == null && size != -1) {
                    returned = true;
                }
                else if (map != null && (!(map instanceof PersistentCollection) || ((PersistentCollection)map).wasInitialized()) && size != map.size()) {
                    returned = true;
                }
            }
        }
    }
    
    static class CollectionGetCollectionFieldDirtyNames
    {
        @Advice.OnMethodExit
        static void $$_hibernate_areCollectionFieldsDirty(@FieldName final String fieldName, @FieldValue final Collection<?> collection, @Advice.Argument(0) final DirtyTracker tracker, @Advice.FieldValue("$$_hibernate_collectionTracker") final CollectionTracker $$_hibernate_collectionTracker) {
            if ($$_hibernate_collectionTracker != null) {
                final int size = $$_hibernate_collectionTracker.getSize(fieldName);
                if (collection == null && size != -1) {
                    tracker.add(fieldName);
                }
                else if (collection != null && (!(collection instanceof PersistentCollection) || ((PersistentCollection)collection).wasInitialized()) && size != collection.size()) {
                    tracker.add(fieldName);
                }
            }
        }
    }
    
    static class MapGetCollectionFieldDirtyNames
    {
        @Advice.OnMethodExit
        static void $$_hibernate_areCollectionFieldsDirty(@FieldName final String fieldName, @FieldValue final Map<?, ?> map, @Advice.Argument(0) final DirtyTracker tracker, @Advice.FieldValue("$$_hibernate_collectionTracker") final CollectionTracker $$_hibernate_collectionTracker) {
            if ($$_hibernate_collectionTracker != null) {
                final int size = $$_hibernate_collectionTracker.getSize(fieldName);
                if (map == null && size != -1) {
                    tracker.add(fieldName);
                }
                else if (map != null && (!(map instanceof PersistentCollection) || ((PersistentCollection)map).wasInitialized()) && size != map.size()) {
                    tracker.add(fieldName);
                }
            }
        }
    }
    
    static class CollectionGetCollectionClearDirtyNames
    {
        @Advice.OnMethodExit
        static void $$_hibernate_clearDirtyCollectionNames(@FieldName final String fieldName, @FieldValue final Collection<?> collection, @Advice.Argument(value = 0, readOnly = false) final LazyAttributeLoadingInterceptor lazyInterceptor, @Advice.FieldValue("$$_hibernate_collectionTracker") final CollectionTracker $$_hibernate_collectionTracker) {
            if (lazyInterceptor == null || lazyInterceptor.isAttributeLoaded(fieldName)) {
                if (collection == null || (collection instanceof PersistentCollection && !((PersistentCollection)collection).wasInitialized())) {
                    $$_hibernate_collectionTracker.add(fieldName, -1);
                }
                else {
                    $$_hibernate_collectionTracker.add(fieldName, collection.size());
                }
            }
        }
    }
    
    static class MapGetCollectionClearDirtyNames
    {
        @Advice.OnMethodExit
        static void $$_hibernate_clearDirtyCollectionNames(@FieldName final String fieldName, @FieldValue final Map<?, ?> map, @Advice.Argument(value = 0, readOnly = false) final LazyAttributeLoadingInterceptor lazyInterceptor, @Advice.FieldValue("$$_hibernate_collectionTracker") final CollectionTracker $$_hibernate_collectionTracker) {
            if (lazyInterceptor == null || lazyInterceptor.isAttributeLoaded(fieldName)) {
                if (map == null || (map instanceof PersistentCollection && !((PersistentCollection)map).wasInitialized())) {
                    $$_hibernate_collectionTracker.add(fieldName, -1);
                }
                else {
                    $$_hibernate_collectionTracker.add(fieldName, map.size());
                }
            }
        }
    }
    
    static class ClearDirtyCollectionNames
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_clearDirtyCollectionNames(@Advice.This final ExtendedSelfDirtinessTracker self, @Advice.FieldValue(value = "$$_hibernate_collectionTracker", readOnly = false) CollectionTracker $$_hibernate_collectionTracker) {
            if ($$_hibernate_collectionTracker == null) {
                $$_hibernate_collectionTracker = new SimpleCollectionTracker();
            }
            self.$$_hibernate_removeDirtyFields(null);
        }
    }
    
    static class InitializeLazyAttributeLoadingInterceptor
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_removeDirtyFields(@Advice.Argument(value = 0, readOnly = false) LazyAttributeLoadingInterceptor lazyInterceptor, @Advice.FieldValue("$$_hibernate_attributeInterceptor") final PersistentAttributeInterceptor $$_hibernate_attributeInterceptor) {
            if ($$_hibernate_attributeInterceptor instanceof LazyAttributeLoadingInterceptor) {
                lazyInterceptor = (LazyAttributeLoadingInterceptor)$$_hibernate_attributeInterceptor;
            }
        }
    }
    
    static class CompositeFieldDirtyCheckingHandler
    {
        @Advice.OnMethodEnter
        static void enter(@FieldName final String fieldName, @FieldValue final Object field) {
            if (field != null) {
                ManagedTypeHelper.asCompositeTracker(field).$$_hibernate_clearOwner(fieldName);
            }
        }
        
        @Advice.OnMethodExit
        static void exit(@Advice.This final CompositeOwner self, @FieldName final String fieldName, @FieldValue final Object field) {
            if (field != null) {
                ManagedTypeHelper.asCompositeTracker(field).$$_hibernate_setOwner(fieldName, self);
            }
            self.$$_hibernate_trackChange(fieldName);
        }
    }
    
    static class CompositeDirtyCheckingHandler
    {
        @Advice.OnMethodEnter
        static void enter(@Advice.FieldValue("$$_hibernate_compositeOwners") final CompositeOwnerTracker $$_hibernate_compositeOwners) {
            if ($$_hibernate_compositeOwners != null) {
                $$_hibernate_compositeOwners.callOwner("");
            }
        }
    }
    
    static class CompositeOwnerDirtyCheckingHandler
    {
        @Advice.OnMethodEnter
        static void $$_hibernate_trackChange(@Advice.Argument(0) final String name, @Advice.FieldValue("$$_hibernate_compositeOwners") final CompositeOwnerTracker $$_hibernate_compositeOwners) {
            if ($$_hibernate_compositeOwners != null) {
                $$_hibernate_compositeOwners.callOwner("." + name);
            }
        }
    }
    
    static class OneToOneHandler
    {
        @Advice.OnMethodEnter
        static void enter(@FieldValue Object field, @Advice.Argument(0) final Object argument, @InverseSide final boolean inverseSide) {
            if (getterSelf() != null) {
                final Object fieldCopy = field;
                field = null;
                setterNull(fieldCopy, null);
            }
        }
        
        @Advice.OnMethodExit
        static void exit(@Advice.This final Object self, @Advice.Argument(0) final Object argument, @InverseSide final boolean inverseSide) {
            if (argument != null && getter(argument) != self) {
                setterSelf(argument, self);
            }
        }
        
        static Object getter(final Object target) {
            throw new AssertionError();
        }
        
        static Object getterSelf() {
            throw new AssertionError();
        }
        
        static void setterNull(final Object target, final Object argument) {
            throw new AssertionError();
        }
        
        static void setterSelf(final Object target, final Object argument) {
            throw new AssertionError();
        }
    }
    
    static class OneToManyOnCollectionHandler
    {
        @Advice.OnMethodEnter
        static void enter(@FieldValue final Collection<?> field, @Advice.Argument(0) final Collection<?> argument, @InverseSide final boolean inverseSide) {
            if (getterSelf() != null) {
                final Object[] array = field.toArray();
                for (int i = 0; i < array.length; ++i) {
                    if (argument == null || !argument.contains(array[i])) {
                        setterNull(array[i], null);
                    }
                }
            }
        }
        
        @Advice.OnMethodExit
        static void exit(@Advice.This final Object self, @Advice.Argument(0) final Collection<?> argument, @InverseSide final boolean inverseSide) {
            if (argument != null) {
                final Object[] array = argument.toArray();
                for (int i = 0; i < array.length; ++i) {
                    if (getter(array[i]) != self) {
                        setterSelf(array[i], self);
                    }
                }
            }
        }
        
        static Object getter(final Object target) {
            throw new AssertionError();
        }
        
        static Object getterSelf() {
            throw new AssertionError();
        }
        
        static void setterNull(final Object target, final Object argument) {
            throw new AssertionError();
        }
        
        static void setterSelf(final Object target, final Object argument) {
            throw new AssertionError();
        }
    }
    
    static class OneToManyOnMapHandler
    {
        @Advice.OnMethodEnter
        static void enter(@FieldValue final Map<?, ?> field, @Advice.Argument(0) final Map<?, ?> argument, @InverseSide final boolean inverseSide) {
            if (getterSelf() != null) {
                final Object[] array = field.values().toArray();
                for (int i = 0; i < array.length; ++i) {
                    if (argument == null || !argument.containsValue(array[i])) {
                        setterNull(array[i], null);
                    }
                }
            }
        }
        
        @Advice.OnMethodExit
        static void exit(@Advice.This final Object self, @Advice.Argument(0) final Map<?, ?> argument, @InverseSide final boolean inverseSide) {
            if (argument != null) {
                final Object[] array = argument.values().toArray();
                for (int i = 0; i < array.length; ++i) {
                    if (getter(array[i]) != self) {
                        setterSelf(array[i], self);
                    }
                }
            }
        }
        
        static Object getter(final Object target) {
            throw new AssertionError();
        }
        
        static Object getterSelf() {
            throw new AssertionError();
        }
        
        static void setterNull(final Object target, final Object argument) {
            throw new AssertionError();
        }
        
        static void setterSelf(final Object target, final Object argument) {
            throw new AssertionError();
        }
    }
    
    static class ManyToOneHandler
    {
        @Advice.OnMethodEnter
        static void enter(@Advice.This final Object self, @FieldValue final Object field, @BidirectionalAttribute final String inverseAttribute) {
            if (getterSelf() != null) {
                final Collection<?> c = getter(field);
                if (c != null) {
                    c.remove(self);
                }
            }
        }
        
        @Advice.OnMethodExit
        static void exit(@Advice.This final Object self, @Advice.Argument(0) final Object argument, @BidirectionalAttribute final String inverseAttribute) {
            if (argument != null) {
                final Collection<Object> c = getter(argument);
                if (c != null && !c.contains(self)) {
                    c.add(self);
                }
            }
        }
        
        static Collection<Object> getter(final Object target) {
            throw new AssertionError();
        }
        
        static Object getterSelf() {
            throw new AssertionError();
        }
    }
    
    static class ManyToManyHandler
    {
        @Advice.OnMethodEnter
        static void enter(@Advice.This final Object self, @FieldValue final Collection<?> field, @Advice.Argument(0) final Collection<?> argument, @InverseSide final boolean inverseSide, @BidirectionalAttribute final String bidirectionalAttribute) {
            if (getterSelf() != null) {
                final Object[] array = field.toArray();
                for (int i = 0; i < array.length; ++i) {
                    if (argument == null || !argument.contains(array[i])) {
                        getter(array[i]).remove(self);
                    }
                }
            }
        }
        
        @Advice.OnMethodExit
        static void exit(@Advice.This final Object self, @Advice.Argument(0) final Collection<?> argument, @InverseSide final boolean inverseSide, @BidirectionalAttribute final String bidirectionalAttribute) {
            if (argument != null) {
                final Object[] array3;
                final Object[] array = array3 = argument.toArray();
                for (final Object array2 : array3) {
                    final Collection<Object> c = getter(array2);
                    if (c != null && !c.contains(self)) {
                        c.add(self);
                    }
                }
            }
        }
        
        static Collection<Object> getter(final Object self) {
            throw new AssertionError();
        }
        
        static Object getterSelf() {
            throw new AssertionError();
        }
    }
    
    static class GetterMapping implements Advice.OffsetMapping
    {
        private final TypeDescription.Generic returnType;
        private final FieldDescription persistentField;
        
        GetterMapping(final FieldDescription persistentField) {
            this(persistentField, persistentField.getType());
        }
        
        GetterMapping(final FieldDescription persistentField, final TypeDescription.Generic returnType) {
            this.persistentField = persistentField;
            this.returnType = returnType;
        }
        
        @Override
        public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Advice.ArgumentHandler argumentHandler, final Sort sort) {
            final MethodDescription.Token signature = new MethodDescription.Token("$$_hibernate_read_" + this.persistentField.getName(), 1, this.returnType);
            final MethodDescription method = new MethodDescription.Latent(this.persistentField.getDeclaringType().asErasure(), signature);
            return new Target.AbstractReadOnlyAdapter() {
                @Override
                public StackManipulation resolveRead() {
                    return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodInvocation.invoke(method).special(method.getDeclaringType().asErasure()) });
                }
            };
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @interface BidirectionalAttribute {
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @interface InverseSide {
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @interface FieldValue {
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @interface FieldName {
    }
}
