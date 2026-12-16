// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.node;

import java.util.Objects;
import java.util.function.Function;
import me.lucko.spark.common.util.MethodDisambiguator;

public final class MergeMode
{
    private final MethodDisambiguator methodDisambiguator;
    private final boolean separateParentCalls;
    
    public static MergeMode sameMethod(final MethodDisambiguator methodDisambiguator) {
        return new MergeMode(methodDisambiguator, false);
    }
    
    public static MergeMode separateParentCalls(final MethodDisambiguator methodDisambiguator) {
        return new MergeMode(methodDisambiguator, true);
    }
    
    MergeMode(final MethodDisambiguator methodDisambiguator, final boolean separateParentCalls) {
        this.methodDisambiguator = methodDisambiguator;
        this.separateParentCalls = separateParentCalls;
    }
    
    public MethodDisambiguator getMethodDisambiguator() {
        return this.methodDisambiguator;
    }
    
    public boolean separateParentCalls() {
        return this.separateParentCalls;
    }
    
    public boolean shouldMerge(final StackTraceNode n1, final StackTraceNode n2) {
        if (!n1.getClassName().equals(n2.getClassName())) {
            return false;
        }
        if (!n1.getMethodName().equals(n2.getMethodName())) {
            return false;
        }
        if (this.separateParentCalls && n1.getParentLineNumber() != n2.getParentLineNumber()) {
            return false;
        }
        final String desc1 = this.methodDisambiguator.disambiguate(n1).map((Function<? super MethodDisambiguator.MethodDescription, ? extends String>)MethodDisambiguator.MethodDescription::getDesc).orElse(null);
        final String desc2 = this.methodDisambiguator.disambiguate(n2).map((Function<? super MethodDisambiguator.MethodDescription, ? extends String>)MethodDisambiguator.MethodDescription::getDesc).orElse(null);
        return (desc1 == null && desc2 == null) || Objects.equals(desc1, desc2);
    }
}
