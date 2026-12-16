// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profiler;

public class StackTraceNode extends StackNode
{
    private final String className;
    private final String methodName;
    
    public StackTraceNode(final String className, final String methodName) {
        super(className + "." + methodName + "()");
        this.className = className;
        this.methodName = methodName;
    }
    
    public String getClassName() {
        return this.className;
    }
    
    public String getMethodName() {
        return this.methodName;
    }
    
    @Override
    public int compareTo(final StackNode o) {
        return Long.compare(o.getTotalTime(), this.getTotalTime());
    }
}
