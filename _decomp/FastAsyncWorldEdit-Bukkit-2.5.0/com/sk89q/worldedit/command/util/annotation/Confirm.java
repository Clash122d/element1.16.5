// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util.annotation;

import java.lang.reflect.Field;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.function.Supplier;
import com.sk89q.worldedit.IncompleteRegionException;
import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.regions.Region;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.TimeUnit;
import java.util.Optional;
import java.util.Map;
import org.enginehub.piston.inject.MemoizingValueAccess;
import java.util.concurrent.locks.Lock;
import com.fastasyncworldedit.core.util.task.InterruptableCondition;
import java.util.concurrent.locks.ReentrantLock;
import com.sk89q.worldedit.event.platform.CommandEvent;
import com.sk89q.worldedit.event.Event;
import java.util.stream.Stream;
import com.sk89q.worldedit.internal.util.Substring;
import com.sk89q.worldedit.internal.command.CommandArgParser;
import java.util.function.Function;
import com.sk89q.worldedit.command.argument.Arguments;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.exception.StopExecutionException;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.inject.InjectAnnotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER, ElementType.METHOD })
@InjectAnnotation
public @interface Confirm {
    Processor value() default Processor.ALWAYS;
    
    public enum Processor permits Confirm$Processor$1, Confirm$Processor$2, Confirm$Processor$3, Confirm$Processor$4
    {
        REGION {
            @Override
            public boolean passes(final Actor actor, final InjectedValueAccess context, final double value) {
                if (this.checkExisting(context)) {
                    return true;
                }
                final Region region = context.injectedValue((Key<Region>)Key.of((Class<T>)Region.class, Selection.class)).orElseThrow((Supplier<? extends Throwable>)IncompleteRegionException::new);
                final BlockVector3 pos1 = region.getMinimumPoint();
                final BlockVector3 pos2 = region.getMaximumPoint();
                final long area = (pos2.getX() - pos1.getX()) * (pos2.getZ() - pos1.getZ() + 1) * (long)value;
                final long max = 524288L;
                if (max != -1L && area > max) {
                    actor.print(Caption.of("fawe.cancel.reason.confirm.region", pos1, pos2, Processor.getArgs(context), region.getHeight() * area));
                    return Processor.confirm(actor, context);
                }
                return true;
            }
        }, 
        RADIUS {
            @Override
            public boolean passes(final Actor actor, final InjectedValueAccess context, final double value) {
                if (this.checkExisting(context)) {
                    return true;
                }
                final int max = WorldEdit.getInstance().getConfiguration().maxRadius;
                if (max != -1 && value > max) {
                    actor.print(Caption.of("fawe.cancel.reason.confirm.radius", value, max, Processor.getArgs(context)));
                    return Processor.confirm(actor, context);
                }
                return true;
            }
        }, 
        LIMIT {
            @Override
            public boolean passes(final Actor actor, final InjectedValueAccess context, final double value) {
                if (this.checkExisting(context)) {
                    return true;
                }
                final int max = 50;
                if (max != -1 && value > max) {
                    actor.print(Caption.of("fawe.cancel.reason.confirm.limit", value, max, Processor.getArgs(context)));
                    return Processor.confirm(actor, context);
                }
                return true;
            }
        }, 
        ALWAYS {
            @Override
            public boolean passes(final Actor actor, final InjectedValueAccess context, final double value) {
                if (this.checkExisting(context)) {
                    return true;
                }
                actor.print(Caption.of("fawe.cancel.reason.confirm", Processor.getArgs(context)));
                return Processor.confirm(actor, context);
            }
        };
        
        public boolean passes(final Actor actor, final InjectedValueAccess context, final double value) {
            return true;
        }
        
        public <T extends Number> T check(final Actor actor, final InjectedValueAccess context, final T value) {
            final boolean isSuggestion = context.injectedValue((Key<Boolean>)Key.of((Class<T>)Boolean.TYPE)).orElse(false);
            if (isSuggestion) {
                return value;
            }
            if (this.checkExisting(context)) {
                return value;
            }
            if (!this.passes(actor, context, value.doubleValue())) {
                throw new StopExecutionException(TextComponent.empty());
            }
            return value;
        }
        
        private static String getArgs(final InjectedValueAccess context) {
            return context.injectedValue((Key<Object>)Key.of((Class<T>)Arguments.class)).map((Function<? super Object, ? extends String>)Arguments::get).get();
        }
        
        private static String getArg(final InjectedValueAccess context, final String def) {
            final Stream<Substring> split = CommandArgParser.forArgString(getArgs(context)).parseArgs();
            final Substring first = split.findFirst().orElse(null);
            if (first == null && def == null) {
                throw new StopExecutionException(TextComponent.of("No arguments"));
            }
            return (first != null) ? first.getSubstring() : def;
        }
        
        private static int getInt(final InjectedValueAccess context, final String def) {
            return Integer.parseInt(getArg(context, def));
        }
        
        private static boolean confirm(final Actor actor, final InjectedValueAccess context) {
            final Event event = context.injectedValue((Key<Event>)Key.of((Class<T>)Event.class)).orElse(null);
            if (!(event instanceof CommandEvent)) {
                return true;
            }
            final ReentrantLock lock = new ReentrantLock();
            final Condition condition = lock.newCondition();
            final InterruptableCondition wait = new InterruptableCondition(lock, condition, Thread.currentThread());
            try {
                lock.lock();
                actor.setMeta("cmdConfirm", wait);
                try {
                    MemoizingValueAccess memoizingValueAccess;
                    if (!(context instanceof MemoizingValueAccess)) {
                        if (!context.getClass().getSimpleName().contains("AutoValue_CommandParametersImpl")) {
                            return true;
                        }
                        memoizingValueAccess = (MemoizingValueAccess)Reflect.injectedValues.get(context);
                    }
                    else {
                        memoizingValueAccess = (MemoizingValueAccess)context;
                    }
                    final Map<Key<?>, Optional<?>> memory = (Map<Key<?>, Optional<?>>)Reflect.memory.get(memoizingValueAccess);
                    memory.put(Key.of((Class<?>)InterruptableCondition.class), Optional.of((Object)wait));
                }
                catch (final IllegalAccessException e) {
                    e.printStackTrace();
                }
                if (condition.await(15L, TimeUnit.SECONDS)) {
                    return true;
                }
            }
            catch (final InterruptedException ex) {}
            finally {
                if (actor.getMeta("cmdConfirm") == wait) {
                    actor.deleteMeta("cmdConfirm");
                }
            }
            return false;
        }
        
        boolean checkExisting(final InjectedValueAccess context) {
            final Optional<InterruptableCondition> lock = context.injectedValue((Key<InterruptableCondition>)Key.of((Class<T>)InterruptableCondition.class));
            return lock.isPresent();
        }
    }
    
    public static class Reflect
    {
        static final Field memory;
        static final Field injectedValues;
        
        static {
            Field memoryField;
            try {
                memoryField = MemoizingValueAccess.class.getDeclaredField("memory");
                memoryField.setAccessible(true);
            }
            catch (final NoSuchFieldException e) {
                e.printStackTrace();
                memoryField = null;
            }
            memory = memoryField;
            Field injectedValuesField;
            try {
                final Class<?> c = Class.forName("org.enginehub.piston.impl.AutoValue_CommandParametersImpl");
                injectedValuesField = c.getDeclaredField("injectedValues");
                injectedValuesField.setAccessible(true);
            }
            catch (final NoSuchFieldException | ClassNotFoundException e2) {
                e2.printStackTrace();
                injectedValuesField = null;
            }
            injectedValues = injectedValuesField;
        }
    }
}
