// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command;

import org.jetbrains.annotations.ApiStatus;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import java.util.Optional;
import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.shared.Validation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameterState;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ArgumentExecutor;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.SchematicContext;

@Deprecated
public final class FindResult<SENDER> implements SchematicContext<SENDER>
{
    private final Invocation<SENDER> invocation;
    private final List<CommandSection<SENDER>> sections;
    private final ArgumentExecutor<SENDER> executor;
    private final List<AnnotatedParameterState<SENDER, ?>> arguments;
    private final boolean found;
    private final boolean invalid;
    private final Object result;
    
    private FindResult(final Invocation<SENDER> invocation, final List<CommandSection<SENDER>> sections, final ArgumentExecutor<SENDER> executor, final List<AnnotatedParameterState<SENDER, ?>> arguments, final boolean found, final boolean invalid, final Object result) {
        this.invocation = invocation;
        this.sections = sections;
        this.executor = executor;
        this.arguments = arguments;
        this.found = found;
        this.invalid = invalid;
        this.result = result;
    }
    
    public FindResult<SENDER> withSection(final CommandSection<SENDER> section) {
        Validation.isNull(this.executor, "Executor is set");
        final List<CommandSection<SENDER>> sections = new ArrayList<CommandSection<SENDER>>(this.sections);
        sections.add(section);
        return new FindResult<SENDER>(this.invocation, sections, null, this.arguments, this.found, this.invalid, this.result);
    }
    
    public FindResult<SENDER> withExecutor(final ArgumentExecutor<SENDER> executor) {
        Validation.isNull(this.executor, "Executor already set");
        Validation.isFalse(this.found, "This is the end of the command");
        Validation.isNotEmpty(this.sections, "Executor must have a parent section");
        if (this.sections.isEmpty()) {
            throw new IllegalStateException();
        }
        for (final ArgumentExecutor<SENDER> exec : this.sections.get(this.sections.size() - 1).executors()) {
            if (exec.equals(executor)) {
                return new FindResult<SENDER>(this.invocation, this.sections, executor, this.arguments, false, this.invalid, this.result);
            }
        }
        throw new IllegalArgumentException("Executor not found in last section.");
    }
    
    public FindResult<SENDER> withArgument(final AnnotatedParameterState<SENDER, ?> state) {
        Validation.isNotNull(this.executor, "Executor not set");
        Validation.isFalse(this.found, "FindResult is found");
        Validation.isFalse(this.invalid, "FindResult is invalid");
        final List<AnnotatedParameterState<SENDER, ?>> arguments = new ArrayList<AnnotatedParameterState<SENDER, ?>>(this.arguments);
        arguments.add(state);
        return new FindResult<SENDER>(this.invocation, this.sections, this.executor, arguments, false, false, this.result);
    }
    
    public FindResult<SENDER> found() {
        Validation.isFalse(this.found, "FindResult is found");
        Validation.isFalse(this.invalid, "FindResult is invalid");
        return new FindResult<SENDER>(this.invocation, this.sections, this.executor, this.arguments, true, false, this.result);
    }
    
    public FindResult<SENDER> found(final Object result) {
        Validation.isFalse(this.found, "FindResult is found");
        Validation.isFalse(this.invalid, "FindResult is invalid");
        return new FindResult<SENDER>(this.invocation, this.sections, this.executor, this.arguments, true, false, result);
    }
    
    public FindResult<SENDER> invalid() {
        Validation.isFalse(this.found, "FindResult is found");
        Validation.isFalse(this.invalid, "FindResult is invalid");
        return new FindResult<SENDER>(this.invocation, this.sections, this.executor, this.arguments, false, true, this.result);
    }
    
    public FindResult<SENDER> invalid(final Object result) {
        Validation.isFalse(this.found, "FindResult is found");
        Validation.isFalse(this.invalid, "FindResult is invalid");
        return new FindResult<SENDER>(this.invocation, this.sections, this.executor, this.arguments, false, true, result);
    }
    
    public FindResult<SENDER> failed() {
        Validation.isFalse(this.found, "FindResult is found");
        Validation.isFalse(this.invalid, "FindResult is invalid");
        return new FindResult<SENDER>(this.invocation, this.sections, this.executor, this.arguments, false, false, this.result);
    }
    
    @Override
    public Invocation<SENDER> getInvocation() {
        return this.invocation;
    }
    
    @Override
    public List<CommandSection<SENDER>> getSections() {
        return Collections.unmodifiableList((List<? extends CommandSection<SENDER>>)this.sections);
    }
    
    @Override
    public Optional<ArgumentExecutor<SENDER>> getExecutor() {
        return Optional.ofNullable(this.executor);
    }
    
    @Override
    public List<AnnotatedParameter<SENDER, ?>> getAllArguments() {
        return Collections.unmodifiableList((List<? extends AnnotatedParameter<SENDER, ?>>)this.executor.annotatedParameters());
    }
    
    public List<Argument<SENDER, ?>> getArguments() {
        return this.arguments.stream().map((Function<? super Object, ?>)AnnotatedParameter::argument).collect((Collector<? super Object, ?, List<Argument<SENDER, ?>>>)Collectors.toList());
    }
    
    public Option<Object> getResult() {
        return Option.of(this.result);
    }
    
    @ApiStatus.Internal
    public FindResult<SENDER> withResult(final Object result) {
        return new FindResult<SENDER>(this.invocation, this.sections, this.executor, this.arguments, this.found, this.invalid, result);
    }
    
    public List<Object> extractResults() {
        Validation.isTrue(this.found, "FindResult must be found");
        final List<Object> results = new ArrayList<Object>();
        for (final AnnotatedParameterState<SENDER, ?> state : this.arguments) {
            final MatchResult matchResult = state.matchResult();
            if (matchResult.isNotMatched()) {
                if (!state.argument().isOptional()) {
                    throw new IllegalStateException("Can't extract result from not matched FindResult");
                }
                results.addAll(state.argument().defaultValue());
            }
            results.addAll(state.result());
        }
        return Collections.unmodifiableList((List<?>)results);
    }
    
    public boolean isLongerThan(final FindResult<SENDER> findResult) {
        return (!this.isFailed() || findResult.isFailed()) && ((this.isFound() && !findResult.isFound()) || this.sections.size() > findResult.sections.size() || (this.executor != null && findResult.executor == null) || this.arguments.size() > findResult.arguments.size());
    }
    
    public boolean isFound() {
        return this.found;
    }
    
    public boolean isFailed() {
        return !this.found && !this.invalid;
    }
    
    public boolean isInvalid() {
        return this.invalid;
    }
    
    public static <T> FindResult<T> none(final Invocation<T> invocation) {
        return new FindResult<T>(invocation, new ArrayList<CommandSection<T>>(), null, new ArrayList<AnnotatedParameterState<T, ?>>(), false, false, null);
    }
}
