// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.ParameterRecognitionException;
import java.util.Iterator;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterRecognizer;

@Deprecated(since = "6.4", forRemoval = true)
public class ParamLocationRecognizer implements ParameterRecognizer
{
    private Map<String, NamedParameterDescriptor<?>> namedParameterDescriptors;
    private Map<Integer, OrdinalParameterDescriptor<?>> ordinalParameterDescriptors;
    private Map<String, InFlightNamedParameterState> inFlightNamedStateMap;
    private Map<Integer, InFlightOrdinalParameterState> inFlightOrdinalStateMap;
    private Map<Integer, InFlightJpaOrdinalParameterState> inFlightJpaOrdinalStateMap;
    private final int jdbcStyleOrdinalCountBase;
    private int jdbcStyleOrdinalCount;
    
    public ParamLocationRecognizer(final int jdbcStyleOrdinalCountBase) {
        this.jdbcStyleOrdinalCountBase = jdbcStyleOrdinalCountBase;
        this.jdbcStyleOrdinalCount = jdbcStyleOrdinalCountBase;
    }
    
    public void validate() {
        if (this.inFlightNamedStateMap != null && (this.inFlightOrdinalStateMap != null || this.inFlightJpaOrdinalStateMap != null)) {
            throw this.mixedParamStrategy();
        }
        if (this.inFlightOrdinalStateMap != null && this.inFlightJpaOrdinalStateMap != null) {
            throw this.mixedParamStrategy();
        }
        if (this.inFlightNamedStateMap != null) {
            final Map<String, NamedParameterDescriptor<?>> tmp = new HashMap<String, NamedParameterDescriptor<?>>();
            for (final InFlightNamedParameterState inFlightState : this.inFlightNamedStateMap.values()) {
                tmp.put(inFlightState.name, inFlightState.complete());
            }
            this.namedParameterDescriptors = Collections.unmodifiableMap((Map<? extends String, ? extends NamedParameterDescriptor<?>>)tmp);
        }
        else {
            this.namedParameterDescriptors = Collections.emptyMap();
        }
        if (this.inFlightOrdinalStateMap == null && this.inFlightJpaOrdinalStateMap == null) {
            this.ordinalParameterDescriptors = Collections.emptyMap();
        }
        else {
            final Map<Integer, OrdinalParameterDescriptor<?>> tmp2 = new HashMap<Integer, OrdinalParameterDescriptor<?>>();
            if (this.inFlightOrdinalStateMap != null) {
                for (final InFlightOrdinalParameterState state : this.inFlightOrdinalStateMap.values()) {
                    tmp2.put(state.identifier, state.complete());
                }
            }
            else {
                for (final InFlightJpaOrdinalParameterState state2 : this.inFlightJpaOrdinalStateMap.values()) {
                    tmp2.put(state2.identifier, state2.complete());
                }
            }
            this.ordinalParameterDescriptors = Collections.unmodifiableMap((Map<? extends Integer, ? extends OrdinalParameterDescriptor<?>>)tmp2);
        }
    }
    
    private ParameterRecognitionException mixedParamStrategy() {
        throw new ParameterRecognitionException("Mixed parameter strategies - use just one of named, positional or JPA-ordinal strategy");
    }
    
    public Map<String, NamedParameterDescriptor<?>> getNamedParameterDescriptionMap() {
        return this.namedParameterDescriptors;
    }
    
    public Map<Integer, OrdinalParameterDescriptor<?>> getOrdinalParameterDescriptionMap() {
        return this.ordinalParameterDescriptors;
    }
    
    @Override
    public void ordinalParameter(final int position) {
        if (this.inFlightOrdinalStateMap == null) {
            this.inFlightOrdinalStateMap = new HashMap<Integer, InFlightOrdinalParameterState>();
        }
        final int label = this.jdbcStyleOrdinalCount++;
        this.inFlightOrdinalStateMap.put(label, new InFlightOrdinalParameterState(label, label - this.jdbcStyleOrdinalCountBase, position));
    }
    
    @Override
    public void namedParameter(final String name, final int position) {
        this.getOrBuildNamedParameterDescription(name).add(position);
    }
    
    private InFlightNamedParameterState getOrBuildNamedParameterDescription(final String name) {
        if (this.inFlightNamedStateMap == null) {
            this.inFlightNamedStateMap = new HashMap<String, InFlightNamedParameterState>();
        }
        InFlightNamedParameterState descriptor = this.inFlightNamedStateMap.get(name);
        if (descriptor == null) {
            descriptor = new InFlightNamedParameterState(name);
            this.inFlightNamedStateMap.put(name, descriptor);
        }
        return descriptor;
    }
    
    @Override
    public void jpaPositionalParameter(final int name, final int position) {
        this.getOrBuildJpaOrdinalParameterDescription(name).add(position);
    }
    
    private InFlightJpaOrdinalParameterState getOrBuildJpaOrdinalParameterDescription(final int name) {
        if (this.inFlightJpaOrdinalStateMap == null) {
            this.inFlightJpaOrdinalStateMap = new HashMap<Integer, InFlightJpaOrdinalParameterState>();
        }
        InFlightJpaOrdinalParameterState descriptor = this.inFlightJpaOrdinalStateMap.get(name);
        if (descriptor == null) {
            descriptor = new InFlightJpaOrdinalParameterState(name);
            this.inFlightJpaOrdinalStateMap.put(name, descriptor);
        }
        return descriptor;
    }
    
    @Override
    public void other(final char character) {
    }
    
    public static class InFlightNamedParameterState
    {
        private final String name;
        private final List<Integer> sourcePositions;
        
        InFlightNamedParameterState(final String name) {
            this.sourcePositions = new ArrayList<Integer>();
            this.name = name;
        }
        
        private void add(final int position) {
            this.sourcePositions.add(position);
        }
        
        private NamedParameterDescriptor<?> complete() {
            return new NamedParameterDescriptor<Object>(this.name, null, ArrayHelper.toIntArray(this.sourcePositions));
        }
    }
    
    public static class InFlightOrdinalParameterState
    {
        private final int identifier;
        private final int valuePosition;
        private final int sourcePosition;
        
        InFlightOrdinalParameterState(final int label, final int valuePosition, final int sourcePosition) {
            this.identifier = label;
            this.valuePosition = valuePosition;
            this.sourcePosition = sourcePosition;
        }
        
        private OrdinalParameterDescriptor<?> complete() {
            return new OrdinalParameterDescriptor<Object>(this.identifier, this.valuePosition, null, new int[] { this.sourcePosition });
        }
    }
    
    public static class InFlightJpaOrdinalParameterState
    {
        private final int identifier;
        private final List<Integer> sourcePositions;
        
        InFlightJpaOrdinalParameterState(final int identifier) {
            this.sourcePositions = new ArrayList<Integer>();
            this.identifier = identifier;
        }
        
        private void add(final int position) {
            this.sourcePositions.add(position);
        }
        
        private OrdinalParameterDescriptor<?> complete() {
            return new OrdinalParameterDescriptor<Object>(this.identifier, this.identifier - 1, null, ArrayHelper.toIntArray(this.sourcePositions));
        }
    }
}
