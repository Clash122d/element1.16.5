// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.UniformSuggestionStack;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggester;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggest;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameterState;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ArgumentContext;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import java.lang.annotation.Annotation;

class AnnotatedParameterImpl<SENDER, A extends Annotation> implements AnnotatedParameter<SENDER, A>
{
    private final A annotationInstance;
    private final Parameter parameter;
    private final Argument<SENDER, A> argument;
    
    AnnotatedParameterImpl(final A annotationInstance, final Parameter parameter, final Argument<SENDER, A> argument) {
        this.annotationInstance = annotationInstance;
        this.parameter = parameter;
        this.argument = argument;
    }
    
    MatchResult match(final LiteInvocation invocation, final int route) {
        return this.argument.match(invocation, new ArgumentContext<A>(this.parameter, this.annotationInstance, route, route - 1));
    }
    
    List<Suggestion> extractSuggestion(final LiteInvocation invocation) {
        return this.argument.suggestion(invocation, this.parameter, this.annotationInstance);
    }
    
    @Deprecated
    AnnotatedParameterState<SENDER, A> createState(final LiteInvocation invocation, final int route) {
        return new AnnotatedParameterStateImpl<SENDER, A>(this.annotationInstance, this.parameter, this.argument, invocation, route);
    }
    
    @Override
    public A annotation() {
        return this.annotationInstance;
    }
    
    @Override
    public Argument<SENDER, A> argument() {
        return this.argument;
    }
    
    @Override
    public String name() {
        return this.argument.getName(this.parameter, this.annotationInstance);
    }
    
    @Override
    public List<Suggestion> staticSuggestions() {
        final Suggest suggest = this.parameter.getAnnotation(Suggest.class);
        if (suggest == null) {
            return Collections.emptyList();
        }
        return Arrays.stream(suggest.value()).map((Function<? super String, ?>)Suggestion::of).collect((Collector<? super Object, ?, List<Suggestion>>)Collectors.toList());
    }
    
    @Override
    public Option<String> schematic() {
        return this.argument.getSchematic(this.parameter, this.annotationInstance);
    }
    
    @Override
    public Suggester toSuggester(final LiteInvocation invocation, final int route) {
        return new SimpleSuggester<Object>(this, invocation);
    }
    
    private static final class SimpleSuggester<SENDER> implements Suggester
    {
        private final AnnotatedParameterImpl<SENDER, ?> annotatedParameter;
        private final LiteInvocation invocation;
        
        private SimpleSuggester(final AnnotatedParameterImpl<SENDER, ?> annotatedParameter, final LiteInvocation invocation) {
            this.annotatedParameter = annotatedParameter;
            this.invocation = invocation;
        }
        
        @Override
        public boolean validate(final Suggestion suggestion) {
            return this.annotatedParameter.argument().validate(this.invocation, suggestion);
        }
        
        @Override
        public UniformSuggestionStack suggestion() {
            return UniformSuggestionStack.of(this.annotatedParameter.extractSuggestion(this.invocation)).with(this.annotatedParameter.staticSuggestions());
        }
    }
}
