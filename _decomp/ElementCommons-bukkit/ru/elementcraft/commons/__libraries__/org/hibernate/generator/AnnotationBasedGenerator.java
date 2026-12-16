// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator;

import java.lang.reflect.Member;
import java.lang.annotation.Annotation;

public interface AnnotationBasedGenerator<A extends Annotation> extends Generator
{
    void initialize(final A p0, final Member p1, final GeneratorCreationContext p2);
}
