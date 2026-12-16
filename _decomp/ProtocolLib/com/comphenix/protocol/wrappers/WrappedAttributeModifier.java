// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.utility.MinecraftVersion;
import java.lang.reflect.Constructor;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.google.common.base.Preconditions;
import java.util.Optional;
import java.util.Objects;
import com.comphenix.protocol.utility.MinecraftReflection;
import javax.annotation.Nonnull;
import java.util.function.Supplier;
import java.util.UUID;
import javax.annotation.Nullable;
import com.comphenix.protocol.events.InternalStructure;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.reflect.EquivalentConverter;

public class WrappedAttributeModifier extends AbstractWrapper
{
    private static final boolean OPERATION_ENUM;
    static final boolean USES_RESOURCE_LOCATION;
    private static final Class<?> OPERATION_CLASS;
    private static final EquivalentConverter<Operation> OPERATION_CONVERTER;
    private static ConstructorAccessor ATTRIBUTE_MODIFIER_CONSTRUCTOR;
    protected InternalStructure modifier;
    @Nullable
    private final MinecraftKey key;
    @Nullable
    private final UUID uuid;
    private final Supplier<String> name;
    private final Operation operation;
    private final double amount;
    
    protected WrappedAttributeModifier(@Nonnull final Object handle) {
        super(MinecraftReflection.getAttributeModifierClass());
        this.setHandle(handle);
        this.initializeModifier(handle);
        if (WrappedAttributeModifier.USES_RESOURCE_LOCATION) {
            this.key = this.modifier.getMinecraftKeys().read(0);
            this.uuid = null;
            this.name = (Supplier<String>)(() -> null);
        }
        else {
            this.key = null;
            this.uuid = this.modifier.getUUIDs().read(0);
            final Optional<String> name = this.modifier.getStrings().optionRead(0);
            if (name.isPresent()) {
                final Optional<String> obj = name;
                Objects.requireNonNull(obj);
                this.name = (Supplier<String>)obj::get;
            }
            else {
                this.name = this.modifier.getModifier().withType(Supplier.class).read(0);
            }
        }
        this.amount = this.modifier.getDoubles().read(0);
        if (WrappedAttributeModifier.OPERATION_ENUM) {
            this.operation = this.modifier.getModifier().withType(WrappedAttributeModifier.OPERATION_CLASS, WrappedAttributeModifier.OPERATION_CONVERTER).readSafely(0);
        }
        else {
            this.operation = Operation.fromId(this.modifier.getIntegers().readSafely(0));
        }
    }
    
    protected WrappedAttributeModifier(@Nonnull final Object handle, final UUID uuid, final String name, final double amount, final Operation operation) {
        super(MinecraftReflection.getAttributeModifierClass());
        this.uuid = uuid;
        this.name = (() -> name);
        this.amount = amount;
        this.operation = operation;
        this.key = null;
        this.setHandle(handle);
        this.initializeModifier(handle);
    }
    
    protected WrappedAttributeModifier(final Object handle, final MinecraftKey key, final double amount, final Operation operation) {
        super(MinecraftReflection.getAttributeModifierClass());
        this.uuid = null;
        this.key = key;
        this.amount = amount;
        Objects.requireNonNull(key);
        this.name = key::toString;
        this.operation = operation;
        this.setHandle(handle);
        this.initializeModifier(handle);
    }
    
    public static Builder newBuilder() {
        return new Builder((WrappedAttributeModifier)null).uuid(UUID.randomUUID());
    }
    
    public static Builder newBuilder(final UUID id) {
        return new Builder((WrappedAttributeModifier)null).uuid(id);
    }
    
    public static Builder newBuilder(@Nonnull final WrappedAttributeModifier template) {
        return new Builder((WrappedAttributeModifier)Preconditions.checkNotNull((Object)template, (Object)"template cannot be NULL."));
    }
    
    public static WrappedAttributeModifier fromHandle(@Nonnull final Object handle) {
        return new WrappedAttributeModifier(handle);
    }
    
    private void initializeModifier(@Nonnull final Object handle) {
        this.modifier = InternalStructure.getConverter().getSpecific(handle);
    }
    
    public MinecraftKey getKey() {
        return this.key;
    }
    
    public UUID getUUID() {
        return this.uuid;
    }
    
    public String getName() {
        return this.name.get();
    }
    
    public Operation getOperation() {
        return this.operation;
    }
    
    public double getAmount() {
        return this.amount;
    }
    
    @Override
    public Object getHandle() {
        return this.handle;
    }
    
    public void setPendingSynchronization(final boolean pending) {
        this.modifier.getBooleans().write(0, pending);
    }
    
    public boolean isPendingSynchronization() {
        return this.modifier.getBooleans().optionRead(0).orElse(false);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof WrappedAttributeModifier)) {
            return false;
        }
        final WrappedAttributeModifier other = (WrappedAttributeModifier)obj;
        if (WrappedAttributeModifier.USES_RESOURCE_LOCATION) {
            return this.key.equals(other.key);
        }
        return this.uuid.equals(other.uuid);
    }
    
    @Override
    public int hashCode() {
        if (WrappedAttributeModifier.USES_RESOURCE_LOCATION) {
            return (this.key != null) ? this.key.hashCode() : 0;
        }
        return (this.uuid != null) ? this.uuid.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "[key=" + this.key + ", amount=" + this.amount + ", operation=" + this.operation + "]";
    }
    
    private static Object getOperationParam(final Operation operation) {
        return WrappedAttributeModifier.OPERATION_ENUM ? WrappedAttributeModifier.OPERATION_CONVERTER.getGeneric(operation) : Integer.valueOf(operation.getId());
    }
    
    private static ConstructorAccessor getConstructor() {
        final FuzzyMethodContract.Builder builder = FuzzyMethodContract.newBuilder();
        if (WrappedAttributeModifier.USES_RESOURCE_LOCATION) {
            builder.parameterCount(3).parameterDerivedOf(MinecraftReflection.getMinecraftKeyClass()).parameterExactType(Double.TYPE).parameterExactType(WrappedAttributeModifier.OPERATION_CLASS);
        }
        else {
            builder.parameterCount(4).parameterDerivedOf(UUID.class, 0).parameterExactType(String.class, 1).parameterExactType(Double.TYPE, 2);
            if (WrappedAttributeModifier.OPERATION_ENUM) {
                builder.parameterExactType(WrappedAttributeModifier.OPERATION_CLASS, 3);
            }
            else {
                builder.parameterExactType(Integer.TYPE, 3);
            }
        }
        final Constructor<?> ret = FuzzyReflection.fromClass(MinecraftReflection.getAttributeModifierClass(), true).getConstructor(builder.build());
        return Accessors.getConstructorAccessor(ret);
    }
    
    static {
        OPERATION_ENUM = MinecraftVersion.VILLAGE_UPDATE.atOrAbove();
        USES_RESOURCE_LOCATION = MinecraftVersion.v1_21_0.atOrAbove();
        OPERATION_CLASS = (WrappedAttributeModifier.OPERATION_ENUM ? MinecraftReflection.getMinecraftClass("world.entity.ai.attributes.AttributeModifier$Operation", "AttributeModifier$Operation") : null);
        OPERATION_CONVERTER = (WrappedAttributeModifier.OPERATION_ENUM ? new IndexedEnumConverter<Operation>((Class)Operation.class, (Class)WrappedAttributeModifier.OPERATION_CLASS) : null);
    }
    
    private static class IndexedEnumConverter<T extends Enum<T>> implements EquivalentConverter<T>
    {
        private final Class<T> specificClass;
        private final Class<?> genericClass;
        
        private IndexedEnumConverter(final Class<T> specificClass, final Class<?> genericClass) {
            this.specificClass = specificClass;
            this.genericClass = genericClass;
        }
        
        @Override
        public Object getGeneric(final T specific) {
            final int ordinal = specific.ordinal();
            for (final Object elem : this.genericClass.getEnumConstants()) {
                if (((Enum)elem).ordinal() == ordinal) {
                    return elem;
                }
            }
            return null;
        }
        
        @Override
        public T getSpecific(final Object generic) {
            final int ordinal = ((Enum)generic).ordinal();
            for (final T elem : this.specificClass.getEnumConstants()) {
                if (elem.ordinal() == ordinal) {
                    return elem;
                }
            }
            return null;
        }
        
        @Override
        public Class<T> getSpecificType() {
            return this.specificClass;
        }
    }
    
    public enum Operation
    {
        ADD_NUMBER(0), 
        MULTIPLY_PERCENTAGE(1), 
        ADD_PERCENTAGE(2);
        
        private final int id;
        
        private Operation(final int id) {
            this.id = id;
        }
        
        public int getId() {
            return this.id;
        }
        
        public static Operation fromId(final int id) {
            for (final Operation op : values()) {
                if (op.getId() == id) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Corrupt operation ID " + id + " detected.");
        }
    }
    
    public static class Builder
    {
        private Operation operation;
        private String name;
        private double amount;
        private UUID uuid;
        private MinecraftKey key;
        
        private Builder(final WrappedAttributeModifier template) {
            this.operation = Operation.ADD_NUMBER;
            this.name = "Unknown";
            if (template != null) {
                this.operation = template.getOperation();
                this.name = template.getName();
                this.amount = template.getAmount();
                this.uuid = template.getUUID();
                this.key = template.getKey();
            }
        }
        
        @Deprecated
        public Builder uuid(@Nonnull final UUID uuid) {
            this.uuid = (UUID)Preconditions.checkNotNull((Object)uuid, (Object)"uuid cannot be NULL.");
            return this;
        }
        
        public Builder operation(@Nonnull final Operation operation) {
            this.operation = (Operation)Preconditions.checkNotNull((Object)operation, (Object)"operation cannot be NULL.");
            return this;
        }
        
        @Deprecated
        public Builder name(@Nonnull final String name) {
            this.name = (String)Preconditions.checkNotNull((Object)name, (Object)"name cannot be NULL.");
            return this;
        }
        
        public Builder key(@Nonnull final MinecraftKey key) {
            this.key = (MinecraftKey)Preconditions.checkNotNull((Object)key, (Object)"key cannot be NULL.");
            return this;
        }
        
        public Builder key(final String prefix, final String value) {
            return this.key(new MinecraftKey(prefix, value));
        }
        
        public Builder amount(final double amount) {
            this.amount = WrappedAttribute.checkDouble(amount);
            return this;
        }
        
        public WrappedAttributeModifier build() {
            Preconditions.checkNotNull((Object)this.uuid, (Object)"uuid cannot be NULL.");
            if (WrappedAttributeModifier.ATTRIBUTE_MODIFIER_CONSTRUCTOR == null) {
                WrappedAttributeModifier.ATTRIBUTE_MODIFIER_CONSTRUCTOR = getConstructor();
            }
            try {
                if (WrappedAttributeModifier.USES_RESOURCE_LOCATION) {
                    if (this.key == null) {
                        final UUID uuid = (this.uuid != null) ? this.uuid : UUID.randomUUID();
                        this.key = new MinecraftKey("protocollib", uuid.toString());
                    }
                    final Object handle = WrappedAttributeModifier.ATTRIBUTE_MODIFIER_CONSTRUCTOR.invoke(MinecraftKey.getConverter().getGeneric(this.key), this.amount, WrappedAttributeModifier.OPERATION_CONVERTER.getGeneric(this.operation));
                    return new WrappedAttributeModifier(handle, this.key, this.amount, this.operation);
                }
                final Object handle = WrappedAttributeModifier.ATTRIBUTE_MODIFIER_CONSTRUCTOR.invoke(this.uuid, this.name, this.amount, getOperationParam(this.operation));
                return new WrappedAttributeModifier(handle, this.uuid, this.name, this.amount, this.operation);
            }
            catch (final Exception e) {
                throw new RuntimeException("Cannot construct AttributeModifier.", e);
            }
        }
    }
}
