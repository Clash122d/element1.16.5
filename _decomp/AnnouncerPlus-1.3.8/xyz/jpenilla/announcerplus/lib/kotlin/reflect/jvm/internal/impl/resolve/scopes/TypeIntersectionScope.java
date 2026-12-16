// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeIntersectionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeIntersectionScope.kt\norg/jetbrains/kotlin/resolve/scopes/TypeIntersectionScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n3193#2,10:60\n*S KotlinDebug\n*F\n+ 1 TypeIntersectionScope.kt\norg/jetbrains/kotlin/resolve/scopes/TypeIntersectionScope\n*L\n36#1:60,10\n*E\n" })
public final class TypeIntersectionScope extends AbstractScopeAdapter
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String debugName;
    @NotNull
    private final MemberScope workerScope;
    
    private TypeIntersectionScope(final String debugName, final MemberScope workerScope) {
        this.debugName = debugName;
        this.workerScope = workerScope;
    }
    
    @NotNull
    @Override
    protected MemberScope getWorkerScope() {
        return this.workerScope;
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup((Collection<? extends SimpleFunctionDescriptor>)super.getContributedFunctions(name, location), (Function1<? super SimpleFunctionDescriptor, ? extends CallableDescriptor>)TypeIntersectionScope$$Lambda$0.INSTANCE);
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup((Collection<? extends PropertyDescriptor>)super.getContributedVariables(name, location), (Function1<? super PropertyDescriptor, ? extends CallableDescriptor>)TypeIntersectionScope$$Lambda$1.INSTANCE);
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        final Iterable $this$partition$iv = super.getContributedDescriptors(kindFilter, nameFilter);
        final int $i$f$partition = 0;
        final ArrayList first$iv = new ArrayList();
        final ArrayList second$iv = new ArrayList();
        for (final Object element$iv : $this$partition$iv) {
            final DeclarationDescriptor it = (DeclarationDescriptor)element$iv;
            final int n = 0;
            if (it instanceof CallableDescriptor) {
                first$iv.add(element$iv);
            }
            else {
                second$iv.add(element$iv);
            }
        }
        final Pair pair = new Pair(first$iv, second$iv);
        final List callables = (List)pair.component1();
        final List other = (List)pair.component2();
        Intrinsics.checkNotNull(callables, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return (Collection)CollectionsKt___CollectionsKt.plus(OverridingUtilsKt.selectMostSpecificInEachOverridableGroup((Collection<?>)callables, (Function1<?, ? extends CallableDescriptor>)TypeIntersectionScope$$Lambda$2.INSTANCE), (Iterable<?>)other);
    }
    
    private static final CallableDescriptor getContributedFunctions$lambda$0(final SimpleFunctionDescriptor $this$selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter($this$selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return $this$selectMostSpecificInEachOverridableGroup;
    }
    
    private static final CallableDescriptor getContributedVariables$lambda$1(final PropertyDescriptor $this$selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter($this$selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return $this$selectMostSpecificInEachOverridableGroup;
    }
    
    private static final CallableDescriptor getContributedDescriptors$lambda$3(final CallableDescriptor $this$selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter($this$selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return $this$selectMostSpecificInEachOverridableGroup;
    }
    
    @JvmStatic
    @NotNull
    public static final MemberScope create(@NotNull final String message, @NotNull final Collection<? extends KotlinType> types) {
        return TypeIntersectionScope.Companion.create(message, types);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nTypeIntersectionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeIntersectionScope.kt\norg/jetbrains/kotlin/resolve/scopes/TypeIntersectionScope$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1557#2:60\n1628#2,3:61\n*S KotlinDebug\n*F\n+ 1 TypeIntersectionScope.kt\norg/jetbrains/kotlin/resolve/scopes/TypeIntersectionScope$Companion\n*L\n50#1:60\n50#1:61,3\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final MemberScope create(@NotNull final String message, @NotNull final Collection<? extends KotlinType> types) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "message"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* types */
            //     7: ldc             "types"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_2         /* types */
            //    13: checkcast       Ljava/lang/Iterable;
            //    16: astore          $this$map$iv
            //    18: iconst_0       
            //    19: istore          $i$f$map
            //    21: aload           $this$map$iv
            //    23: astore          6
            //    25: new             Ljava/util/ArrayList;
            //    28: dup            
            //    29: aload           $this$map$iv
            //    31: bipush          10
            //    33: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    36: invokespecial   java/util/ArrayList.<init>:(I)V
            //    39: checkcast       Ljava/util/Collection;
            //    42: astore          destination$iv$iv
            //    44: iconst_0       
            //    45: istore          $i$f$mapTo
            //    47: aload           $this$mapTo$iv$iv
            //    49: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    54: astore          9
            //    56: aload           9
            //    58: invokeinterface java/util/Iterator.hasNext:()Z
            //    63: ifeq            106
            //    66: aload           9
            //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    73: astore          item$iv$iv
            //    75: aload           destination$iv$iv
            //    77: aload           item$iv$iv
            //    79: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    82: astore          11
            //    84: astore          13
            //    86: iconst_0       
            //    87: istore          $i$a$-map-TypeIntersectionScope$Companion$create$nonEmptyScopes$1
            //    89: aload           it
            //    91: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    94: aload           13
            //    96: swap           
            //    97: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   102: pop            
            //   103: goto            56
            //   106: aload           destination$iv$iv
            //   108: checkcast       Ljava/util/List;
            //   111: nop            
            //   112: checkcast       Ljava/lang/Iterable;
            //   115: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.listOfNonEmptyScopes:(Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
            //   118: astore_3        /* nonEmptyScopes */
            //   119: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion;
            //   122: aload_1         /* message */
            //   123: aload_3         /* nonEmptyScopes */
            //   124: checkcast       Ljava/util/List;
            //   127: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion.createOrSingle$descriptors:(Ljava/lang/String;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //   130: astore          chainedOrSingle
            //   132: aload_3         /* nonEmptyScopes */
            //   133: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList.size:()I
            //   136: iconst_1       
            //   137: if_icmpgt       143
            //   140: aload           chainedOrSingle
            //   142: areturn        
            //   143: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/TypeIntersectionScope;
            //   146: dup            
            //   147: aload_1         /* message */
            //   148: aload           chainedOrSingle
            //   150: aconst_null    
            //   151: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/TypeIntersectionScope.<init>:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
            //   154: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //   157: areturn        
            //    Signature:
            //  (Ljava/lang/String;Ljava/util/Collection<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    StackMapTable: 00 03 FF 00 38 00 0A 00 07 00 39 00 00 00 00 00 07 00 33 00 07 00 3B 00 00 F9 00 31 FF 00 24 00 05 00 07 00 39 00 00 07 00 64 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
    }
}
