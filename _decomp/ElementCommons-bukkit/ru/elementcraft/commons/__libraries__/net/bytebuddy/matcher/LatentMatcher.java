// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import java.util.Iterator;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface LatentMatcher<T>
{
    ElementMatcher<? super T> resolve(final TypeDescription p0);
    
    public enum ForSelfDeclaredMethod implements LatentMatcher<MethodDescription>
    {
        DECLARED(false), 
        NOT_DECLARED(true);
        
        private final boolean inverted;
        
        private ForSelfDeclaredMethod(final boolean inverted) {
            this.inverted = inverted;
        }
        
        public ElementMatcher<? super MethodDescription> resolve(final TypeDescription typeDescription) {
            return this.inverted ? ElementMatchers.not((ElementMatcher<? super ByteCodeElement>)ElementMatchers.isDeclaredBy(typeDescription)) : ElementMatchers.isDeclaredBy(typeDescription);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Resolved<S> implements LatentMatcher<S>
    {
        private final ElementMatcher<? super S> matcher;
        
        public Resolved(final ElementMatcher<? super S> matcher) {
            this.matcher = matcher;
        }
        
        public ElementMatcher<? super S> resolve(final TypeDescription typeDescription) {
            return this.matcher;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Resolved)o).matcher));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matcher.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForFieldToken implements LatentMatcher<FieldDescription>
    {
        private final FieldDescription.Token token;
        
        public ForFieldToken(final FieldDescription.Token token) {
            this.token = token;
        }
        
        public ElementMatcher<? super FieldDescription> resolve(final TypeDescription typeDescription) {
            return new ResolvedMatcher(this.token.asSignatureToken(typeDescription));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((ForFieldToken)o).token));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.token.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ResolvedMatcher extends ElementMatcher.Junction.ForNonNullValues<FieldDescription>
        {
            private final FieldDescription.SignatureToken signatureToken;
            
            protected ResolvedMatcher(final FieldDescription.SignatureToken signatureToken) {
                this.signatureToken = signatureToken;
            }
            
            @Override
            protected boolean doMatch(final FieldDescription target) {
                return target.asSignatureToken().equals(this.signatureToken);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.signatureToken.equals(((ResolvedMatcher)o).signatureToken)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.signatureToken.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForMethodToken implements LatentMatcher<MethodDescription>
    {
        private final MethodDescription.Token token;
        
        public ForMethodToken(final MethodDescription.Token token) {
            this.token = token;
        }
        
        public ElementMatcher<? super MethodDescription> resolve(final TypeDescription typeDescription) {
            return new ResolvedMatcher(this.token.asSignatureToken(typeDescription));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((ForMethodToken)o).token));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.token.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ResolvedMatcher extends ElementMatcher.Junction.ForNonNullValues<MethodDescription>
        {
            private final MethodDescription.SignatureToken signatureToken;
            
            protected ResolvedMatcher(final MethodDescription.SignatureToken signatureToken) {
                this.signatureToken = signatureToken;
            }
            
            public boolean doMatch(final MethodDescription target) {
                return target.asSignatureToken().equals(this.signatureToken);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.signatureToken.equals(((ResolvedMatcher)o).signatureToken)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.signatureToken.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForRecordComponentToken implements LatentMatcher<RecordComponentDescription>
    {
        private final RecordComponentDescription.Token token;
        
        public ForRecordComponentToken(final RecordComponentDescription.Token token) {
            this.token = token;
        }
        
        public ElementMatcher<? super RecordComponentDescription> resolve(final TypeDescription typeDescription) {
            return ElementMatchers.named(this.token.getName());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((ForRecordComponentToken)o).token));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.token.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Conjunction<S> implements LatentMatcher<S>
    {
        private final List<? extends LatentMatcher<? super S>> matchers;
        
        public Conjunction(final LatentMatcher<? super S>... matcher) {
            this(Arrays.asList((LatentMatcher<? super S>[])matcher));
        }
        
        public Conjunction(final List<? extends LatentMatcher<? super S>> matchers) {
            this.matchers = matchers;
        }
        
        public ElementMatcher<? super S> resolve(final TypeDescription typeDescription) {
            ElementMatcher.Junction<S> matcher = ElementMatchers.any();
            for (final LatentMatcher<? super S> latentMatcher : this.matchers) {
                matcher = matcher.and(latentMatcher.resolve(typeDescription));
            }
            return matcher;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Conjunction)o).matchers));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matchers.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Disjunction<S> implements LatentMatcher<S>
    {
        private final List<? extends LatentMatcher<? super S>> matchers;
        
        public Disjunction(final LatentMatcher<? super S>... matcher) {
            this(Arrays.asList((LatentMatcher<? super S>[])matcher));
        }
        
        public Disjunction(final List<? extends LatentMatcher<? super S>> matchers) {
            this.matchers = matchers;
        }
        
        public ElementMatcher<? super S> resolve(final TypeDescription typeDescription) {
            ElementMatcher.Junction<S> matcher = ElementMatchers.none();
            for (final LatentMatcher<? super S> latentMatcher : this.matchers) {
                matcher = matcher.or(latentMatcher.resolve(typeDescription));
            }
            return matcher;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Disjunction)o).matchers));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matchers.hashCode();
        }
    }
}
