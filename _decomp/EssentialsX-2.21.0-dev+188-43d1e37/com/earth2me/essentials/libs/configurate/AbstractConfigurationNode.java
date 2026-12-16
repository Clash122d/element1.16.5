// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate;

import com.earth2me.essentials.libs.configurate.util.UnmodifiableCollections;
import java.util.LinkedList;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import com.earth2me.essentials.libs.configurate.serialize.TypeSerializer;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import java.util.function.Supplier;
import java.lang.reflect.AnnotatedType;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Objects;
import java.util.Map;

abstract class AbstractConfigurationNode<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>> implements ScopedConfigurationNode<N>
{
    private final ConfigurationOptions options;
    volatile boolean attached;
    volatile Object key;
    private A parent;
    volatile ConfigValue<N, A> value;
    final Map<RepresentationHint<?>, Object> hints;
    
    protected AbstractConfigurationNode(final Object key, final A parent, final ConfigurationOptions options) {
        Objects.requireNonNull(options, "options");
        if (key == null != (parent == null)) {
            throw new IllegalArgumentException("A node's key and parent must share the same nullability status");
        }
        this.key = key;
        this.options = options;
        this.parent = parent;
        this.value = (ConfigValue<N, A>)NullConfigValue.instance();
        this.hints = new ConcurrentHashMap<RepresentationHint<?>, Object>();
        if (parent == null) {
            this.attached = true;
        }
    }
    
    protected AbstractConfigurationNode(final A parent, final A copyOf) {
        this.options = copyOf.options();
        this.attached = true;
        this.key = copyOf.key;
        this.parent = parent;
        this.value = copyOf.value.copy(this.implSelf());
        this.hints = new ConcurrentHashMap<RepresentationHint<?>, Object>(copyOf.hints);
    }
    
    static <V> V storeDefault(final ConfigurationNode node, final Type type, final V defValue) throws SerializationException {
        Objects.requireNonNull(defValue, "defValue");
        if (node.options().shouldCopyDefaults()) {
            node.set(type, defValue);
        }
        return defValue;
    }
    
    static <V> V storeDefault(final ConfigurationNode node, final AnnotatedType type, final V defValue) throws SerializationException {
        Objects.requireNonNull(defValue, "defValue");
        if (node.options().shouldCopyDefaults()) {
            node.set(type, defValue);
        }
        return defValue;
    }
    
    @Override
    public final Object get(final AnnotatedType type) throws SerializationException {
        return this.get0(type, true);
    }
    
    @Override
    public final Object get(final AnnotatedType type, final Object def) throws SerializationException {
        final Object value = this.get0(type, false);
        return (value == null) ? storeDefault(this, type, def) : value;
    }
    
    @Override
    public final Object get(final AnnotatedType type, final Supplier<?> defSupplier) throws SerializationException {
        final Object value = this.get0(type, false);
        return (value == null) ? storeDefault(this, type, defSupplier.get()) : value;
    }
    
    @Override
    public final Object get(final Type type) throws SerializationException {
        return this.get0(type, true);
    }
    
    @Override
    public final Object get(final Type type, final Object def) throws SerializationException {
        final Object value = this.get0(type, false);
        return (value == null) ? storeDefault(this, type, def) : value;
    }
    
    @Override
    public final Object get(final Type type, final Supplier<?> defSupplier) throws SerializationException {
        final Object value = this.get0(type, false);
        return (value == null) ? storeDefault(this, type, defSupplier.get()) : value;
    }
    
    final Object get0(final Type type, final boolean doImplicitInit) throws SerializationException {
        Objects.requireNonNull(type, "type");
        if (GenericTypeReflector.isMissingTypeParameters(type)) {
            throw new SerializationException(this, type, "Raw types are not supported");
        }
        final TypeSerializer<?> serial = this.options().serializers().get(type);
        if (this.value instanceof NullConfigValue) {
            if (serial != null && doImplicitInit && this.options().implicitInitialization()) {
                final Object emptyValue = serial.emptyValue(type, this.options);
                if (emptyValue != null) {
                    return storeDefault(this, type, emptyValue);
                }
            }
            return null;
        }
        if (serial == null) {
            final Object value = this.raw();
            final Class<?> erasure = GenericTypeReflector.erase(type);
            if (erasure.isInstance(value)) {
                return value;
            }
            return null;
        }
        else {
            try {
                return serial.deserialize(type, this.self());
            }
            catch (final SerializationException ex) {
                ex.initPath(this::path);
                ex.initType(type);
                throw ex;
            }
        }
    }
    
    final Object get0(final AnnotatedType type, final boolean doImplicitInit) throws SerializationException {
        Objects.requireNonNull(type, "type");
        if (GenericTypeReflector.isMissingTypeParameters(type.getType())) {
            throw new SerializationException(this, type, "Raw types are not supported");
        }
        final TypeSerializer<?> serial = this.options().serializers().get(type);
        if (this.value instanceof NullConfigValue) {
            if (serial != null && doImplicitInit && this.options().implicitInitialization()) {
                final Object emptyValue = serial.emptyValue(type, this.options);
                if (emptyValue != null) {
                    return storeDefault(this, type, emptyValue);
                }
            }
            return null;
        }
        if (serial == null) {
            final Object value = this.raw();
            final Class<?> erasure = GenericTypeReflector.erase(type.getType());
            if (erasure.isInstance(value)) {
                return value;
            }
            return null;
        }
        else {
            try {
                return serial.deserialize(type, this);
            }
            catch (final SerializationException ex) {
                ex.initPath(this::path);
                ex.initType(type);
                throw ex;
            }
        }
    }
    
    @Override
    public final N set(final Object newValue) throws SerializationException {
        if (newValue instanceof ConfigurationNode) {
            this.from((ConfigurationNode)newValue);
            return this.self();
        }
        if (newValue == null) {
            final Object key = this.key;
            if (this.parent == null || key == null) {
                this.clear();
            }
            else {
                this.parent.removeChild(key);
            }
            return this.self();
        }
        if (newValue instanceof Collection || newValue instanceof Map) {
            this.insertNewValue(newValue, false);
            return this.self();
        }
        return this.set((Type)newValue.getClass(), newValue);
    }
    
    @Override
    public N from(final ConfigurationNode that) {
        if (that == this) {
            return this.self();
        }
        this.hints.clear();
        this.hints.putAll(that.ownHints());
        if (that.isList()) {
            this.attachIfNecessary();
            final ListConfigValue<N, A> newList = new ListConfigValue<N, A>(this.implSelf());
            synchronized (that) {
                final List<? extends ConfigurationNode> children = that.childrenList();
                for (int i = 0; i < children.size(); ++i) {
                    final A node = this.createNode(i);
                    node.attached = true;
                    node.from((ConfigurationNode)children.get(i));
                    newList.putChild(i, node);
                }
            }
            this.value = newList;
        }
        else if (that.isMap()) {
            this.attachIfNecessary();
            final MapConfigValue<N, A> newMap = new MapConfigValue<N, A>(this.implSelf());
            synchronized (that) {
                for (final Map.Entry<Object, ? extends ConfigurationNode> entry : that.childrenMap().entrySet()) {
                    final A node = this.createNode(entry.getKey());
                    node.attached = true;
                    node.from((ConfigurationNode)entry.getValue());
                    newMap.putChild(entry.getKey(), node);
                }
            }
            this.value = newMap;
        }
        else {
            this.raw(that.raw());
        }
        return this.self();
    }
    
    private void insertNewValue(final Object newValue, final boolean onlyIfNull) {
        if (newValue instanceof ConfigurationNode) {
            throw new IllegalArgumentException("Cannot set a node as the raw value of another node");
        }
        this.attachIfNecessary();
        synchronized (this) {
            final ConfigValue<N, A> oldValue;
            ConfigValue<N, A> value = oldValue = this.value;
            if (onlyIfNull && !(oldValue instanceof NullConfigValue)) {
                return;
            }
            if (newValue instanceof Collection) {
                if (!(value instanceof ListConfigValue)) {
                    value = new ListConfigValue<N, A>(this.implSelf());
                }
            }
            else if (newValue instanceof Map) {
                if (!(value instanceof MapConfigValue)) {
                    value = new MapConfigValue<N, A>(this.implSelf());
                }
            }
            else if (!(value instanceof ScalarConfigValue)) {
                value = new ScalarConfigValue<N, A>(this.implSelf());
            }
            value.set(newValue);
            this.value = value;
        }
    }
    
    @Override
    public N mergeFrom(final ConfigurationNode other) {
        if ((this.virtual() || this.empty()) && !other.virtual()) {
            return this.from(other);
        }
        this.hints.putAll(other.ownHints());
        if (other.isMap()) {
            synchronized (this) {
                final ConfigValue<N, A> oldValue;
                ConfigValue<N, A> newValue = oldValue = this.value;
                if (!(oldValue instanceof MapConfigValue)) {
                    if (!(oldValue instanceof NullConfigValue)) {
                        return this.self();
                    }
                    newValue = new MapConfigValue<N, A>(this.implSelf());
                }
                for (final Map.Entry<Object, ? extends ConfigurationNode> ent : other.childrenMap().entrySet()) {
                    final A currentChild = newValue.child(ent.getKey());
                    if (currentChild != null && currentChild.raw() != null && ((ConfigurationNode)ent.getValue()).raw() == null) {
                        continue;
                    }
                    final A newChild = this.createNode(ent.getKey());
                    newChild.attached = true;
                    newChild.from((ConfigurationNode)ent.getValue());
                    final A existing = newValue.putChildIfAbsent(ent.getKey(), newChild);
                    if (existing == null) {
                        continue;
                    }
                    existing.mergeFrom((ConfigurationNode)newChild);
                }
                this.value = newValue;
            }
        }
        else if (other.isList()) {
            if (this.virtual()) {
                this.from(other);
            }
        }
        else if (other.rawScalar() != null) {
            this.insertNewValue(other.rawScalar(), true);
        }
        return this.self();
    }
    
    @Override
    public final Object raw() {
        return this.value.get();
    }
    
    @Override
    public final N raw(final Object newValue) {
        if (newValue == null) {
            final Object key = this.key;
            if (this.parent == null || key == null) {
                this.clear();
            }
            else {
                this.parent.removeChild(key);
            }
        }
        else {
            this.insertNewValue(newValue, false);
        }
        return this.self();
    }
    
    @Override
    public final Object rawScalar() {
        final ConfigValue<N, A> value = this.value;
        if (value instanceof ScalarConfigValue) {
            return value.get();
        }
        return null;
    }
    
    @Override
    public final N node(final Object... path) {
        A pointer = this.implSelf();
        for (final Object el : path) {
            pointer = pointer.child(Objects.requireNonNull(el, () -> "element in path " + Arrays.toString(path)), false);
        }
        return pointer.self();
    }
    
    @Override
    public final N node(final Iterable<?> path) {
        A pointer = this.implSelf();
        for (final Object el : path) {
            pointer = pointer.child(Objects.requireNonNull(el, () -> "element in path " + path), false);
        }
        return pointer.self();
    }
    
    @Override
    public final boolean hasChild(final Object... path) {
        A pointer = this.implSelf();
        for (final Object el : path) {
            final A child = pointer.value.child(Objects.requireNonNull(el, () -> "element in path " + Arrays.toString(path)));
            if (child == null) {
                return false;
            }
            pointer = child;
        }
        return true;
    }
    
    @Override
    public final boolean hasChild(final Iterable<?> path) {
        A pointer = this.implSelf();
        for (final Object el : path) {
            final A child = pointer.value.child(Objects.requireNonNull(el, () -> "element in path " + path));
            if (child == null) {
                return false;
            }
            pointer = child;
        }
        return true;
    }
    
    @Override
    public final boolean virtual() {
        return !this.attached;
    }
    
    @Override
    public boolean isNull() {
        return this.value instanceof NullConfigValue;
    }
    
    @Override
    public final boolean isList() {
        return this.value instanceof ListConfigValue;
    }
    
    @Override
    public final boolean isMap() {
        return this.value instanceof MapConfigValue;
    }
    
    @Override
    public final List<N> childrenList() {
        final ConfigValue<N, A> value = this.value;
        return (value instanceof ListConfigValue) ? ((ListConfigValue)value).unwrapped() : Collections.emptyList();
    }
    
    @Override
    public final Map<Object, N> childrenMap() {
        final ConfigValue<N, A> value = this.value;
        return (value instanceof MapConfigValue) ? ((MapConfigValue)value).unwrapped() : Collections.emptyMap();
    }
    
    @Override
    public boolean empty() {
        return this.value.isEmpty();
    }
    
    protected final A child(final Object key, final boolean attach) {
        A child = this.value.child(key);
        if (child == null) {
            if (attach) {
                this.attachIfNecessary();
                final A existingChild = this.value.putChildIfAbsent(key, child = this.createNode(key));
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
    public final boolean removeChild(final Object key) {
        return detachIfNonNull(this.value.putChild(key, null)) != null;
    }
    
    private static <N extends ScopedConfigurationNode<N>, T extends AbstractConfigurationNode<N, T>> T detachIfNonNull(final T node) {
        if (node != null) {
            node.attached = false;
            node.clear();
        }
        return node;
    }
    
    @Override
    public final N appendListNode() {
        return this.child(ListConfigValue.UNALLOCATED_IDX, false).self();
    }
    
    @Override
    public final Object key() {
        return this.key;
    }
    
    @Override
    public final NodePath path() {
        N pointer = this.self();
        if (pointer.parent() == null) {
            return NodePath.path();
        }
        final Deque<Object> pathElements = new ArrayDeque<Object>();
        do {
            pathElements.addFirst(pointer.key());
            pointer = Objects.requireNonNull(pointer.parent());
        } while (pointer.parent() != null);
        return NodePath.of(pathElements);
    }
    
    @Override
    public final N parent() {
        final A parent = this.parent;
        return (N)((parent == null) ? null : parent.self());
    }
    
    @Override
    public final ConfigurationOptions options() {
        return this.options;
    }
    
    @Override
    public final N copy() {
        return this.copy(null).self();
    }
    
    protected abstract A copy(final A parent);
    
    final A parentEnsureAttached() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        com/earth2me/essentials/libs/configurate/AbstractConfigurationNode.parent:Lcom/earth2me/essentials/libs/configurate/AbstractConfigurationNode;
        //     4: astore_1        /* parent */
        //     5: aload_1         /* parent */
        //     6: ifnull          25
        //     9: aload_1         /* parent */
        //    10: invokevirtual   com/earth2me/essentials/libs/configurate/AbstractConfigurationNode.virtual:()Z
        //    13: ifeq            25
        //    16: aload_1         /* parent */
        //    17: invokevirtual   com/earth2me/essentials/libs/configurate/AbstractConfigurationNode.parentEnsureAttached:()Lcom/earth2me/essentials/libs/configurate/AbstractConfigurationNode;
        //    20: aload_1         /* parent */
        //    21: invokevirtual   com/earth2me/essentials/libs/configurate/AbstractConfigurationNode.attachChildIfAbsent:(Lcom/earth2me/essentials/libs/configurate/AbstractConfigurationNode;)Lcom/earth2me/essentials/libs/configurate/AbstractConfigurationNode;
        //    24: astore_1        /* parent */
        //    25: aload_0         /* this */
        //    26: aload_1         /* parent */
        //    27: dup_x1         
        //    28: putfield        com/earth2me/essentials/libs/configurate/AbstractConfigurationNode.parent:Lcom/earth2me/essentials/libs/configurate/AbstractConfigurationNode;
        //    31: areturn        
        //    Signature:
        //  ()TA;
        //    RuntimeVisibleTypeAnnotations: 00 01 14 00 00 1E 00 00
        //    StackMapTable: 00 01 FC 00 19 07 00 02
        //    RuntimeVisibleTypeAnnotations: 00 01 40 00 01 00 05 00 1B 00 01 00 00 1E 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.UnsupportedOperationException: The requested operation is not supported.
        //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
        //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:892)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected final void attachIfNecessary() {
        if (!this.attached) {
            final A parent = this.parentEnsureAttached();
            if (parent != null) {
                parent.attachChild(this.implSelf());
            }
        }
    }
    
    protected final A attachChildIfAbsent(final A child) {
        return this.attachChild(child, true);
    }
    
    final void attachChild(final A child) {
        this.attachChild(child, false);
    }
    
    private A attachChild(final A child, final boolean onlyIfAbsent) {
        if (this.virtual()) {
            throw new IllegalStateException("This parent is not currently attached. This is an internal state violation.");
        }
        if (!Objects.equals(((AbstractConfigurationNode<N, Object>)child).parentEnsureAttached(), this)) {
            throw new IllegalStateException("Child " + child + " path is not a direct parent of me (" + this.path() + "), cannot attach");
        }
        ConfigValue<N, A> newValue;
        final ConfigValue<N, A> oldValue;
        synchronized (this) {
            oldValue = (newValue = this.value);
            if (oldValue instanceof MapConfigValue) {
                if (child.key == ListConfigValue.UNALLOCATED_IDX) {
                    newValue = new ListConfigValue<N, A>(this.implSelf());
                }
            }
            else if (ListConfigValue.likelyNewListKey(child.key) || ListConfigValue.likelyListKey(oldValue, child.key)) {
                if (oldValue instanceof NullConfigValue) {
                    newValue = new ListConfigValue<N, A>(this.implSelf());
                }
                else if (!(oldValue instanceof ListConfigValue)) {
                    newValue = new ListConfigValue<N, A>(this.implSelf(), oldValue.get());
                }
            }
            else {
                newValue = new MapConfigValue<N, A>(this.implSelf());
            }
            final Object childKey = child.key;
            if (childKey == null) {
                throw new IllegalArgumentException("Cannot attach a child with null key");
            }
            if (onlyIfAbsent) {
                final A oldChild = newValue.putChildIfAbsent(childKey, child);
                if (oldChild != null) {
                    return oldChild;
                }
            }
            else {
                detachIfNonNull(newValue.putChild(childKey, child));
            }
            this.value = newValue;
        }
        if (newValue != oldValue) {
            oldValue.clear();
        }
        child.attached = true;
        return child;
    }
    
    protected final void clear() {
        synchronized (this) {
            final ConfigValue<N, A> oldValue = this.value;
            this.value = (ConfigValue<N, A>)NullConfigValue.instance();
            oldValue.clear();
        }
    }
    
    @Override
    public final <S, T, E extends Exception> T visit(final ConfigurationVisitor<S, T, E> visitor, final S state) throws E, Exception {
        return (T)this.visitInternal((ConfigurationVisitor<Object, Object, Exception>)visitor, state);
    }
    
    @Override
    public final <S, T> T visit(final ConfigurationVisitor.Safe<S, T> visitor, final S state) {
        try {
            return this.visitInternal((ConfigurationVisitor<S, T, Exception>)visitor, state);
        }
        catch (final VisitorSafeNoopException ex) {
            throw new AssertionError("Exception was thrown on a Safe visitor", ex);
        }
    }
    
    private <S, T, E extends Exception> T visitInternal(final ConfigurationVisitor<S, T, E> visitor, final S state) throws E, Exception {
        visitor.beginVisit(this.self(), state);
        if (!(this.value instanceof NullConfigValue)) {
            final LinkedList<Object> toVisit = new LinkedList<Object>();
            toVisit.add(this);
            Object active;
            while ((active = toVisit.pollFirst()) != null) {
                final A current = VisitorNodeEnd.popFromVisitor(active, visitor, state);
                if (current == null) {
                    continue;
                }
                try {
                    visitor.enterNode(((ScopedConfigurationNode<ConfigurationNode>)current).self(), state);
                    final ConfigValue<N, A> value = current.value;
                    if (value instanceof MapConfigValue) {
                        visitor.enterMappingNode(((ScopedConfigurationNode<ConfigurationNode>)current).self(), state);
                        toVisit.addFirst(new VisitorNodeEnd(current, true));
                        toVisit.addAll(0, ((MapConfigValue)value).values.values());
                    }
                    else if (value instanceof ListConfigValue) {
                        visitor.enterListNode(((ScopedConfigurationNode<ConfigurationNode>)current).self(), state);
                        toVisit.addFirst(new VisitorNodeEnd(current, false));
                        toVisit.addAll(0, ((ListConfigValue)value).values);
                    }
                    else if (value instanceof ScalarConfigValue) {
                        visitor.enterScalarNode(((ScopedConfigurationNode<ConfigurationNode>)current).self(), state);
                    }
                    else {
                        if (!(value instanceof NullConfigValue)) {
                            throw new IllegalStateException("Unknown value type " + value.getClass() + " at " + current.path());
                        }
                        continue;
                    }
                }
                catch (final Exception ex) {
                    if (ex instanceof ConfigurateException) {
                        final ConfigurateException ex2 = (ConfigurateException)ex;
                        final AbstractConfigurationNode<N, A> obj = current;
                        Objects.requireNonNull(obj);
                        ex2.initPath(obj::path);
                    }
                    throw ex;
                }
            }
        }
        return visitor.endVisit(state);
    }
    
    @Override
    public final <V> N hint(final RepresentationHint<V> hint, final V value) {
        if (value == null) {
            this.hints.remove(hint);
        }
        else {
            this.hints.put(hint, value);
        }
        return this.self();
    }
    
    @Override
    public final <V> V hint(final RepresentationHint<V> hint) {
        final Object value = this.hints.get(hint);
        if (value != null) {
            return (V)value;
        }
        final A parent = this.parent;
        if (parent != null && hint.inheritable()) {
            return (V)parent.hint((RepresentationHint<Object>)hint);
        }
        return hint.defaultValue();
    }
    
    @Override
    public final <V> V ownHint(final RepresentationHint<V> hint) {
        return (V)this.hints.get(hint);
    }
    
    @Override
    public final Map<RepresentationHint<?>, ?> ownHints() {
        return UnmodifiableCollections.copyOf((Map<RepresentationHint<?>, ?>)this.hints);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AbstractConfigurationNode)) {
            return false;
        }
        final AbstractConfigurationNode<?, ?> that = (AbstractConfigurationNode<?, ?>)o;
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
    
    protected abstract A createNode(final Object path);
    
    protected abstract A implSelf();
}
