// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.fuzzy;

import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import java.lang.reflect.Member;
import java.util.Map;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import com.comphenix.protocol.reflect.MethodInfo;

public class FuzzyMethodContract extends AbstractFuzzyMember<MethodInfo>
{
    private AbstractFuzzyMatcher<Class<?>> returnMatcher;
    private List<ParameterClassMatcher> paramMatchers;
    private List<ParameterClassMatcher> exceptionMatchers;
    private Integer paramCount;
    
    private FuzzyMethodContract() {
        this.returnMatcher = ClassTypeMatcher.MATCH_ALL;
        this.paramMatchers = new ArrayList<ParameterClassMatcher>();
        this.exceptionMatchers = new ArrayList<ParameterClassMatcher>();
    }
    
    private FuzzyMethodContract(final FuzzyMethodContract other) {
        super(other);
        this.returnMatcher = ClassTypeMatcher.MATCH_ALL;
        this.returnMatcher = other.returnMatcher;
        this.paramMatchers = other.paramMatchers;
        this.exceptionMatchers = other.exceptionMatchers;
        this.paramCount = other.paramCount;
    }
    
    public static Builder newBuilder() {
        return new Builder();
    }
    
    private static FuzzyMethodContract immutableCopy(final FuzzyMethodContract other) {
        final FuzzyMethodContract copy = new FuzzyMethodContract(other);
        copy.paramMatchers = (List<ParameterClassMatcher>)ImmutableList.copyOf((Collection)copy.paramMatchers);
        copy.exceptionMatchers = (List<ParameterClassMatcher>)ImmutableList.copyOf((Collection)copy.exceptionMatchers);
        return copy;
    }
    
    public AbstractFuzzyMatcher<Class<?>> getReturnMatcher() {
        return this.returnMatcher;
    }
    
    public ImmutableList<ParameterClassMatcher> getParamMatchers() {
        if (this.paramMatchers instanceof ImmutableList) {
            return (ImmutableList<ParameterClassMatcher>)this.paramMatchers;
        }
        throw new IllegalStateException("Lists haven't been sealed yet.");
    }
    
    public List<ParameterClassMatcher> getExceptionMatchers() {
        if (this.exceptionMatchers instanceof ImmutableList) {
            return this.exceptionMatchers;
        }
        throw new IllegalStateException("Lists haven't been sealed yet.");
    }
    
    public Integer getParamCount() {
        return this.paramCount;
    }
    
    @Override
    public boolean isMatch(final MethodInfo value, final Object parent) {
        if (!super.isMatch(value, parent)) {
            return false;
        }
        if (!this.returnMatcher.isMatch(value.getReturnType(), value)) {
            return false;
        }
        final Class<?>[] params = value.getParameterTypes();
        return (this.paramCount == null || this.paramCount == params.length) && this.matchTypes(params, value, this.paramMatchers) && this.matchTypes(value.getExceptionTypes(), value, this.exceptionMatchers);
    }
    
    private boolean matchTypes(final Class<?>[] types, final MethodInfo parent, final List<ParameterClassMatcher> matchers) {
        if (matchers.isEmpty()) {
            return true;
        }
        int acceptingMatchers = 0;
        for (int i = 0; i < types.length; ++i) {
            if (this.processValue(types[i], parent, i, matchers) && ++acceptingMatchers == matchers.size()) {
                return true;
            }
        }
        return false;
    }
    
    private boolean processValue(final Class<?> value, final MethodInfo parent, final int index, final List<ParameterClassMatcher> matchers) {
        for (final ParameterClassMatcher matcher : matchers) {
            if (matcher.isParameterMatch(value, parent, index)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected Map<String, Object> getKeyValueView() {
        final Map<String, Object> member = super.getKeyValueView();
        if (this.returnMatcher != ClassTypeMatcher.MATCH_ALL) {
            member.put("return", this.returnMatcher);
        }
        if (!this.paramMatchers.isEmpty()) {
            member.put("params", this.paramMatchers);
        }
        if (!this.exceptionMatchers.isEmpty()) {
            member.put("exceptions", this.exceptionMatchers);
        }
        if (this.paramCount != null) {
            member.put("paramCount", this.paramCount);
        }
        return member;
    }
    
    private static final class ParameterClassMatcher implements AbstractFuzzyMatcher<Class<?>[]>
    {
        private final AbstractFuzzyMatcher<Class<?>> typeMatcher;
        private final Integer indexMatch;
        
        public ParameterClassMatcher(@Nonnull final AbstractFuzzyMatcher<Class<?>> typeMatcher) {
            this(typeMatcher, null);
        }
        
        public ParameterClassMatcher(@Nonnull final AbstractFuzzyMatcher<Class<?>> typeMatcher, final Integer indexMatch) {
            this.typeMatcher = typeMatcher;
            this.indexMatch = indexMatch;
        }
        
        public boolean isParameterMatch(final Class<?> param, final MethodInfo parent, final int index) {
            return (this.indexMatch == null || this.indexMatch == index) && this.typeMatcher.isMatch(param, parent);
        }
        
        @Override
        public boolean isMatch(final Class<?>[] value, final Object parent) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public String toString() {
            return String.format("{ Parameter Type: %s, Index: %s }", this.typeMatcher, this.indexMatch);
        }
    }
    
    public static final class Builder extends AbstractFuzzyMember.Builder<FuzzyMethodContract>
    {
        @Override
        public Builder requireModifier(final int modifier) {
            super.requireModifier(modifier);
            return this;
        }
        
        @Override
        public Builder requirePublic() {
            super.requirePublic();
            return this;
        }
        
        @Override
        public Builder banModifier(final int modifier) {
            super.banModifier(modifier);
            return this;
        }
        
        @Override
        public Builder nameRegex(final String regex) {
            super.nameRegex(regex);
            return this;
        }
        
        @Override
        public Builder nameRegex(final Pattern pattern) {
            super.nameRegex(pattern);
            return this;
        }
        
        @Override
        public Builder nameExact(final String name) {
            super.nameExact(name);
            return this;
        }
        
        @Override
        public Builder declaringClassExactType(final Class<?> declaringClass) {
            super.declaringClassExactType(declaringClass);
            return this;
        }
        
        @Override
        public Builder declaringClassSuperOf(final Class<?> declaringClass) {
            super.declaringClassSuperOf(declaringClass);
            return this;
        }
        
        @Override
        public Builder declaringClassDerivedOf(final Class<?> declaringClass) {
            super.declaringClassDerivedOf(declaringClass);
            return this;
        }
        
        @Override
        public Builder declaringClassMatching(final AbstractFuzzyMatcher<Class<?>> classMatcher) {
            super.declaringClassMatching(classMatcher);
            return this;
        }
        
        public Builder parameterExactType(final Class<?> type) {
            ((FuzzyMethodContract)this.member).paramMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchExact(type)));
            return this;
        }
        
        public Builder parameterSuperOf(final Class<?> type) {
            ((FuzzyMethodContract)this.member).paramMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchSuper(type)));
            return this;
        }
        
        public Builder parameterDerivedOf(final Class<?> type) {
            ((FuzzyMethodContract)this.member).paramMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchDerived(type)));
            return this;
        }
        
        public Builder parameterMatches(final AbstractFuzzyMatcher<Class<?>> classMatcher) {
            ((FuzzyMethodContract)this.member).paramMatchers.add(new ParameterClassMatcher(classMatcher));
            return this;
        }
        
        public Builder parameterExactType(final Class<?> type, final int index) {
            ((FuzzyMethodContract)this.member).paramMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchExact(type), index));
            return this;
        }
        
        public Builder parameterExactArray(final Class<?>... types) {
            this.parameterCount(types.length);
            for (int i = 0; i < types.length; ++i) {
                this.parameterExactType(types[i], i);
            }
            return this;
        }
        
        public Builder parameterSuperOf(final Class<?> type, final int index) {
            ((FuzzyMethodContract)this.member).paramMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchSuper(type), index));
            return this;
        }
        
        public Builder parameterDerivedOf(final Class<?> type, final int index) {
            ((FuzzyMethodContract)this.member).paramMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchDerived(type), index));
            return this;
        }
        
        public Builder parameterMatches(final AbstractFuzzyMatcher<Class<?>> classMatcher, final int index) {
            ((FuzzyMethodContract)this.member).paramMatchers.add(new ParameterClassMatcher(classMatcher, index));
            return this;
        }
        
        public Builder parameterCount(final int expectedCount) {
            ((FuzzyMethodContract)this.member).paramCount = expectedCount;
            return this;
        }
        
        public Builder returnTypeVoid() {
            return this.returnTypeExact(Void.TYPE);
        }
        
        public Builder returnTypeExact(final Class<?> type) {
            ((FuzzyMethodContract)this.member).returnMatcher = FuzzyMatchers.matchExact(type);
            return this;
        }
        
        public Builder returnDerivedOf(final Class<?> type) {
            ((FuzzyMethodContract)this.member).returnMatcher = FuzzyMatchers.matchDerived(type);
            return this;
        }
        
        public Builder returnTypeMatches(final AbstractFuzzyMatcher<Class<?>> classMatcher) {
            ((FuzzyMethodContract)this.member).returnMatcher = classMatcher;
            return this;
        }
        
        public Builder exceptionExactType(final Class<?> type) {
            ((FuzzyMethodContract)this.member).exceptionMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchExact(type)));
            return this;
        }
        
        public Builder exceptionSuperOf(final Class<?> type) {
            ((FuzzyMethodContract)this.member).exceptionMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchSuper(type)));
            return this;
        }
        
        public Builder exceptionMatches(final AbstractFuzzyMatcher<Class<?>> classMatcher) {
            ((FuzzyMethodContract)this.member).exceptionMatchers.add(new ParameterClassMatcher(classMatcher));
            return this;
        }
        
        public Builder exceptionExactType(final Class<?> type, final int index) {
            ((FuzzyMethodContract)this.member).exceptionMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchExact(type), index));
            return this;
        }
        
        public Builder exceptionSuperOf(final Class<?> type, final int index) {
            ((FuzzyMethodContract)this.member).exceptionMatchers.add(new ParameterClassMatcher(FuzzyMatchers.matchSuper(type), index));
            return this;
        }
        
        public Builder exceptionMatches(final AbstractFuzzyMatcher<Class<?>> classMatcher, final int index) {
            ((FuzzyMethodContract)this.member).exceptionMatchers.add(new ParameterClassMatcher(classMatcher, index));
            return this;
        }
        
        @Nonnull
        @Override
        protected FuzzyMethodContract initialMember() {
            return new FuzzyMethodContract((FuzzyMethodContract$1)null);
        }
        
        @Override
        public FuzzyMethodContract build() {
            this.member.prepareBuild();
            return immutableCopy((FuzzyMethodContract)this.member);
        }
    }
}
