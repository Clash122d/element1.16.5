// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.registry;

import java.util.stream.Stream;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.WorldEdit;

public abstract class InputParser<E>
{
    protected final WorldEdit worldEdit;
    
    protected InputParser(final WorldEdit worldEdit) {
        this.worldEdit = worldEdit;
    }
    
    public abstract E parseFromInput(final String input, final ParserContext context) throws InputParseException;
    
    public Stream<String> getSuggestions(final String input) {
        return Stream.empty();
    }
}
