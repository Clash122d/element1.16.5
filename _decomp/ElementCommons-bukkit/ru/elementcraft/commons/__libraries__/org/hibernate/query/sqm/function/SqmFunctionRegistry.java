// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import java.util.function.BiConsumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.NamedFunctionDescriptorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.PatternFunctionDescriptorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.Iterator;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.Map;
import java.util.stream.Stream;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CaseInsensitiveDictionary;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class SqmFunctionRegistry
{
    private static final Logger log;
    private final CaseInsensitiveDictionary<SqmFunctionDescriptor> functionMap;
    private final CaseInsensitiveDictionary<String> alternateKeyMap;
    
    public SqmFunctionRegistry() {
        this.functionMap = new CaseInsensitiveDictionary<SqmFunctionDescriptor>();
        this.alternateKeyMap = new CaseInsensitiveDictionary<String>();
        SqmFunctionRegistry.log.trace("SqmFunctionRegistry created");
    }
    
    public Set<String> getValidFunctionKeys() {
        return this.functionMap.unmodifiableKeySet();
    }
    
    public Stream<Map.Entry<String, SqmFunctionDescriptor>> getFunctionsByName() {
        final Map<String, SqmFunctionDescriptor> sortedFunctionMap = new TreeMap<String, SqmFunctionDescriptor>(String.CASE_INSENSITIVE_ORDER);
        for (final Map.Entry<String, SqmFunctionDescriptor> e : this.functionMap.unmodifiableEntrySet()) {
            sortedFunctionMap.put(e.getKey(), e.getValue());
        }
        for (final Map.Entry<String, String> e2 : this.alternateKeyMap.unmodifiableEntrySet()) {
            sortedFunctionMap.put(e2.getKey(), this.functionMap.get(e2.getValue()));
        }
        return sortedFunctionMap.entrySet().stream();
    }
    
    public SqmFunctionDescriptor findFunctionDescriptor(final String functionName) {
        SqmFunctionDescriptor found = null;
        final String alternateKeyResolution = this.alternateKeyMap.get(functionName);
        if (alternateKeyResolution != null) {
            found = this.functionMap.get(alternateKeyResolution);
        }
        if (found == null) {
            found = this.functionMap.get(functionName);
        }
        return found;
    }
    
    public SqmFunctionDescriptor register(final String registrationKey, final SqmFunctionDescriptor function) {
        final SqmFunctionDescriptor priorRegistration = this.functionMap.put(registrationKey, function);
        SqmFunctionRegistry.log.debugf("Registered SqmFunctionTemplate [%s] under %s; prior registration was %s", function, registrationKey, priorRegistration);
        this.alternateKeyMap.remove(registrationKey);
        return function;
    }
    
    public SqmFunctionDescriptor registerPattern(final String name, final String pattern) {
        return this.patternDescriptorBuilder(name, pattern).register();
    }
    
    public SqmFunctionDescriptor registerPattern(final String name, final String pattern, final BasicType returnType) {
        return this.patternDescriptorBuilder(name, pattern).setInvariantType(returnType).register();
    }
    
    public PatternFunctionDescriptorBuilder patternDescriptorBuilder(final String registrationKey, final String pattern) {
        return new PatternFunctionDescriptorBuilder(this, registrationKey, FunctionKind.NORMAL, pattern);
    }
    
    public PatternFunctionDescriptorBuilder patternAggregateDescriptorBuilder(final String registrationKey, final String pattern) {
        return new PatternFunctionDescriptorBuilder(this, registrationKey, FunctionKind.AGGREGATE, pattern);
    }
    
    public SqmFunctionDescriptor registerNamed(final String name) {
        return this.namedDescriptorBuilder(name).register();
    }
    
    public SqmFunctionDescriptor registerNamed(final String name, final BasicType returnType) {
        return this.namedDescriptorBuilder(name, name).setInvariantType(returnType).register();
    }
    
    public NamedFunctionDescriptorBuilder namedDescriptorBuilder(final String name) {
        return this.namedDescriptorBuilder(name, name);
    }
    
    public NamedFunctionDescriptorBuilder namedAggregateDescriptorBuilder(final String name) {
        return this.namedAggregateDescriptorBuilder(name, name);
    }
    
    public NamedFunctionDescriptorBuilder namedOrderedSetAggregateDescriptorBuilder(final String name) {
        return this.namedOrderedSetAggregateDescriptorBuilder(name, name);
    }
    
    public NamedFunctionDescriptorBuilder namedWindowDescriptorBuilder(final String name) {
        return this.namedWindowDescriptorBuilder(name, name);
    }
    
    public NamedFunctionDescriptorBuilder namedDescriptorBuilder(final String registrationKey, final String name) {
        return new NamedFunctionDescriptorBuilder(this, registrationKey, FunctionKind.NORMAL, name);
    }
    
    public NamedFunctionDescriptorBuilder namedAggregateDescriptorBuilder(final String registrationKey, final String name) {
        return new NamedFunctionDescriptorBuilder(this, registrationKey, FunctionKind.AGGREGATE, name);
    }
    
    public NamedFunctionDescriptorBuilder namedOrderedSetAggregateDescriptorBuilder(final String registrationKey, final String name) {
        return new NamedFunctionDescriptorBuilder(this, registrationKey, FunctionKind.ORDERED_SET_AGGREGATE, name);
    }
    
    public NamedFunctionDescriptorBuilder namedWindowDescriptorBuilder(final String registrationKey, final String name) {
        return new NamedFunctionDescriptorBuilder(this, registrationKey, FunctionKind.WINDOW, name);
    }
    
    public NamedFunctionDescriptorBuilder noArgsBuilder(final String name) {
        return this.noArgsBuilder(name, name);
    }
    
    public NamedFunctionDescriptorBuilder noArgsBuilder(final String registrationKey, final String name) {
        return this.namedDescriptorBuilder(registrationKey, name).setExactArgumentCount(0);
    }
    
    public SqmFunctionDescriptor registerNoArgs(final String name) {
        return this.registerNoArgs(name, name);
    }
    
    public SqmFunctionDescriptor registerNoArgs(final String registrationKey, final String name) {
        return this.noArgsBuilder(registrationKey, name).register();
    }
    
    public SqmFunctionDescriptor registerNoArgs(final String name, final BasicType returnType) {
        return this.registerNoArgs(name, name, returnType);
    }
    
    public SqmFunctionDescriptor registerNoArgs(final String registrationKey, final String name, final BasicType returnType) {
        return this.noArgsBuilder(registrationKey, name).setInvariantType(returnType).register();
    }
    
    public SqmFunctionDescriptor wrapInJdbcEscape(final String name, final SqmFunctionDescriptor wrapped) {
        final JdbcEscapeFunctionDescriptor wrapperTemplate = new JdbcEscapeFunctionDescriptor(name, wrapped);
        this.register(name, wrapperTemplate);
        return wrapperTemplate;
    }
    
    public void registerAlternateKey(final String alternateKey, final String mappedKey) {
        assert this.functionMap.containsKey(mappedKey);
        SqmFunctionRegistry.log.debugf("Registering alternate key : %s -> %s", alternateKey, mappedKey);
        this.alternateKeyMap.put(alternateKey, mappedKey);
    }
    
    public MultipatternSqmFunctionDescriptor registerNullaryUnaryPattern(final String name, final BasicType type, final String pattern0, final String pattern1, final FunctionParameterType parameterType, final TypeConfiguration typeConfiguration) {
        return this.registerPatterns(name, type, new FunctionParameterType[] { parameterType }, typeConfiguration, pattern0, pattern1);
    }
    
    public MultipatternSqmFunctionDescriptor registerUnaryBinaryPattern(final String name, final String pattern1, final String pattern2, final FunctionParameterType parameterType1, final FunctionParameterType parameterType2, final TypeConfiguration typeConfiguration) {
        return this.registerPatterns(name, new FunctionParameterType[] { parameterType1, parameterType2 }, typeConfiguration, null, pattern1, pattern2);
    }
    
    public MultipatternSqmFunctionDescriptor registerUnaryBinaryPattern(final String name, final BasicType<?> type, final String pattern1, final String pattern2, final FunctionParameterType parameterType1, final FunctionParameterType parameterType2, final TypeConfiguration typeConfiguration) {
        return this.registerPatterns(name, type, new FunctionParameterType[] { parameterType1, parameterType2 }, typeConfiguration, null, pattern1, pattern2);
    }
    
    public MultipatternSqmFunctionDescriptor registerBinaryTernaryPattern(final String name, final BasicType<?> type, final String pattern2, final String pattern3, final FunctionParameterType parameterType1, final FunctionParameterType parameterType2, final FunctionParameterType parameterType3, final TypeConfiguration typeConfiguration) {
        return this.registerPatterns(name, type, new FunctionParameterType[] { parameterType1, parameterType2, parameterType3 }, typeConfiguration, null, null, pattern2, pattern3);
    }
    
    public MultipatternSqmFunctionDescriptor registerTernaryQuaternaryPattern(final String name, final BasicType<?> type, final String pattern3, final String pattern4, final FunctionParameterType parameterType1, final FunctionParameterType parameterType2, final FunctionParameterType parameterType3, final FunctionParameterType parameterType4, final TypeConfiguration typeConfiguration) {
        return this.registerPatterns(name, type, new FunctionParameterType[] { parameterType1, parameterType2, parameterType3, parameterType4 }, typeConfiguration, null, null, null, pattern3, pattern4);
    }
    
    private MultipatternSqmFunctionDescriptor registerPatterns(final String name, final FunctionParameterType[] parameterTypes, final TypeConfiguration typeConfiguration, final String... patterns) {
        final SqmFunctionDescriptor[] descriptors = new SqmFunctionDescriptor[patterns.length];
        for (int i = 0; i < patterns.length; ++i) {
            final String pattern = patterns[i];
            if (pattern != null) {
                descriptors[i] = this.patternDescriptorBuilder(name, pattern).setExactArgumentCount(i).setParameterTypes(parameterTypes).setReturnTypeResolver(StandardFunctionReturnTypeResolvers.useArgType(1)).descriptor();
            }
        }
        final MultipatternSqmFunctionDescriptor function = new MultipatternSqmFunctionDescriptor(name, descriptors, typeConfiguration, parameterTypes);
        this.register(name, function);
        return function;
    }
    
    private MultipatternSqmFunctionDescriptor registerPatterns(final String name, final BasicType<?> type, final FunctionParameterType[] parameterTypes, final TypeConfiguration typeConfiguration, final String... patterns) {
        final SqmFunctionDescriptor[] descriptors = new SqmFunctionDescriptor[patterns.length];
        for (int i = 0; i < patterns.length; ++i) {
            final String pattern = patterns[i];
            if (pattern != null) {
                descriptors[i] = this.patternDescriptorBuilder(name, pattern).setExactArgumentCount(i).setParameterTypes(parameterTypes).setInvariantType(type).descriptor();
            }
        }
        final MultipatternSqmFunctionDescriptor function = new MultipatternSqmFunctionDescriptor(name, descriptors, type, typeConfiguration, parameterTypes);
        this.register(name, function);
        return function;
    }
    
    public void overlay(final SqmFunctionRegistry registryToOverly) {
        final CaseInsensitiveDictionary<SqmFunctionDescriptor> functionMap = this.functionMap;
        Objects.requireNonNull(registryToOverly);
        functionMap.forEach(registryToOverly::register);
        final CaseInsensitiveDictionary<String> alternateKeyMap = this.alternateKeyMap;
        Objects.requireNonNull(registryToOverly);
        alternateKeyMap.forEach(registryToOverly::registerAlternateKey);
    }
    
    public void close() {
        this.functionMap.clear();
        this.alternateKeyMap.clear();
    }
    
    static {
        log = Logger.getLogger(SqmFunctionRegistry.class);
    }
}
