// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.injector.bind;

import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import java.lang.annotation.Annotation;

public interface AnnotationBind<TYPE, SENDER, ANNOTATION extends Annotation>
{
    TYPE extract(final Invocation<SENDER> p0, final Parameter p1, final ANNOTATION p2);
}
