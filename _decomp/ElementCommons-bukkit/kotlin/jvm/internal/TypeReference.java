// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.jvm.internal;

import kotlin.reflect.KVariance;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import java.lang.annotation.Annotation;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.KTypeProjection;
import java.util.List;
import kotlin.reflect.KClassifier;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.Metadata;
import kotlin.reflect.KType;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0013\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\b\u0010!\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\rH\u0002J\f\u0010$\u001a\u00020#*\u00020\u0006H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u001dR\u001c\u0010&\u001a\u00020#*\u0006\u0012\u0002\b\u00030'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+" }, d2 = { "Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/KType;", "classifier", "Lkotlin/reflect/KClassifier;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "platformTypeUpperBound", "flags", "", "<init>", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Lkotlin/reflect/KType;I)V", "isMarkedNullable", "", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Z)V", "getClassifier", "()Lkotlin/reflect/KClassifier;", "getArguments", "()Ljava/util/List;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "getPlatformTypeUpperBound$kotlin_stdlib", "()Lkotlin/reflect/KType;", "getFlags$kotlin_stdlib$annotations", "getFlags$kotlin_stdlib", "()I", "annotations", "", "getAnnotations", "()Z", "equals", "other", "", "hashCode", "toString", "", "asString", "convertPrimitiveToWrapper", "arrayClassName", "Ljava/lang/Class;", "getArrayClassName", "(Ljava/lang/Class;)Ljava/lang/String;", "Companion", "kotlin-stdlib" })
@SinceKotlin(version = "1.4")
public final class TypeReference implements KType
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final KClassifier classifier;
    @NotNull
    private final List<KTypeProjection> arguments;
    @Nullable
    private final KType platformTypeUpperBound;
    private final int flags;
    public static final int IS_MARKED_NULLABLE = 1;
    public static final int IS_MUTABLE_COLLECTION_TYPE = 2;
    public static final int IS_NOTHING_TYPE = 4;
    
    @SinceKotlin(version = "1.6")
    public TypeReference(@NotNull final KClassifier classifier, @NotNull final List<KTypeProjection> arguments, @Nullable final KType platformTypeUpperBound, final int flags) {
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = platformTypeUpperBound;
        this.flags = flags;
    }
    
    @NotNull
    @Override
    public KClassifier getClassifier() {
        return this.classifier;
    }
    
    @NotNull
    @Override
    public List<KTypeProjection> getArguments() {
        return this.arguments;
    }
    
    @Nullable
    public final KType getPlatformTypeUpperBound$kotlin_stdlib() {
        return this.platformTypeUpperBound;
    }
    
    public final int getFlags$kotlin_stdlib() {
        return this.flags;
    }
    
    public TypeReference(@NotNull final KClassifier classifier, @NotNull final List<KTypeProjection> arguments, final boolean isMarkedNullable) {
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this(classifier, arguments, null, isMarkedNullable ? 1 : 0);
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Override
    public boolean isMarkedNullable() {
        return (this.flags & 0x1) != 0x0;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof TypeReference && Intrinsics.areEqual(this.getClassifier(), ((TypeReference)other).getClassifier()) && Intrinsics.areEqual(this.getArguments(), ((TypeReference)other).getArguments()) && Intrinsics.areEqual(this.platformTypeUpperBound, ((TypeReference)other).platformTypeUpperBound) && this.flags == ((TypeReference)other).flags;
    }
    
    @Override
    public int hashCode() {
        return (this.getClassifier().hashCode() * 31 + this.getArguments().hashCode()) * 31 + Integer.hashCode(this.flags);
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.asString(false) + " (Kotlin reflection is not available)";
    }
    
    private final String asString(final boolean convertPrimitiveToWrapper) {
        final KClassifier classifier = this.getClassifier();
        final KClass $this$java = (classifier instanceof KClass) ? ((KClass)classifier) : null;
        final Class javaClass = ($this$java != null) ? JvmClassMappingKt.getJavaClass((KClass<Object>)$this$java) : null;
        String s;
        if (javaClass == null) {
            s = this.getClassifier().toString();
        }
        else if ((this.flags & 0x4) != 0x0) {
            s = "kotlin.Nothing";
        }
        else if (javaClass.isArray()) {
            s = this.getArrayClassName(javaClass);
        }
        else if (convertPrimitiveToWrapper && javaClass.isPrimitive()) {
            final KClassifier classifier2 = this.getClassifier();
            Intrinsics.checkNotNull(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            s = JvmClassMappingKt.getJavaObjectType((KClass<Object>)classifier2).getName();
        }
        else {
            s = javaClass.getName();
        }
        final String klass = s;
        final String args = this.getArguments().isEmpty() ? "" : CollectionsKt___CollectionsKt.joinToString$default(this.getArguments(), ", ", "<", ">", 0, null, TypeReference::asString$lambda$0, 24, null);
        final String nullable = this.isMarkedNullable() ? "?" : "";
        final String result = klass + args + nullable;
        final KType upper = this.platformTypeUpperBound;
        String s2;
        if (upper instanceof TypeReference) {
            final String renderedUpper = ((TypeReference)upper).asString(true);
            s2 = (Intrinsics.areEqual(renderedUpper, result) ? result : (Intrinsics.areEqual(renderedUpper, result + '?') ? (result + '!') : ('(' + result + ".." + renderedUpper + ')')));
        }
        else {
            s2 = result;
        }
        return s2;
    }
    
    private final String getArrayClassName(final Class<?> $this$arrayClassName) {
        return Intrinsics.areEqual($this$arrayClassName, boolean[].class) ? "kotlin.BooleanArray" : (Intrinsics.areEqual($this$arrayClassName, char[].class) ? "kotlin.CharArray" : (Intrinsics.areEqual($this$arrayClassName, byte[].class) ? "kotlin.ByteArray" : (Intrinsics.areEqual($this$arrayClassName, short[].class) ? "kotlin.ShortArray" : (Intrinsics.areEqual($this$arrayClassName, int[].class) ? "kotlin.IntArray" : (Intrinsics.areEqual($this$arrayClassName, float[].class) ? "kotlin.FloatArray" : (Intrinsics.areEqual($this$arrayClassName, long[].class) ? "kotlin.LongArray" : (Intrinsics.areEqual($this$arrayClassName, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array")))))));
    }
    
    private final String asString(final KTypeProjection $this$asString) {
        if ($this$asString.getVariance() == null) {
            return "*";
        }
        final KType type = $this$asString.getType();
        final TypeReference typeReference = (type instanceof TypeReference) ? ((TypeReference)type) : null;
        String s;
        if (typeReference == null || (s = typeReference.asString(true)) == null) {
            s = String.valueOf($this$asString.getType());
        }
        final String typeString = s;
        final KVariance variance = $this$asString.getVariance();
        return switch ((variance == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[variance.ordinal()]) {
            case 1 -> typeString;
            case 2 -> new StringBuilder().append("in ").append(typeString).toString();
            case 3 -> new StringBuilder().append("out ").append(typeString).toString();
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private static final CharSequence asString$lambda$0(final TypeReference this$0, final KTypeProjection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.asString(it);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b" }, d2 = { "Lkotlin/jvm/internal/TypeReference$Companion;", "", "<init>", "()V", "IS_MARKED_NULLABLE", "", "IS_MUTABLE_COLLECTION_TYPE", "IS_NOTHING_TYPE", "kotlin-stdlib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
