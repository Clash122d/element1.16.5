// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nCallableId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallableId.kt\norg/jetbrains/kotlin/name/CallableId\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n" })
public final class CallableId
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final FqName packageName;
    @Nullable
    private final FqName className;
    @NotNull
    private final Name callableName;
    @Nullable
    private final ClassId classId;
    @Nullable
    private final FqName pathToLocal;
    @NotNull
    private static final Name LOCAL_NAME;
    @NotNull
    private static final FqName PACKAGE_FQ_NAME_FOR_LOCAL;
    
    private CallableId(final FqName packageName, final FqName className, final Name callableName, final ClassId classId, final FqName pathToLocal) {
        this.packageName = packageName;
        this.className = className;
        this.callableName = callableName;
        this.classId = classId;
        this.pathToLocal = pathToLocal;
    }
    
    public CallableId(@NotNull final FqName packageName, @NotNull final Name callableName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callableName, "callableName");
        this(packageName, null, callableName, null, null);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof CallableId && (Intrinsics.areEqual(this.packageName, ((CallableId)other).packageName) && Intrinsics.areEqual(this.className, ((CallableId)other).className) && Intrinsics.areEqual(this.callableName, ((CallableId)other).callableName)));
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        result = result * 31 + this.packageName.hashCode();
        final int n = result * 31;
        final FqName className = this.className;
        result = n + ((className != null) ? className.hashCode() : 0);
        result = result * 31 + this.callableName.hashCode();
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder $this$toString_u24lambda_u241;
        final StringBuilder sb = $this$toString_u24lambda_u241 = new StringBuilder();
        final int n = 0;
        $this$toString_u24lambda_u241.append(StringsKt__StringsJVMKt.replace$default(this.packageName.asString(), '.', '/', false, 4, null));
        $this$toString_u24lambda_u241.append("/");
        if (this.className != null) {
            $this$toString_u24lambda_u241.append(this.className);
            $this$toString_u24lambda_u241.append(".");
        }
        $this$toString_u24lambda_u241.append(this.callableName);
        return sb.toString();
    }
    
    static {
        Companion = new Companion(null);
        LOCAL_NAME = SpecialNames.LOCAL;
        PACKAGE_FQ_NAME_FOR_LOCAL = FqName.Companion.topLevel(CallableId.LOCAL_NAME);
    }
    
    @SourceDebugExtension({ "SMAP\nCallableId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallableId.kt\norg/jetbrains/kotlin/name/CallableId$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
