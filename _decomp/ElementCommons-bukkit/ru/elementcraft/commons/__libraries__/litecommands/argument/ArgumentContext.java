// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument;

import java.lang.reflect.Parameter;
import java.lang.annotation.Annotation;

public class ArgumentContext<A extends Annotation>
{
    private final Parameter parameter;
    private final A annotation;
    private final int currentRoute;
    private final int currentArgument;
    
    public ArgumentContext(final Parameter parameter, final A annotation, final int currentRoute, final int currentArgument) {
        this.parameter = parameter;
        this.annotation = annotation;
        this.currentRoute = currentRoute;
        this.currentArgument = currentArgument;
    }
    
    public Parameter parameter() {
        return this.parameter;
    }
    
    public A annotation() {
        return this.annotation;
    }
    
    public int currentArgument() {
        return this.currentArgument;
    }
    
    public int currentRoute() {
        return this.currentRoute;
    }
}
