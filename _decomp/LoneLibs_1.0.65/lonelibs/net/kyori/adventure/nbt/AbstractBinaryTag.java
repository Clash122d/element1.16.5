// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.nbt;

import lonelibs.net.kyori.examination.Examiner;
import lonelibs.net.kyori.examination.string.StringExaminer;
import lonelibs.org.jetbrains.annotations.NotNull;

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
