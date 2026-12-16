// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util.annotation;

import java.util.Optional;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.exception.StopExecutionException;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.fastasyncworldedit.core.configuration.Settings;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.CommandParameters;
import java.lang.reflect.Method;
import org.enginehub.piston.gen.CommandCallListener;

public class ConfirmHandler implements CommandCallListener
{
    @Override
    public void beforeCall(final Method method, final CommandParameters parameters) {
        final Confirm confirmAnnotation = method.getAnnotation(Confirm.class);
        if (confirmAnnotation == null) {
            return;
        }
        final Optional<Actor> actorOpt = parameters.injectedValue((Key<Actor>)Key.of((Class<T>)Actor.class));
        if (!actorOpt.isPresent()) {
            return;
        }
        final Actor actor = actorOpt.get();
        if (!Settings.settings().getLimit(actor).CONFIRM_LARGE) {
            return;
        }
        if (!confirmAnnotation.value().passes(actor, parameters, 1.0)) {
            throw new StopExecutionException(TextComponent.empty());
        }
    }
}
