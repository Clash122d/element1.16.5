// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.source;

import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.HashMap;
import java.util.Objects;
import java.util.Queue;
import java.util.Collection;
import me.lucko.spark.common.sampler.node.StackTraceNode;
import java.util.ArrayDeque;
import java.util.function.Function;
import me.lucko.spark.common.util.ClassFinder;
import java.util.Collections;
import java.util.Map;
import me.lucko.spark.common.sampler.node.ThreadNode;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.io.IOException;
import java.net.URLClassLoader;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.net.URL;
import me.lucko.spark.common.SparkPlatform;

public interface ClassSourceLookup
{
    public static final ClassSourceLookup NO_OP = new ClassSourceLookup() {
        @Override
        public String identify(final Class<?> clazz) {
            return null;
        }
    };
    
    String identify(final Class<?> p0) throws Exception;
    
    default String identify(final MethodCall methodCall) throws Exception {
        return null;
    }
    
    default String identify(final MethodCallByLine methodCall) throws Exception {
        return null;
    }
    
    default ClassSourceLookup create(final SparkPlatform platform) {
        try {
            return platform.createClassSourceLookup();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return ClassSourceLookup.NO_OP;
        }
    }
    
    default Visitor createVisitor(final ClassSourceLookup lookup) {
        if (lookup == ClassSourceLookup.NO_OP) {
            return NoOpVisitor.INSTANCE;
        }
        return new VisitorImpl(lookup);
    }
    
    public abstract static class ByClassLoader implements ClassSourceLookup
    {
        public abstract String identify(final ClassLoader p0) throws Exception;
        
        @Override
        public final String identify(final Class<?> clazz) throws Exception {
            for (ClassLoader loader = clazz.getClassLoader(); loader != null; loader = loader.getParent()) {
                final String source = this.identify(loader);
                if (source != null) {
                    return source;
                }
            }
            return null;
        }
    }
    
    public interface ByUrl extends ClassSourceLookup
    {
        default String identifyUrl(final URL url) throws URISyntaxException, MalformedURLException {
            Path path = null;
            final String protocol = url.getProtocol();
            if (protocol.equals("file")) {
                path = Paths.get(url.toURI());
            }
            else if (protocol.equals("jar")) {
                final URL innerUrl = new URL(url.getPath());
                path = Paths.get(innerUrl.getPath().split("!")[0], new String[0]);
            }
            if (path != null) {
                return this.identifyFile(path.toAbsolutePath().normalize());
            }
            return null;
        }
        
        default String identifyFile(final Path path) {
            return this.identifyFileName(path.getFileName().toString());
        }
        
        default String identifyFileName(final String fileName) {
            return fileName.endsWith(".jar") ? fileName.substring(0, fileName.length() - 4) : null;
        }
    }
    
    public static class ByFirstUrlSource extends ByClassLoader implements ByUrl
    {
        @Override
        public String identify(final ClassLoader loader) throws IOException, URISyntaxException {
            if (!(loader instanceof URLClassLoader)) {
                return null;
            }
            final URLClassLoader urlClassLoader = (URLClassLoader)loader;
            final URL[] urls = urlClassLoader.getURLs();
            if (urls.length == 0) {
                return null;
            }
            return this.identifyUrl(urls[0]);
        }
    }
    
    public static class ByCodeSource implements ClassSourceLookup, ByUrl
    {
        @Override
        public String identify(final Class<?> clazz) throws URISyntaxException, MalformedURLException {
            final ProtectionDomain protectionDomain = clazz.getProtectionDomain();
            if (protectionDomain == null) {
                return null;
            }
            final CodeSource codeSource = protectionDomain.getCodeSource();
            if (codeSource == null) {
                return null;
            }
            final URL url = codeSource.getLocation();
            return (url == null) ? null : this.identifyUrl(url);
        }
    }
    
    public enum NoOpVisitor implements Visitor
    {
        INSTANCE;
        
        @Override
        public void visit(final ThreadNode node) {
        }
        
        @Override
        public boolean hasClassSourceMappings() {
            return false;
        }
        
        @Override
        public Map<String, String> getClassSourceMapping() {
            return Collections.emptyMap();
        }
        
        @Override
        public boolean hasMethodSourceMappings() {
            return false;
        }
        
        @Override
        public Map<String, String> getMethodSourceMapping() {
            return Collections.emptyMap();
        }
        
        @Override
        public boolean hasLineSourceMappings() {
            return false;
        }
        
        @Override
        public Map<String, String> getLineSourceMapping() {
            return Collections.emptyMap();
        }
    }
    
    public static class VisitorImpl implements Visitor
    {
        private final ClassSourceLookup lookup;
        private final ClassFinder classFinder;
        private final SourcesMap<String> classSources;
        private final SourcesMap<MethodCall> methodSources;
        private final SourcesMap<MethodCallByLine> lineSources;
        
        VisitorImpl(final ClassSourceLookup lookup) {
            this.classFinder = new ClassFinder();
            this.classSources = new SourcesMap<String>((Function)Function.identity());
            this.methodSources = new SourcesMap<MethodCall>((Function)MethodCall::toString);
            this.lineSources = new SourcesMap<MethodCallByLine>((Function)MethodCallByLine::toString);
            this.lookup = lookup;
        }
        
        @Override
        public void visit(final ThreadNode node) {
            final Queue<StackTraceNode> queue = new ArrayDeque<StackTraceNode>(node.getChildren());
            for (StackTraceNode n = queue.poll(); n != null; n = queue.poll()) {
                this.visitStackNode(n);
                queue.addAll((Collection<?>)n.getChildren());
            }
        }
        
        private void visitStackNode(final StackTraceNode node) {
            this.classSources.computeIfAbsent(node.getClassName(), className -> {
                final Class<?> clazz = this.classFinder.findClass(className);
                if (clazz == null) {
                    return null;
                }
                else {
                    return this.lookup.identify(clazz);
                }
            });
            if (node.getMethodDescription() != null) {
                final MethodCall methodCall = new MethodCall(node.getClassName(), node.getMethodName(), node.getMethodDescription());
                final SourcesMap<MethodCall> methodSources = this.methodSources;
                final MethodCall key = methodCall;
                final ClassSourceLookup lookup = this.lookup;
                Objects.requireNonNull(lookup);
                methodSources.computeIfAbsent(key, lookup::identify);
            }
            else {
                final MethodCallByLine methodCall2 = new MethodCallByLine(node.getClassName(), node.getMethodName(), node.getLineNumber());
                final SourcesMap<MethodCallByLine> lineSources = this.lineSources;
                final MethodCallByLine key2 = methodCall2;
                final ClassSourceLookup lookup2 = this.lookup;
                Objects.requireNonNull(lookup2);
                lineSources.computeIfAbsent(key2, lookup2::identify);
            }
        }
        
        @Override
        public boolean hasClassSourceMappings() {
            return this.classSources.hasMappings();
        }
        
        @Override
        public Map<String, String> getClassSourceMapping() {
            return this.classSources.export();
        }
        
        @Override
        public boolean hasMethodSourceMappings() {
            return this.methodSources.hasMappings();
        }
        
        @Override
        public Map<String, String> getMethodSourceMapping() {
            return this.methodSources.export();
        }
        
        @Override
        public boolean hasLineSourceMappings() {
            return this.lineSources.hasMappings();
        }
        
        @Override
        public Map<String, String> getLineSourceMapping() {
            return this.lineSources.export();
        }
    }
    
    public static final class SourcesMap<T>
    {
        private final Map<T, String> map;
        private final Function<? super T, String> keyToStringFunction;
        
        private SourcesMap(final Function<? super T, String> keyToStringFunction) {
            this.map = new HashMap<T, String>();
            this.keyToStringFunction = keyToStringFunction;
        }
        
        public void computeIfAbsent(final T key, final ComputeSourceFunction<T> function) {
            if (!this.map.containsKey(key)) {
                try {
                    this.map.put(key, function.compute(key));
                }
                catch (final Throwable e) {
                    this.map.put(key, null);
                }
            }
        }
        
        public boolean hasMappings() {
            this.map.values().removeIf(Objects::isNull);
            return !this.map.isEmpty();
        }
        
        public Map<String, String> export() {
            this.map.values().removeIf(Objects::isNull);
            if (this.keyToStringFunction.equals(Function.identity())) {
                return (Map<String, String>)this.map;
            }
            return this.map.entrySet().stream().collect(Collectors.toMap(e -> this.keyToStringFunction.apply(e.getKey()), (Function<? super Object, ? extends String>)Map.Entry::getValue));
        }
        
        private interface ComputeSourceFunction<T>
        {
            String compute(final T p0) throws Exception;
        }
    }
    
    public static final class MethodCall
    {
        private final String className;
        private final String methodName;
        private final String methodDescriptor;
        
        public MethodCall(final String className, final String methodName, final String methodDescriptor) {
            this.className = className;
            this.methodName = methodName;
            this.methodDescriptor = methodDescriptor;
        }
        
        public String getClassName() {
            return this.className;
        }
        
        public String getMethodName() {
            return this.methodName;
        }
        
        public String getMethodDescriptor() {
            return this.methodDescriptor;
        }
        
        @Override
        public String toString() {
            return this.className + ";" + this.methodName + ";" + this.methodDescriptor;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof MethodCall)) {
                return false;
            }
            final MethodCall that = (MethodCall)o;
            return this.className.equals(that.className) && this.methodName.equals(that.methodName) && this.methodDescriptor.equals(that.methodDescriptor);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.className, this.methodName, this.methodDescriptor);
        }
    }
    
    public static final class MethodCallByLine
    {
        private final String className;
        private final String methodName;
        private final int lineNumber;
        
        public MethodCallByLine(final String className, final String methodName, final int lineNumber) {
            this.className = className;
            this.methodName = methodName;
            this.lineNumber = lineNumber;
        }
        
        public String getClassName() {
            return this.className;
        }
        
        public String getMethodName() {
            return this.methodName;
        }
        
        public int getLineNumber() {
            return this.lineNumber;
        }
        
        @Override
        public String toString() {
            return this.className + ";" + this.lineNumber;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof MethodCallByLine)) {
                return false;
            }
            final MethodCallByLine that = (MethodCallByLine)o;
            return this.lineNumber == that.lineNumber && this.className.equals(that.className);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.className, this.lineNumber);
        }
    }
    
    public interface Visitor
    {
        void visit(final ThreadNode p0);
        
        boolean hasClassSourceMappings();
        
        Map<String, String> getClassSourceMapping();
        
        boolean hasMethodSourceMappings();
        
        Map<String, String> getMethodSourceMapping();
        
        boolean hasLineSourceMappings();
        
        Map<String, String> getLineSourceMapping();
    }
}
