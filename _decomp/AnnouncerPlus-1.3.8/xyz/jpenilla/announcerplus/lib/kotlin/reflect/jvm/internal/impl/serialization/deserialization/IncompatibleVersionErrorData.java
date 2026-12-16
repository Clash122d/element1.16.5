// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

public final class IncompatibleVersionErrorData<T>
{
    private final T actualVersion;
    private final T compilerVersion;
    private final T languageVersion;
    private final T expectedVersion;
    @NotNull
    private final String filePath;
    @NotNull
    private final ClassId classId;
    
    public IncompatibleVersionErrorData(final T actualVersion, final T compilerVersion, final T languageVersion, final T expectedVersion, @NotNull final String filePath, @NotNull final ClassId classId) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.actualVersion = actualVersion;
        this.compilerVersion = compilerVersion;
        this.languageVersion = languageVersion;
        this.expectedVersion = expectedVersion;
        this.filePath = filePath;
        this.classId = classId;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.actualVersion + ", compilerVersion=" + this.compilerVersion + ", languageVersion=" + this.languageVersion + ", expectedVersion=" + this.expectedVersion + ", filePath=" + this.filePath + ", classId=" + this.classId + ')';
    }
    
    @Override
    public int hashCode() {
        int result = (this.actualVersion == null) ? 0 : this.actualVersion.hashCode();
        result = result * 31 + ((this.compilerVersion == null) ? 0 : this.compilerVersion.hashCode());
        result = result * 31 + ((this.languageVersion == null) ? 0 : this.languageVersion.hashCode());
        result = result * 31 + ((this.expectedVersion == null) ? 0 : this.expectedVersion.hashCode());
        result = result * 31 + this.filePath.hashCode();
        result = result * 31 + this.classId.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncompatibleVersionErrorData)) {
            return false;
        }
        final IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData)other;
        return Intrinsics.areEqual(this.actualVersion, incompatibleVersionErrorData.actualVersion) && Intrinsics.areEqual(this.compilerVersion, incompatibleVersionErrorData.compilerVersion) && Intrinsics.areEqual(this.languageVersion, incompatibleVersionErrorData.languageVersion) && Intrinsics.areEqual(this.expectedVersion, incompatibleVersionErrorData.expectedVersion) && Intrinsics.areEqual(this.filePath, incompatibleVersionErrorData.filePath) && Intrinsics.areEqual(this.classId, incompatibleVersionErrorData.classId);
    }
}
