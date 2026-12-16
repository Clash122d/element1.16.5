// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import java.util.Objects;
import java.util.function.Function;
import com.janboerman.invsee.spigot.internal.ConstantTitle;
import com.janboerman.invsee.spigot.api.target.Target;

@FunctionalInterface
public interface Title
{
    String titleFor(final Target target);
    
    default Title of(final String title) {
        if (title == null) {
            return null;
        }
        return new ConstantTitle(title);
    }
    
    default Title of(final Function<? super Target, ? extends String> function) {
        if (function == null) {
            return null;
        }
        Objects.requireNonNull(function);
        return function::apply;
    }
    
    default Title defaultMainInventory() {
        return DefaultTitles.DEFAULT_MAIN_INVENTORY;
    }
    
    default Title defaultEnderInventory() {
        return DefaultTitles.DEFAULT_ENDER_INVENTORY;
    }
}
