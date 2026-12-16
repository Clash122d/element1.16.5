// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.nbt;

import com.fastasyncworldedit.core.adventure.examination.Examiner;
import com.fastasyncworldedit.core.adventure.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;

abstract class AbstractBinaryTag implements BinaryTag
{
    @NotNull
    @Override
    public final String examinableName() {
        return this.type().toString();
    }
    
    @Override
    public final String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
}
