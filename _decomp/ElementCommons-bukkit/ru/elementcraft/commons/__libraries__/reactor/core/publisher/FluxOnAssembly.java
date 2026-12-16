// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.LinkedHashSet;
import java.util.Set;
import java.io.Serializable;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxOnAssembly<T> extends InternalFluxOperator<T, T> implements Fuseable, AssemblyOp
{
    final AssemblySnapshot snapshotStack;
    
    FluxOnAssembly(final Flux<? extends T> source, final AssemblySnapshot snapshotStack) {
        super(source);
        this.snapshotStack = snapshotStack;
    }
    
    @Override
    public String stepName() {
        return this.snapshotStack.operatorAssemblyInformation();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.ACTUAL_METADATA) {
            return !this.snapshotStack.isCheckpoint;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public String toString() {
        return this.snapshotStack.operatorAssemblyInformation();
    }
    
    static void fillStacktraceHeader(final StringBuilder sb, final Class<?> sourceClass, @Nullable final String description) {
        sb.append("\nAssembly trace from producer [").append(sourceClass.getName()).append("]");
        if (description != null) {
            sb.append(", described as [").append(description).append("]");
        }
        sb.append(" :\n");
    }
    
    static <T> CoreSubscriber<? super T> wrapSubscriber(final CoreSubscriber<? super T> actual, final Flux<? extends T> source, final Publisher<?> current, @Nullable final AssemblySnapshot snapshotStack) {
        if (snapshotStack == null) {
            return actual;
        }
        if (actual instanceof ConditionalSubscriber) {
            final ConditionalSubscriber<? super T> cs = (ConditionalSubscriber)actual;
            return new OnAssemblyConditionalSubscriber<Object>(cs, snapshotStack, source, current);
        }
        return new OnAssemblySubscriber<Object>(actual, snapshotStack, source, current);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return wrapSubscriber((CoreSubscriber<? super Object>)actual, (Flux<?>)this.source, (Publisher<?>)this, this.snapshotStack);
    }
    
    static class AssemblySnapshot
    {
        final boolean isCheckpoint;
        @Nullable
        final String description;
        @Nullable
        final Supplier<String> assemblyInformationSupplier;
        String cached;
        
        AssemblySnapshot(@Nullable final String description, final Supplier<String> assemblyInformationSupplier) {
            this(description != null, description, assemblyInformationSupplier);
        }
        
        AssemblySnapshot(final String assemblyInformation) {
            this.isCheckpoint = false;
            this.description = null;
            this.assemblyInformationSupplier = null;
            this.cached = assemblyInformation;
        }
        
        private AssemblySnapshot(final boolean isCheckpoint, @Nullable final String description, @Nullable final Supplier<String> assemblyInformationSupplier) {
            this.isCheckpoint = isCheckpoint;
            this.description = description;
            this.assemblyInformationSupplier = assemblyInformationSupplier;
        }
        
        public boolean hasDescription() {
            return this.description != null;
        }
        
        @Nullable
        public String getDescription() {
            return this.description;
        }
        
        public boolean isCheckpoint() {
            return this.isCheckpoint;
        }
        
        public boolean isLight() {
            return false;
        }
        
        public String lightPrefix() {
            return "";
        }
        
        String toAssemblyInformation() {
            if (this.cached == null) {
                if (this.assemblyInformationSupplier == null) {
                    throw new IllegalStateException("assemblyInformation must either be supplied or resolvable");
                }
                this.cached = this.assemblyInformationSupplier.get();
            }
            return this.cached;
        }
        
        String operatorAssemblyInformation() {
            return Traces.extractOperatorAssemblyInformation(this.toAssemblyInformation());
        }
    }
    
    static final class CheckpointLightSnapshot extends AssemblySnapshot
    {
        CheckpointLightSnapshot(@Nullable final String description) {
            super(true, description, (Supplier)null);
            this.cached = "checkpoint(\"" + ((description == null) ? "" : description) + "\")";
        }
        
        @Override
        public boolean isLight() {
            return true;
        }
        
        @Override
        public String lightPrefix() {
            return "checkpoint";
        }
        
        @Override
        String operatorAssemblyInformation() {
            return this.cached;
        }
    }
    
    static final class CheckpointHeavySnapshot extends AssemblySnapshot
    {
        CheckpointHeavySnapshot(@Nullable final String description, final Supplier<String> assemblyInformationSupplier) {
            super(true, description, (Supplier)assemblyInformationSupplier);
        }
        
        @Override
        public String lightPrefix() {
            return "checkpoint(" + ((this.description == null) ? "" : this.description) + ")";
        }
    }
    
    static final class MethodReturnSnapshot extends AssemblySnapshot
    {
        MethodReturnSnapshot(final String method) {
            super(false, method, (Supplier)null);
            this.cached = method;
        }
        
        @Override
        public boolean isLight() {
            return true;
        }
        
        @Override
        String operatorAssemblyInformation() {
            return this.cached;
        }
    }
    
    static final class ObservedAtInformationNode implements Serializable
    {
        private static final long serialVersionUID = 1L;
        final int id;
        final String operator;
        final String message;
        int occurrenceCounter;
        @Nullable
        ObservedAtInformationNode parent;
        Set<ObservedAtInformationNode> children;
        
        ObservedAtInformationNode(final int id, final String operator, final String message) {
            this.id = id;
            this.operator = operator;
            this.message = message;
            this.occurrenceCounter = 0;
            this.children = new LinkedHashSet<ObservedAtInformationNode>();
        }
        
        void incrementCount() {
            ++this.occurrenceCounter;
        }
        
        void addNode(final ObservedAtInformationNode node) {
            if (this == node) {
                return;
            }
            if (this.children.add(node)) {
                node.parent = this;
            }
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ObservedAtInformationNode node = (ObservedAtInformationNode)o;
            return this.id == node.id && this.operator.equals(node.operator) && this.message.equals(node.message);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.id, this.operator, this.message);
        }
        
        @Override
        public String toString() {
            return this.operator + "{@" + this.id + (this.children.isEmpty() ? "" : (", " + this.children.size() + " children")) + '}';
        }
    }
    
    static final class OnAssemblyException extends RuntimeException
    {
        private static final long serialVersionUID = -6342981676020433721L;
        final Map<Integer, ObservedAtInformationNode> nodesPerId;
        final ObservedAtInformationNode root;
        int maxOperatorSize;
        
        OnAssemblyException(final String message) {
            super(message);
            this.nodesPerId = new HashMap<Integer, ObservedAtInformationNode>();
            this.root = new ObservedAtInformationNode(-1, "ROOT", "ROOT");
            this.maxOperatorSize = 0;
        }
        
        @Override
        public Throwable fillInStackTrace() {
            return this;
        }
        
        void add(final Publisher<?> parent, final Publisher<?> current, final AssemblySnapshot snapshot) {
            if (snapshot.isCheckpoint()) {
                if (snapshot.isLight()) {
                    this.add(parent, current, snapshot.lightPrefix(), Objects.requireNonNull(snapshot.getDescription()));
                }
                else {
                    final String assemblyInformation = snapshot.toAssemblyInformation();
                    final String[] parts = Traces.extractOperatorAssemblyInformationParts(assemblyInformation);
                    if (parts.length > 0) {
                        final String line = parts[parts.length - 1];
                        this.add(parent, current, snapshot.lightPrefix(), line);
                    }
                    else {
                        this.add(parent, current, snapshot.lightPrefix(), Objects.requireNonNull(snapshot.getDescription()));
                    }
                }
            }
            else {
                final String assemblyInformation = snapshot.toAssemblyInformation();
                final String[] parts = Traces.extractOperatorAssemblyInformationParts(assemblyInformation);
                if (parts.length > 0) {
                    final String prefix = (parts.length > 1) ? parts[0] : "";
                    final String line2 = parts[parts.length - 1];
                    this.add(parent, current, prefix, line2);
                }
            }
        }
        
        private void add(final Publisher<?> operator, final Publisher<?> currentAssembly, final String prefix, final String line) {
            final Scannable parentAssembly = (Scannable)Scannable.from(currentAssembly).parents().filter(s -> s instanceof AssemblyOp).findFirst().orElse(null);
            final int thisId = System.identityHashCode(currentAssembly);
            final int parentId = System.identityHashCode(parentAssembly);
            synchronized (this.nodesPerId) {
                ObservedAtInformationNode thisNode = this.nodesPerId.get(thisId);
                if (thisNode != null) {
                    thisNode.incrementCount();
                }
                else {
                    thisNode = new ObservedAtInformationNode(thisId, prefix, line);
                    this.nodesPerId.put(thisId, thisNode);
                }
                if (parentAssembly == null) {
                    this.root.addNode(thisNode);
                }
                else {
                    final ObservedAtInformationNode parentNode = this.nodesPerId.get(parentId);
                    if (parentNode != null) {
                        parentNode.addNode(thisNode);
                    }
                    else {
                        this.root.addNode(thisNode);
                    }
                }
                final int length = thisNode.operator.length();
                if (length > this.maxOperatorSize) {
                    this.maxOperatorSize = length;
                }
            }
        }
        
        void findPathToLeaves(final ObservedAtInformationNode node, final List<List<ObservedAtInformationNode>> rootPaths) {
            if (node.children.isEmpty()) {
                final List<ObservedAtInformationNode> pathForLeaf = new LinkedList<ObservedAtInformationNode>();
                for (ObservedAtInformationNode traversed = node; traversed != null && traversed != this.root; traversed = traversed.parent) {
                    pathForLeaf.add(0, traversed);
                }
                rootPaths.add(pathForLeaf);
                return;
            }
            node.children.forEach(n -> this.findPathToLeaves(n, rootPaths));
        }
        
        @Override
        public String getMessage() {
            synchronized (this.nodesPerId) {
                if (this.root.children.isEmpty()) {
                    return super.getMessage();
                }
                final StringBuilder sb = new StringBuilder(super.getMessage()).append(System.lineSeparator()).append("Error has been observed at the following site(s):").append(System.lineSeparator());
                final List<List<ObservedAtInformationNode>> rootPaths = new ArrayList<List<ObservedAtInformationNode>>();
                this.root.children.forEach(actualRoot -> this.findPathToLeaves(actualRoot, rootPaths));
                rootPaths.forEach(path -> path.forEach(node -> {
                    final boolean isRoot = node.parent == null || node.parent == this.root;
                    sb.append("\t");
                    String connector = "|_";
                    if (isRoot) {
                        connector = "*_";
                    }
                    sb.append(connector);
                    final char filler = isRoot ? '_' : ' ';
                    for (int i = node.operator.length(); i < this.maxOperatorSize; ++i) {
                        sb.append(filler);
                    }
                    sb.append(filler);
                    sb.append(node.operator);
                    sb.append(" \u21e2 ");
                    sb.append(node.message);
                    if (node.occurrenceCounter > 0) {
                        sb.append(" (observed ").append(node.occurrenceCounter + 1).append(" times)");
                    }
                    sb.append(System.lineSeparator());
                }));
                sb.append("Original Stack Trace:");
                return sb.toString();
            }
        }
        
        @Override
        public String toString() {
            final String message = this.getLocalizedMessage();
            if (message == null) {
                return "The stacktrace should have been enhanced by Reactor, but there was no message in OnAssemblyException";
            }
            return "The stacktrace has been enhanced by Reactor, refer to additional information below: " + message;
        }
    }
    
    static class OnAssemblySubscriber<T> implements InnerOperator<T, T>, QueueSubscription<T>
    {
        final AssemblySnapshot snapshotStack;
        final Publisher<?> parent;
        final Publisher<?> current;
        final CoreSubscriber<? super T> actual;
        QueueSubscription<T> qs;
        Subscription s;
        int fusionMode;
        
        OnAssemblySubscriber(final CoreSubscriber<? super T> actual, final AssemblySnapshot snapshotStack, final Publisher<?> parent, final Publisher<?> current) {
            this.actual = actual;
            this.snapshotStack = snapshotStack;
            this.parent = parent;
            this.current = current;
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ACTUAL_METADATA) {
                return !this.snapshotStack.isCheckpoint;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public String toString() {
            return this.snapshotStack.operatorAssemblyInformation();
        }
        
        @Override
        public String stepName() {
            return this.toString();
        }
        
        @Override
        public final void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public final void onError(final Throwable t) {
            this.actual.onError(this.fail(t));
        }
        
        @Override
        public final void onComplete() {
            this.actual.onComplete();
        }
        
        @Override
        public final int requestFusion(final int requestedMode) {
            final QueueSubscription<T> qs = this.qs;
            if (qs != null) {
                final int m = qs.requestFusion(requestedMode);
                if (m != 0) {
                    this.fusionMode = m;
                }
                return m;
            }
            return 0;
        }
        
        final Throwable fail(Throwable t) {
            final boolean lightCheckpoint = this.snapshotStack.isLight();
            OnAssemblyException onAssemblyException = null;
            for (final Throwable e : t.getSuppressed()) {
                if (e instanceof OnAssemblyException) {
                    onAssemblyException = (OnAssemblyException)e;
                    break;
                }
            }
            if (onAssemblyException == null) {
                if (lightCheckpoint) {
                    onAssemblyException = new OnAssemblyException("");
                }
                else {
                    final StringBuilder sb = new StringBuilder();
                    FluxOnAssembly.fillStacktraceHeader(sb, this.parent.getClass(), this.snapshotStack.getDescription());
                    sb.append(this.snapshotStack.toAssemblyInformation().replaceFirst("\\n$", ""));
                    final String description = sb.toString();
                    onAssemblyException = new OnAssemblyException(description);
                }
                t = Exceptions.addSuppressed(t, onAssemblyException);
                final StackTraceElement[] stackTrace = t.getStackTrace();
                if (stackTrace.length > 0) {
                    StackTraceElement[] newStackTrace = new StackTraceElement[stackTrace.length];
                    int i = 0;
                    for (final StackTraceElement stackTraceElement : stackTrace) {
                        final String className = stackTraceElement.getClassName();
                        if (!className.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher.") || !className.contains("OnAssembly")) {
                            newStackTrace[i] = stackTraceElement;
                            ++i;
                        }
                    }
                    newStackTrace = Arrays.copyOf(newStackTrace, i);
                    onAssemblyException.setStackTrace(newStackTrace);
                    t.setStackTrace(new StackTraceElement[] { stackTrace[0] });
                }
            }
            onAssemblyException.add(this.parent, this.current, this.snapshotStack);
            return t;
        }
        
        @Override
        public final boolean isEmpty() {
            try {
                return this.qs.isEmpty();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                throw Exceptions.propagate(this.fail(ex));
            }
        }
        
        @Override
        public final void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.qs = Operators.as(s);
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public final int size() {
            return this.qs.size();
        }
        
        @Override
        public final void clear() {
            this.qs.clear();
        }
        
        @Override
        public final void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public final void cancel() {
            this.s.cancel();
        }
        
        @Nullable
        @Override
        public final T poll() {
            try {
                return this.qs.poll();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                throw Exceptions.propagate(this.fail(ex));
            }
        }
    }
    
    static final class OnAssemblyConditionalSubscriber<T> extends OnAssemblySubscriber<T> implements ConditionalSubscriber<T>
    {
        final ConditionalSubscriber<? super T> actualCS;
        
        OnAssemblyConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final AssemblySnapshot stacktrace, final Publisher<?> parent, final Publisher<?> current) {
            super(actual, stacktrace, parent, current);
            this.actualCS = actual;
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            return this.actualCS.tryOnNext(t);
        }
    }
}
