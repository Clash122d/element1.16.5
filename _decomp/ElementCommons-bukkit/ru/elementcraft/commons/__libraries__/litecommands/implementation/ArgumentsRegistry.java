// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.lang.reflect.Parameter;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import java.lang.annotation.Annotation;
import java.util.Map;

class ArgumentsRegistry<SENDER>
{
    private final Map<Class<? extends Annotation>, Map<Class<?>, Map<String, Argument<SENDER, ?>>>> arguments;
    
    ArgumentsRegistry() {
        this.arguments = new HashMap<Class<? extends Annotation>, Map<Class<?>, Map<String, Argument<SENDER, ?>>>>();
    }
    
    public void register(final Class<? extends Annotation> by, final Class<?> on, final String name, final Argument<SENDER, ?> argument) {
        final Map<Class<?>, Map<String, Argument<SENDER, ?>>> argumentsByClassesByName = this.arguments.computeIfAbsent(by, key -> new HashMap());
        final Map<String, Argument<SENDER, ?>> argumentsByName = argumentsByClassesByName.computeIfAbsent(on, key -> new HashMap());
        argumentsByName.put(name, argument);
    }
    
    public void register(final Class<? extends Annotation> by, final Class<?> on, final Argument<SENDER, ?> argument) {
        this.register(by, on, "", argument);
    }
    
    public Option<Argument<SENDER, ?>> getArgument(final Class<? extends Annotation> by, final Parameter on, final String name) {
        final Map<Class<?>, Map<String, Argument<SENDER, ?>>> byClasses = this.arguments.get(by);
        if (byClasses == null) {
            return Option.none();
        }
        Argument<SENDER, ?> argument = null;
        Argument<SENDER, ?> assignableArgument = null;
        for (final Map.Entry<Class<?>, Map<String, Argument<SENDER, ?>>> entry : byClasses.entrySet()) {
            final Map<String, Argument<SENDER, ?>> byNames = entry.getValue();
            final Argument<SENDER, ?> argumentFromMap = byNames.get(name);
            if (argumentFromMap == null) {
                continue;
            }
            final Class<?> type = entry.getKey();
            if (argumentFromMap.canHandle(type, on)) {
                argument = argumentFromMap;
                break;
            }
            if (!argumentFromMap.canHandleAssignableFrom(type, on)) {
                continue;
            }
            assignableArgument = argumentFromMap;
        }
        return Option.of((argument == null) ? assignableArgument : argument);
    }
    
    public Option<Argument<SENDER, ?>> getArgument(final Class<? extends Annotation> by, final Parameter on) {
        return this.getArgument(by, on, "");
    }
}
