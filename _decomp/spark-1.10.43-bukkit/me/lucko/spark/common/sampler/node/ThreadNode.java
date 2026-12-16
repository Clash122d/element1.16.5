// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.node;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import java.util.Deque;
import java.util.List;
import java.util.LinkedList;
import me.lucko.spark.common.util.IndexedListBuilder;
import me.lucko.spark.proto.SparkSamplerProtos;
import me.lucko.spark.common.sampler.window.ProtoTimeEncoder;
import java.util.Iterator;
import java.util.Queue;
import java.util.Collection;
import java.util.ArrayDeque;
import java.util.function.IntPredicate;

public final class ThreadNode extends AbstractNode
{
    private final String name;
    public String label;
    
    public ThreadNode(final String name) {
        this.name = name;
    }
    
    public String getThreadLabel() {
        return (this.label != null) ? this.label : this.name;
    }
    
    public String getThreadGroup() {
        return this.name;
    }
    
    public void setThreadLabel(final String label) {
        this.label = label;
    }
    
    public <T> void log(final StackTraceNode.Describer<T> describer, final T[] stack, final long time, final int window) {
        if (stack.length == 0) {
            return;
        }
        this.getTimeAccumulator(window).add(time);
        AbstractNode node = this;
        T previousElement = null;
        for (int offset = 0; offset < Math.min(ThreadNode.MAX_STACK_DEPTH, stack.length); ++offset) {
            final T element = stack[stack.length - 1 - offset];
            node = node.resolveChild(describer.describe(element, previousElement));
            node.getTimeAccumulator(window).add(time);
            previousElement = element;
        }
    }
    
    public boolean removeTimeWindowsRecursively(final IntPredicate predicate) {
        final Queue<AbstractNode> queue = new ArrayDeque<AbstractNode>();
        queue.add(this);
        while (!queue.isEmpty()) {
            final AbstractNode node = queue.remove();
            final Collection<StackTraceNode> children = node.getChildren();
            boolean needToProcessChildren = false;
            final Iterator<StackTraceNode> it = children.iterator();
            while (it.hasNext()) {
                final StackTraceNode child = it.next();
                final boolean windowsWereRemoved = child.removeTimeWindows(predicate);
                final boolean childIsNowEmpty = child.getTimeWindows().isEmpty();
                if (childIsNowEmpty) {
                    it.remove();
                }
                else {
                    if (!windowsWereRemoved) {
                        continue;
                    }
                    needToProcessChildren = true;
                }
            }
            if (needToProcessChildren) {
                queue.addAll((Collection<?>)children);
            }
        }
        this.removeTimeWindows(predicate);
        return this.getTimeWindows().isEmpty();
    }
    
    public SparkSamplerProtos.ThreadNode toProto(final MergeMode mergeMode, final ProtoTimeEncoder timeEncoder) {
        final SparkSamplerProtos.ThreadNode.Builder proto = SparkSamplerProtos.ThreadNode.newBuilder().setName(this.getThreadLabel());
        final double[] encodeTimesForProto;
        final double[] times = encodeTimesForProto = this.encodeTimesForProto(timeEncoder);
        for (final double time : encodeTimesForProto) {
            proto.addTimes(time);
        }
        final IndexedListBuilder<SparkSamplerProtos.StackTraceNode> nodesArray = new IndexedListBuilder<SparkSamplerProtos.StackTraceNode>();
        final Deque<Node> stack = new ArrayDeque<Node>();
        final List<Integer> childrenRefs = new LinkedList<Integer>();
        for (final StackTraceNode child : this.exportChildren(mergeMode)) {
            stack.push(new Node(child, (List)childrenRefs));
        }
        while (!stack.isEmpty()) {
            final Node node = stack.peek();
            if (node.firstVisit) {
                for (final StackTraceNode child2 : node.stackTraceNode.exportChildren(mergeMode)) {
                    stack.push(new Node(child2, node.childrenRefs));
                }
                node.firstVisit = false;
            }
            else {
                final SparkSamplerProtos.StackTraceNode childProto = node.stackTraceNode.toProto(mergeMode, timeEncoder, node.childrenRefs);
                final int childIndex = nodesArray.add(childProto);
                node.parentChildrenRefs.add(childIndex);
                stack.pop();
            }
        }
        proto.addAllChildrenRefs(childrenRefs);
        proto.addAllChildren(nodesArray.build());
        return ((GeneratedMessageLite.Builder<SparkSamplerProtos.ThreadNode, BuilderType>)proto).build();
    }
    
    private static final class Node
    {
        private final StackTraceNode stackTraceNode;
        private boolean firstVisit;
        private final List<Integer> childrenRefs;
        private final List<Integer> parentChildrenRefs;
        
        private Node(final StackTraceNode node, final List<Integer> parentChildrenRefs) {
            this.firstVisit = true;
            this.childrenRefs = new LinkedList<Integer>();
            this.stackTraceNode = node;
            this.parentChildrenRefs = parentChildrenRefs;
        }
    }
}
