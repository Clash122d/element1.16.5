// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import java.lang.reflect.ParameterizedType;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\r\u001a\u00020\u0006H\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016J\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u001a" }, d2 = { "Lkotlin/reflect/ParameterizedTypeImpl;", "Ljava/lang/reflect/ParameterizedType;", "Lkotlin/reflect/TypeImpl;", "rawType", "Ljava/lang/Class;", "ownerType", "Ljava/lang/reflect/Type;", "typeArguments", "", "<init>", "(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/List;)V", "", "[Ljava/lang/reflect/Type;", "getRawType", "getOwnerType", "getActualTypeArguments", "()[Ljava/lang/reflect/Type;", "getTypeName", "", "equals", "", "other", "", "hashCode", "", "toString", "kotlin-stdlib" })
@ExperimentalStdlibApi
@SourceDebugExtension({ "SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,230:1\n37#2:231\n36#2,3:232\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n*L\n190#1:231\n190#1:232,3\n*E\n" })
final class ParameterizedTypeImpl implements ParameterizedType, TypeImpl
{
    @NotNull
    private final Class<?> rawType;
    @Nullable
    private final Type ownerType;
    @NotNull
    private final Type[] typeArguments;
    
    public ParameterizedTypeImpl(@NotNull final Class<?> rawType, @Nullable final Type ownerType, @NotNull final List<? extends Type> typeArguments) {
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        this.rawType = rawType;
        this.ownerType = ownerType;
        final Collection $this$toTypedArray$iv = typeArguments;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        this.typeArguments = thisCollection$iv.toArray(new Type[0]);
    }
    
    @NotNull
    @Override
    public Type getRawType() {
        return this.rawType;
    }
    
    @Nullable
    @Override
    public Type getOwnerType() {
        return this.ownerType;
    }
    
    @NotNull
    @Override
    public Type[] getActualTypeArguments() {
        return this.typeArguments;
    }
    
    @NotNull
    @Override
    public String getTypeName() {
        final StringBuilder $this$getTypeName_u24lambda_u240;
        final StringBuilder sb = $this$getTypeName_u24lambda_u240 = new StringBuilder();
        final int n = 0;
        if (this.ownerType != null) {
            $this$getTypeName_u24lambda_u240.append(TypesJVMKt.access$typeToString(this.ownerType));
            $this$getTypeName_u24lambda_u240.append("$");
            $this$getTypeName_u24lambda_u240.append(this.rawType.getSimpleName());
        }
        else {
            $this$getTypeName_u24lambda_u240.append(TypesJVMKt.access$typeToString(this.rawType));
        }
        if (this.typeArguments.length != 0) {
            ArraysKt___ArraysKt.joinTo$default(this.typeArguments, $this$getTypeName_u24lambda_u240, null, "<", ">", 0, null, (Function1)ParameterizedTypeImpl$getTypeName$1.ParameterizedTypeImpl$getTypeName$1$1.INSTANCE, 50, null);
        }
        return sb.toString();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ParameterizedType && Intrinsics.areEqual(this.rawType, ((ParameterizedType)other).getRawType()) && Intrinsics.areEqual(this.ownerType, ((ParameterizedType)other).getOwnerType()) && Arrays.equals(this.getActualTypeArguments(), ((ParameterizedType)other).getActualTypeArguments());
    }
    
    @Override
    public int hashCode() {
        final int hashCode = this.rawType.hashCode();
        final Type ownerType = this.ownerType;
        return hashCode ^ ((ownerType != null) ? ownerType.hashCode() : 0) ^ Arrays.hashCode(this.getActualTypeArguments());
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getTypeName();
    }
}
