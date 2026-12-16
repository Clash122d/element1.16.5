// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;

@SourceDebugExtension({ "SMAP\nValueParameterDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueParameterDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ValueParameterDescriptorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1557#2:135\n1628#2,3:136\n*S KotlinDebug\n*F\n+ 1 ValueParameterDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ValueParameterDescriptorImpl\n*L\n129#1:135\n129#1:136,3\n*E\n" })
public class ValueParameterDescriptorImpl extends VariableDescriptorImpl implements ValueParameterDescriptor
{
    @NotNull
    public static final Companion Companion;
    private final int index;
    private final boolean declaresDefaultValue;
    private final boolean isCrossinline;
    private final boolean isNoinline;
    @Nullable
    private final KotlinType varargElementType;
    @NotNull
    private final ValueParameterDescriptor original;
    
    public ValueParameterDescriptorImpl(@NotNull final CallableDescriptor containingDeclaration, @Nullable final ValueParameterDescriptor original, final int index, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final KotlinType outType, final boolean declaresDefaultValue, final boolean isCrossinline, final boolean isNoinline, @Nullable final KotlinType varargElementType, @NotNull final SourceElement source) {
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outType, "outType");
        Intrinsics.checkNotNullParameter(source, "source");
        super(containingDeclaration, annotations, name, outType, source);
        this.index = index;
        this.declaresDefaultValue = declaresDefaultValue;
        this.isCrossinline = isCrossinline;
        this.isNoinline = isNoinline;
        this.varargElementType = varargElementType;
        ValueParameterDescriptor original2 = original;
        if (original == null) {
            original2 = this;
        }
        this.original = original2;
    }
    
    @Override
    public int getIndex() {
        return this.index;
    }
    
    @Override
    public boolean isCrossinline() {
        return this.isCrossinline;
    }
    
    @Override
    public boolean isNoinline() {
        return this.isNoinline;
    }
    
    @Nullable
    @Override
    public KotlinType getVarargElementType() {
        return this.varargElementType;
    }
    
    @NotNull
    @Override
    public CallableDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = super.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (CallableDescriptor)containingDeclaration;
    }
    
    @Override
    public boolean declaresDefaultValue() {
        if (this.declaresDefaultValue) {
            final CallableDescriptor containingDeclaration = this.getContainingDeclaration();
            Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
            if (((CallableMemberDescriptor)containingDeclaration).getKind().isReal()) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    @Override
    public ValueParameterDescriptor getOriginal() {
        return (this.original == this) ? this : this.original.getOriginal();
    }
    
    @NotNull
    @Override
    public ValueParameterDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.isEmpty()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.visitValueParameterDescriptor(this, data);
    }
    
    @Override
    public boolean isVar() {
        return false;
    }
    
    @Nullable
    public Void getCompileTimeInitializer() {
        return null;
    }
    
    @NotNull
    @Override
    public ValueParameterDescriptor copy(@NotNull final CallableDescriptor newOwner, @NotNull final Name newName, final int newIndex) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newName, "newName");
        final ValueParameterDescriptor original = null;
        final Annotations annotations = this.getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        final KotlinType type = this.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        final boolean declaresDefaultValue = this.declaresDefaultValue();
        final boolean crossinline = this.isCrossinline();
        final boolean noinline = this.isNoinline();
        final KotlinType varargElementType = this.getVarargElementType();
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkNotNullExpressionValue(no_SOURCE, "NO_SOURCE");
        return new ValueParameterDescriptorImpl(newOwner, original, newIndex, annotations, newName, type, declaresDefaultValue, crossinline, noinline, varargElementType, no_SOURCE);
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        final DescriptorVisibility local = DescriptorVisibilities.LOCAL;
        Intrinsics.checkNotNullExpressionValue(local, "LOCAL");
        return local;
    }
    
    @NotNull
    @Override
    public Collection<ValueParameterDescriptor> getOverriddenDescriptors() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //     9: dup            
        //    10: ldc             "getOverriddenDescriptors(...)"
        //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: checkcast       Ljava/lang/Iterable;
        //    18: astore_1        /* $this$map$iv */
        //    19: iconst_0       
        //    20: istore_2        /* $i$f$map */
        //    21: aload_1         /* $this$map$iv */
        //    22: astore_3       
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: aload_1         /* $this$map$iv */
        //    28: bipush          10
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: aload_3         /* $this$mapTo$iv$iv */
        //    45: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    50: astore          6
        //    52: aload           6
        //    54: invokeinterface java/util/Iterator.hasNext:()Z
        //    59: ifeq            116
        //    62: aload           6
        //    64: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    69: astore          item$iv$iv
        //    71: aload           destination$iv$iv
        //    73: aload           item$iv$iv
        //    75: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //    78: astore          8
        //    80: astore          10
        //    82: iconst_0       
        //    83: istore          $i$a$-map-ValueParameterDescriptorImpl$getOverriddenDescriptors$1
        //    85: aload           it
        //    87: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getValueParameters:()Ljava/util/List;
        //    92: aload_0         /* this */
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.getIndex:()I
        //    96: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   101: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   104: aload           10
        //   106: swap           
        //   107: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   112: pop            
        //   113: goto            52
        //   116: aload           destination$iv$iv
        //   118: checkcast       Ljava/util/List;
        //   121: nop            
        //   122: checkcast       Ljava/util/Collection;
        //   125: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;
        //    StackMapTable: 00 02 FF 00 34 00 07 07 00 02 00 00 00 07 00 D2 00 07 00 D8 00 00 FF 00 3F 00 05 00 00 00 00 07 00 D2 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isLateInit() {
        return DefaultImpls.isLateInit(this);
    }
    
    @JvmStatic
    @NotNull
    public static final ValueParameterDescriptorImpl createWithDestructuringDeclarations(@NotNull final CallableDescriptor containingDeclaration, @Nullable final ValueParameterDescriptor original, final int index, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final KotlinType outType, final boolean declaresDefaultValue, final boolean isCrossinline, final boolean isNoinline, @Nullable final KotlinType varargElementType, @NotNull final SourceElement source, @Nullable final Function0<? extends List<? extends VariableDescriptor>> destructuringVariables) {
        return ValueParameterDescriptorImpl.Companion.createWithDestructuringDeclarations(containingDeclaration, original, index, annotations, name, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, source, destructuringVariables);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final ValueParameterDescriptorImpl createWithDestructuringDeclarations(@NotNull final CallableDescriptor containingDeclaration, @Nullable final ValueParameterDescriptor original, final int index, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final KotlinType outType, final boolean declaresDefaultValue, final boolean isCrossinline, final boolean isNoinline, @Nullable final KotlinType varargElementType, @NotNull final SourceElement source, @Nullable final Function0<? extends List<? extends VariableDescriptor>> destructuringVariables) {
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            return (destructuringVariables == null) ? new ValueParameterDescriptorImpl(containingDeclaration, original, index, annotations, name, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, source) : new WithDestructuringDeclaration(containingDeclaration, original, index, annotations, name, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, source, destructuringVariables);
        }
    }
    
    public static final class WithDestructuringDeclaration extends ValueParameterDescriptorImpl
    {
        @NotNull
        private final Lazy destructuringVariables$delegate;
        
        public WithDestructuringDeclaration(@NotNull final CallableDescriptor containingDeclaration, @Nullable final ValueParameterDescriptor original, final int index, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final KotlinType outType, final boolean declaresDefaultValue, final boolean isCrossinline, final boolean isNoinline, @Nullable final KotlinType varargElementType, @NotNull final SourceElement source, @NotNull final Function0<? extends List<? extends VariableDescriptor>> destructuringVariables) {
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(destructuringVariables, "destructuringVariables");
            super(containingDeclaration, original, index, annotations, name, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, source);
            this.destructuringVariables$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)destructuringVariables);
        }
        
        @NotNull
        public final List<VariableDescriptor> getDestructuringVariables() {
            return this.destructuringVariables$delegate.getValue();
        }
        
        @NotNull
        @Override
        public ValueParameterDescriptor copy(@NotNull final CallableDescriptor newOwner, @NotNull final Name newName, final int newIndex) {
            Intrinsics.checkNotNullParameter(newOwner, "newOwner");
            Intrinsics.checkNotNullParameter(newName, "newName");
            final ValueParameterDescriptor original = null;
            final Annotations annotations = this.getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
            final KotlinType type = this.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            final boolean declaresDefaultValue = this.declaresDefaultValue();
            final boolean crossinline = this.isCrossinline();
            final boolean noinline = this.isNoinline();
            final KotlinType varargElementType = this.getVarargElementType();
            final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
            Intrinsics.checkNotNullExpressionValue(no_SOURCE, "NO_SOURCE");
            return new WithDestructuringDeclaration(newOwner, original, newIndex, annotations, newName, type, declaresDefaultValue, crossinline, noinline, varargElementType, no_SOURCE, new ValueParameterDescriptorImpl$WithDestructuringDeclaration$$Lambda$0(this));
        }
        
        private static final List copy$lambda$0(final WithDestructuringDeclaration this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.getDestructuringVariables();
        }
    }
}
