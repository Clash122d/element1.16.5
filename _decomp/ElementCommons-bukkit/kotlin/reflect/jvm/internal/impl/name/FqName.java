// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nFqName.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FqName.kt\norg/jetbrains/kotlin/name/FqName\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n" })
public final class FqName
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final FqNameUnsafe fqName;
    @Nullable
    private transient FqName parent;
    @JvmField
    @NotNull
    public static final FqName ROOT;
    
    public FqName(@NotNull final String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.fqName = new FqNameUnsafe(fqName, this);
    }
    
    public FqName(@NotNull final FqNameUnsafe fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.fqName = fqName;
    }
    
    private FqName(final FqNameUnsafe fqName, final FqName parent) {
        this.fqName = fqName;
        this.parent = parent;
    }
    
    @NotNull
    public final String asString() {
        return this.fqName.asString();
    }
    
    @NotNull
    public final FqNameUnsafe toUnsafe() {
        return this.fqName;
    }
    
    public final boolean isRoot() {
        return this.fqName.isRoot();
    }
    
    @NotNull
    public final FqName parent() {
        final FqName parent = this.parent;
        if (parent != null) {
            final FqName it = parent;
            final int n = 0;
            return it;
        }
        if (this.isRoot()) {
            final int n2 = 0;
            throw new IllegalStateException("root".toString());
        }
        final FqName it2 = new FqName(this.fqName.parent());
        final int n3 = 0;
        return this.parent = it2;
    }
    
    @NotNull
    public final FqName child(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new FqName(this.fqName.child(name), this);
    }
    
    @NotNull
    public final Name shortName() {
        return this.fqName.shortName();
    }
    
    @NotNull
    public final Name shortNameOrSpecial() {
        return this.fqName.shortNameOrSpecial();
    }
    
    @NotNull
    public final List<Name> pathSegments() {
        return this.fqName.pathSegments();
    }
    
    public final boolean startsWith(@NotNull final Name segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        return this.fqName.startsWith(segment);
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.fqName.toString();
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        return this == o || (o instanceof FqName && Intrinsics.areEqual(this.fqName, ((FqName)o).fqName));
    }
    
    @Override
    public int hashCode() {
        return this.fqName.hashCode();
    }
    
    static {
        Companion = new Companion(null);
        ROOT = new FqName("");
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final FqName topLevel(@NotNull final Name shortName) {
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            return new FqName(FqNameUnsafe.Companion.topLevel(shortName));
        }
    }
}
