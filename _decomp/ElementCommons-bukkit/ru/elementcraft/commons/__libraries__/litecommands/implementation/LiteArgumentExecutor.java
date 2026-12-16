// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import ru.elementcraft.commons.__libraries__.litecommands.meta.Meta;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import java.lang.annotation.Annotation;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameterState;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.handle.LiteException;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.concurrent.Executor;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ExecuteResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.FindResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import java.util.Collection;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ArgumentExecutor;

class LiteArgumentExecutor<SENDER> implements ArgumentExecutor<SENDER>
{
    private final ThreadFactory threadFactory;
    private final ExecutorService executorService;
    private final MethodExecutor<SENDER> executor;
    private final List<AnnotatedParameterImpl<SENDER, ?>> arguments;
    private final CommandMeta meta;
    
    private LiteArgumentExecutor(final List<AnnotatedParameterImpl<SENDER, ?>> arguments, final MethodExecutor<SENDER> executor) {
        this.threadFactory = Executors.privilegedThreadFactory();
        this.executorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors(), runnable -> {
            final Thread thread = this.threadFactory.newThread(runnable);
            thread.setUncaughtExceptionHandler((current, throwable) -> throwable.printStackTrace());
            return thread;
        });
        this.arguments = new ArrayList<AnnotatedParameterImpl<SENDER, ?>>();
        this.meta = CommandMeta.create();
        this.executor = executor;
        this.arguments.addAll(arguments);
    }
    
    @Override
    public ExecuteResult execute(final Invocation<SENDER> invocation, final FindResult<SENDER> findResult) {
        if (findResult.isInvalid()) {
            final Option<Object> result = findResult.getResult();
            return result.map(obj -> ExecuteResult.invalid(findResult, obj)).orElseGet(() -> ExecuteResult.failure(findResult));
        }
        if (findResult.isFailed()) {
            return ExecuteResult.failure(findResult);
        }
        if (!findResult.isFound()) {
            return ExecuteResult.failure(findResult);
        }
        if (Boolean.TRUE.equals(this.meta.get(CommandMeta.ASYNCHRONOUS))) {
            final CompletableFuture<Object> future = CompletableFuture.supplyAsync(() -> this.executor.execute(invocation, findResult.extractResults()), this.executorService);
            return ExecuteResult.success(findResult, future);
        }
        return ExecuteResult.success(findResult, this.executor.execute(invocation, findResult.extractResults()));
    }
    
    @Override
    public FindResult<SENDER> find(final LiteInvocation invocation, final int route, final FindResult<SENDER> lastResult) {
        int currentRoute = route;
        FindResult<SENDER> currentResult = lastResult.withExecutor(this);
        for (final AnnotatedParameterImpl<SENDER, ?> annotatedParameter : this.arguments) {
            final Argument<SENDER, ?> argument = annotatedParameter.argument();
            final AnnotatedParameterState<SENDER, ?> state = annotatedParameter.createState(invocation, currentRoute);
            try {
                final MatchResult result = state.matchResult();
                if (result.isNotMatched()) {
                    final Optional<Object> resultNoMatchedResult = result.getNoMatchedResult();
                    if (argument.isOptional() && (!this.isOptionStrict(annotatedParameter) || !resultNoMatchedResult.isPresent())) {
                        currentResult = currentResult.withArgument(state);
                    }
                    else {
                        if (resultNoMatchedResult.isPresent()) {
                            return currentResult.withArgument(state).invalid(resultNoMatchedResult.get());
                        }
                        return currentResult.withArgument(state).failed();
                    }
                }
                else {
                    currentResult = currentResult.withArgument(state);
                    currentRoute += result.getConsumed();
                }
            }
            catch (final LiteException exception) {
                return currentResult.withArgument(state).invalid(exception.getResult());
            }
        }
        if (!this.meta.getAmountValidator().valid(invocation.arguments().length - route + 1)) {
            return currentResult.invalid();
        }
        return currentResult.found();
    }
    
    private <A extends Annotation> boolean isOptionStrict(final AnnotatedParameterImpl<SENDER, A> annotatedParameter) {
        return annotatedParameter.argument().isOptionalStrict(annotatedParameter.annotation());
    }
    
    @Override
    public List<AnnotatedParameter<SENDER, ?>> annotatedParameters() {
        return Collections.unmodifiableList((List<? extends AnnotatedParameter<SENDER, ?>>)this.arguments);
    }
    
    @Override
    public CommandMeta meta() {
        return this.meta;
    }
    
    static <T> LiteArgumentExecutor<T> of(final List<AnnotatedParameterImpl<T, ?>> arguments, final MethodExecutor<T> executor) {
        return new LiteArgumentExecutor<T>(arguments, executor);
    }
}
