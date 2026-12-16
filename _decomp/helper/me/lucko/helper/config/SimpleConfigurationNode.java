// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

import java.util.LinkedList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Map;
import java.util.Collection;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;
import com.google.common.reflect.TypeParameter;
import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeToken;
import java.util.Objects;

public class SimpleConfigurationNode implements ConfigurationNode
{
    private final ConfigurationOptions options;
    volatile boolean attached;
    volatile Object key;
    private SimpleConfigurationNode parent;
    private volatile ConfigValue value;
    
    @Deprecated
    public static SimpleConfigurationNode root() {
        return root(ConfigurationOptions.defaults());
    }
    
    @Deprecated
    public static SimpleConfigurationNode root(final ConfigurationOptions options) {
        return new SimpleConfigurationNode(null, null, options);
    }
    
    protected SimpleConfigurationNode(final Object key, final SimpleConfigurationNode parent, final ConfigurationOptions options) {
        Objects.requireNonNull(options, "options");
        this.key = key;
        this.options = options;
        this.parent = parent;
        this.value = NullConfigValue.instance();
        if (parent == null) {
            this.attached = true;
        }
    }
    
    protected SimpleConfigurationNode(final SimpleConfigurationNode parent, final SimpleConfigurationNode copyOf) {
        this.options = copyOf.options;
        this.attached = true;
        this.key = copyOf.key;
        this.parent = parent;
        this.value = copyOf.value.copy(this);
    }
    
    private <V> V storeDefault(final V defValue) {
        if (defValue != null && this.getOptions().shouldCopyDefaults()) {
            this.setValue((Object)defValue);
        }
        return defValue;
    }
    
    private <V> V storeDefault(final TypeToken<V> type, final V defValue) throws ObjectMappingException {
        if (defValue != null && this.getOptions().shouldCopyDefaults()) {
            this.setValue(type, defValue);
        }
        return defValue;
    }
    
    @Override
    public Object getValue(final Object def) {
        final Object ret = this.value.getValue();
        return (ret == null) ? this.storeDefault(def) : ret;
    }
    
    @Override
    public Object getValue(final Supplier<Object> defSupplier) {
        final Object ret = this.value.getValue();
        return (ret == null) ? this.storeDefault(defSupplier.get()) : ret;
    }
    
    @Override
    public <T> T getValue(final Function<Object, T> transformer, final T def) {
        final T ret = transformer.apply(this.getValue());
        return (ret == null) ? this.storeDefault(def) : ret;
    }
    
    @Override
    public <T> T getValue(final Function<Object, T> transformer, final Supplier<T> defSupplier) {
        final T ret = transformer.apply(this.getValue());
        return (ret == null) ? this.storeDefault(defSupplier.get()) : ret;
    }
    
    @Override
    public <T> List<T> getList(final Function<Object, T> transformer) {
        final ImmutableList.Builder<T> ret = (ImmutableList.Builder<T>)ImmutableList.builder();
        final ConfigValue value = this.value;
        if (value instanceof ListConfigValue) {
            for (final SimpleConfigurationNode o : value.iterateChildren()) {
                final T transformed = transformer.apply(o.getValue());
                if (transformed != null) {
                    ret.add((Object)transformed);
                }
            }
        }
        else {
            final T transformed2 = transformer.apply(value.getValue());
            if (transformed2 != null) {
                ret.add((Object)transformed2);
            }
        }
        return (List<T>)ret.build();
    }
    
    @Override
    public <T> List<T> getList(final Function<Object, T> transformer, final List<T> def) {
        final List<T> ret = this.getList(transformer);
        return ret.isEmpty() ? this.storeDefault(def) : ret;
    }
    
    @Override
    public <T> List<T> getList(final Function<Object, T> transformer, final Supplier<List<T>> defSupplier) {
        final List<T> ret = this.getList(transformer);
        return ret.isEmpty() ? this.storeDefault(defSupplier.get()) : ret;
    }
    
    @Override
    public <T> List<T> getList(final TypeToken<T> type, final List<T> def) throws ObjectMappingException {
        final List<T> ret = this.getValue((com.google.common.reflect.TypeToken<List<T>>)new TypeToken<List<T>>() {}.where((TypeParameter)new TypeParameter<T>() {}, (TypeToken)type), def);
        return ret.isEmpty() ? this.storeDefault(def) : ret;
    }
    
    @Override
    public <T> List<T> getList(final TypeToken<T> type, final Supplier<List<T>> defSupplier) throws ObjectMappingException {
        final List<T> ret = this.getValue((com.google.common.reflect.TypeToken<List<T>>)new TypeToken<List<T>>() {}.where((TypeParameter)new TypeParameter<T>() {}, (TypeToken)type), defSupplier);
        return ret.isEmpty() ? this.storeDefault(defSupplier.get()) : ret;
    }
    
    @Override
    public <T> T getValue(final TypeToken<T> type, final T def) throws ObjectMappingException {
        final Object value = this.getValue();
        if (value == null) {
            return this.storeDefault(type, def);
        }
        final TypeSerializer<?> serial = this.getOptions().getSerializers().get((com.google.common.reflect.TypeToken<?>)type);
        if (serial != null) {
            return (T)serial.deserialize(type, this);
        }
        if (type.getRawType().isInstance(value)) {
            return type.getRawType().cast(value);
        }
        return this.storeDefault(type, def);
    }
    
    @Override
    public <T> T getValue(final TypeToken<T> type, final Supplier<T> defSupplier) throws ObjectMappingException {
        final Object value = this.getValue();
        if (value == null) {
            return this.storeDefault(type, defSupplier.get());
        }
        final TypeSerializer<?> serial = this.getOptions().getSerializers().get((com.google.common.reflect.TypeToken<?>)type);
        if (serial != null) {
            return (T)serial.deserialize(type, this);
        }
        if (type.getRawType().isInstance(value)) {
            return type.getRawType().cast(value);
        }
        return this.storeDefault(type, defSupplier.get());
    }
    
    @Override
    public SimpleConfigurationNode setValue(Object newValue) {
        if (newValue instanceof ConfigurationNode) {
            final ConfigurationNode newValueAsNode = (ConfigurationNode)newValue;
            if (newValueAsNode == this) {
                return this;
            }
            if (newValueAsNode.isList()) {
                this.attachIfNecessary();
                final ListConfigValue newList = new ListConfigValue(this);
                synchronized (newValueAsNode) {
                    newList.setValue(newValueAsNode.getChildrenList());
                }
                this.value = newList;
                return this;
            }
            if (newValueAsNode.isMap()) {
                this.attachIfNecessary();
                final MapConfigValue newMap = new MapConfigValue(this);
                synchronized (newValueAsNode) {
                    newMap.setValue(newValueAsNode.getChildrenMap());
                }
                this.value = newMap;
                return this;
            }
            newValue = newValueAsNode.getValue();
        }
        if (newValue == null) {
            if (this.parent == null) {
                this.clear();
            }
            else {
                this.parent.removeChild(this.key);
            }
            return this;
        }
        this.insertNewValue(newValue, false);
        return this;
    }
    
    private void insertNewValue(final Object newValue, final boolean onlyIfNull) {
        this.attachIfNecessary();
        synchronized (this) {
            final ConfigValue oldValue;
            ConfigValue value = oldValue = this.value;
            if (onlyIfNull && !(oldValue instanceof NullConfigValue)) {
                return;
            }
            if (newValue instanceof Collection) {
                if (!(value instanceof ListConfigValue)) {
                    value = new ListConfigValue(this);
                }
            }
            else if (newValue instanceof Map) {
                if (!(value instanceof MapConfigValue)) {
                    value = new MapConfigValue(this);
                }
            }
            else if (!(value instanceof ScalarConfigValue)) {
                value = new ScalarConfigValue(this);
            }
            value.setValue(newValue);
            this.value = value;
        }
    }
    
    @Override
    public ConfigurationNode mergeValuesFrom(final ConfigurationNode other) {
        if (other.isMap()) {
            synchronized (this) {
                final ConfigValue oldValue;
                ConfigValue newValue = oldValue = this.value;
                if (!(oldValue instanceof MapConfigValue)) {
                    if (!(oldValue instanceof NullConfigValue)) {
                        return this;
                    }
                    newValue = new MapConfigValue(this);
                }
                for (final Map.Entry<Object, ? extends ConfigurationNode> ent : other.getChildrenMap().entrySet()) {
                    final SimpleConfigurationNode currentChild = newValue.getChild(ent.getKey());
                    if (currentChild != null && currentChild.getValue() != null && ((ConfigurationNode)ent.getValue()).getValue() == null) {
                        continue;
                    }
                    final SimpleConfigurationNode newChild = this.createNode(ent.getKey());
                    newChild.attached = true;
                    newChild.setValue((Object)ent.getValue());
                    final SimpleConfigurationNode existing = newValue.putChildIfAbsent(ent.getKey(), newChild);
                    if (existing == null) {
                        continue;
                    }
                    existing.mergeValuesFrom(newChild);
                }
                this.value = newValue;
            }
        }
        else if (other.getValue() != null) {
            this.insertNewValue(other.getValue(), true);
        }
        return this;
    }
    
    @Override
    public SimpleConfigurationNode getNode(final Object... path) {
        SimpleConfigurationNode pointer = this;
        for (final Object el : path) {
            pointer = pointer.getChild(el, false);
        }
        return pointer;
    }
    
    @Override
    public SimpleConfigurationNode getNode(final Iterable<?> path) {
        SimpleConfigurationNode pointer = this;
        for (final Object el : path) {
            pointer = pointer.getChild(el, false);
        }
        return pointer;
    }
    
    @Override
    public boolean isVirtual() {
        return !this.attached;
    }
    
    @Override
    public ValueType getValueType() {
        return this.value.getType();
    }
    
    @Override
    public List<? extends SimpleConfigurationNode> getChildrenList() {
        final ConfigValue value = this.value;
        return (List<? extends SimpleConfigurationNode>)((value instanceof ListConfigValue) ? ImmutableList.copyOf((Collection)((ListConfigValue)value).values.get()) : Collections.emptyList());
    }
    
    @Override
    public Map<Object, ? extends SimpleConfigurationNode> getChildrenMap() {
        final ConfigValue value = this.value;
        return (Map<Object, ? extends SimpleConfigurationNode>)((value instanceof MapConfigValue) ? ImmutableMap.copyOf((Map)((MapConfigValue)value).values) : Collections.emptyMap());
    }
    
    @Override
    public boolean isEmpty() {
        return this.value.isEmpty();
    }
    
    protected SimpleConfigurationNode getChild(final Object key, final boolean attach) {
        SimpleConfigurationNode child = this.value.getChild(key);
        if (child == null) {
            if (attach) {
                this.attachIfNecessary();
                final SimpleConfigurationNode existingChild = this.value.putChildIfAbsent(key, child = this.createNode(key));
                if (existingChild != null) {
                    child = existingChild;
                }
                else {
                    this.attachChild(child);
                }
            }
            else {
                child = this.createNode(key);
            }
        }
        return child;
    }
    
    @Override
    public boolean removeChild(final Object key) {
        return detachIfNonNull(this.value.putChild(key, null)) != null;
    }
    
    private static SimpleConfigurationNode detachIfNonNull(final SimpleConfigurationNode node) {
        if (node != null) {
            node.attached = false;
            node.clear();
        }
        return node;
    }
    
    @Deprecated
    @Override
    public SimpleConfigurationNode getAppendedNode() {
        return this.getChild(-1, false);
    }
    
    @Override
    public Object getKey() {
        return this.key;
    }
    
    @Override
    public Object[] getPath() {
        final LinkedList<Object> pathElements = new LinkedList<Object>();
        ConfigurationNode pointer = this;
        if (pointer.getParent() == null) {
            return new Object[0];
        }
        do {
            pathElements.addFirst(pointer.getKey());
        } while ((pointer = pointer.getParent()).getParent() != null);
        return pathElements.toArray();
    }
    
    @Override
    public SimpleConfigurationNode getParent() {
        return this.parent;
    }
    
    @Override
    public ConfigurationOptions getOptions() {
        return this.options;
    }
    
    @Override
    public SimpleConfigurationNode copy() {
        return this.copy(null);
    }
    
    protected SimpleConfigurationNode copy(final SimpleConfigurationNode parent) {
        return new SimpleConfigurationNode(parent, this);
    }
    
    SimpleConfigurationNode getParentEnsureAttached() {
        SimpleConfigurationNode parent = this.parent;
        if (parent.isVirtual()) {
            parent = parent.getParentEnsureAttached().attachChildIfAbsent(parent);
        }
        return this.parent = parent;
    }
    
    protected void attachIfNecessary() {
        if (!this.attached) {
            this.getParentEnsureAttached().attachChild(this);
        }
    }
    
    protected SimpleConfigurationNode createNode(final Object path) {
        return new SimpleConfigurationNode(path, this, this.options);
    }
    
    protected SimpleConfigurationNode attachChildIfAbsent(final SimpleConfigurationNode child) {
        return this.attachChild(child, true);
    }
    
    private void attachChild(final SimpleConfigurationNode child) {
        this.attachChild(child, false);
    }
    
    private SimpleConfigurationNode attachChild(final SimpleConfigurationNode child, final boolean onlyIfAbsent) {
        if (this.isVirtual()) {
            throw new IllegalStateException("This parent is not currently attached. This is an internal state violation.");
        }
        if (!child.getParentEnsureAttached().equals(this)) {
            throw new IllegalStateException("Child " + child + " path is not a direct parent of me (" + this + "), cannot attach");
        }
        ConfigValue newValue;
        final ConfigValue oldValue;
        synchronized (this) {
            oldValue = (newValue = this.value);
            if (!(oldValue instanceof MapConfigValue)) {
                if (child.key instanceof Integer) {
                    if (oldValue instanceof NullConfigValue) {
                        newValue = new ListConfigValue(this);
                    }
                    else if (!(oldValue instanceof ListConfigValue)) {
                        newValue = new ListConfigValue(this, oldValue.getValue());
                    }
                }
                else {
                    newValue = new MapConfigValue(this);
                }
            }
            if (onlyIfAbsent) {
                final SimpleConfigurationNode oldChild = newValue.putChildIfAbsent(child.key, child);
                if (oldChild != null) {
                    return oldChild;
                }
            }
            else {
                detachIfNonNull(newValue.putChild(child.key, child));
            }
            this.value = newValue;
        }
        if (newValue != oldValue) {
            oldValue.clear();
        }
        child.attached = true;
        return child;
    }
    
    protected void clear() {
        synchronized (this) {
            final ConfigValue oldValue = this.value;
            this.value = NullConfigValue.instance();
            oldValue.clear();
        }
    }
    
    @Override
    public <S, T, E extends Exception> T visit(final ConfigurationVisitor<S, T, E> visitor, final S state) throws E, Exception {
        return (T)this.visitInternal((ConfigurationVisitor<Object, Object, Exception>)visitor, state);
    }
    
    @Override
    public <S, T> T visit(final ConfigurationVisitor.Safe<S, T> visitor, final S state) {
        try {
            return this.visitInternal((ConfigurationVisitor<S, T, Exception>)visitor, state);
        }
        catch (final VisitorSafeNoopException e) {
            throw new Error("Exception was thrown on a Safe visitor");
        }
    }
    
    private <S, T, E extends Exception> T visitInternal(final ConfigurationVisitor<S, T, E> visitor, final S state) throws E, Exception {
        visitor.beginVisit(this, state);
        if (!(this.value instanceof NullConfigValue)) {
            final LinkedList<Object> toVisit = new LinkedList<Object>();
            toVisit.add(this);
            Object active;
            while ((active = toVisit.pollFirst()) != null) {
                final SimpleConfigurationNode current = VisitorNodeEnd.popFromVisitor(active, visitor, state);
                if (current == null) {
                    continue;
                }
                visitor.enterNode(current, state);
                final ConfigValue value = current.value;
                if (value instanceof MapConfigValue) {
                    visitor.enterMappingNode(current, state);
                    toVisit.addFirst(new VisitorNodeEnd(current, true));
                    toVisit.addAll(0, ((MapConfigValue)value).values.values());
                }
                else if (value instanceof ListConfigValue) {
                    visitor.enterListNode(current, state);
                    toVisit.addFirst(new VisitorNodeEnd(current, false));
                    toVisit.addAll(0, ((ListConfigValue)value).values.get());
                }
                else {
                    if (!(value instanceof ScalarConfigValue)) {
                        throw new IllegalStateException("Unknown value type " + value.getClass());
                    }
                    visitor.enterScalarNode(current, state);
                }
            }
        }
        return visitor.endVisit(state);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SimpleConfigurationNode)) {
            return false;
        }
        final SimpleConfigurationNode that = (SimpleConfigurationNode)o;
        return Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.key) ^ Objects.hashCode(this.value);
    }
    
    @Override
    public String toString() {
        return "AbstractConfigurationNode{key=" + this.key + ", value=" + this.value + '}';
    }
}
