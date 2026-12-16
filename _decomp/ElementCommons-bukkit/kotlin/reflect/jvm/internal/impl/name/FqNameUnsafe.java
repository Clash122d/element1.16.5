// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import java.util.regex.Pattern;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nFqNameUnsafe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FqNameUnsafe.kt\norg/jetbrains/kotlin/name/FqNameUnsafe\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n" })
public final class FqNameUnsafe
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String fqName;
    @Nullable
    private transient FqName safe;
    @Nullable
    private transient FqNameUnsafe parent;
    @Nullable
    private transient Name shortName;
    @NotNull
    private static final Name ROOT_NAME;
    @NotNull
    private static final Pattern SPLIT_BY_DOTS;
    
    public FqNameUnsafe(@NotNull final String fqName, @NotNull final FqName safe) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(safe, "safe");
        this.fqName = fqName;
        this.safe = safe;
    }
    
    public FqNameUnsafe(@NotNull final String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.fqName = fqName;
    }
    
    private FqNameUnsafe(final String fqName, final FqNameUnsafe parent, final Name shortName) {
        this.fqName = fqName;
        this.parent = parent;
        this.shortName = shortName;
    }
    
    private final void compute() {
        final int lastDot = this.indexOfLastDotWithBackticksSupport(this.fqName);
        if (lastDot >= 0) {
            final String substring = this.fqName.substring(lastDot + 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            this.shortName = Name.guessByFirstCharacter(substring);
            final String substring2 = this.fqName.substring(0, lastDot);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            this.parent = new FqNameUnsafe(substring2);
        }
        else {
            this.shortName = Name.guessByFirstCharacter(this.fqName);
            this.parent = FqName.ROOT.toUnsafe();
        }
    }
    
    private final int indexOfLastDotWithBackticksSupport(final String fqName) {
        int index = fqName.length() - 1;
        boolean isBacktick = false;
        while (index >= 0) {
            final char char1 = fqName.charAt(index);
            if (char1 == '.' && !isBacktick) {
                return index;
            }
            if (char1 == '`') {
                isBacktick = !isBacktick;
            }
            else if (char1 == '\\') {
                --index;
            }
            --index;
        }
        return -1;
    }
    
    @NotNull
    public final String asString() {
        return this.fqName;
    }
    
    public final boolean isSafe() {
        return this.safe != null || StringsKt__StringsKt.indexOf$default(this.asString(), '<', 0, false, 6, null) < 0;
    }
    
    @NotNull
    public final FqName toSafe() {
        FqName safe;
        if ((safe = this.safe) == null) {
            final FqName it = new FqName(this);
            final int n = 0;
            this.safe = it;
            safe = it;
        }
        return safe;
    }
    
    public final boolean isRoot() {
        return this.fqName.length() == 0;
    }
    
    @NotNull
    public final FqNameUnsafe parent() {
        final FqNameUnsafe parent = this.parent;
        if (parent != null) {
            final FqNameUnsafe it = parent;
            final int n = 0;
            return it;
        }
        if (this.isRoot()) {
            final int n2 = 0;
            throw new IllegalStateException("root".toString());
        }
        this.compute();
        final FqNameUnsafe parent2 = this.parent;
        Intrinsics.checkNotNull(parent2);
        return parent2;
    }
    
    @NotNull
    public final FqNameUnsafe child(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final String object = this.isRoot() ? name.asString() : (this.fqName + '.' + name.asString());
        Intrinsics.checkNotNull(object);
        final String childFqName = object;
        return new FqNameUnsafe(childFqName, this, name);
    }
    
    @NotNull
    public final Name shortName() {
        final Name shortName = this.shortName;
        if (shortName != null) {
            final Name it = shortName;
            final int n = 0;
            return it;
        }
        if (this.isRoot()) {
            final int n2 = 0;
            throw new IllegalStateException("root".toString());
        }
        this.compute();
        final Name shortName2 = this.shortName;
        Intrinsics.checkNotNull(shortName2);
        return shortName2;
    }
    
    @NotNull
    public final Name shortNameOrSpecial() {
        return this.isRoot() ? FqNameUnsafe.ROOT_NAME : this.shortName();
    }
    
    @NotNull
    public final List<Name> pathSegments() {
        return pathSegments$collectSegmentsOf(this);
    }
    
    public final boolean startsWith(@NotNull final Name segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (this.isRoot()) {
            return false;
        }
        final int firstDot = StringsKt__StringsKt.indexOf$default(this.fqName, '.', 0, false, 6, null);
        final int fqNameFirstSegmentLength = (firstDot == -1) ? this.fqName.length() : firstDot;
        final String string = segment.asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final String segmentAsString = string;
        return fqNameFirstSegmentLength == segmentAsString.length() && StringsKt__StringsJVMKt.regionMatches$default(this.fqName, 0, segmentAsString, 0, fqNameFirstSegmentLength, false, 16, null);
    }
    
    @NotNull
    @Override
    public String toString() {
        String s;
        if (this.isRoot()) {
            Intrinsics.checkNotNullExpressionValue(s = FqNameUnsafe.ROOT_NAME.asString(), "asString(...)");
        }
        else {
            s = this.fqName;
        }
        return s;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        return this == o || (o instanceof FqNameUnsafe && Intrinsics.areEqual(this.fqName, ((FqNameUnsafe)o).fqName));
    }
    
    @Override
    public int hashCode() {
        return this.fqName.hashCode();
    }
    
    private static final List<Name> pathSegments$collectSegmentsOf(final FqNameUnsafe fqName) {
        if (fqName.isRoot()) {
            return new ArrayList<Name>();
        }
        final List parentSegments = pathSegments$collectSegmentsOf(fqName.parent());
        parentSegments.add(fqName.shortName());
        return parentSegments;
    }
    
    static {
        Companion = new Companion(null);
        final Name special = Name.special("<root>");
        Intrinsics.checkNotNullExpressionValue(special, "special(...)");
        ROOT_NAME = special;
        final Pattern compile = Pattern.compile("\\.");
        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
        SPLIT_BY_DOTS = compile;
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final FqNameUnsafe topLevel(@NotNull final Name shortName) {
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            final String string = shortName.asString();
            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
            return new FqNameUnsafe(string, FqName.ROOT.toUnsafe(), shortName, null);
        }
    }
}
