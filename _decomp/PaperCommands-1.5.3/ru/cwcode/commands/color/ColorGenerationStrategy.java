// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.color;

import net.kyori.adventure.text.format.TextColor;

public interface ColorGenerationStrategy
{
    TextColor main();
    
    TextColor accent(final boolean p0);
    
    TextColor argument(final boolean p0);
    
    TextColor optional(final boolean p0);
    
    TextColor subcommand(final boolean p0);
    
    TextColor written(final boolean p0);
    
    TextColor permissions(final boolean p0);
}
