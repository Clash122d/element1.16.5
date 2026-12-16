// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util.annotation;

import java.util.Optional;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.EditSession;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.CommandParameters;
import java.lang.reflect.Method;
import org.enginehub.piston.gen.CommandCallListener;

public class PreloadHandler implements CommandCallListener
{
    @Override
    public void beforeCall(final Method method, final CommandParameters parameters) {
        final Preload preloadAnnotation = method.getAnnotation(Preload.class);
        if (preloadAnnotation == null) {
            return;
        }
        final Optional<Actor> actorOpt = parameters.injectedValue((Key<Actor>)Key.of((Class<T>)Actor.class));
        final Optional<EditSession> editSessionOpt = parameters.injectedValue((Key<EditSession>)Key.of((Class<T>)EditSession.class));
        if (actorOpt.isEmpty() || editSessionOpt.isEmpty()) {
            return;
        }
        final Actor actor = actorOpt.get();
        if (Settings.settings().QUEUE.PRELOAD_CHUNK_COUNT <= 1) {
            return;
        }
        preloadAnnotation.value().preload(actor, parameters);
    }
}
