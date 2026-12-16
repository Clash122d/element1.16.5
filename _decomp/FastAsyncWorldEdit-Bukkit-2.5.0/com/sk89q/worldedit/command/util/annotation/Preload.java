// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util.annotation;

import com.fastasyncworldedit.core.queue.implementation.preloader.Preloader;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.Fawe;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.EditSession;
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
public @interface Preload {
    PreloadCheck value() default PreloadCheck.NEVER;
    
    public enum PreloadCheck permits Preload$PreloadCheck$1, Preload$PreloadCheck$2
    {
        PRELOAD {
            @Override
            public void preload(final Actor actor, final InjectedValueAccess context) {
                final World world = context.injectedValue((Key<EditSession>)Key.of((Class<T>)EditSession.class)).get().getWorld();
                final Preloader preloader = Fawe.platform().getPreloader(true);
                if (preloader != null) {
                    preloader.update(actor, world);
                }
            }
        }, 
        NEVER {
        };
        
        public void preload(final Actor actor, final InjectedValueAccess context) {
        }
    }
}
