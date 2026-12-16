// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reflections;

import org.slf4j.LoggerFactory;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reflections.scanners.MemberUsageScanner;
import ru.elementcraft.commons.__libraries__.org.reflections.scanners.MethodParameterNamesScanner;
import java.lang.reflect.Member;
import java.util.regex.Pattern;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.reflections.util.ReflectionUtilsPredicates;
import java.lang.annotation.Inherited;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.reflections.util.QueryFunction;
import java.lang.annotation.Annotation;
import java.util.LinkedHashSet;
import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import java.util.stream.StreamSupport;
import ru.elementcraft.commons.__libraries__.org.reflections.util.ClasspathHelper;
import ru.elementcraft.commons.__libraries__.org.reflections.serializers.Serializer;
import ru.elementcraft.commons.__libraries__.org.reflections.serializers.XmlSerializer;
import ru.elementcraft.commons.__libraries__.org.reflections.util.FilterBuilder;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.BufferedInputStream;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import java.util.function.Predicate;
import java.util.List;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.ClassFile;
import java.util.Iterator;
import java.net.URL;
import java.util.stream.Collector;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.reflections.vfs.Vfs;
import java.util.stream.Stream;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.HashSet;
import java.util.function.Function;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.reflections.scanners.Scanner;
import ru.elementcraft.commons.__libraries__.org.reflections.util.ConfigurationBuilder;
import ru.elementcraft.commons.__libraries__.org.reflections.scanners.Scanners;
import java.util.Set;
import java.util.Map;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.reflections.util.NameHelper;

public class Reflections implements NameHelper
{
    public static final Logger log;
    protected final transient Configuration configuration;
    protected final Store store;
    
    public Reflections(final Configuration configuration) {
        this.configuration = configuration;
        final Map<String, Map<String, Set<String>>> storeMap = this.scan();
        if (configuration.shouldExpandSuperTypes()) {
            this.expandSuperTypes(storeMap.get(Scanners.SubTypes.index()), storeMap.get(Scanners.TypesAnnotated.index()));
        }
        this.store = new Store(storeMap);
    }
    
    public Reflections(final Store store) {
        this.configuration = new ConfigurationBuilder();
        this.store = store;
    }
    
    public Reflections(final String prefix, final Scanner... scanners) {
        this(new Object[] { prefix, scanners });
    }
    
    public Reflections(final Object... params) {
        this(ConfigurationBuilder.build(params));
    }
    
    protected Reflections() {
        this.configuration = new ConfigurationBuilder();
        this.store = new Store(new HashMap<String, Map<String, Set<String>>>());
    }
    
    protected Map<String, Map<String, Set<String>>> scan() {
        final long start = System.currentTimeMillis();
        final Map<String, Set<Map.Entry<String, String>>> collect = this.configuration.getScanners().stream().map((Function<? super Object, ?>)Scanner::index).distinct().collect(Collectors.toMap(s -> s, s -> Collections.synchronizedSet(new HashSet<Object>())));
        final Set<URL> urls = this.configuration.getUrls();
        (this.configuration.isParallel() ? urls.stream().parallel() : urls.stream()).forEach(url -> {
            Vfs.Dir dir = null;
            try {
                dir = Vfs.fromURL(url);
                dir.getFiles().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Vfs.File file = iterator2.next();
                    if (this.doFilter(file, this.configuration.getInputsFilter())) {
                        ClassFile classFile = null;
                        this.configuration.getScanners().iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            final Scanner scanner = iterator3.next();
                            try {
                                if (this.doFilter(file, scanner::acceptsInput)) {
                                    List<Map.Entry<String, String>> entries = scanner.scan(file);
                                    if (entries == null) {
                                        if (classFile == null) {
                                            classFile = this.getClassFile(file);
                                        }
                                        entries = scanner.scan(classFile);
                                    }
                                    if (entries != null) {
                                        collect.get(scanner.index()).addAll(entries);
                                    }
                                    else {
                                        continue;
                                    }
                                }
                                else {
                                    continue;
                                }
                            }
                            catch (final Exception e) {
                                if (Reflections.log != null) {
                                    Reflections.log.trace("could not scan file {} with scanner {}", new Object[] { file.getRelativePath(), scanner.getClass().getSimpleName(), e });
                                }
                                else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
            catch (final Exception e2) {
                if (Reflections.log != null) {
                    Reflections.log.warn("could not create Vfs.Dir from url. ignoring the exception and continuing", (Throwable)e2);
                }
            }
            finally {
                if (dir != null) {
                    dir.close();
                }
            }
            return;
        });
        final Map<String, Map<String, Set<String>>> storeMap = collect.entrySet().stream().collect(Collectors.toMap((Function<? super Object, ? extends String>)Map.Entry::getKey, entry -> entry.getValue().stream().filter(e -> e.getKey() != null).collect(Collectors.groupingBy((Function<? super Object, ?>)Map.Entry::getKey, HashMap::new, (Collector<? super Object, ?, Object>)Collectors.mapping((Function<? super Object, ?>)Map.Entry::getValue, (Collector<? super Object, ?, D>)Collectors.toSet())))));
        if (Reflections.log != null) {
            int keys = 0;
            int values = 0;
            for (final Map<String, Set<String>> map : storeMap.values()) {
                keys += map.size();
                values += (int)map.values().stream().mapToLong(Set::size).sum();
            }
            Reflections.log.info(String.format("Reflections took %d ms to scan %d urls, producing %d keys and %d values", System.currentTimeMillis() - start, urls.size(), keys, values));
        }
        return storeMap;
    }
    
    private boolean doFilter(final Vfs.File file, @Nullable final Predicate<String> predicate) {
        final String path = file.getRelativePath();
        final String fqn = path.replace('/', '.');
        return predicate == null || predicate.test(path) || predicate.test(fqn);
    }
    
    private ClassFile getClassFile(final Vfs.File file) {
        try (final DataInputStream dis = new DataInputStream(new BufferedInputStream(file.openInputStream()))) {
            return new ClassFile(dis);
        }
        catch (final Exception e) {
            throw new ReflectionsException("could not create class object from file " + file.getRelativePath(), e);
        }
    }
    
    public static Reflections collect() {
        return collect("META-INF/reflections/", new FilterBuilder().includePattern(".*-reflections\\.xml"));
    }
    
    public static Reflections collect(final String packagePrefix, final Predicate<String> resourceNameFilter) {
        return collect(packagePrefix, resourceNameFilter, new XmlSerializer());
    }
    
    public static Reflections collect(final String packagePrefix, final Predicate<String> resourceNameFilter, final Serializer serializer) {
        final Collection<URL> urls = ClasspathHelper.forPackage(packagePrefix, new ClassLoader[0]);
        final Iterable<Vfs.File> files = Vfs.findFiles(urls, packagePrefix, resourceNameFilter);
        final Reflections reflections = new Reflections();
        StreamSupport.stream(files.spliterator(), false).forEach(file -> {
            try {
                final InputStream inputStream = file.openInputStream();
                try {
                    reflections.collect(inputStream, serializer);
                }
                catch (final Throwable t2) {
                    throw t2;
                }
                finally {
                    if (inputStream != null) {
                        final Throwable t3;
                        if (t3 != null) {
                            try {
                                inputStream.close();
                            }
                            catch (final Throwable exception) {
                                t3.addSuppressed(exception);
                            }
                        }
                        else {
                            inputStream.close();
                        }
                    }
                }
            }
            catch (final IOException e) {
                new ReflectionsException("could not merge " + file, e);
                throw;
            }
            return;
        });
        return reflections;
    }
    
    public Reflections collect(final InputStream inputStream, final Serializer serializer) {
        return this.merge(serializer.read(inputStream));
    }
    
    public Reflections collect(final File file, final Serializer serializer) {
        try (final FileInputStream inputStream = new FileInputStream(file)) {
            return this.collect(inputStream, serializer);
        }
        catch (final IOException e) {
            throw new ReflectionsException("could not obtain input stream from file " + file, e);
        }
    }
    
    public Reflections merge(final Reflections reflections) {
        reflections.store.forEach((index, map) -> {
            final Map map2 = ((HashMap<String, Map>)this.store).merge(index, map, (m1, m2) -> {
                m2.forEach((k, v) -> {
                    final Object o = m1.merge(k, v, (s1, s2) -> {
                        s1.addAll(s2);
                        return s1;
                    });
                    return;
                });
                return (Map)(Map)m1;
            });
            return;
        });
        return this;
    }
    
    public void expandSuperTypes(final Map<String, Set<String>> subTypesStore, final Map<String, Set<String>> typesAnnotatedStore) {
        if (subTypesStore == null || subTypesStore.isEmpty()) {
            return;
        }
        final Set<String> keys = new LinkedHashSet<String>(subTypesStore.keySet());
        keys.removeAll(subTypesStore.values().stream().flatMap((Function<? super Set<String>, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, Set<? super Object>>)Collectors.toSet()));
        keys.remove("java.lang.Object");
        for (final String key : keys) {
            final Class<?> type = this.forClass(key, this.loaders());
            if (type != null) {
                this.expandSupertypes(subTypesStore, typesAnnotatedStore, key, type);
            }
        }
    }
    
    private void expandSupertypes(final Map<String, Set<String>> subTypesStore, final Map<String, Set<String>> typesAnnotatedStore, final String key, final Class<?> type) {
        final Set<Annotation> typeAnnotations = ReflectionUtils.getAnnotations(type, (Predicate<Annotation>[])new Predicate[0]);
        if (typesAnnotatedStore != null && !typeAnnotations.isEmpty()) {
            final String typeName = type.getName();
            for (final Annotation typeAnnotation : typeAnnotations) {
                final String annotationName = typeAnnotation.annotationType().getName();
                typesAnnotatedStore.computeIfAbsent(annotationName, s -> new HashSet()).add(typeName);
            }
        }
        for (final Class<?> supertype : ReflectionUtils.getSuperTypes(type)) {
            final String supertypeName = supertype.getName();
            if (subTypesStore.containsKey(supertypeName)) {
                subTypesStore.get(supertypeName).add(key);
            }
            else {
                subTypesStore.computeIfAbsent(supertypeName, s -> new HashSet()).add(key);
                this.expandSupertypes(subTypesStore, typesAnnotatedStore, supertypeName, supertype);
            }
        }
    }
    
    public <T> Set<T> get(final QueryFunction<Store, T> query) {
        return query.apply(this.store);
    }
    
    public <T> Set<Class<? extends T>> getSubTypesOf(final Class<T> type) {
        return this.get(Scanners.SubTypes.of(type).as((Class<? extends Class<? extends T>>)Class.class, this.loaders()));
    }
    
    public Set<Class<?>> getTypesAnnotatedWith(final Class<? extends Annotation> annotation) {
        return this.get(Scanners.SubTypes.of(Scanners.TypesAnnotated.with(annotation)).asClass(this.loaders()));
    }
    
    public Set<Class<?>> getTypesAnnotatedWith(final Class<? extends Annotation> annotation, final boolean honorInherited) {
        if (!honorInherited) {
            return this.getTypesAnnotatedWith(annotation);
        }
        if (annotation.isAnnotationPresent(Inherited.class)) {
            return this.get(Scanners.TypesAnnotated.get(annotation).add(Scanners.SubTypes.of(Scanners.TypesAnnotated.get(annotation).filter(c -> !this.forClass(c, this.loaders()).isInterface()))).asClass(this.loaders()));
        }
        return this.get(Scanners.TypesAnnotated.get(annotation).asClass(this.loaders()));
    }
    
    public Set<Class<?>> getTypesAnnotatedWith(final Annotation annotation) {
        return this.get(Scanners.SubTypes.of(Scanners.TypesAnnotated.of(Scanners.TypesAnnotated.get(annotation.annotationType()).filter(c -> ReflectionUtilsPredicates.withAnnotation(annotation).test(this.forClass(c, this.loaders()))))).asClass(this.loaders()));
    }
    
    public Set<Class<?>> getTypesAnnotatedWith(final Annotation annotation, final boolean honorInherited) {
        if (!honorInherited) {
            return this.getTypesAnnotatedWith(annotation);
        }
        final Class<? extends Annotation> type = annotation.annotationType();
        if (type.isAnnotationPresent(Inherited.class)) {
            return this.get(Scanners.TypesAnnotated.with(type).asClass(this.loaders()).filter(ReflectionUtilsPredicates.withAnnotation(annotation)).add(Scanners.SubTypes.of(Scanners.TypesAnnotated.with(type).asClass(this.loaders()).filter(c -> !c.isInterface()))));
        }
        return this.get(Scanners.TypesAnnotated.with(type).asClass(this.loaders()).filter(ReflectionUtilsPredicates.withAnnotation(annotation)));
    }
    
    public Set<Method> getMethodsAnnotatedWith(final Class<? extends Annotation> annotation) {
        return this.get(Scanners.MethodsAnnotated.with(annotation).as((Class<? extends Method>)Method.class, this.loaders()));
    }
    
    public Set<Method> getMethodsAnnotatedWith(final Annotation annotation) {
        return this.get((QueryFunction<Store, Method>)Scanners.MethodsAnnotated.with(annotation.annotationType()).as((Class<? extends T>)Method.class, this.loaders()).filter(ReflectionUtilsPredicates.withAnnotation(annotation)));
    }
    
    public Set<Method> getMethodsWithSignature(final Class<?>... types) {
        return this.get(Scanners.MethodsSignature.with((AnnotatedElement[])types).as((Class<? extends Method>)Method.class, this.loaders()));
    }
    
    public Set<Method> getMethodsWithParameter(final AnnotatedElement type) {
        return this.get(Scanners.MethodsParameter.with(type).as((Class<? extends Method>)Method.class, this.loaders()));
    }
    
    public Set<Method> getMethodsReturn(final Class<?> type) {
        return this.get(Scanners.MethodsReturn.of(type).as((Class<? extends Method>)Method.class, this.loaders()));
    }
    
    public Set<Constructor> getConstructorsAnnotatedWith(final Class<? extends Annotation> annotation) {
        return (Set<Constructor>)this.get(Scanners.ConstructorsAnnotated.with(annotation).as((Class<? extends Constructor>)Constructor.class, this.loaders()));
    }
    
    public Set<Constructor> getConstructorsAnnotatedWith(final Annotation annotation) {
        return (Set<Constructor>)this.get((QueryFunction<Store, Constructor>)Scanners.ConstructorsAnnotated.with(annotation.annotationType()).as((Class<? extends T>)Constructor.class, this.loaders()).filter((Predicate<? super T>)ReflectionUtilsPredicates.withAnyParameterAnnotation(annotation)));
    }
    
    public Set<Constructor> getConstructorsWithSignature(final Class<?>... types) {
        return (Set<Constructor>)this.get(Scanners.ConstructorsSignature.with((AnnotatedElement[])types).as((Class<? extends Constructor>)Constructor.class, this.loaders()));
    }
    
    public Set<Constructor> getConstructorsWithParameter(final AnnotatedElement type) {
        return (Set<Constructor>)this.get(Scanners.ConstructorsParameter.of(type).as((Class<? extends Constructor>)Constructor.class, this.loaders()));
    }
    
    public Set<Field> getFieldsAnnotatedWith(final Class<? extends Annotation> annotation) {
        return this.get(Scanners.FieldsAnnotated.with(annotation).as((Class<? extends Field>)Field.class, this.loaders()));
    }
    
    public Set<Field> getFieldsAnnotatedWith(final Annotation annotation) {
        return this.get((QueryFunction<Store, Field>)Scanners.FieldsAnnotated.with(annotation.annotationType()).as((Class<? extends T>)Field.class, this.loaders()).filter(ReflectionUtilsPredicates.withAnnotation(annotation)));
    }
    
    public Set<String> getResources(final String pattern) {
        return this.get(Scanners.Resources.with(pattern));
    }
    
    public Set<String> getResources(final Pattern pattern) {
        return this.getResources(pattern.pattern());
    }
    
    public List<String> getMemberParameterNames(final Member member) {
        return ((HashMap<K, Map<String, Set<String>>>)this.store).getOrDefault(MethodParameterNamesScanner.class.getSimpleName(), Collections.emptyMap()).getOrDefault(this.toName((AnnotatedElement)member), Collections.emptySet()).stream().flatMap(s -> Stream.of(s.split(", "))).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public Collection<Member> getMemberUsage(final Member member) {
        final Set<String> usages = ((HashMap<K, Map<String, Set<String>>>)this.store).getOrDefault(MemberUsageScanner.class.getSimpleName(), Collections.emptyMap()).getOrDefault(this.toName((AnnotatedElement)member), Collections.emptySet());
        return this.forNames(usages, Member.class, this.loaders());
    }
    
    @Deprecated
    public Set<String> getAllTypes() {
        return this.getAll(Scanners.SubTypes);
    }
    
    public Set<String> getAll(final Scanner scanner) {
        final Map<String, Set<String>> map = ((HashMap<K, Map<String, Set<String>>>)this.store).getOrDefault(scanner.index(), Collections.emptyMap());
        return Stream.concat(map.keySet().stream(), map.values().stream().flatMap((Function<? super Set<String>, ? extends Stream<?>>)Collection::stream)).collect((Collector<? super Object, ?, Set<String>>)Collectors.toCollection((Supplier<R>)LinkedHashSet::new));
    }
    
    public Store getStore() {
        return this.store;
    }
    
    public Configuration getConfiguration() {
        return this.configuration;
    }
    
    public File save(final String filename) {
        return this.save(filename, new XmlSerializer());
    }
    
    public File save(final String filename, final Serializer serializer) {
        return serializer.save(this, filename);
    }
    
    ClassLoader[] loaders() {
        return this.configuration.getClassLoaders();
    }
    
    static {
        log = LoggerFactory.getLogger((Class)Reflections.class);
    }
}
