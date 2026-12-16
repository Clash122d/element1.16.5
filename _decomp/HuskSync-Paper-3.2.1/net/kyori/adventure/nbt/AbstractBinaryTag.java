// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt;

import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.william278.husksync.libraries.annotations.NotNull;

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
