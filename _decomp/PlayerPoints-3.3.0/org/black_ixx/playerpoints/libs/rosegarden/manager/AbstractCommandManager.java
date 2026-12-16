// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.manager;

import java.util.Collections;
import org.jetbrains.annotations.NotNull;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Objects;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.BaseRoseCommand;
import java.util.ArrayList;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.RoseCommandWrapper;
import java.util.List;

public abstract class AbstractCommandManager extends Manager
{
    private final List<RoseCommandWrapper> commandWrappers;
    
    public AbstractCommandManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
        this.commandWrappers = new ArrayList<RoseCommandWrapper>();
    }
    
    @Override
    public void reload() {
        final Stream<Object> map = this.getRootCommands().stream().map(x -> x.apply(this.rosePlugin)).map(x -> new RoseCommandWrapper(this.rosePlugin, x));
        final List<RoseCommandWrapper> commandWrappers = this.commandWrappers;
        Objects.requireNonNull(commandWrappers);
        map.forEach(commandWrappers::add);
        this.commandWrappers.forEach(RoseCommandWrapper::register);
    }
    
    @Override
    public void disable() {
        this.commandWrappers.forEach(RoseCommandWrapper::unregister);
        this.commandWrappers.clear();
    }
    
    @NotNull
    public abstract List<Function<RosePlugin, BaseRoseCommand>> getRootCommands();
    
    public List<RoseCommandWrapper> getActiveCommands() {
        return Collections.unmodifiableList((List<? extends RoseCommandWrapper>)this.commandWrappers);
    }
}
