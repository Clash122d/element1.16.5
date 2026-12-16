// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.fuzzy;

import java.util.ArrayList;
import java.util.Iterator;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.util.Collection;
import com.comphenix.protocol.reflect.MethodInfo;
import java.lang.reflect.Field;
import com.google.common.collect.ImmutableList;

public class FuzzyClassContract implements AbstractFuzzyMatcher<Class<?>>
{
    private final ImmutableList<AbstractFuzzyMatcher<Field>> fieldContracts;
    private final ImmutableList<AbstractFuzzyMatcher<MethodInfo>> methodContracts;
    private final ImmutableList<AbstractFuzzyMatcher<MethodInfo>> constructorContracts;
    private final ImmutableList<AbstractFuzzyMatcher<Class<?>>> baseclassContracts;
    private final ImmutableList<AbstractFuzzyMatcher<Class<?>>> interfaceContracts;
    
    private FuzzyClassContract(final Builder builder) {
        this.fieldContracts = (ImmutableList<AbstractFuzzyMatcher<Field>>)ImmutableList.copyOf((Collection)builder.fieldContracts);
        this.methodContracts = (ImmutableList<AbstractFuzzyMatcher<MethodInfo>>)ImmutableList.copyOf((Collection)builder.methodContracts);
        this.constructorContracts = (ImmutableList<AbstractFuzzyMatcher<MethodInfo>>)ImmutableList.copyOf((Collection)builder.constructorContracts);
        this.baseclassContracts = (ImmutableList<AbstractFuzzyMatcher<Class<?>>>)ImmutableList.copyOf((Collection)builder.baseclassContracts);
        this.interfaceContracts = (ImmutableList<AbstractFuzzyMatcher<Class<?>>>)ImmutableList.copyOf((Collection)builder.interfaceContracts);
    }
    
    public static Builder newBuilder() {
        return new Builder();
    }
    
    public ImmutableList<AbstractFuzzyMatcher<Field>> getFieldContracts() {
        return this.fieldContracts;
    }
    
    public ImmutableList<AbstractFuzzyMatcher<MethodInfo>> getMethodContracts() {
        return this.methodContracts;
    }
    
    public ImmutableList<AbstractFuzzyMatcher<MethodInfo>> getConstructorContracts() {
        return this.constructorContracts;
    }
    
    public ImmutableList<AbstractFuzzyMatcher<Class<?>>> getBaseclassContracts() {
        return this.baseclassContracts;
    }
    
    public ImmutableList<AbstractFuzzyMatcher<Class<?>>> getInterfaceContracts() {
        return this.interfaceContracts;
    }
    
    @Override
    public boolean isMatch(final Class<?> value, final Object parent) {
        final FuzzyReflection reflection = FuzzyReflection.fromClass(value, true);
        return this.processValue(value.getSuperclass(), parent, (List<AbstractFuzzyMatcher<Class<?>>>)this.baseclassContracts) && this.processContracts(Arrays.asList(value.getInterfaces()), parent, (List<AbstractFuzzyMatcher<Class<?>>>)this.interfaceContracts) && this.processContracts(reflection.getFields(), value, (List<AbstractFuzzyMatcher<Field>>)this.fieldContracts) && this.processContracts(MethodInfo.fromMethods(reflection.getMethods()), value, (List<AbstractFuzzyMatcher<MethodInfo>>)this.methodContracts) && this.processContracts(MethodInfo.fromConstructors(value.getDeclaredConstructors()), value, (List<AbstractFuzzyMatcher<MethodInfo>>)this.constructorContracts);
    }
    
    private <T> boolean processContracts(final Collection<T> values, final Object parent, final List<AbstractFuzzyMatcher<T>> matchers) {
        if (values.isEmpty() || matchers.isEmpty()) {
            return true;
        }
        int acceptingMatchers = 0;
        for (final T value : values) {
            if (this.processValue(value, parent, matchers) && ++acceptingMatchers == matchers.size()) {
                return true;
            }
        }
        return false;
    }
    
    private <T> boolean processValue(final T value, final Object parent, final List<AbstractFuzzyMatcher<T>> matchers) {
        for (final AbstractFuzzyMatcher<T> matcher : matchers) {
            if (!matcher.isMatch(value, parent)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder("FuzzyClassContract={\n");
        if (!this.fieldContracts.isEmpty()) {
            builder.append("  fields=").append(this.fieldContracts).append("\n");
        }
        if (!this.methodContracts.isEmpty()) {
            builder.append("  methods=").append(this.methodContracts).append("\n");
        }
        if (!this.constructorContracts.isEmpty()) {
            builder.append("  constructors=").append(this.constructorContracts).append("\n");
        }
        if (!this.baseclassContracts.isEmpty()) {
            builder.append("  baseClasses=").append(this.baseclassContracts).append("\n");
        }
        if (!this.interfaceContracts.isEmpty()) {
            builder.append("  interfaceClasses=").append(this.interfaceContracts).append("\n");
        }
        return builder.append("}").toString();
    }
    
    public static final class Builder
    {
        private final List<AbstractFuzzyMatcher<Field>> fieldContracts;
        private final List<AbstractFuzzyMatcher<MethodInfo>> methodContracts;
        private final List<AbstractFuzzyMatcher<MethodInfo>> constructorContracts;
        private final List<AbstractFuzzyMatcher<Class<?>>> baseclassContracts;
        private final List<AbstractFuzzyMatcher<Class<?>>> interfaceContracts;
        
        public Builder() {
            this.fieldContracts = new ArrayList<AbstractFuzzyMatcher<Field>>();
            this.methodContracts = new ArrayList<AbstractFuzzyMatcher<MethodInfo>>();
            this.constructorContracts = new ArrayList<AbstractFuzzyMatcher<MethodInfo>>();
            this.baseclassContracts = new ArrayList<AbstractFuzzyMatcher<Class<?>>>();
            this.interfaceContracts = new ArrayList<AbstractFuzzyMatcher<Class<?>>>();
        }
        
        public Builder field(final AbstractFuzzyMatcher<Field> matcher) {
            this.fieldContracts.add(matcher);
            return this;
        }
        
        public Builder field(final FuzzyFieldContract.Builder builder) {
            return this.field(builder.build());
        }
        
        public Builder method(final AbstractFuzzyMatcher<MethodInfo> matcher) {
            this.methodContracts.add(matcher);
            return this;
        }
        
        public Builder method(final FuzzyMethodContract.Builder builder) {
            return this.method(builder.build());
        }
        
        public Builder constructor(final AbstractFuzzyMatcher<MethodInfo> matcher) {
            this.constructorContracts.add(matcher);
            return this;
        }
        
        public Builder constructor(final FuzzyMethodContract.Builder builder) {
            return this.constructor(builder.build());
        }
        
        public Builder baseclass(final AbstractFuzzyMatcher<Class<?>> matcher) {
            this.baseclassContracts.add(matcher);
            return this;
        }
        
        public Builder baseclass(final Builder builder) {
            return this.baseclass(builder.build());
        }
        
        public Builder interfaces(final AbstractFuzzyMatcher<Class<?>> matcher) {
            this.interfaceContracts.add(matcher);
            return this;
        }
        
        public Builder interfaces(final Builder builder) {
            return this.interfaces(builder.build());
        }
        
        public FuzzyClassContract build() {
            return new FuzzyClassContract(this, null);
        }
    }
}
