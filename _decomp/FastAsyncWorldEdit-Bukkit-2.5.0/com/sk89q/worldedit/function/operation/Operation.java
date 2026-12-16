// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import java.util.HashSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.WorldEdit;
import java.util.ArrayList;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.List;
import com.sk89q.worldedit.WorldEditException;
import java.util.Set;

public interface Operation
{
    public static final Set<String> warnedDeprecatedClasses = new HashSet<String>();
    
    Operation resume(final RunContext run) throws WorldEditException;
    
    void cancel();
    
    @Deprecated
    default void addStatusMessages(final List<String> messages) {
    }
    
    default Iterable<Component> getStatusMessages() {
        final List<String> oldMessages = new ArrayList<String>();
        this.addStatusMessages(oldMessages);
        if (oldMessages.size() > 0) {
            final String className = this.getClass().getName();
            if (!Operation.warnedDeprecatedClasses.contains(className)) {
                WorldEdit.logger.warn("An operation is using the old status message API. This will be removed in WorldEdit 8. Class: " + className);
                Operation.warnedDeprecatedClasses.add(className);
            }
        }
        return oldMessages.stream().map((Function<? super Object, ?>)TextComponent::of).collect((Collector<? super Object, ?, Iterable<Component>>)Collectors.toList());
    }
}
