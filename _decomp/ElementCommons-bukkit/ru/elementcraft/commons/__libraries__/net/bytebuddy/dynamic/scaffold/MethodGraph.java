// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.LinkedHashMap;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public interface MethodGraph
{
    Node locate(final MethodDescription.SignatureToken p0);
    
    NodeList listNodes();
    
    public enum Empty implements Linked, Compiler
    {
        INSTANCE;
        
        public Node locate(final MethodDescription.SignatureToken token) {
            return Node.Unresolved.INSTANCE;
        }
        
        public NodeList listNodes() {
            return new NodeList(Collections.emptyList());
        }
        
        public MethodGraph getSuperClassGraph() {
            return this;
        }
        
        public MethodGraph getInterfaceGraph(final TypeDescription typeDescription) {
            return this;
        }
        
        public Linked compile(final TypeDefinition typeDefinition) {
            return this;
        }
        
        @Deprecated
        public Linked compile(final TypeDescription typeDescription) {
            return this;
        }
        
        public Linked compile(final TypeDefinition typeDefinition, final TypeDescription viewPoint) {
            return this;
        }
        
        @Deprecated
        public Linked compile(final TypeDescription typeDefinition, final TypeDescription viewPoint) {
            return this;
        }
    }
    
    @SuppressFBWarnings(value = { "IC_SUPERCLASS_USES_SUBCLASS_DURING_INITIALIZATION" }, justification = "Safe initialization is implied.")
    public interface Compiler
    {
        public static final Compiler DEFAULT = Default.forJavaHierarchy();
        
        Linked compile(final TypeDefinition p0);
        
        @Deprecated
        Linked compile(final TypeDescription p0);
        
        Linked compile(final TypeDefinition p0, final TypeDescription p1);
        
        @Deprecated
        Linked compile(final TypeDescription p0, final TypeDescription p1);
        
        public enum ForDeclaredMethods implements Compiler
        {
            INSTANCE;
            
            public Linked compile(final TypeDefinition typeDefinition) {
                return this.compile(typeDefinition, typeDefinition.asErasure());
            }
            
            @Deprecated
            public Linked compile(final TypeDescription typeDescription) {
                return this.compile((TypeDefinition)typeDescription, typeDescription);
            }
            
            public Linked compile(final TypeDefinition typeDefinition, final TypeDescription viewPoint) {
                final LinkedHashMap<MethodDescription.SignatureToken, Node> nodes = new LinkedHashMap<MethodDescription.SignatureToken, Node>();
                for (final MethodDescription methodDescription : typeDefinition.getDeclaredMethods().filter(ElementMatchers.isVirtual().and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isBridge())).and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(viewPoint)))) {
                    nodes.put(methodDescription.asSignatureToken(), new Node.Simple(methodDescription));
                }
                return new Linked.Delegation(new Simple(nodes), Empty.INSTANCE, Collections.emptyMap());
            }
            
            @Deprecated
            public Linked compile(final TypeDescription typeDefinition, final TypeDescription viewPoint) {
                return this.compile((TypeDefinition)typeDefinition, viewPoint);
            }
        }
        
        public abstract static class AbstractBase implements Compiler
        {
            public Linked compile(final TypeDefinition typeDefinition) {
                return this.compile(typeDefinition, typeDefinition.asErasure());
            }
            
            @Deprecated
            public Linked compile(final TypeDescription typeDescription) {
                return this.compile((TypeDefinition)typeDescription, typeDescription);
            }
            
            @Deprecated
            public Linked compile(final TypeDescription typeDefinition, final TypeDescription viewPoint) {
                return this.compile((TypeDefinition)typeDefinition, viewPoint);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Default<T> extends AbstractBase
        {
            private final Harmonizer<T> harmonizer;
            private final Merger merger;
            private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
            private final ElementMatcher<? super MethodDescription> matcher;
            
            protected Default(final Harmonizer<T> harmonizer, final Merger merger, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                this(harmonizer, merger, visitor, ElementMatchers.any());
            }
            
            public Default(final Harmonizer<T> harmonizer, final Merger merger, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor, final ElementMatcher<? super MethodDescription> matcher) {
                this.harmonizer = harmonizer;
                this.merger = merger;
                this.visitor = visitor;
                this.matcher = matcher;
            }
            
            public static <S> Compiler of(final Harmonizer<S> harmonizer, final Merger merger) {
                return new Default<Object>(harmonizer, merger, TypeDescription.Generic.Visitor.Reifying.INITIATING);
            }
            
            public static <S> Compiler of(final Harmonizer<S> harmonizer, final Merger merger, final ElementMatcher<? super MethodDescription> matcher) {
                return new Default<Object>(harmonizer, merger, TypeDescription.Generic.Visitor.Reifying.INITIATING, matcher);
            }
            
            public static <S> Compiler of(final Harmonizer<S> harmonizer, final Merger merger, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                return new Default<Object>(harmonizer, merger, visitor);
            }
            
            public static Compiler forJavaHierarchy() {
                return of((Harmonizer<Object>)Harmonizer.ForJavaMethod.INSTANCE, Merger.Directional.LEFT);
            }
            
            public static Compiler forJVMHierarchy() {
                return of((Harmonizer<Object>)Harmonizer.ForJVMMethod.INSTANCE, Merger.Directional.LEFT);
            }
            
            public Linked compile(final TypeDefinition typeDefinition, final TypeDescription viewPoint) {
                final Map<TypeDefinition, Key.Store<T>> snapshots = new HashMap<TypeDefinition, Key.Store<T>>();
                final Key.Store<?> rootStore = this.doAnalyze(typeDefinition, (Map<TypeDefinition, Key.Store<?>>)snapshots, ElementMatchers.isVirtual().and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(viewPoint)).and((ElementMatcher<? super Object>)this.matcher));
                final TypeDescription.Generic superClass = typeDefinition.getSuperClass();
                final List<TypeDescription.Generic> interfaceTypes = typeDefinition.getInterfaces();
                final Map<TypeDescription, MethodGraph> interfaceGraphs = new HashMap<TypeDescription, MethodGraph>();
                for (final TypeDescription.Generic interfaceType : interfaceTypes) {
                    final Key.Store<T> store = snapshots.get(interfaceType);
                    if (store == null) {
                        throw new IllegalStateException("Failed to resolve interface type " + interfaceType + " from " + snapshots.keySet());
                    }
                    interfaceGraphs.put(interfaceType.asErasure(), store.asGraph(this.merger));
                }
                Key.Store<T> store2;
                if (superClass == null) {
                    store2 = null;
                }
                else {
                    store2 = snapshots.get(superClass);
                    if (store2 == null) {
                        throw new IllegalStateException("Failed to resolve super class " + superClass + " from " + snapshots.keySet());
                    }
                }
                return new Linked.Delegation(rootStore.asGraph(this.merger), (store2 == null) ? Empty.INSTANCE : store2.asGraph(this.merger), interfaceGraphs);
            }
            
            protected Key.Store<T> analyze(final TypeDefinition typeDefinition, final TypeDefinition key, final Map<TypeDefinition, Key.Store<T>> snapshots, final ElementMatcher<? super MethodDescription> relevanceMatcher) {
                Key.Store<T> store = snapshots.get(key);
                if (store == null) {
                    store = this.doAnalyze(typeDefinition, snapshots, relevanceMatcher);
                    snapshots.put(key, store);
                }
                return store;
            }
            
            protected Key.Store<T> analyzeNullable(@MaybeNull final TypeDescription.Generic typeDescription, final Map<TypeDefinition, Key.Store<T>> snapshots, final ElementMatcher<? super MethodDescription> relevanceMatcher) {
                return (typeDescription == null) ? new Key.Store<T>() : this.analyze(typeDescription.accept((TypeDescription.Generic.Visitor<TypeDefinition>)this.visitor), typeDescription, snapshots, relevanceMatcher);
            }
            
            protected Key.Store<T> doAnalyze(final TypeDefinition typeDefinition, final Map<TypeDefinition, Key.Store<T>> snapshots, final ElementMatcher<? super MethodDescription> relevanceMatcher) {
                final Key.Store<T> store = this.analyzeNullable(typeDefinition.getSuperClass(), snapshots, relevanceMatcher);
                Key.Store<T> interfaceStore = new Key.Store<T>();
                for (final TypeDescription.Generic interfaceType : typeDefinition.getInterfaces()) {
                    interfaceStore = interfaceStore.combineWith(this.analyze(interfaceType.accept((TypeDescription.Generic.Visitor<TypeDefinition>)this.visitor), interfaceType, snapshots, relevanceMatcher));
                }
                return store.inject(interfaceStore).registerTopLevel(typeDefinition.getDeclaredMethods().filter(relevanceMatcher), this.harmonizer);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.harmonizer.equals(((Default)o).harmonizer) && this.merger.equals(((Default)o).merger) && this.visitor.equals(((Default)o).visitor) && this.matcher.equals(((Default)o).matcher));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.harmonizer.hashCode()) * 31 + this.merger.hashCode()) * 31 + this.visitor.hashCode()) * 31 + this.matcher.hashCode();
            }
            
            protected abstract static class Key<S>
            {
                protected final String internalName;
                protected final int parameterCount;
                
                protected Key(final String internalName, final int parameterCount) {
                    this.internalName = internalName;
                    this.parameterCount = parameterCount;
                }
                
                protected abstract Set<S> getIdentifiers();
                
                @Override
                public int hashCode() {
                    return this.internalName.hashCode() + 31 * this.parameterCount;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Key)) {
                        return false;
                    }
                    final Key<?> key = (Key<?>)other;
                    return this.internalName.equals(key.internalName) && this.parameterCount == key.parameterCount && !Collections.disjoint(this.getIdentifiers(), key.getIdentifiers());
                }
                
                protected static class Harmonized<V> extends Key<V>
                {
                    private final Map<V, Set<MethodDescription.TypeToken>> identifiers;
                    
                    protected Harmonized(final String internalName, final int parameterCount, final Map<V, Set<MethodDescription.TypeToken>> identifiers) {
                        super(internalName, parameterCount);
                        this.identifiers = identifiers;
                    }
                    
                    protected static <Q> Harmonized<Q> of(final MethodDescription methodDescription, final Harmonizer<Q> harmonizer) {
                        final MethodDescription.TypeToken typeToken = methodDescription.asTypeToken();
                        return new Harmonized<Q>(methodDescription.getInternalName(), methodDescription.getParameters().size(), (Map<Q, Set<MethodDescription.TypeToken>>)Collections.singletonMap(harmonizer.harmonize(typeToken), Collections.emptySet()));
                    }
                    
                    protected Detached detach(final MethodDescription.TypeToken typeToken) {
                        final Set<MethodDescription.TypeToken> identifiers = new HashSet<MethodDescription.TypeToken>();
                        for (final Set<MethodDescription.TypeToken> typeTokens : this.identifiers.values()) {
                            identifiers.addAll(typeTokens);
                        }
                        identifiers.add(typeToken);
                        return new Detached(this.internalName, this.parameterCount, identifiers);
                    }
                    
                    protected Harmonized<V> combineWith(final Harmonized<V> key) {
                        final Map<V, Set<MethodDescription.TypeToken>> identifiers = new HashMap<V, Set<MethodDescription.TypeToken>>((Map<? extends V, ? extends Set<MethodDescription.TypeToken>>)this.identifiers);
                        for (final Map.Entry<V, Set<MethodDescription.TypeToken>> entry : key.identifiers.entrySet()) {
                            Set<MethodDescription.TypeToken> typeTokens = identifiers.get(entry.getKey());
                            if (typeTokens == null) {
                                identifiers.put(entry.getKey(), entry.getValue());
                            }
                            else {
                                typeTokens = new HashSet<MethodDescription.TypeToken>(typeTokens);
                                typeTokens.addAll(entry.getValue());
                                identifiers.put(entry.getKey(), typeTokens);
                            }
                        }
                        return new Harmonized<V>(this.internalName, this.parameterCount, identifiers);
                    }
                    
                    protected Harmonized<V> extend(final MethodDescription.InDefinedShape methodDescription, final Harmonizer<V> harmonizer) {
                        final Map<V, Set<MethodDescription.TypeToken>> identifiers = new HashMap<V, Set<MethodDescription.TypeToken>>((Map<? extends V, ? extends Set<MethodDescription.TypeToken>>)this.identifiers);
                        final MethodDescription.TypeToken typeToken = methodDescription.asTypeToken();
                        final V identifier = harmonizer.harmonize(typeToken);
                        Set<MethodDescription.TypeToken> typeTokens = identifiers.get(identifier);
                        if (typeTokens == null) {
                            identifiers.put(identifier, Collections.singleton(typeToken));
                        }
                        else {
                            typeTokens = new HashSet<MethodDescription.TypeToken>(typeTokens);
                            typeTokens.add(typeToken);
                            identifiers.put(identifier, typeTokens);
                        }
                        return new Harmonized<V>(this.internalName, this.parameterCount, identifiers);
                    }
                    
                    @Override
                    protected Set<V> getIdentifiers() {
                        return this.identifiers.keySet();
                    }
                }
                
                protected static class Detached extends Key<MethodDescription.TypeToken>
                {
                    private final Set<MethodDescription.TypeToken> identifiers;
                    
                    protected Detached(final String internalName, final int parameterCount, final Set<MethodDescription.TypeToken> identifiers) {
                        super(internalName, parameterCount);
                        this.identifiers = identifiers;
                    }
                    
                    protected static Detached of(final MethodDescription.SignatureToken token) {
                        return new Detached(token.getName(), token.getParameterTypes().size(), Collections.singleton(token.asTypeToken()));
                    }
                    
                    @Override
                    protected Set<MethodDescription.TypeToken> getIdentifiers() {
                        return this.identifiers;
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Store<V>
                {
                    private final LinkedHashMap<Harmonized<V>, Entry<V>> entries;
                    
                    protected Store() {
                        this((LinkedHashMap)new LinkedHashMap());
                    }
                    
                    private Store(final LinkedHashMap<Harmonized<V>, Entry<V>> entries) {
                        this.entries = entries;
                    }
                    
                    private static <W> Entry<W> combine(final Entry<W> left, final Entry<W> right) {
                        final Set<MethodDescription> leftMethods = left.getCandidates();
                        final Set<MethodDescription> rightMethods = right.getCandidates();
                        final LinkedHashSet<MethodDescription> combined = new LinkedHashSet<MethodDescription>();
                        combined.addAll((Collection<?>)leftMethods);
                        combined.addAll((Collection<?>)rightMethods);
                        for (final MethodDescription leftMethod : leftMethods) {
                            final TypeDescription leftType = leftMethod.getDeclaringType().asErasure();
                            for (final MethodDescription rightMethod : rightMethods) {
                                final TypeDescription rightType = rightMethod.getDeclaringType().asErasure();
                                if (leftType.equals(rightType)) {
                                    break;
                                }
                                if (leftType.isAssignableTo(rightType)) {
                                    combined.remove(rightMethod);
                                    break;
                                }
                                if (leftType.isAssignableFrom(rightType)) {
                                    combined.remove(leftMethod);
                                    break;
                                }
                            }
                        }
                        final Harmonized<W> key = left.getKey().combineWith(right.getKey());
                        final Visibility visibility = left.getVisibility().expandTo(right.getVisibility());
                        return (Entry<W>)((combined.size() == 1) ? new Entry.Resolved<W>((Harmonized<Object>)key, combined.iterator().next(), visibility, false) : new Entry.Ambiguous<W>((Harmonized<Object>)key, combined, visibility));
                    }
                    
                    protected Store<V> registerTopLevel(final List<? extends MethodDescription> methodDescriptions, final Harmonizer<V> harmonizer) {
                        if (methodDescriptions.isEmpty()) {
                            return this;
                        }
                        final LinkedHashMap<Harmonized<V>, Entry<V>> entries = new LinkedHashMap<Harmonized<V>, Entry<V>>(this.entries);
                        for (final MethodDescription methodDescription : methodDescriptions) {
                            final Harmonized<V> key = Harmonized.of(methodDescription, harmonizer);
                            final Entry<V> currentEntry = entries.remove(key);
                            final Entry<V> extendedEntry = ((currentEntry == null) ? new Entry.Initial<V>(key) : currentEntry).extendBy(methodDescription, harmonizer);
                            entries.put(extendedEntry.getKey(), extendedEntry);
                        }
                        return new Store<V>(entries);
                    }
                    
                    protected Store<V> combineWith(final Store<V> store) {
                        if (this.entries.isEmpty()) {
                            return store;
                        }
                        if (store.entries.isEmpty()) {
                            return this;
                        }
                        final LinkedHashMap<Harmonized<V>, Entry<V>> entries = new LinkedHashMap<Harmonized<V>, Entry<V>>(this.entries);
                        for (final Entry<V> entry : store.entries.values()) {
                            final Entry<V> previousEntry = entries.remove(entry.getKey());
                            final Entry<V> injectedEntry = (previousEntry == null) ? entry : combine(previousEntry, entry);
                            entries.put(injectedEntry.getKey(), injectedEntry);
                        }
                        return new Store<V>(entries);
                    }
                    
                    protected Store<V> inject(final Store<V> store) {
                        if (this.entries.isEmpty()) {
                            return store;
                        }
                        if (store.entries.isEmpty()) {
                            return this;
                        }
                        final LinkedHashMap<Harmonized<V>, Entry<V>> entries = new LinkedHashMap<Harmonized<V>, Entry<V>>(this.entries);
                        for (final Entry<V> entry : store.entries.values()) {
                            final Entry<V> previous = entries.remove(entry.getKey());
                            final Entry<V> injectedEntry = (previous == null) ? entry : previous.inject(entry);
                            entries.put(injectedEntry.getKey(), injectedEntry);
                        }
                        return new Store<V>(entries);
                    }
                    
                    protected MethodGraph asGraph(final Merger merger) {
                        final LinkedHashMap<Key<MethodDescription.TypeToken>, Node> entries = new LinkedHashMap<Key<MethodDescription.TypeToken>, Node>();
                        for (final Entry<V> entry : this.entries.values()) {
                            final Node node = entry.asNode(merger);
                            entries.put(entry.getKey().detach(node.getRepresentative().asTypeToken()), node);
                        }
                        return new Graph(entries);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.entries.equals(((Store)o).entries));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.entries.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class Graph implements MethodGraph
                    {
                        private final LinkedHashMap<Key<MethodDescription.TypeToken>, Node> entries;
                        
                        protected Graph(final LinkedHashMap<Key<MethodDescription.TypeToken>, Node> entries) {
                            this.entries = entries;
                        }
                        
                        public Node locate(final MethodDescription.SignatureToken token) {
                            final Node node = this.entries.get(Detached.of(token));
                            return (node == null) ? Node.Unresolved.INSTANCE : node;
                        }
                        
                        public NodeList listNodes() {
                            return new NodeList(new ArrayList<Node>(this.entries.values()));
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.entries.equals(((Graph)o).entries));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.entries.hashCode();
                        }
                    }
                    
                    protected interface Entry<W>
                    {
                        Harmonized<W> getKey();
                        
                        Set<MethodDescription> getCandidates();
                        
                        Visibility getVisibility();
                        
                        Entry<W> extendBy(final MethodDescription p0, final Harmonizer<W> p1);
                        
                        Entry<W> inject(final Entry<W> p0);
                        
                        Node asNode(final Merger p0);
                        
                        public static class Initial<U> implements Entry<U>
                        {
                            private final Harmonized<U> key;
                            
                            protected Initial(final Harmonized<U> key) {
                                this.key = key;
                            }
                            
                            public Harmonized<U> getKey() {
                                throw new IllegalStateException("Cannot extract key from initial entry:" + this);
                            }
                            
                            public Set<MethodDescription> getCandidates() {
                                throw new IllegalStateException("Cannot extract method from initial entry:" + this);
                            }
                            
                            public Visibility getVisibility() {
                                throw new IllegalStateException("Cannot extract visibility from initial entry:" + this);
                            }
                            
                            public Entry<U> extendBy(final MethodDescription methodDescription, final Harmonizer<U> harmonizer) {
                                return new Resolved<U>(this.key.extend(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)methodDescription).asDefined(), harmonizer), methodDescription, methodDescription.getVisibility(), false);
                            }
                            
                            public Entry<U> inject(final Entry<U> entry) {
                                throw new IllegalStateException("Cannot inject into initial entry without a registered method: " + this);
                            }
                            
                            public Node asNode(final Merger merger) {
                                throw new IllegalStateException("Cannot transform initial entry without a registered method: " + this);
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.key.hashCode();
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (other == null || this.getClass() != other.getClass()) {
                                    return false;
                                }
                                final Initial<?> initial = (Initial<?>)other;
                                return this.key.equals(initial.key);
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Resolved<U> implements Entry<U>
                        {
                            private static final int MADE_VISIBLE = 5;
                            private static final boolean NOT_MADE_VISIBLE = false;
                            private final Harmonized<U> key;
                            private final MethodDescription methodDescription;
                            private final Visibility visibility;
                            private final boolean madeVisible;
                            
                            protected Resolved(final Harmonized<U> key, final MethodDescription methodDescription, final Visibility visibility) {
                                this(key, methodDescription, visibility, false);
                            }
                            
                            protected Resolved(final Harmonized<U> key, final MethodDescription methodDescription, final Visibility visibility, final boolean madeVisible) {
                                this.key = key;
                                this.methodDescription = methodDescription;
                                this.visibility = visibility;
                                this.madeVisible = madeVisible;
                            }
                            
                            private static <V> Entry<V> of(final Harmonized<V> key, final MethodDescription override, final MethodDescription original, Visibility visibility) {
                                visibility = visibility.expandTo(original.getVisibility()).expandTo(override.getVisibility());
                                return override.isBridge() ? new Resolved<V>(key, original, visibility, (original.getDeclaringType().getModifiers() & 0x5) == 0x0) : new Resolved<V>(key, override, visibility, false);
                            }
                            
                            public Harmonized<U> getKey() {
                                return this.key;
                            }
                            
                            public Set<MethodDescription> getCandidates() {
                                return Collections.singleton(this.methodDescription);
                            }
                            
                            public Visibility getVisibility() {
                                return this.visibility;
                            }
                            
                            public Entry<U> extendBy(final MethodDescription methodDescription, final Harmonizer<U> harmonizer) {
                                final Harmonized<U> key = this.key.extend(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)methodDescription).asDefined(), harmonizer);
                                final Visibility visibility = this.visibility.expandTo(methodDescription.getVisibility());
                                return methodDescription.getDeclaringType().equals(this.methodDescription.getDeclaringType()) ? Ambiguous.of(key, methodDescription, this.methodDescription, visibility) : of(key, methodDescription, this.methodDescription, visibility);
                            }
                            
                            public Entry<U> inject(final Entry<U> entry) {
                                if (this.methodDescription.getDeclaringType().isInterface()) {
                                    final LinkedHashSet<MethodDescription> candidates = new LinkedHashSet<MethodDescription>();
                                    candidates.add(this.methodDescription);
                                    final TypeDescription target = this.methodDescription.getDeclaringType().asErasure();
                                    for (final MethodDescription methodDescription : entry.getCandidates()) {
                                        if (methodDescription.getDeclaringType().asErasure().isAssignableTo(target)) {
                                            candidates.remove(this.methodDescription);
                                            candidates.add(methodDescription);
                                        }
                                        else {
                                            if (methodDescription.getDeclaringType().asErasure().isAssignableFrom(target)) {
                                                continue;
                                            }
                                            candidates.add(methodDescription);
                                        }
                                    }
                                    return (Entry<U>)((candidates.size() == 1) ? new Resolved((Harmonized<Object>)this.key.combineWith(entry.getKey()), candidates.iterator().next(), this.visibility.expandTo(entry.getVisibility()), this.madeVisible) : new Ambiguous<U>((Harmonized<Object>)this.key.combineWith(entry.getKey()), candidates, this.visibility.expandTo(entry.getVisibility())));
                                }
                                return new Resolved((Harmonized<Object>)this.key.combineWith(entry.getKey()), this.methodDescription, this.visibility.expandTo(entry.getVisibility()), this.madeVisible);
                            }
                            
                            public MethodGraph.Node asNode(final Merger merger) {
                                return new Node(this.key.detach(this.methodDescription.asTypeToken()), this.methodDescription, this.visibility, this.madeVisible);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.madeVisible == ((Resolved)o).madeVisible && this.visibility.equals(((Resolved)o).visibility) && this.key.equals(((Resolved)o).key) && this.methodDescription.equals(((Resolved)o).methodDescription));
                            }
                            
                            @Override
                            public int hashCode() {
                                return (((this.getClass().hashCode() * 31 + this.key.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.visibility.hashCode()) * 31 + (this.madeVisible ? 1 : 0);
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Node implements MethodGraph.Node
                            {
                                private final Detached key;
                                private final MethodDescription methodDescription;
                                private final Visibility visibility;
                                private final boolean visible;
                                
                                protected Node(final Detached key, final MethodDescription methodDescription, final Visibility visibility, final boolean visible) {
                                    this.key = key;
                                    this.methodDescription = methodDescription;
                                    this.visibility = visibility;
                                    this.visible = visible;
                                }
                                
                                public Sort getSort() {
                                    return this.visible ? Sort.VISIBLE : Sort.RESOLVED;
                                }
                                
                                public MethodDescription getRepresentative() {
                                    return this.methodDescription;
                                }
                                
                                public Set<MethodDescription.TypeToken> getMethodTypes() {
                                    return this.key.getIdentifiers();
                                }
                                
                                public Visibility getVisibility() {
                                    return this.visibility;
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.visible == ((Node)o).visible && this.visibility.equals(((Node)o).visibility) && this.key.equals(((Node)o).key) && this.methodDescription.equals(((Node)o).methodDescription));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return (((this.getClass().hashCode() * 31 + this.key.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.visibility.hashCode()) * 31 + (this.visible ? 1 : 0);
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Ambiguous<U> implements Entry<U>
                        {
                            private final Harmonized<U> key;
                            private final LinkedHashSet<MethodDescription> methodDescriptions;
                            private final Visibility visibility;
                            
                            protected Ambiguous(final Harmonized<U> key, final LinkedHashSet<MethodDescription> methodDescriptions, final Visibility visibility) {
                                this.key = key;
                                this.methodDescriptions = methodDescriptions;
                                this.visibility = visibility;
                            }
                            
                            protected static <Q> Entry<Q> of(final Harmonized<Q> key, final MethodDescription left, final MethodDescription right, Visibility visibility) {
                                visibility = visibility.expandTo(left.getVisibility()).expandTo(right.getVisibility());
                                Object o;
                                if (left.isBridge() ^ right.isBridge()) {
                                    o = new Resolved<Q>((Harmonized<Object>)key, left.isBridge() ? right : left, visibility, false);
                                }
                                else {
                                    final LinkedHashSet<MethodDescription> methodDescriptions;
                                    o = new Ambiguous<Q>((Harmonized<Object>)key, methodDescriptions, visibility);
                                    methodDescriptions = new LinkedHashSet<MethodDescription>(Arrays.asList(left, right));
                                }
                                return (Entry<Q>)o;
                            }
                            
                            public Harmonized<U> getKey() {
                                return this.key;
                            }
                            
                            public Set<MethodDescription> getCandidates() {
                                return this.methodDescriptions;
                            }
                            
                            public Visibility getVisibility() {
                                return this.visibility;
                            }
                            
                            public Entry<U> extendBy(final MethodDescription methodDescription, final Harmonizer<U> harmonizer) {
                                final Harmonized<U> key = this.key.extend(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)methodDescription).asDefined(), harmonizer);
                                final LinkedHashSet<MethodDescription> methodDescriptions = new LinkedHashSet<MethodDescription>();
                                final TypeDescription declaringType = methodDescription.getDeclaringType().asErasure();
                                final boolean bridge = methodDescription.isBridge();
                                Visibility visibility = this.visibility;
                                for (final MethodDescription extendedMethod : this.methodDescriptions) {
                                    if (extendedMethod.getDeclaringType().asErasure().equals(declaringType)) {
                                        if (extendedMethod.isBridge() ^ bridge) {
                                            methodDescriptions.add(bridge ? extendedMethod : methodDescription);
                                        }
                                        else {
                                            methodDescriptions.add(methodDescription);
                                            methodDescriptions.add(extendedMethod);
                                        }
                                    }
                                    visibility = visibility.expandTo(extendedMethod.getVisibility());
                                }
                                if (methodDescriptions.isEmpty()) {
                                    return new Resolved<U>(key, methodDescription, visibility, bridge);
                                }
                                if (methodDescriptions.size() == 1) {
                                    return new Resolved<U>(key, methodDescriptions.iterator().next(), visibility, false);
                                }
                                return new Ambiguous((Harmonized<Object>)key, methodDescriptions, visibility);
                            }
                            
                            public Entry<U> inject(final Entry<U> entry) {
                                final LinkedHashSet<MethodDescription> methodDescriptions = new LinkedHashSet<MethodDescription>();
                            Label_0016:
                                for (final MethodDescription methodDescription : this.methodDescriptions) {
                                    final TypeDescription target = methodDescription.getDeclaringType().asErasure();
                                    for (final MethodDescription candidate : entry.getCandidates()) {
                                        final TypeDescription typeDescription = candidate.getDeclaringType().asErasure();
                                        if (!typeDescription.equals(target) && typeDescription.isAssignableTo(target)) {
                                            continue Label_0016;
                                        }
                                    }
                                    methodDescriptions.add(methodDescription);
                                }
                                Label_0149:
                                for (final MethodDescription candidate2 : entry.getCandidates()) {
                                    final TypeDescription target = candidate2.getDeclaringType().asErasure();
                                    for (final MethodDescription methodDescription2 : this.methodDescriptions) {
                                        if (methodDescription2.getDeclaringType().asErasure().isAssignableTo(target)) {
                                            continue Label_0149;
                                        }
                                    }
                                    methodDescriptions.add(candidate2);
                                }
                                return (Entry<U>)((methodDescriptions.size() == 1) ? new Resolved<U>((Harmonized<Object>)this.key.combineWith(entry.getKey()), methodDescriptions.iterator().next(), this.visibility.expandTo(entry.getVisibility())) : new Ambiguous((Harmonized<Object>)this.key.combineWith(entry.getKey()), methodDescriptions, this.visibility.expandTo(entry.getVisibility())));
                            }
                            
                            public MethodGraph.Node asNode(final Merger merger) {
                                final Iterator<MethodDescription> iterator = this.methodDescriptions.iterator();
                                MethodDescription methodDescription = iterator.next();
                                while (iterator.hasNext()) {
                                    methodDescription = merger.merge(methodDescription, iterator.next());
                                }
                                return new Node(this.key.detach(methodDescription.asTypeToken()), methodDescription, this.visibility);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.visibility.equals(((Ambiguous)o).visibility) && this.key.equals(((Ambiguous)o).key) && this.methodDescriptions.equals(((Ambiguous)o).methodDescriptions));
                            }
                            
                            @Override
                            public int hashCode() {
                                return ((this.getClass().hashCode() * 31 + this.key.hashCode()) * 31 + this.methodDescriptions.hashCode()) * 31 + this.visibility.hashCode();
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Node implements MethodGraph.Node
                            {
                                private final Detached key;
                                private final MethodDescription methodDescription;
                                private final Visibility visibility;
                                
                                protected Node(final Detached key, final MethodDescription methodDescription, final Visibility visibility) {
                                    this.key = key;
                                    this.methodDescription = methodDescription;
                                    this.visibility = visibility;
                                }
                                
                                public Sort getSort() {
                                    return Sort.AMBIGUOUS;
                                }
                                
                                public MethodDescription getRepresentative() {
                                    return this.methodDescription;
                                }
                                
                                public Set<MethodDescription.TypeToken> getMethodTypes() {
                                    return this.key.getIdentifiers();
                                }
                                
                                public Visibility getVisibility() {
                                    return this.visibility;
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.visibility.equals(((Node)o).visibility) && this.key.equals(((Node)o).key) && this.methodDescription.equals(((Node)o).methodDescription));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((this.getClass().hashCode() * 31 + this.key.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.visibility.hashCode();
                                }
                            }
                        }
                    }
                }
            }
            
            public interface Harmonizer<S>
            {
                S harmonize(final MethodDescription.TypeToken p0);
                
                public enum ForJavaMethod implements Harmonizer<Token>
                {
                    INSTANCE;
                    
                    public Token harmonize(final MethodDescription.TypeToken typeToken) {
                        return new Token(typeToken);
                    }
                    
                    protected static class Token
                    {
                        private final MethodDescription.TypeToken typeToken;
                        private final int hashCode;
                        
                        protected Token(final MethodDescription.TypeToken typeToken) {
                            this.typeToken = typeToken;
                            this.hashCode = typeToken.getParameterTypes().hashCode();
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.hashCode;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object other) {
                            return this == other || (other instanceof Token && this.typeToken.getParameterTypes().equals(((Token)other).typeToken.getParameterTypes()));
                        }
                        
                        @Override
                        public String toString() {
                            return this.typeToken.getParameterTypes().toString();
                        }
                    }
                }
                
                public enum ForJVMMethod implements Harmonizer<Token>
                {
                    INSTANCE;
                    
                    public Token harmonize(final MethodDescription.TypeToken typeToken) {
                        return new Token(typeToken);
                    }
                    
                    protected static class Token
                    {
                        private final MethodDescription.TypeToken typeToken;
                        private final int hashCode;
                        
                        public Token(final MethodDescription.TypeToken typeToken) {
                            this.typeToken = typeToken;
                            this.hashCode = typeToken.getReturnType().hashCode() + 31 * typeToken.getParameterTypes().hashCode();
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.hashCode;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof Token)) {
                                return false;
                            }
                            final Token token = (Token)other;
                            return this.typeToken.getReturnType().equals(token.typeToken.getReturnType()) && this.typeToken.getParameterTypes().equals(token.typeToken.getParameterTypes());
                        }
                        
                        @Override
                        public String toString() {
                            return this.typeToken.toString();
                        }
                    }
                }
            }
            
            public interface Merger
            {
                MethodDescription merge(final MethodDescription p0, final MethodDescription p1);
                
                public enum Directional implements Merger
                {
                    LEFT(true), 
                    RIGHT(false);
                    
                    private final boolean left;
                    
                    private Directional(final boolean left) {
                        this.left = left;
                    }
                    
                    public MethodDescription merge(final MethodDescription left, final MethodDescription right) {
                        return this.left ? left : right;
                    }
                }
            }
        }
    }
    
    public static class NodeList extends FilterableList.AbstractBase<Node, NodeList>
    {
        private final List<? extends Node> nodes;
        
        public NodeList(final List<? extends Node> nodes) {
            this.nodes = nodes;
        }
        
        @Override
        public Node get(final int index) {
            return (Node)this.nodes.get(index);
        }
        
        @Override
        public int size() {
            return this.nodes.size();
        }
        
        @Override
        protected NodeList wrap(final List<Node> values) {
            return new NodeList(values);
        }
        
        public MethodList<?> asMethodList() {
            final List<MethodDescription> methodDescriptions = new ArrayList<MethodDescription>(this.size());
            for (final Node node : this.nodes) {
                methodDescriptions.add(node.getRepresentative());
            }
            return new MethodList.Explicit<Object>(methodDescriptions);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Simple implements MethodGraph
    {
        private final LinkedHashMap<MethodDescription.SignatureToken, Node> nodes;
        
        public Simple(final LinkedHashMap<MethodDescription.SignatureToken, Node> nodes) {
            this.nodes = nodes;
        }
        
        public static MethodGraph of(final List<? extends MethodDescription> methodDescriptions) {
            final LinkedHashMap<MethodDescription.SignatureToken, Node> nodes = new LinkedHashMap<MethodDescription.SignatureToken, Node>();
            for (final MethodDescription methodDescription : methodDescriptions) {
                nodes.put(methodDescription.asSignatureToken(), new Node.Simple(methodDescription));
            }
            return new Simple(nodes);
        }
        
        public Node locate(final MethodDescription.SignatureToken token) {
            final Node node = this.nodes.get(token);
            return (node == null) ? Node.Unresolved.INSTANCE : node;
        }
        
        public NodeList listNodes() {
            return new NodeList(new ArrayList<Node>(this.nodes.values()));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.nodes.equals(((Simple)o).nodes));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.nodes.hashCode();
        }
    }
    
    public interface Node
    {
        Sort getSort();
        
        MethodDescription getRepresentative();
        
        Set<MethodDescription.TypeToken> getMethodTypes();
        
        Visibility getVisibility();
        
        public enum Sort
        {
            VISIBLE(true, true, true), 
            RESOLVED(true, true, false), 
            AMBIGUOUS(true, false, false), 
            UNRESOLVED(false, false, false);
            
            private final boolean resolved;
            private final boolean unique;
            private final boolean madeVisible;
            
            private Sort(final boolean resolved, final boolean unique, final boolean madeVisible) {
                this.resolved = resolved;
                this.unique = unique;
                this.madeVisible = madeVisible;
            }
            
            public boolean isResolved() {
                return this.resolved;
            }
            
            public boolean isUnique() {
                return this.unique;
            }
            
            public boolean isMadeVisible() {
                return this.madeVisible;
            }
        }
        
        public enum Unresolved implements Node
        {
            INSTANCE;
            
            public Sort getSort() {
                return Sort.UNRESOLVED;
            }
            
            public MethodDescription getRepresentative() {
                throw new IllegalStateException("Cannot resolve the method of an illegal node");
            }
            
            public Set<MethodDescription.TypeToken> getMethodTypes() {
                throw new IllegalStateException("Cannot resolve bridge method of an illegal node");
            }
            
            public Visibility getVisibility() {
                throw new IllegalStateException("Cannot resolve visibility of an illegal node");
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Simple implements Node
        {
            private final MethodDescription methodDescription;
            
            public Simple(final MethodDescription methodDescription) {
                this.methodDescription = methodDescription;
            }
            
            public Sort getSort() {
                return Sort.RESOLVED;
            }
            
            public MethodDescription getRepresentative() {
                return this.methodDescription;
            }
            
            public Set<MethodDescription.TypeToken> getMethodTypes() {
                return Collections.emptySet();
            }
            
            public Visibility getVisibility() {
                return this.methodDescription.getVisibility();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((Simple)o).methodDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
            }
        }
    }
    
    public interface Linked extends MethodGraph
    {
        MethodGraph getSuperClassGraph();
        
        MethodGraph getInterfaceGraph(final TypeDescription p0);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Delegation implements Linked
        {
            private final MethodGraph methodGraph;
            private final MethodGraph superClassGraph;
            private final Map<TypeDescription, MethodGraph> interfaceGraphs;
            
            public Delegation(final MethodGraph methodGraph, final MethodGraph superClassGraph, final Map<TypeDescription, MethodGraph> interfaceGraphs) {
                this.methodGraph = methodGraph;
                this.superClassGraph = superClassGraph;
                this.interfaceGraphs = interfaceGraphs;
            }
            
            public MethodGraph getSuperClassGraph() {
                return this.superClassGraph;
            }
            
            public MethodGraph getInterfaceGraph(final TypeDescription typeDescription) {
                final MethodGraph interfaceGraph = this.interfaceGraphs.get(typeDescription);
                return (interfaceGraph == null) ? Empty.INSTANCE : interfaceGraph;
            }
            
            public Node locate(final MethodDescription.SignatureToken token) {
                return this.methodGraph.locate(token);
            }
            
            public NodeList listNodes() {
                return this.methodGraph.listNodes();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.methodGraph.equals(((Delegation)o).methodGraph) && this.superClassGraph.equals(((Delegation)o).superClassGraph) && this.interfaceGraphs.equals(((Delegation)o).interfaceGraphs));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.methodGraph.hashCode()) * 31 + this.superClassGraph.hashCode()) * 31 + this.interfaceGraphs.hashCode();
            }
        }
    }
}
