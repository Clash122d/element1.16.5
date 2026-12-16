// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.factory;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;

public interface CommandStateFactory<SENDER>
{
    Option<List<CommandSection<SENDER>>> create(final Object p0);
    
     <A extends Annotation> void annotationResolver(final FactoryAnnotationResolver<A> p0);
    
     <T> void editor(final Class<T> p0, final CommandEditor p1);
    
    void editor(final String p0, final CommandEditor p1);
    
    void stateProcessor(final CommandStateFactoryProcessor p0);
}
