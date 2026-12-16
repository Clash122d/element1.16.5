// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument;

import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggester;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import java.lang.annotation.Annotation;

public interface AnnotatedParameter<SENDER, A extends Annotation>
{
    A annotation();
    
    Argument<SENDER, A> argument();
    
    String name();
    
    List<Suggestion> staticSuggestions();
    
    Option<String> schematic();
    
    Suggester toSuggester(final LiteInvocation p0, final int p1);
}
