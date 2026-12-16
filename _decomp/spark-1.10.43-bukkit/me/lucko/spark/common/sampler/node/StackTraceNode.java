// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.node;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.function.Function;
import me.lucko.spark.common.util.MethodDisambiguator;
import me.lucko.spark.proto.SparkSamplerProtos;
import me.lucko.spark.common.sampler.window.ProtoTimeEncoder;

public final class StackTraceNode extends AbstractNode
{
    public static final int NULL_LINE_NUMBER = -1;
    private final Description description;
    
    public StackTraceNode(final Description description) {
        this.description = description;
    }
    
    public String getClassName() {
        return this.description.className;
    }
    
    public String getMethodName() {
        return this.description.methodName;
    }
    
    public String getMethodDescription() {
        return this.description.methodDescription;
    }
    
    public int getLineNumber() {
        return this.description.lineNumber;
    }
    
    public int getParentLineNumber() {
        return this.description.parentLineNumber;
    }
    
    public SparkSamplerProtos.StackTraceNode toProto(final MergeMode mergeMode, final ProtoTimeEncoder timeEncoder, final Iterable<Integer> childrenRefs) {
        final SparkSamplerProtos.StackTraceNode.Builder proto = SparkSamplerProtos.StackTraceNode.newBuilder().setClassName(this.description.className).setMethodName(this.description.methodName);
        final double[] encodeTimesForProto;
        final double[] times = encodeTimesForProto = this.encodeTimesForProto(timeEncoder);
        for (final double time : encodeTimesForProto) {
            proto.addTimes(time);
        }
        if (this.description.lineNumber >= 0) {
            proto.setLineNumber(this.description.lineNumber);
        }
        if (mergeMode.separateParentCalls() && this.description.parentLineNumber >= 0) {
            proto.setParentLineNumber(this.description.parentLineNumber);
        }
        if (this.description.methodDescription != null) {
            proto.setMethodDesc(this.description.methodDescription);
        }
        else {
            final Optional<Object> map = mergeMode.getMethodDisambiguator().disambiguate(this).map((Function<? super MethodDisambiguator.MethodDescription, ?>)MethodDisambiguator.MethodDescription::getDesc);
            final SparkSamplerProtos.StackTraceNode.Builder obj = proto;
            Objects.requireNonNull(obj);
            map.ifPresent((Consumer<? super Object>)obj::setMethodDesc);
        }
        proto.addAllChildrenRefs(childrenRefs);
        return ((GeneratedMessageLite.Builder<SparkSamplerProtos.StackTraceNode, BuilderType>)proto).build();
    }
    
    public static final class Description
    {
        private final String className;
        private final String methodName;
        private final String methodDescription;
        private final int lineNumber;
        private final int parentLineNumber;
        private final int hash;
        
        public Description(final String className, final String methodName, final int lineNumber, final int parentLineNumber) {
            this.className = className;
            this.methodName = methodName;
            this.methodDescription = null;
            this.lineNumber = lineNumber;
            this.parentLineNumber = parentLineNumber;
            this.hash = Objects.hash(this.className, this.methodName, this.lineNumber, this.parentLineNumber);
        }
        
        public Description(final String className, final String methodName, final String methodDescription) {
            this.className = className;
            this.methodName = methodName;
            this.methodDescription = methodDescription;
            this.lineNumber = -1;
            this.parentLineNumber = -1;
            this.hash = Objects.hash(this.className, this.methodName, this.methodDescription);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Description description = (Description)o;
            return this.hash == description.hash && this.lineNumber == description.lineNumber && this.parentLineNumber == description.parentLineNumber && this.className.equals(description.className) && this.methodName.equals(description.methodName) && Objects.equals(this.methodDescription, description.methodDescription);
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
    }
    
    @FunctionalInterface
    public interface Describer<T>
    {
        Description describe(final T p0, final T p1);
    }
}
