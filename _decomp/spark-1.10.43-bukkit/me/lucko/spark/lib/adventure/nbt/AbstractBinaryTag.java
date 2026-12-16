// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.nbt;

import me.lucko.spark.lib.adventure.examination.Examiner;
import me.lucko.spark.lib.adventure.examination.string.StringExaminer;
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
