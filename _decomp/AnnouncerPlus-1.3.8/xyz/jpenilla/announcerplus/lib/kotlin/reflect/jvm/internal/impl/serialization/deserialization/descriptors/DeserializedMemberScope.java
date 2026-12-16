// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;

public abstract class DeserializedMemberScope extends MemberScopeImpl
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final DeserializationContext c;
    @NotNull
    private final Implementation impl;
    @NotNull
    private final NotNullLazyValue classNames$delegate;
    @NotNull
    private final NullableLazyValue classifierNamesLazy$delegate;
    
    protected DeserializedMemberScope(@NotNull final DeserializationContext c, @NotNull final List<ProtoBuf.Function> functionList, @NotNull final List<ProtoBuf.Property> propertyList, @NotNull final List<ProtoBuf.TypeAlias> typeAliasList, @NotNull final Function0<? extends Collection<Name>> classNames) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(functionList, "functionList");
        Intrinsics.checkNotNullParameter(propertyList, "propertyList");
        Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        this.c = c;
        this.impl = this.createImplementation(functionList, propertyList, typeAliasList);
        this.classNames$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$$Lambda$0(classNames));
        this.classifierNamesLazy$delegate = this.c.getStorageManager().createNullableLazyValue((Function0<?>)new DeserializedMemberScope$$Lambda$1(this));
    }
    
    @NotNull
    protected final DeserializationContext getC() {
        return this.c;
    }
    
    @NotNull
    public final Set<Name> getClassNames$deserialization() {
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.classNames$delegate, (Object)this, (KProperty<?>)DeserializedMemberScope.$$delegatedProperties[0]);
    }
    
    private final Set<Name> getClassifierNamesLazy() {
        return StorageKt.getValue((NullableLazyValue<? extends Set<Name>>)this.classifierNamesLazy$delegate, (Object)this, (KProperty<?>)DeserializedMemberScope.$$delegatedProperties[1]);
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return this.impl.getFunctionNames();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.impl.getVariableNames();
    }
    
    @Nullable
    @Override
    public Set<Name> getClassifierNames() {
        return this.getClassifierNamesLazy();
    }
    
    protected boolean isDeclaredFunctionAvailable(@NotNull final SimpleFunctionDescriptor function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return true;
    }
    
    protected void computeNonDeclaredFunctions(@NotNull final Name name, @NotNull final List<SimpleFunctionDescriptor> functions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(functions, "functions");
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.impl.getContributedFunctions(name, location);
    }
    
    protected void computeNonDeclaredProperties(@NotNull final Name name, @NotNull final List<PropertyDescriptor> descriptors) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
    }
    
    private final TypeAliasDescriptor getTypeAliasByName(final Name name) {
        return this.impl.getTypeAliasByName(name);
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.impl.getContributedVariables(name, location);
    }
    
    @NotNull
    protected final Collection<DeclarationDescriptor> computeDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Intrinsics.checkNotNullParameter(location, "location");
        final ArrayList result = new ArrayList(0);
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getSINGLETON_CLASSIFIERS_MASK())) {
            this.addEnumEntryDescriptors(result, nameFilter);
        }
        this.impl.addFunctionsAndPropertiesTo(result, kindFilter, nameFilter, location);
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
            for (final Name className : this.getClassNames$deserialization()) {
                if (nameFilter.invoke(className)) {
                    CollectionsKt.addIfNotNull(result, this.deserializeClass(className));
                }
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getTYPE_ALIASES_MASK())) {
            for (final Name typeAliasName : this.impl.getTypeAliasNames()) {
                if (nameFilter.invoke(typeAliasName)) {
                    CollectionsKt.addIfNotNull(result, this.impl.getTypeAliasByName(typeAliasName));
                }
            }
        }
        return (Collection)CollectionsKt.compact((ArrayList<Object>)result);
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.hasClass(name) ? this.deserializeClass(name) : (this.impl.getTypeAliasNames().contains(name) ? ((ClassifierDescriptor)this.getTypeAliasByName(name)) : null);
    }
    
    private final ClassDescriptor deserializeClass(final Name name) {
        return this.c.getComponents().deserializeClass(this.createClassId(name));
    }
    
    protected boolean hasClass(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.getClassNames$deserialization().contains(name);
    }
    
    @NotNull
    protected abstract ClassId createClassId(@NotNull final Name p0);
    
    @NotNull
    protected abstract Set<Name> getNonDeclaredFunctionNames();
    
    @NotNull
    protected abstract Set<Name> getNonDeclaredVariableNames();
    
    @Nullable
    protected abstract Set<Name> getNonDeclaredClassifierNames();
    
    protected abstract void addEnumEntryDescriptors(@NotNull final Collection<DeclarationDescriptor> p0, @NotNull final Function1<? super Name, Boolean> p1);
    
    private final Implementation createImplementation(final List<ProtoBuf.Function> functionList, final List<ProtoBuf.Property> propertyList, final List<ProtoBuf.TypeAlias> typeAliasList) {
        return this.c.getComponents().getConfiguration().getPreserveDeclarationsOrdering() ? new NoReorderImplementation(functionList, propertyList, typeAliasList) : ((Implementation)new OptimizedImplementation(functionList, propertyList, typeAliasList));
    }
    
    private static final Set classNames_delegate$lambda$0(final Function0 $classNames) {
        Intrinsics.checkNotNullParameter($classNames, "$classNames");
        return CollectionsKt___CollectionsKt.toSet((Iterable<?>)$classNames.invoke());
    }
    
    private static final Set classifierNamesLazy_delegate$lambda$1(final DeserializedMemberScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final Set<Name> nonDeclaredClassifierNames = this$0.getNonDeclaredClassifierNames();
        if (nonDeclaredClassifierNames == null) {
            return null;
        }
        final Set nonDeclaredNames = nonDeclaredClassifierNames;
        return SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<?>)this$0.getClassNames$deserialization(), (Iterable<?>)this$0.impl.getTypeAliasNames()), (Iterable<?>)nonDeclaredNames);
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedMemberScope.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;")) };
    }
    
    @SourceDebugExtension({ "SMAP\nDeserializedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,512:1\n269#1:513\n269#1:528\n269#1:543\n287#1,17:581\n305#1,2:604\n296#1:606\n303#1:607\n305#1,2:613\n287#1,17:620\n305#1,2:642\n296#1:644\n370#1,11:645\n370#1,11:656\n1485#2:514\n1510#2,3:515\n1513#2,3:525\n1485#2:529\n1510#2,3:530\n1513#2,3:540\n1485#2:544\n1510#2,3:545\n1513#2,3:555\n1246#2,2:560\n1557#2:562\n1628#2,3:563\n1249#2:566\n1485#2:567\n1510#2,3:568\n1513#2,3:578\n1619#2:598\n1863#2:599\n1864#2:602\n1620#2:603\n1619#2:608\n1863#2:609\n1864#2:611\n1620#2:612\n1619#2:615\n1863#2:616\n1864#2:618\n1620#2:619\n1619#2:637\n1863#2:638\n1864#2:640\n1620#2:641\n381#3,7:518\n381#3,7:533\n381#3,7:548\n462#3:558\n412#3:559\n381#3,7:571\n1#4:600\n1#4:601\n1#4:610\n1#4:617\n1#4:639\n*S KotlinDebug\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation\n*L\n233#1:513\n235#1:528\n239#1:543\n272#1:581,17\n272#1:604,2\n272#1:606\n287#1:607\n287#1:613,2\n310#1:620,17\n310#1:642,2\n310#1:644\n348#1:645,11\n356#1:656,11\n233#1:514\n233#1:515,3\n233#1:525,3\n235#1:529\n235#1:530,3\n235#1:540,3\n239#1:544\n239#1:545,3\n239#1:555,3\n244#1:560,2\n246#1:562\n246#1:563,3\n244#1:566\n269#1:567\n269#1:568,3\n269#1:578,3\n272#1:598\n272#1:599\n272#1:602\n272#1:603\n287#1:608\n287#1:609\n287#1:611\n287#1:612\n303#1:615\n303#1:616\n303#1:618\n303#1:619\n310#1:637\n310#1:638\n310#1:640\n310#1:641\n233#1:518,7\n235#1:533,7\n239#1:548,7\n244#1:558\n244#1:559\n269#1:571,7\n272#1:601\n287#1:610\n303#1:617\n310#1:639\n*E\n" })
    private final class OptimizedImplementation implements Implementation
    {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
        @NotNull
        private final Map<Name, byte[]> functionProtosBytes;
        @NotNull
        private final Map<Name, byte[]> propertyProtosBytes;
        @NotNull
        private final Map<Name, byte[]> typeAliasBytes;
        @NotNull
        private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
        @NotNull
        private final MemoizedFunctionToNotNull<Name, Collection<PropertyDescriptor>> properties;
        @NotNull
        private final MemoizedFunctionToNullable<Name, TypeAliasDescriptor> typeAliasByName;
        @NotNull
        private final NotNullLazyValue functionNames$delegate;
        @NotNull
        private final NotNullLazyValue variableNames$delegate;
        final /* synthetic */ DeserializedMemberScope this$0;
        
        public OptimizedImplementation(@NotNull final DeserializedMemberScope this$0, @NotNull final List<ProtoBuf.Function> functionList, @NotNull final List<ProtoBuf.Property> propertyList, final List<ProtoBuf.TypeAlias> typeAliasList) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "functionList"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_3         /* propertyList */
            //     7: ldc             "propertyList"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload           typeAliasList
            //    14: ldc             "typeAliasList"
            //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    19: aload_0         /* this */
            //    20: aload_1         /* this$0 */
            //    21: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    24: aload_0         /* this */
            //    25: invokespecial   java/lang/Object.<init>:()V
            //    28: aload_0         /* this */
            //    29: aload_0         /* this */
            //    30: aload_0         /* this */
            //    31: astore          5
            //    33: aload_2         /* functionList */
            //    34: checkcast       Ljava/util/Collection;
            //    37: astore          6
            //    39: astore          26
            //    41: astore          25
            //    43: iconst_0       
            //    44: istore          $i$f$groupByName
            //    46: aload           $this$groupByName$iv
            //    48: checkcast       Ljava/lang/Iterable;
            //    51: astore          8
            //    53: aload           this_$iv
            //    55: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    58: astore          9
            //    60: iconst_0       
            //    61: istore          $i$f$groupBy
            //    63: aload           $this$groupBy$iv$iv
            //    65: astore          11
            //    67: new             Ljava/util/LinkedHashMap;
            //    70: dup            
            //    71: invokespecial   java/util/LinkedHashMap.<init>:()V
            //    74: checkcast       Ljava/util/Map;
            //    77: astore          destination$iv$iv$iv
            //    79: iconst_0       
            //    80: istore          $i$f$groupByTo
            //    82: aload           $this$groupByTo$iv$iv$iv
            //    84: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    89: astore          14
            //    91: aload           14
            //    93: invokeinterface java/util/Iterator.hasNext:()Z
            //    98: ifeq            232
            //   101: aload           14
            //   103: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   108: astore          element$iv$iv$iv
            //   110: aload           element$iv$iv$iv
            //   112: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //   115: astore          it$iv
            //   117: iconst_0       
            //   118: istore          $i$a$-groupBy-DeserializedMemberScope$OptimizedImplementation$groupByName$1$iv
            //   120: aload           9
            //   122: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   125: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   128: aload           it$iv
            //   130: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
            //   133: astore          18
            //   135: astore          27
            //   137: iconst_0       
            //   138: istore          $i$a$-groupByName-DeserializedMemberScope$OptimizedImplementation$functionProtosBytes$1
            //   140: aload           it
            //   142: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
            //   145: istore          28
            //   147: aload           27
            //   149: iload           28
            //   151: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   154: astore          key$iv$iv$iv
            //   156: aload           destination$iv$iv$iv
            //   158: astore          $this$getOrPut$iv$iv$iv$iv
            //   160: iconst_0       
            //   161: istore          $i$f$getOrPut
            //   163: aload           $this$getOrPut$iv$iv$iv$iv
            //   165: aload           key$iv$iv$iv
            //   167: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //   172: astore          value$iv$iv$iv$iv
            //   174: aload           value$iv$iv$iv$iv
            //   176: ifnonnull       211
            //   179: iconst_0       
            //   180: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv$iv
            //   182: new             Ljava/util/ArrayList;
            //   185: dup            
            //   186: invokespecial   java/util/ArrayList.<init>:()V
            //   189: checkcast       Ljava/util/List;
            //   192: astore          answer$iv$iv$iv$iv
            //   194: aload           $this$getOrPut$iv$iv$iv$iv
            //   196: aload           key$iv$iv$iv
            //   198: aload           answer$iv$iv$iv$iv
            //   200: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   205: pop            
            //   206: aload           answer$iv$iv$iv$iv
            //   208: goto            213
            //   211: aload           value$iv$iv$iv$iv
            //   213: nop            
            //   214: checkcast       Ljava/util/List;
            //   217: astore          list$iv$iv$iv
            //   219: aload           list$iv$iv$iv
            //   221: aload           element$iv$iv$iv
            //   223: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
            //   228: pop            
            //   229: goto            91
            //   232: aload           destination$iv$iv$iv
            //   234: nop            
            //   235: nop            
            //   236: astore          27
            //   238: aload           25
            //   240: aload           26
            //   242: aload           27
            //   244: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.packToByteArray:(Ljava/util/Map;)Ljava/util/Map;
            //   247: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.functionProtosBytes:Ljava/util/Map;
            //   250: aload_0         /* this */
            //   251: aload_0         /* this */
            //   252: aload_0         /* this */
            //   253: astore          5
            //   255: aload_3         /* propertyList */
            //   256: checkcast       Ljava/util/Collection;
            //   259: astore          6
            //   261: astore          26
            //   263: astore          25
            //   265: iconst_0       
            //   266: istore          $i$f$groupByName
            //   268: aload           $this$groupByName$iv
            //   270: checkcast       Ljava/lang/Iterable;
            //   273: astore          8
            //   275: aload           this_$iv
            //   277: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   280: astore          9
            //   282: iconst_0       
            //   283: istore          $i$f$groupBy
            //   285: aload           $this$groupBy$iv$iv
            //   287: astore          11
            //   289: new             Ljava/util/LinkedHashMap;
            //   292: dup            
            //   293: invokespecial   java/util/LinkedHashMap.<init>:()V
            //   296: checkcast       Ljava/util/Map;
            //   299: astore          destination$iv$iv$iv
            //   301: iconst_0       
            //   302: istore          $i$f$groupByTo
            //   304: aload           $this$groupByTo$iv$iv$iv
            //   306: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   311: astore          14
            //   313: aload           14
            //   315: invokeinterface java/util/Iterator.hasNext:()Z
            //   320: ifeq            454
            //   323: aload           14
            //   325: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   330: astore          element$iv$iv$iv
            //   332: aload           element$iv$iv$iv
            //   334: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //   337: astore          it$iv
            //   339: iconst_0       
            //   340: istore          $i$a$-groupBy-DeserializedMemberScope$OptimizedImplementation$groupByName$1$iv
            //   342: aload           9
            //   344: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   347: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   350: aload           it$iv
            //   352: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //   355: astore          18
            //   357: astore          27
            //   359: iconst_0       
            //   360: istore          $i$a$-groupByName-DeserializedMemberScope$OptimizedImplementation$propertyProtosBytes$1
            //   362: aload           it
            //   364: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getName:()I
            //   367: istore          28
            //   369: aload           27
            //   371: iload           28
            //   373: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   376: astore          key$iv$iv$iv
            //   378: aload           destination$iv$iv$iv
            //   380: astore          $this$getOrPut$iv$iv$iv$iv
            //   382: iconst_0       
            //   383: istore          $i$f$getOrPut
            //   385: aload           $this$getOrPut$iv$iv$iv$iv
            //   387: aload           key$iv$iv$iv
            //   389: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //   394: astore          value$iv$iv$iv$iv
            //   396: aload           value$iv$iv$iv$iv
            //   398: ifnonnull       433
            //   401: iconst_0       
            //   402: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv$iv
            //   404: new             Ljava/util/ArrayList;
            //   407: dup            
            //   408: invokespecial   java/util/ArrayList.<init>:()V
            //   411: checkcast       Ljava/util/List;
            //   414: astore          answer$iv$iv$iv$iv
            //   416: aload           $this$getOrPut$iv$iv$iv$iv
            //   418: aload           key$iv$iv$iv
            //   420: aload           answer$iv$iv$iv$iv
            //   422: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   427: pop            
            //   428: aload           answer$iv$iv$iv$iv
            //   430: goto            435
            //   433: aload           value$iv$iv$iv$iv
            //   435: nop            
            //   436: checkcast       Ljava/util/List;
            //   439: astore          list$iv$iv$iv
            //   441: aload           list$iv$iv$iv
            //   443: aload           element$iv$iv$iv
            //   445: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
            //   450: pop            
            //   451: goto            313
            //   454: aload           destination$iv$iv$iv
            //   456: nop            
            //   457: nop            
            //   458: astore          27
            //   460: aload           25
            //   462: aload           26
            //   464: aload           27
            //   466: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.packToByteArray:(Ljava/util/Map;)Ljava/util/Map;
            //   469: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.propertyProtosBytes:Ljava/util/Map;
            //   472: aload_0         /* this */
            //   473: aload_0         /* this */
            //   474: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   477: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   480: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
            //   483: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getConfiguration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration;
            //   486: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration.getTypeAliasesAllowed:()Z
            //   491: ifeq            716
            //   494: aload_0         /* this */
            //   495: aload_0         /* this */
            //   496: astore          5
            //   498: aload           typeAliasList
            //   500: checkcast       Ljava/util/Collection;
            //   503: astore          6
            //   505: astore          26
            //   507: astore          25
            //   509: iconst_0       
            //   510: istore          $i$f$groupByName
            //   512: aload           $this$groupByName$iv
            //   514: checkcast       Ljava/lang/Iterable;
            //   517: astore          8
            //   519: aload           this_$iv
            //   521: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   524: astore          9
            //   526: iconst_0       
            //   527: istore          $i$f$groupBy
            //   529: aload           $this$groupBy$iv$iv
            //   531: astore          11
            //   533: new             Ljava/util/LinkedHashMap;
            //   536: dup            
            //   537: invokespecial   java/util/LinkedHashMap.<init>:()V
            //   540: checkcast       Ljava/util/Map;
            //   543: astore          destination$iv$iv$iv
            //   545: iconst_0       
            //   546: istore          $i$f$groupByTo
            //   548: aload           $this$groupByTo$iv$iv$iv
            //   550: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   555: astore          14
            //   557: aload           14
            //   559: invokeinterface java/util/Iterator.hasNext:()Z
            //   564: ifeq            698
            //   567: aload           14
            //   569: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   574: astore          element$iv$iv$iv
            //   576: aload           element$iv$iv$iv
            //   578: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //   581: astore          it$iv
            //   583: iconst_0       
            //   584: istore          $i$a$-groupBy-DeserializedMemberScope$OptimizedImplementation$groupByName$1$iv
            //   586: aload           9
            //   588: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   591: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   594: aload           it$iv
            //   596: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;
            //   599: astore          18
            //   601: astore          27
            //   603: iconst_0       
            //   604: istore          $i$a$-groupByName-DeserializedMemberScope$OptimizedImplementation$typeAliasBytes$1
            //   606: aload           it
            //   608: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getName:()I
            //   611: istore          28
            //   613: aload           27
            //   615: iload           28
            //   617: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   620: astore          key$iv$iv$iv
            //   622: aload           destination$iv$iv$iv
            //   624: astore          $this$getOrPut$iv$iv$iv$iv
            //   626: iconst_0       
            //   627: istore          $i$f$getOrPut
            //   629: aload           $this$getOrPut$iv$iv$iv$iv
            //   631: aload           key$iv$iv$iv
            //   633: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //   638: astore          value$iv$iv$iv$iv
            //   640: aload           value$iv$iv$iv$iv
            //   642: ifnonnull       677
            //   645: iconst_0       
            //   646: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv$iv
            //   648: new             Ljava/util/ArrayList;
            //   651: dup            
            //   652: invokespecial   java/util/ArrayList.<init>:()V
            //   655: checkcast       Ljava/util/List;
            //   658: astore          answer$iv$iv$iv$iv
            //   660: aload           $this$getOrPut$iv$iv$iv$iv
            //   662: aload           key$iv$iv$iv
            //   664: aload           answer$iv$iv$iv$iv
            //   666: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   671: pop            
            //   672: aload           answer$iv$iv$iv$iv
            //   674: goto            679
            //   677: aload           value$iv$iv$iv$iv
            //   679: nop            
            //   680: checkcast       Ljava/util/List;
            //   683: astore          list$iv$iv$iv
            //   685: aload           list$iv$iv$iv
            //   687: aload           element$iv$iv$iv
            //   689: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
            //   694: pop            
            //   695: goto            557
            //   698: aload           destination$iv$iv$iv
            //   700: nop            
            //   701: nop            
            //   702: astore          27
            //   704: aload           25
            //   706: aload           26
            //   708: aload           27
            //   710: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.packToByteArray:(Ljava/util/Map;)Ljava/util/Map;
            //   713: goto            719
            //   716: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
            //   719: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.typeAliasBytes:Ljava/util/Map;
            //   722: aload_0         /* this */
            //   723: aload_0         /* this */
            //   724: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   727: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   730: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   733: aload_0         /* this */
            //   734: astore          29
            //   736: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$0;
            //   739: dup            
            //   740: aload           29
            //   742: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation;)V
            //   745: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunction:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
            //   750: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.functions:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
            //   753: aload_0         /* this */
            //   754: aload_0         /* this */
            //   755: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   758: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   761: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   764: aload_0         /* this */
            //   765: astore          29
            //   767: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$1;
            //   770: dup            
            //   771: aload           29
            //   773: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation;)V
            //   776: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunction:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
            //   781: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.properties:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
            //   784: aload_0         /* this */
            //   785: aload_0         /* this */
            //   786: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   789: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   792: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   795: aload_0         /* this */
            //   796: astore          29
            //   798: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$2;
            //   801: dup            
            //   802: aload           29
            //   804: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation;)V
            //   807: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunctionWithNullableValues:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
            //   812: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.typeAliasByName:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
            //   815: aload_0         /* this */
            //   816: aload_0         /* this */
            //   817: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   820: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   823: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   826: aload_0         /* this */
            //   827: aload_0         /* this */
            //   828: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   831: astore          29
            //   833: astore          30
            //   835: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$3;
            //   838: dup            
            //   839: aload           30
            //   841: aload           29
            //   843: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$3.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
            //   846: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   851: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.functionNames$delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   854: aload_0         /* this */
            //   855: aload_0         /* this */
            //   856: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   859: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   862: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   865: aload_0         /* this */
            //   866: aload_0         /* this */
            //   867: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //   870: astore          29
            //   872: astore          30
            //   874: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$4;
            //   877: dup            
            //   878: aload           30
            //   880: aload           29
            //   882: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$$Lambda$4.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
            //   885: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   890: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.variableNames$delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   893: return         
            //    Signature:
            //  (Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;>;Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;>;Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;>;)V
            //    StackMapTable: 00 0E FF 00 5B 00 1B 07 00 02 00 00 07 00 61 07 00 61 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 77 00 1B 07 00 02 00 00 07 00 61 07 00 61 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 07 00 04 00 00 00 00 00 00 00 07 00 04 00 07 00 02 07 00 02 00 00 FF 00 01 00 1B 07 00 02 00 00 07 00 61 07 00 61 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 07 00 04 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 01 07 00 04 FF 00 12 00 1B 07 00 02 00 00 07 00 61 07 00 61 00 00 00 00 00 00 00 07 00 0E 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 50 00 1B 07 00 02 00 00 00 07 00 61 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 77 00 1B 07 00 02 00 00 00 07 00 61 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 07 00 04 00 00 00 00 00 00 00 07 00 04 00 07 00 02 07 00 02 00 00 FF 00 01 00 1B 07 00 02 00 00 00 07 00 61 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 07 00 04 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 01 07 00 04 FF 00 12 00 1B 07 00 02 00 00 00 07 00 61 00 00 00 00 00 00 00 07 00 0E 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 66 00 1B 07 00 02 00 00 00 00 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 77 00 1B 07 00 02 00 00 00 00 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 07 00 04 00 00 00 00 00 00 00 07 00 04 00 07 00 02 07 00 02 00 00 FF 00 01 00 1B 07 00 02 00 00 00 00 00 00 00 00 07 00 26 00 00 07 00 0E 00 07 00 63 07 00 04 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 01 07 00 04 FF 00 12 00 1B 07 00 02 00 00 00 00 00 00 00 00 00 00 00 07 00 0E 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 11 00 01 07 00 02 00 01 07 00 02 FF 00 02 00 01 07 00 02 00 02 07 00 02 07 00 0E
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final Map<Name, byte[]> packToByteArray(final Map<Name, ? extends Collection<? extends AbstractMessageLite>> $this$packToByteArray) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_2        /* $this$mapValues$iv */
            //     2: iconst_0       
            //     3: istore_3        /* $i$f$mapValues */
            //     4: aload_2         /* $this$mapValues$iv */
            //     5: astore          4
            //     7: new             Ljava/util/LinkedHashMap;
            //    10: dup            
            //    11: aload_2         /* $this$mapValues$iv */
            //    12: invokeinterface java/util/Map.size:()I
            //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
            //    20: invokespecial   java/util/LinkedHashMap.<init>:(I)V
            //    23: checkcast       Ljava/util/Map;
            //    26: astore          destination$iv$iv
            //    28: iconst_0       
            //    29: istore          $i$f$mapValuesTo
            //    31: aload           $this$mapValuesTo$iv$iv
            //    33: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
            //    38: checkcast       Ljava/lang/Iterable;
            //    41: astore          $this$associateByTo$iv$iv$iv
            //    43: iconst_0       
            //    44: istore          $i$f$associateByTo
            //    46: aload           $this$associateByTo$iv$iv$iv
            //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    53: astore          9
            //    55: aload           9
            //    57: invokeinterface java/util/Iterator.hasNext:()Z
            //    62: ifeq            257
            //    65: aload           9
            //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    72: astore          element$iv$iv$iv
            //    74: aload           destination$iv$iv
            //    76: aload           element$iv$iv$iv
            //    78: checkcast       Ljava/util/Map$Entry;
            //    81: astore          11
            //    83: astore          12
            //    85: iconst_0       
            //    86: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
            //    88: aload           it$iv$iv
            //    90: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
            //    95: aload           12
            //    97: swap           
            //    98: aload           element$iv$iv$iv
            //   100: checkcast       Ljava/util/Map$Entry;
            //   103: astore          14
            //   105: astore          28
            //   107: astore          27
            //   109: iconst_0       
            //   110: istore          $i$a$-mapValues-DeserializedMemberScope$OptimizedImplementation$packToByteArray$1
            //   112: new             Ljava/io/ByteArrayOutputStream;
            //   115: dup            
            //   116: invokespecial   java/io/ByteArrayOutputStream.<init>:()V
            //   119: astore          byteArrayOutputStream
            //   121: aload           entry
            //   123: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
            //   128: checkcast       Ljava/lang/Iterable;
            //   131: astore          $this$map$iv
            //   133: iconst_0       
            //   134: istore          $i$f$map
            //   136: aload           $this$map$iv
            //   138: astore          19
            //   140: new             Ljava/util/ArrayList;
            //   143: dup            
            //   144: aload           $this$map$iv
            //   146: bipush          10
            //   148: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   151: invokespecial   java/util/ArrayList.<init>:(I)V
            //   154: checkcast       Ljava/util/Collection;
            //   157: astore          destination$iv$iv
            //   159: iconst_0       
            //   160: istore          $i$f$mapTo
            //   162: aload           $this$mapTo$iv$iv
            //   164: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   169: astore          22
            //   171: aload           22
            //   173: invokeinterface java/util/Iterator.hasNext:()Z
            //   178: ifeq            228
            //   181: aload           22
            //   183: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   188: astore          item$iv$iv
            //   190: aload           destination$iv$iv
            //   192: aload           item$iv$iv
            //   194: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/AbstractMessageLite;
            //   197: astore          24
            //   199: astore          25
            //   201: iconst_0       
            //   202: istore          $i$a$-map-DeserializedMemberScope$OptimizedImplementation$packToByteArray$1$1
            //   204: aload           proto
            //   206: aload           byteArrayOutputStream
            //   208: checkcast       Ljava/io/OutputStream;
            //   211: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/AbstractMessageLite.writeDelimitedTo:(Ljava/io/OutputStream;)V
            //   214: aload           25
            //   216: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
            //   219: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   224: pop            
            //   225: goto            171
            //   228: aload           destination$iv$iv
            //   230: checkcast       Ljava/util/List;
            //   233: nop            
            //   234: pop            
            //   235: aload           byteArrayOutputStream
            //   237: invokevirtual   java/io/ByteArrayOutputStream.toByteArray:()[B
            //   240: astore          29
            //   242: aload           27
            //   244: aload           28
            //   246: aload           29
            //   248: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   253: pop            
            //   254: goto            55
            //   257: aload           destination$iv$iv
            //   259: nop            
            //   260: nop            
            //   261: areturn        
            //    Signature:
            //  (Ljava/util/Map<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;+Ljava/util/Collection<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/AbstractMessageLite;>;>;)Ljava/util/Map<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;[B>;
            //    StackMapTable: 00 04 FF 00 37 00 0A 00 00 00 00 00 07 00 0E 00 00 00 07 00 63 00 00 FF 00 73 00 1D 00 00 00 00 00 07 00 0E 00 00 00 07 00 63 00 00 00 00 00 00 07 01 14 00 00 00 07 00 56 00 07 00 63 00 00 00 00 07 00 0E 07 00 04 00 00 FF 00 38 00 1D 00 00 00 00 00 07 00 0E 00 00 00 07 00 63 00 00 00 00 00 00 07 01 14 00 00 00 07 00 56 00 00 00 00 00 00 07 00 0E 07 00 04 00 00 FF 00 1C 00 06 00 00 00 00 00 07 00 0E 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        @Override
        public Set<Name> getFunctionNames() {
            return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.functionNames$delegate, (Object)this, (KProperty<?>)OptimizedImplementation.$$delegatedProperties[0]);
        }
        
        @NotNull
        @Override
        public Set<Name> getVariableNames() {
            return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.variableNames$delegate, (Object)this, (KProperty<?>)OptimizedImplementation.$$delegatedProperties[1]);
        }
        
        @NotNull
        @Override
        public Set<Name> getTypeAliasNames() {
            return this.typeAliasBytes.keySet();
        }
        
        private final Collection<SimpleFunctionDescriptor> computeFunctions(final Name name) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_2       
            //     2: aload_0         /* this */
            //     3: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.functionProtosBytes:Ljava/util/Map;
            //     6: astore_3       
            //     7: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.PARSER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/Parser;
            //    10: dup            
            //    11: ldc_w           "PARSER"
            //    14: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    17: astore          4
            //    19: aload_0         /* this */
            //    20: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    23: astore          5
            //    25: aload_0         /* this */
            //    26: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    29: astore          6
            //    31: iconst_0       
            //    32: istore          $i$f$computeDescriptors
            //    34: aload_2         /* this_$iv */
            //    35: astore          8
            //    37: aload_3         /* bytesByName$iv */
            //    38: aload_1         /* name */
            //    39: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //    44: checkcast       [B
            //    47: dup            
            //    48: ifnull          110
            //    51: astore          9
            //    53: aload_2         /* this_$iv */
            //    54: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    57: astore          10
            //    59: aload           9
            //    61: astore          it$iv
            //    63: iconst_0       
            //    64: istore          $i$a$-let-DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$iv
            //    66: new             Ljava/io/ByteArrayInputStream;
            //    69: dup            
            //    70: aload           it$iv
            //    72: invokespecial   java/io/ByteArrayInputStream.<init>:([B)V
            //    75: astore          inputStream$iv
            //    77: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1;
            //    80: dup            
            //    81: aload           parser$iv
            //    83: aload           inputStream$iv
            //    85: aload           10
            //    87: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/Parser;Ljava/io/ByteArrayInputStream;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
            //    90: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
            //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.generateSequence:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
            //    96: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.toList:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;)Ljava/util/List;
            //    99: nop            
            //   100: dup            
            //   101: ifnull          110
            //   104: checkcast       Ljava/util/Collection;
            //   107: goto            117
            //   110: pop            
            //   111: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //   114: checkcast       Ljava/util/Collection;
            //   117: astore          14
            //   119: nop            
            //   120: iconst_0       
            //   121: istore          $i$f$computeDescriptors
            //   123: aload           protos$iv$iv
            //   125: checkcast       Ljava/lang/Iterable;
            //   128: astore          9
            //   130: new             Ljava/util/ArrayList;
            //   133: dup            
            //   134: aload           protos$iv$iv
            //   136: invokeinterface java/util/Collection.size:()I
            //   141: invokespecial   java/util/ArrayList.<init>:(I)V
            //   144: checkcast       Ljava/util/Collection;
            //   147: astore          destination$iv$iv$iv
            //   149: iconst_0       
            //   150: istore          $i$f$mapNotNullTo
            //   152: aload           $this$mapNotNullTo$iv$iv$iv
            //   154: astore          $this$forEach$iv$iv$iv$iv
            //   156: iconst_0       
            //   157: istore          $i$f$forEach
            //   159: aload           $this$forEach$iv$iv$iv$iv
            //   161: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   166: astore          16
            //   168: aload           16
            //   170: invokeinterface java/util/Iterator.hasNext:()Z
            //   175: ifeq            275
            //   178: aload           16
            //   180: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   185: astore          element$iv$iv$iv$iv
            //   187: aload           element$iv$iv$iv$iv
            //   189: astore          element$iv$iv$iv
            //   191: iconst_0       
            //   192: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv$iv
            //   194: aload           element$iv$iv$iv
            //   196: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
            //   199: astore          it
            //   201: iconst_0       
            //   202: istore          $i$a$-computeDescriptors-DeserializedMemberScope$OptimizedImplementation$computeFunctions$1
            //   204: aload           5
            //   206: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   209: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
            //   212: aload           it
            //   214: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   217: aload           it
            //   219: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadFunction:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
            //   222: astore          22
            //   224: aload           22
            //   226: astore          p0
            //   228: iconst_0       
            //   229: istore          $i$a$-takeIf-DeserializedMemberScope$OptimizedImplementation$computeFunctions$1$1
            //   231: aload           5
            //   233: aload           p0
            //   235: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.isDeclaredFunctionAvailable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;)Z
            //   238: ifeq            246
            //   241: aload           22
            //   243: goto            247
            //   246: aconst_null    
            //   247: nop            
            //   248: dup            
            //   249: ifnull          270
            //   252: astore          it$iv$iv$iv
            //   254: iconst_0       
            //   255: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv$iv
            //   257: aload           destination$iv$iv$iv
            //   259: aload           it$iv$iv$iv
            //   261: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   266: pop            
            //   267: goto            271
            //   270: pop            
            //   271: nop            
            //   272: goto            168
            //   275: nop            
            //   276: aload           destination$iv$iv$iv
            //   278: checkcast       Ljava/util/ArrayList;
            //   281: astore          descriptors$iv$iv
            //   283: aload           descriptors$iv$iv
            //   285: checkcast       Ljava/util/List;
            //   288: astore          it
            //   290: iconst_0       
            //   291: istore          $i$a$-computeDescriptors-DeserializedMemberScope$OptimizedImplementation$computeFunctions$2
            //   293: aload           6
            //   295: aload_1         /* name */
            //   296: aload           it
            //   298: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.computeNonDeclaredFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/List;)V
            //   301: nop            
            //   302: aload           descriptors$iv$iv
            //   304: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.compact:(Ljava/util/ArrayList;)Ljava/util/List;
            //   307: checkcast       Ljava/util/Collection;
            //   310: nop            
            //   311: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
            //    StackMapTable: 00 08 FF 00 6E 00 07 00 07 01 7C 00 00 00 07 00 26 07 00 26 00 01 07 00 04 46 07 00 56 FF 00 32 00 11 00 07 01 7C 00 00 00 07 00 26 07 00 26 00 00 00 07 00 56 00 00 00 00 00 07 00 63 00 00 FB 00 4D 40 07 01 95 56 07 01 95 00 FF 00 03 00 0B 00 07 01 7C 00 00 00 00 07 00 26 00 00 00 07 00 56 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final Collection<PropertyDescriptor> computeProperties(final Name name) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_2       
            //     2: aload_0         /* this */
            //     3: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.propertyProtosBytes:Ljava/util/Map;
            //     6: astore_3       
            //     7: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.PARSER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/Parser;
            //    10: dup            
            //    11: ldc_w           "PARSER"
            //    14: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    17: astore          4
            //    19: aload_0         /* this */
            //    20: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    23: astore          5
            //    25: aload_0         /* this */
            //    26: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    29: astore          6
            //    31: iconst_0       
            //    32: istore          $i$f$computeDescriptors
            //    34: aload_2         /* this_$iv */
            //    35: astore          8
            //    37: aload_3         /* bytesByName$iv */
            //    38: aload_1         /* name */
            //    39: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //    44: checkcast       [B
            //    47: dup            
            //    48: ifnull          110
            //    51: astore          9
            //    53: aload_2         /* this_$iv */
            //    54: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    57: astore          10
            //    59: aload           9
            //    61: astore          it$iv
            //    63: iconst_0       
            //    64: istore          $i$a$-let-DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$iv
            //    66: new             Ljava/io/ByteArrayInputStream;
            //    69: dup            
            //    70: aload           it$iv
            //    72: invokespecial   java/io/ByteArrayInputStream.<init>:([B)V
            //    75: astore          inputStream$iv
            //    77: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1;
            //    80: dup            
            //    81: aload           parser$iv
            //    83: aload           inputStream$iv
            //    85: aload           10
            //    87: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/Parser;Ljava/io/ByteArrayInputStream;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
            //    90: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
            //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.generateSequence:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
            //    96: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.toList:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;)Ljava/util/List;
            //    99: nop            
            //   100: dup            
            //   101: ifnull          110
            //   104: checkcast       Ljava/util/Collection;
            //   107: goto            117
            //   110: pop            
            //   111: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //   114: checkcast       Ljava/util/Collection;
            //   117: astore          14
            //   119: nop            
            //   120: iconst_0       
            //   121: istore          $i$f$computeDescriptors
            //   123: aload           protos$iv$iv
            //   125: checkcast       Ljava/lang/Iterable;
            //   128: astore          9
            //   130: new             Ljava/util/ArrayList;
            //   133: dup            
            //   134: aload           protos$iv$iv
            //   136: invokeinterface java/util/Collection.size:()I
            //   141: invokespecial   java/util/ArrayList.<init>:(I)V
            //   144: checkcast       Ljava/util/Collection;
            //   147: astore          destination$iv$iv$iv
            //   149: iconst_0       
            //   150: istore          $i$f$mapNotNullTo
            //   152: aload           $this$mapNotNullTo$iv$iv$iv
            //   154: astore          $this$forEach$iv$iv$iv$iv
            //   156: iconst_0       
            //   157: istore          $i$f$forEach
            //   159: aload           $this$forEach$iv$iv$iv$iv
            //   161: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   166: astore          16
            //   168: aload           16
            //   170: invokeinterface java/util/Iterator.hasNext:()Z
            //   175: ifeq            249
            //   178: aload           16
            //   180: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   185: astore          element$iv$iv$iv$iv
            //   187: aload           element$iv$iv$iv$iv
            //   189: astore          element$iv$iv$iv
            //   191: iconst_0       
            //   192: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv$iv
            //   194: aload           element$iv$iv$iv
            //   196: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //   199: astore          it
            //   201: iconst_0       
            //   202: istore          $i$a$-computeDescriptors-DeserializedMemberScope$OptimizedImplementation$computeProperties$1
            //   204: aload           5
            //   206: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   209: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
            //   212: aload           it
            //   214: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   217: aload           it
            //   219: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadProperty:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
            //   222: dup            
            //   223: ifnull          244
            //   226: astore          it$iv$iv$iv
            //   228: iconst_0       
            //   229: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv$iv
            //   231: aload           destination$iv$iv$iv
            //   233: aload           it$iv$iv$iv
            //   235: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   240: pop            
            //   241: goto            245
            //   244: pop            
            //   245: nop            
            //   246: goto            168
            //   249: nop            
            //   250: aload           destination$iv$iv$iv
            //   252: checkcast       Ljava/util/ArrayList;
            //   255: astore          descriptors$iv$iv
            //   257: aload           descriptors$iv$iv
            //   259: checkcast       Ljava/util/List;
            //   262: astore          it
            //   264: iconst_0       
            //   265: istore          $i$a$-computeDescriptors-DeserializedMemberScope$OptimizedImplementation$computeProperties$2
            //   267: aload           6
            //   269: aload_1         /* name */
            //   270: aload           it
            //   272: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.computeNonDeclaredProperties:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/List;)V
            //   275: nop            
            //   276: aload           descriptors$iv$iv
            //   278: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.compact:(Ljava/util/ArrayList;)Ljava/util/List;
            //   281: checkcast       Ljava/util/Collection;
            //   284: nop            
            //   285: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
            //    StackMapTable: 00 06 FF 00 6E 00 07 00 07 01 7C 00 00 00 07 00 26 07 00 26 00 01 07 00 04 46 07 00 56 FF 00 32 00 11 00 07 01 7C 00 00 00 07 00 26 07 00 26 00 00 00 07 00 56 00 00 00 00 00 07 00 63 00 00 F7 00 4B 07 01 C1 00 FF 00 03 00 0B 00 07 01 7C 00 00 00 00 07 00 26 00 00 00 07 00 56 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final TypeAliasDescriptor createTypeAlias(final Name name) {
            final byte[] array = this.typeAliasBytes.get(name);
            if (array == null) {
                return null;
            }
            final byte[] byteArray = array;
            final ProtoBuf.TypeAlias delimited = ProtoBuf.TypeAlias.parseDelimitedFrom(new ByteArrayInputStream(byteArray), this.this$0.getC().getComponents().getExtensionRegistryLite());
            if (delimited == null) {
                return null;
            }
            final ProtoBuf.TypeAlias proto = delimited;
            return this.this$0.getC().getMemberDeserializer().loadTypeAlias(proto);
        }
        
        @NotNull
        @Override
        public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            if (!this.getFunctionNames().contains(name)) {
                return (Collection)CollectionsKt__CollectionsKt.emptyList();
            }
            return this.functions.invoke(name);
        }
        
        @Nullable
        @Override
        public TypeAliasDescriptor getTypeAliasByName(@NotNull final Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.typeAliasByName.invoke(name);
        }
        
        @NotNull
        @Override
        public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            if (!this.getVariableNames().contains(name)) {
                return (Collection)CollectionsKt__CollectionsKt.emptyList();
            }
            return this.properties.invoke(name);
        }
        
        @Override
        public void addFunctionsAndPropertiesTo(@NotNull final Collection<DeclarationDescriptor> result, @NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter, @NotNull final LookupLocation location) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "result"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_2         /* kindFilter */
            //     8: ldc_w           "kindFilter"
            //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    14: aload_3         /* nameFilter */
            //    15: ldc_w           "nameFilter"
            //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    21: aload           location
            //    23: ldc_w           "location"
            //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    29: aload_2         /* kindFilter */
            //    30: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
            //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getVARIABLES_MASK:()I
            //    36: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
            //    39: ifeq            178
            //    42: aload_0         /* this */
            //    43: astore          5
            //    45: aload_0         /* this */
            //    46: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.getVariableNames:()Ljava/util/Set;
            //    49: checkcast       Ljava/util/Collection;
            //    52: astore          6
            //    54: nop            
            //    55: iconst_0       
            //    56: istore          $i$f$addMembers
            //    58: new             Ljava/util/ArrayList;
            //    61: dup            
            //    62: invokespecial   java/util/ArrayList.<init>:()V
            //    65: astore          subResult$iv
            //    67: aload           names$iv
            //    69: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
            //    74: astore          9
            //    76: aload           9
            //    78: invokeinterface java/util/Iterator.hasNext:()Z
            //    83: ifeq            144
            //    86: aload           9
            //    88: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    93: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    96: astore          name$iv
            //    98: aload_3         /* nameFilter */
            //    99: aload           name$iv
            //   101: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
            //   106: checkcast       Ljava/lang/Boolean;
            //   109: invokevirtual   java/lang/Boolean.booleanValue:()Z
            //   112: ifeq            76
            //   115: aload           subResult$iv
            //   117: aload           name$iv
            //   119: astore          11
            //   121: astore          13
            //   123: iconst_0       
            //   124: istore          $i$a$-addMembers-DeserializedMemberScope$OptimizedImplementation$addFunctionsAndPropertiesTo$1
            //   126: aload_0         /* this */
            //   127: aload           it
            //   129: aload           location
            //   131: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.getContributedVariables:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
            //   134: aload           13
            //   136: swap           
            //   137: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
            //   140: pop            
            //   141: goto            76
            //   144: aload           subResult$iv
            //   146: checkcast       Ljava/util/List;
            //   149: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/MemberComparator$NameAndTypeMemberComparator.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/MemberComparator$NameAndTypeMemberComparator;
            //   152: dup            
            //   153: ldc_w           "INSTANCE"
            //   156: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   159: checkcast       Ljava/util/Comparator;
            //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.sortWith:(Ljava/util/List;Ljava/util/Comparator;)V
            //   165: aload_1         /* result */
            //   166: aload           subResult$iv
            //   168: checkcast       Ljava/util/Collection;
            //   171: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
            //   176: pop            
            //   177: nop            
            //   178: aload_2         /* kindFilter */
            //   179: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
            //   182: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getFUNCTIONS_MASK:()I
            //   185: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
            //   188: ifeq            327
            //   191: aload_0         /* this */
            //   192: astore          5
            //   194: aload_0         /* this */
            //   195: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.getFunctionNames:()Ljava/util/Set;
            //   198: checkcast       Ljava/util/Collection;
            //   201: astore          6
            //   203: nop            
            //   204: iconst_0       
            //   205: istore          $i$f$addMembers
            //   207: new             Ljava/util/ArrayList;
            //   210: dup            
            //   211: invokespecial   java/util/ArrayList.<init>:()V
            //   214: astore          subResult$iv
            //   216: aload           names$iv
            //   218: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
            //   223: astore          9
            //   225: aload           9
            //   227: invokeinterface java/util/Iterator.hasNext:()Z
            //   232: ifeq            293
            //   235: aload           9
            //   237: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   242: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   245: astore          name$iv
            //   247: aload_3         /* nameFilter */
            //   248: aload           name$iv
            //   250: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
            //   255: checkcast       Ljava/lang/Boolean;
            //   258: invokevirtual   java/lang/Boolean.booleanValue:()Z
            //   261: ifeq            225
            //   264: aload           subResult$iv
            //   266: aload           name$iv
            //   268: astore          11
            //   270: astore          13
            //   272: iconst_0       
            //   273: istore          $i$a$-addMembers-DeserializedMemberScope$OptimizedImplementation$addFunctionsAndPropertiesTo$2
            //   275: aload_0         /* this */
            //   276: aload           it
            //   278: aload           location
            //   280: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation.getContributedFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
            //   283: aload           13
            //   285: swap           
            //   286: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
            //   289: pop            
            //   290: goto            225
            //   293: aload           subResult$iv
            //   295: checkcast       Ljava/util/List;
            //   298: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/MemberComparator$NameAndTypeMemberComparator.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/MemberComparator$NameAndTypeMemberComparator;
            //   301: dup            
            //   302: ldc_w           "INSTANCE"
            //   305: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   308: checkcast       Ljava/util/Comparator;
            //   311: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.sortWith:(Ljava/util/List;Ljava/util/Comparator;)V
            //   314: aload_1         /* result */
            //   315: aload           subResult$iv
            //   317: checkcast       Ljava/util/Collection;
            //   320: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
            //   325: pop            
            //   326: nop            
            //   327: return         
            //    Signature:
            //  (Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)V
            //    StackMapTable: 00 06 FF 00 4C 00 0A 07 00 02 07 00 56 07 00 23 07 02 09 07 02 0B 00 00 00 07 00 86 07 00 63 00 00 FA 00 43 FF 00 21 00 05 07 00 02 07 00 56 07 00 23 07 02 09 07 02 0B 00 00 FF 00 2E 00 0A 07 00 02 07 00 56 00 07 02 09 07 02 0B 00 00 00 07 00 86 07 00 63 00 00 FF 00 43 00 09 00 07 00 56 00 00 00 00 00 00 07 00 86 00 00 FF 00 21 00 00 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Collection functions$lambda$5(final OptimizedImplementation this$0, final Name it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(it, "it");
            return this$0.computeFunctions(it);
        }
        
        private static final Collection properties$lambda$6(final OptimizedImplementation this$0, final Name it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(it, "it");
            return this$0.computeProperties(it);
        }
        
        private static final TypeAliasDescriptor typeAliasByName$lambda$7(final OptimizedImplementation this$0, final Name it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(it, "it");
            return this$0.createTypeAlias(it);
        }
        
        private static final Set functionNames_delegate$lambda$8(final OptimizedImplementation this$0, final DeserializedMemberScope this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            return SetsKt___SetsKt.plus((Set<?>)this$0.functionProtosBytes.keySet(), (Iterable<?>)this$1.getNonDeclaredFunctionNames());
        }
        
        private static final Set variableNames_delegate$lambda$9(final OptimizedImplementation this$0, final DeserializedMemberScope this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            return SetsKt___SetsKt.plus((Set<?>)this$0.propertyProtosBytes.keySet(), (Iterable<?>)this$1.getNonDeclaredVariableNames());
        }
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OptimizedImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OptimizedImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;")) };
        }
    }
    
    @SourceDebugExtension({ "SMAP\nDeserializedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,512:1\n502#1:513\n508#1:517\n508#1:532\n508#1:546\n492#1:572\n493#1,5:575\n492#1:580\n493#1,5:583\n502#1:644\n502#1:648\n1628#2,3:514\n1611#2,9:518\n1863#2:527\n1864#2:530\n1620#2:531\n1611#2,9:533\n1863#2:542\n1864#2:544\n1620#2:545\n1611#2,9:547\n1863#2:556\n1864#2:558\n1620#2:559\n1368#2:560\n1454#2,5:561\n1368#2:566\n1454#2,5:567\n865#2,2:573\n865#2,2:581\n865#2,2:588\n865#2,2:590\n865#2,2:592\n1628#2,3:594\n1611#2,9:597\n1863#2:606\n1864#2:608\n1620#2:609\n1202#2,2:610\n1230#2,4:612\n1485#2:616\n1510#2,3:617\n1513#2,3:627\n1485#2:630\n1510#2,3:631\n1513#2,3:641\n1628#2,3:645\n1628#2,3:649\n1#3:528\n1#3:529\n1#3:543\n1#3:557\n1#3:607\n381#4,7:620\n381#4,7:634\n*S KotlinDebug\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation\n*L\n429#1:513\n432#1:517\n435#1:532\n438#1:546\n447#1:572\n447#1:575,5\n450#1:580\n450#1:583,5\n421#1:644\n425#1:648\n429#1:514,3\n432#1:518,9\n432#1:527\n432#1:530\n432#1:531\n435#1:533,9\n435#1:542\n435#1:544\n435#1:545\n438#1:547,9\n438#1:556\n438#1:558\n438#1:559\n441#1:560\n441#1:561,5\n444#1:566\n444#1:567,5\n447#1:573,2\n450#1:581,2\n473#1:588,2\n477#1:590,2\n492#1:592,2\n502#1:594,3\n508#1:597,9\n508#1:606\n508#1:608\n508#1:609\n412#1:610,2\n412#1:612,4\n415#1:616\n415#1:617,3\n415#1:627,3\n418#1:630\n418#1:631,3\n418#1:641,3\n421#1:645,3\n425#1:649,3\n432#1:529\n435#1:543\n438#1:557\n508#1:607\n415#1:620,7\n418#1:634,7\n*E\n" })
    private final class NoReorderImplementation implements Implementation
    {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
        @NotNull
        private final List<ProtoBuf.Function> functionList;
        @NotNull
        private final List<ProtoBuf.Property> propertyList;
        @NotNull
        private final List<ProtoBuf.TypeAlias> typeAliasList;
        @NotNull
        private final NotNullLazyValue declaredFunctions$delegate;
        @NotNull
        private final NotNullLazyValue declaredProperties$delegate;
        @NotNull
        private final NotNullLazyValue allTypeAliases$delegate;
        @NotNull
        private final NotNullLazyValue allFunctions$delegate;
        @NotNull
        private final NotNullLazyValue allProperties$delegate;
        @NotNull
        private final NotNullLazyValue typeAliasesByName$delegate;
        @NotNull
        private final NotNullLazyValue functionsByName$delegate;
        @NotNull
        private final NotNullLazyValue propertiesByName$delegate;
        @NotNull
        private final NotNullLazyValue functionNames$delegate;
        @NotNull
        private final NotNullLazyValue variableNames$delegate;
        
        public NoReorderImplementation(@NotNull final List<ProtoBuf.Function> functionList, @NotNull final List<ProtoBuf.Property> propertyList, final List<ProtoBuf.TypeAlias> typeAliasList) {
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            Intrinsics.checkNotNullParameter(propertyList, "propertyList");
            Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
            this.functionList = functionList;
            this.propertyList = propertyList;
            this.typeAliasList = (DeserializedMemberScope.this.getC().getComponents().getConfiguration().getTypeAliasesAllowed() ? typeAliasList : CollectionsKt__CollectionsKt.emptyList());
            this.declaredFunctions$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$0(this));
            this.declaredProperties$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$1(this));
            this.allTypeAliases$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$2(this));
            this.allFunctions$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$3(this));
            this.allProperties$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$4(this));
            this.typeAliasesByName$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$5(this));
            this.functionsByName$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$6(this));
            this.propertiesByName$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$7(this));
            this.functionNames$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$8(this, DeserializedMemberScope.this));
            this.variableNames$delegate = DeserializedMemberScope.this.getC().getStorageManager().createLazyValue((Function0<?>)new DeserializedMemberScope$NoReorderImplementation$$Lambda$9(this, DeserializedMemberScope.this));
        }
        
        private final List<SimpleFunctionDescriptor> getDeclaredFunctions() {
            return StorageKt.getValue((NotNullLazyValue<? extends List<SimpleFunctionDescriptor>>)this.declaredFunctions$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[0]);
        }
        
        private final List<PropertyDescriptor> getDeclaredProperties() {
            return StorageKt.getValue((NotNullLazyValue<? extends List<PropertyDescriptor>>)this.declaredProperties$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[1]);
        }
        
        private final List<TypeAliasDescriptor> getAllTypeAliases() {
            return StorageKt.getValue((NotNullLazyValue<? extends List<TypeAliasDescriptor>>)this.allTypeAliases$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[2]);
        }
        
        private final List<SimpleFunctionDescriptor> getAllFunctions() {
            return StorageKt.getValue((NotNullLazyValue<? extends List<SimpleFunctionDescriptor>>)this.allFunctions$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[3]);
        }
        
        private final List<PropertyDescriptor> getAllProperties() {
            return StorageKt.getValue((NotNullLazyValue<? extends List<PropertyDescriptor>>)this.allProperties$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[4]);
        }
        
        private final Map<Name, TypeAliasDescriptor> getTypeAliasesByName() {
            return StorageKt.getValue((NotNullLazyValue<? extends Map<Name, TypeAliasDescriptor>>)this.typeAliasesByName$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[5]);
        }
        
        private final Map<Name, Collection<SimpleFunctionDescriptor>> getFunctionsByName() {
            return StorageKt.getValue((NotNullLazyValue<? extends Map<Name, Collection<SimpleFunctionDescriptor>>>)this.functionsByName$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[6]);
        }
        
        private final Map<Name, Collection<PropertyDescriptor>> getPropertiesByName() {
            return StorageKt.getValue((NotNullLazyValue<? extends Map<Name, Collection<PropertyDescriptor>>>)this.propertiesByName$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[7]);
        }
        
        @NotNull
        @Override
        public Set<Name> getFunctionNames() {
            return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.functionNames$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[8]);
        }
        
        @NotNull
        @Override
        public Set<Name> getVariableNames() {
            return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.variableNames$delegate, (Object)this, (KProperty<?>)NoReorderImplementation.$$delegatedProperties[9]);
        }
        
        @NotNull
        @Override
        public Set<Name> getTypeAliasNames() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_1       
            //     2: aload_0         /* this */
            //     3: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.typeAliasList:Ljava/util/List;
            //     6: astore_2        /* $this$mapToNames$iv */
            //     7: iconst_0       
            //     8: istore_3        /* $i$f$mapToNames */
            //     9: aload_2         /* $this$mapToNames$iv */
            //    10: checkcast       Ljava/lang/Iterable;
            //    13: astore          4
            //    15: new             Ljava/util/LinkedHashSet;
            //    18: dup            
            //    19: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    22: checkcast       Ljava/util/Set;
            //    25: checkcast       Ljava/util/Collection;
            //    28: astore          5
            //    30: aload_1         /* this_$iv */
            //    31: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    34: astore          6
            //    36: iconst_0       
            //    37: istore          $i$f$mapTo
            //    39: aload           $this$mapTo$iv$iv
            //    41: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    46: astore          8
            //    48: aload           8
            //    50: invokeinterface java/util/Iterator.hasNext:()Z
            //    55: ifeq            127
            //    58: aload           8
            //    60: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    65: astore          item$iv$iv
            //    67: aload           destination$iv$iv
            //    69: aload           item$iv$iv
            //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //    74: astore          10
            //    76: astore          11
            //    78: iconst_0       
            //    79: istore          $i$a$-mapTo-DeserializedMemberScope$NoReorderImplementation$mapToNames$1$iv
            //    81: aload           6
            //    83: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //    86: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //    89: aload           it$iv
            //    91: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;
            //    94: astore          13
            //    96: astore          15
            //    98: iconst_0       
            //    99: istore          $i$a$-mapToNames-DeserializedMemberScope$NoReorderImplementation$typeAliasNames$1
            //   101: aload           it
            //   103: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getName:()I
            //   106: istore          16
            //   108: aload           15
            //   110: iload           16
            //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   115: aload           11
            //   117: swap           
            //   118: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   123: pop            
            //   124: goto            48
            //   127: aload           destination$iv$iv
            //   129: checkcast       Ljava/util/Set;
            //   132: nop            
            //   133: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
            //    StackMapTable: 00 02 FF 00 30 00 09 00 00 00 00 00 07 00 D4 07 00 1C 00 07 00 DA 00 00 F8 00 4E
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final List<SimpleFunctionDescriptor> computeFunctions() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_1       
            //     2: aload_0         /* this */
            //     3: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.functionList:Ljava/util/List;
            //     6: astore_2       
            //     7: aload_0         /* this */
            //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    11: astore_3       
            //    12: iconst_0       
            //    13: istore          $i$f$mapWithDeserializer
            //    15: aload_2         /* $this$mapWithDeserializer$iv */
            //    16: checkcast       Ljava/lang/Iterable;
            //    19: astore          5
            //    21: aload_1         /* this_$iv */
            //    22: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    25: astore          6
            //    27: iconst_0       
            //    28: istore          $i$f$mapNotNull
            //    30: aload           $this$mapNotNull$iv$iv
            //    32: astore          8
            //    34: new             Ljava/util/ArrayList;
            //    37: dup            
            //    38: invokespecial   java/util/ArrayList.<init>:()V
            //    41: checkcast       Ljava/util/Collection;
            //    44: astore          destination$iv$iv$iv
            //    46: iconst_0       
            //    47: istore          $i$f$mapNotNullTo
            //    49: aload           $this$mapNotNullTo$iv$iv$iv
            //    51: astore          $this$forEach$iv$iv$iv$iv
            //    53: iconst_0       
            //    54: istore          $i$f$forEach
            //    56: aload           $this$forEach$iv$iv$iv$iv
            //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    63: astore          13
            //    65: aload           13
            //    67: invokeinterface java/util/Iterator.hasNext:()Z
            //    72: ifeq            183
            //    75: aload           13
            //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    82: astore          element$iv$iv$iv$iv
            //    84: aload           element$iv$iv$iv$iv
            //    86: astore          element$iv$iv$iv
            //    88: iconst_0       
            //    89: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv$iv
            //    91: aload           element$iv$iv$iv
            //    93: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //    96: astore          it$iv
            //    98: iconst_0       
            //    99: istore          $i$a$-mapNotNull-DeserializedMemberScope$NoReorderImplementation$mapWithDeserializer$1$iv
            //   101: aload           6
            //   103: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   106: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
            //   109: aload           it$iv
            //   111: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
            //   114: astore          19
            //   116: astore          $this$computeFunctions_u24lambda_u2416
            //   118: iconst_0       
            //   119: istore          $i$a$-mapWithDeserializer-DeserializedMemberScope$NoReorderImplementation$computeFunctions$1
            //   121: aload           $this$computeFunctions_u24lambda_u2416
            //   123: aload           it
            //   125: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadFunction:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
            //   128: astore          22
            //   130: aload           22
            //   132: astore          p0
            //   134: iconst_0       
            //   135: istore          $i$a$-takeIf-DeserializedMemberScope$NoReorderImplementation$computeFunctions$1$1
            //   137: aload_3        
            //   138: aload           p0
            //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.isDeclaredFunctionAvailable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;)Z
            //   143: ifeq            151
            //   146: aload           22
            //   148: goto            152
            //   151: aconst_null    
            //   152: nop            
            //   153: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MemberDescriptor;
            //   156: dup            
            //   157: ifnull          178
            //   160: astore          it$iv$iv$iv
            //   162: iconst_0       
            //   163: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv$iv
            //   165: aload           destination$iv$iv$iv
            //   167: aload           it$iv$iv$iv
            //   169: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   174: pop            
            //   175: goto            179
            //   178: pop            
            //   179: nop            
            //   180: goto            65
            //   183: nop            
            //   184: aload           destination$iv$iv$iv
            //   186: checkcast       Ljava/util/List;
            //   189: nop            
            //   190: nop            
            //   191: areturn        
            //    Signature:
            //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
            //    StackMapTable: 00 06 FF 00 41 00 0E 00 00 00 07 00 1C 00 00 07 00 1C 00 00 07 00 D4 00 00 00 07 00 DA 00 00 FB 00 55 40 07 01 19 59 07 01 1B 00 FF 00 03 00 0A 00 00 00 00 00 00 00 00 00 07 00 D4 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final List<PropertyDescriptor> computeProperties() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_1       
            //     2: aload_0         /* this */
            //     3: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.propertyList:Ljava/util/List;
            //     6: astore_2        /* $this$mapWithDeserializer$iv */
            //     7: iconst_0       
            //     8: istore_3        /* $i$f$mapWithDeserializer */
            //     9: aload_2         /* $this$mapWithDeserializer$iv */
            //    10: checkcast       Ljava/lang/Iterable;
            //    13: astore          4
            //    15: aload_1         /* this_$iv */
            //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    19: astore          5
            //    21: iconst_0       
            //    22: istore          $i$f$mapNotNull
            //    24: aload           $this$mapNotNull$iv$iv
            //    26: astore          7
            //    28: new             Ljava/util/ArrayList;
            //    31: dup            
            //    32: invokespecial   java/util/ArrayList.<init>:()V
            //    35: checkcast       Ljava/util/Collection;
            //    38: astore          destination$iv$iv$iv
            //    40: iconst_0       
            //    41: istore          $i$f$mapNotNullTo
            //    43: aload           $this$mapNotNullTo$iv$iv$iv
            //    45: astore          $this$forEach$iv$iv$iv$iv
            //    47: iconst_0       
            //    48: istore          $i$f$forEach
            //    50: aload           $this$forEach$iv$iv$iv$iv
            //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    57: astore          12
            //    59: aload           12
            //    61: invokeinterface java/util/Iterator.hasNext:()Z
            //    66: ifeq            152
            //    69: aload           12
            //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    76: astore          element$iv$iv$iv$iv
            //    78: aload           element$iv$iv$iv$iv
            //    80: astore          element$iv$iv$iv
            //    82: iconst_0       
            //    83: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv$iv
            //    85: aload           element$iv$iv$iv
            //    87: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //    90: astore          it$iv
            //    92: iconst_0       
            //    93: istore          $i$a$-mapNotNull-DeserializedMemberScope$NoReorderImplementation$mapWithDeserializer$1$iv
            //    95: aload           5
            //    97: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   100: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
            //   103: aload           it$iv
            //   105: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //   108: astore          18
            //   110: astore          $this$computeProperties_u24lambda_u2417
            //   112: iconst_0       
            //   113: istore          $i$a$-mapWithDeserializer-DeserializedMemberScope$NoReorderImplementation$computeProperties$1
            //   115: aload           $this$computeProperties_u24lambda_u2417
            //   117: aload           it
            //   119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadProperty:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
            //   122: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MemberDescriptor;
            //   125: dup            
            //   126: ifnull          147
            //   129: astore          it$iv$iv$iv
            //   131: iconst_0       
            //   132: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv$iv
            //   134: aload           destination$iv$iv$iv
            //   136: aload           it$iv$iv$iv
            //   138: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   143: pop            
            //   144: goto            148
            //   147: pop            
            //   148: nop            
            //   149: goto            59
            //   152: nop            
            //   153: aload           destination$iv$iv$iv
            //   155: checkcast       Ljava/util/List;
            //   158: nop            
            //   159: nop            
            //   160: areturn        
            //    Signature:
            //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
            //    StackMapTable: 00 04 FF 00 3B 00 0D 00 00 00 00 00 07 00 1C 00 00 07 00 D4 00 00 00 07 00 DA 00 00 F7 00 57 07 01 1B 00 FF 00 03 00 09 00 00 00 00 00 00 00 00 07 00 D4 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final List<TypeAliasDescriptor> computeTypeAliases() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_1       
            //     2: aload_0         /* this */
            //     3: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.typeAliasList:Ljava/util/List;
            //     6: astore_2        /* $this$mapWithDeserializer$iv */
            //     7: iconst_0       
            //     8: istore_3        /* $i$f$mapWithDeserializer */
            //     9: aload_2         /* $this$mapWithDeserializer$iv */
            //    10: checkcast       Ljava/lang/Iterable;
            //    13: astore          4
            //    15: aload_1         /* this_$iv */
            //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    19: astore          5
            //    21: iconst_0       
            //    22: istore          $i$f$mapNotNull
            //    24: aload           $this$mapNotNull$iv$iv
            //    26: astore          7
            //    28: new             Ljava/util/ArrayList;
            //    31: dup            
            //    32: invokespecial   java/util/ArrayList.<init>:()V
            //    35: checkcast       Ljava/util/Collection;
            //    38: astore          destination$iv$iv$iv
            //    40: iconst_0       
            //    41: istore          $i$f$mapNotNullTo
            //    43: aload           $this$mapNotNullTo$iv$iv$iv
            //    45: astore          $this$forEach$iv$iv$iv$iv
            //    47: iconst_0       
            //    48: istore          $i$f$forEach
            //    50: aload           $this$forEach$iv$iv$iv$iv
            //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    57: astore          12
            //    59: aload           12
            //    61: invokeinterface java/util/Iterator.hasNext:()Z
            //    66: ifeq            152
            //    69: aload           12
            //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    76: astore          element$iv$iv$iv$iv
            //    78: aload           element$iv$iv$iv$iv
            //    80: astore          element$iv$iv$iv
            //    82: iconst_0       
            //    83: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv$iv
            //    85: aload           element$iv$iv$iv
            //    87: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //    90: astore          it$iv
            //    92: iconst_0       
            //    93: istore          $i$a$-mapNotNull-DeserializedMemberScope$NoReorderImplementation$mapWithDeserializer$1$iv
            //    95: aload           5
            //    97: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   100: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
            //   103: aload           it$iv
            //   105: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;
            //   108: astore          18
            //   110: astore          $this$computeTypeAliases_u24lambda_u2418
            //   112: iconst_0       
            //   113: istore          $i$a$-mapWithDeserializer-DeserializedMemberScope$NoReorderImplementation$computeTypeAliases$1
            //   115: aload           $this$computeTypeAliases_u24lambda_u2418
            //   117: aload           it
            //   119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadTypeAlias:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
            //   122: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MemberDescriptor;
            //   125: dup            
            //   126: ifnull          147
            //   129: astore          it$iv$iv$iv
            //   131: iconst_0       
            //   132: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv$iv
            //   134: aload           destination$iv$iv$iv
            //   136: aload           it$iv$iv$iv
            //   138: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   143: pop            
            //   144: goto            148
            //   147: pop            
            //   148: nop            
            //   149: goto            59
            //   152: nop            
            //   153: aload           destination$iv$iv$iv
            //   155: checkcast       Ljava/util/List;
            //   158: nop            
            //   159: nop            
            //   160: areturn        
            //    Signature:
            //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;>;
            //    StackMapTable: 00 04 FF 00 3B 00 0D 00 00 00 00 00 07 00 1C 00 00 07 00 D4 00 00 00 07 00 DA 00 00 F7 00 57 07 01 1B 00 FF 00 03 00 09 00 00 00 00 00 00 00 00 07 00 D4 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final List<SimpleFunctionDescriptor> computeAllNonDeclaredFunctions() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getNonDeclaredFunctionNames:()Ljava/util/Set;
            //     7: checkcast       Ljava/lang/Iterable;
            //    10: astore_1        /* $this$flatMap$iv */
            //    11: iconst_0       
            //    12: istore_2        /* $i$f$flatMap */
            //    13: aload_1         /* $this$flatMap$iv */
            //    14: astore_3       
            //    15: new             Ljava/util/ArrayList;
            //    18: dup            
            //    19: invokespecial   java/util/ArrayList.<init>:()V
            //    22: checkcast       Ljava/util/Collection;
            //    25: astore          destination$iv$iv
            //    27: iconst_0       
            //    28: istore          $i$f$flatMapTo
            //    30: aload_3         /* $this$flatMapTo$iv$iv */
            //    31: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    36: astore          6
            //    38: aload           6
            //    40: invokeinterface java/util/Iterator.hasNext:()Z
            //    45: ifeq            89
            //    48: aload           6
            //    50: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    55: astore          element$iv$iv
            //    57: aload           element$iv$iv
            //    59: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    62: astore          it
            //    64: iconst_0       
            //    65: istore          $i$a$-flatMap-DeserializedMemberScope$NoReorderImplementation$computeAllNonDeclaredFunctions$1
            //    67: aload_0         /* this */
            //    68: aload           it
            //    70: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.computeNonDeclaredFunctionsForName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/List;
            //    73: checkcast       Ljava/lang/Iterable;
            //    76: astore          list$iv$iv
            //    78: aload           destination$iv$iv
            //    80: aload           list$iv$iv
            //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //    85: pop            
            //    86: goto            38
            //    89: aload           destination$iv$iv
            //    91: checkcast       Ljava/util/List;
            //    94: nop            
            //    95: areturn        
            //    Signature:
            //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
            //    StackMapTable: 00 02 FF 00 26 00 07 07 00 02 00 00 00 07 00 D4 00 07 00 DA 00 00 FF 00 32 00 05 00 00 00 00 07 00 D4 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final List<PropertyDescriptor> computeAllNonDeclaredProperties() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getNonDeclaredVariableNames:()Ljava/util/Set;
            //     7: checkcast       Ljava/lang/Iterable;
            //    10: astore_1        /* $this$flatMap$iv */
            //    11: iconst_0       
            //    12: istore_2        /* $i$f$flatMap */
            //    13: aload_1         /* $this$flatMap$iv */
            //    14: astore_3       
            //    15: new             Ljava/util/ArrayList;
            //    18: dup            
            //    19: invokespecial   java/util/ArrayList.<init>:()V
            //    22: checkcast       Ljava/util/Collection;
            //    25: astore          destination$iv$iv
            //    27: iconst_0       
            //    28: istore          $i$f$flatMapTo
            //    30: aload_3         /* $this$flatMapTo$iv$iv */
            //    31: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    36: astore          6
            //    38: aload           6
            //    40: invokeinterface java/util/Iterator.hasNext:()Z
            //    45: ifeq            89
            //    48: aload           6
            //    50: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    55: astore          element$iv$iv
            //    57: aload           element$iv$iv
            //    59: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    62: astore          it
            //    64: iconst_0       
            //    65: istore          $i$a$-flatMap-DeserializedMemberScope$NoReorderImplementation$computeAllNonDeclaredProperties$1
            //    67: aload_0         /* this */
            //    68: aload           it
            //    70: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.computeNonDeclaredPropertiesForName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/List;
            //    73: checkcast       Ljava/lang/Iterable;
            //    76: astore          list$iv$iv
            //    78: aload           destination$iv$iv
            //    80: aload           list$iv$iv
            //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //    85: pop            
            //    86: goto            38
            //    89: aload           destination$iv$iv
            //    91: checkcast       Ljava/util/List;
            //    94: nop            
            //    95: areturn        
            //    Signature:
            //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
            //    StackMapTable: 00 02 FF 00 26 00 07 07 00 02 00 00 00 07 00 D4 00 07 00 DA 00 00 FF 00 32 00 05 00 00 00 00 07 00 D4 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final List<SimpleFunctionDescriptor> computeNonDeclaredFunctionsForName(final Name name) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_2       
            //     2: aload_0         /* this */
            //     3: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.getDeclaredFunctions:()Ljava/util/List;
            //     6: astore_3       
            //     7: aload_0         /* this */
            //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    11: astore          4
            //    13: iconst_0       
            //    14: istore          $i$f$computeNonDeclaredDescriptors
            //    16: aload_3         /* declaredDescriptors$iv */
            //    17: checkcast       Ljava/lang/Iterable;
            //    20: astore          6
            //    22: new             Ljava/util/ArrayList;
            //    25: dup            
            //    26: invokespecial   java/util/ArrayList.<init>:()V
            //    29: checkcast       Ljava/util/List;
            //    32: checkcast       Ljava/util/Collection;
            //    35: astore          7
            //    37: nop            
            //    38: iconst_0       
            //    39: istore          $i$f$filterTo
            //    41: aload           $this$filterTo$iv$iv
            //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    48: astore          9
            //    50: aload           9
            //    52: invokeinterface java/util/Iterator.hasNext:()Z
            //    57: ifeq            109
            //    60: aload           9
            //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    67: astore          element$iv$iv
            //    69: aload           element$iv$iv
            //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    74: astore          it$iv
            //    76: iconst_0       
            //    77: istore          $i$a$-filterTo-DeserializedMemberScope$NoReorderImplementation$computeNonDeclaredDescriptors$declaredDescriptorsWithSameName$1$iv
            //    79: aload           it$iv
            //    81: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Named;
            //    84: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Named.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    89: aload_1         /* name */
            //    90: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    93: ifeq            50
            //    96: aload           destination$iv$iv
            //    98: aload           element$iv$iv
            //   100: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   105: pop            
            //   106: goto            50
            //   109: aload           destination$iv$iv
            //   111: checkcast       Ljava/util/List;
            //   114: astore          declaredDescriptorsWithSameName$iv
            //   116: aload           declaredDescriptorsWithSameName$iv
            //   118: invokeinterface java/util/List.size:()I
            //   123: istore          nonDeclaredPropertiesStartIndex$iv
            //   125: aload_1         /* name */
            //   126: aload           declaredDescriptorsWithSameName$iv
            //   128: astore          14
            //   130: astore          p0
            //   132: iconst_0       
            //   133: istore          $i$a$-computeNonDeclaredDescriptors-DeserializedMemberScope$NoReorderImplementation$computeNonDeclaredFunctionsForName$1
            //   135: aload           4
            //   137: aload           p0
            //   139: aload           p1
            //   141: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.computeNonDeclaredFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/List;)V
            //   144: nop            
            //   145: aload           declaredDescriptorsWithSameName$iv
            //   147: iload           nonDeclaredPropertiesStartIndex$iv
            //   149: aload           declaredDescriptorsWithSameName$iv
            //   151: invokeinterface java/util/List.size:()I
            //   156: invokeinterface java/util/List.subList:(II)Ljava/util/List;
            //   161: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
            //    StackMapTable: 00 02 FF 00 32 00 0A 00 07 01 46 00 00 07 00 1C 00 00 07 00 D4 00 07 00 DA 00 00 F9 00 3A
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final List<PropertyDescriptor> computeNonDeclaredPropertiesForName(final Name name) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_2       
            //     2: aload_0         /* this */
            //     3: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.getDeclaredProperties:()Ljava/util/List;
            //     6: astore_3       
            //     7: aload_0         /* this */
            //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    11: astore          4
            //    13: iconst_0       
            //    14: istore          $i$f$computeNonDeclaredDescriptors
            //    16: aload_3         /* declaredDescriptors$iv */
            //    17: checkcast       Ljava/lang/Iterable;
            //    20: astore          6
            //    22: new             Ljava/util/ArrayList;
            //    25: dup            
            //    26: invokespecial   java/util/ArrayList.<init>:()V
            //    29: checkcast       Ljava/util/List;
            //    32: checkcast       Ljava/util/Collection;
            //    35: astore          7
            //    37: nop            
            //    38: iconst_0       
            //    39: istore          $i$f$filterTo
            //    41: aload           $this$filterTo$iv$iv
            //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    48: astore          9
            //    50: aload           9
            //    52: invokeinterface java/util/Iterator.hasNext:()Z
            //    57: ifeq            109
            //    60: aload           9
            //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    67: astore          element$iv$iv
            //    69: aload           element$iv$iv
            //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    74: astore          it$iv
            //    76: iconst_0       
            //    77: istore          $i$a$-filterTo-DeserializedMemberScope$NoReorderImplementation$computeNonDeclaredDescriptors$declaredDescriptorsWithSameName$1$iv
            //    79: aload           it$iv
            //    81: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Named;
            //    84: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Named.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    89: aload_1         /* name */
            //    90: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    93: ifeq            50
            //    96: aload           destination$iv$iv
            //    98: aload           element$iv$iv
            //   100: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   105: pop            
            //   106: goto            50
            //   109: aload           destination$iv$iv
            //   111: checkcast       Ljava/util/List;
            //   114: astore          declaredDescriptorsWithSameName$iv
            //   116: aload           declaredDescriptorsWithSameName$iv
            //   118: invokeinterface java/util/List.size:()I
            //   123: istore          nonDeclaredPropertiesStartIndex$iv
            //   125: aload_1         /* name */
            //   126: aload           declaredDescriptorsWithSameName$iv
            //   128: astore          14
            //   130: astore          p0
            //   132: iconst_0       
            //   133: istore          $i$a$-computeNonDeclaredDescriptors-DeserializedMemberScope$NoReorderImplementation$computeNonDeclaredPropertiesForName$1
            //   135: aload           4
            //   137: aload           p0
            //   139: aload           p1
            //   141: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.computeNonDeclaredProperties:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/List;)V
            //   144: nop            
            //   145: aload           declaredDescriptorsWithSameName$iv
            //   147: iload           nonDeclaredPropertiesStartIndex$iv
            //   149: aload           declaredDescriptorsWithSameName$iv
            //   151: invokeinterface java/util/List.size:()I
            //   156: invokeinterface java/util/List.subList:(II)Ljava/util/List;
            //   161: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
            //    StackMapTable: 00 02 FF 00 32 00 0A 00 07 01 46 00 00 07 00 1C 00 00 07 00 D4 00 07 00 DA 00 00 F9 00 3A
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        @Override
        public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            if (!this.getFunctionNames().contains(name)) {
                return (Collection)CollectionsKt__CollectionsKt.emptyList();
            }
            Collection collection;
            if ((collection = this.getFunctionsByName().get(name)) == null) {
                collection = CollectionsKt__CollectionsKt.emptyList();
            }
            return collection;
        }
        
        @Nullable
        @Override
        public TypeAliasDescriptor getTypeAliasByName(@NotNull final Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.getTypeAliasesByName().get(name);
        }
        
        @NotNull
        @Override
        public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            if (!this.getVariableNames().contains(name)) {
                return (Collection)CollectionsKt__CollectionsKt.emptyList();
            }
            Collection collection;
            if ((collection = this.getPropertiesByName().get(name)) == null) {
                collection = CollectionsKt__CollectionsKt.emptyList();
            }
            return collection;
        }
        
        @Override
        public void addFunctionsAndPropertiesTo(@NotNull final Collection<DeclarationDescriptor> result, @NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            Intrinsics.checkNotNullParameter(location, "location");
            if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK())) {
                final Iterable $this$filterTo$iv = this.getAllProperties();
                final int $i$f$filterTo = 0;
                for (final Object element$iv : $this$filterTo$iv) {
                    final PropertyDescriptor it = (PropertyDescriptor)element$iv;
                    final int n = 0;
                    final Name name = it.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (nameFilter.invoke(name)) {
                        result.add((DeclarationDescriptor)element$iv);
                    }
                }
            }
            if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK())) {
                final Iterable $this$filterTo$iv = this.getAllFunctions();
                final int $i$f$filterTo = 0;
                for (final Object element$iv : $this$filterTo$iv) {
                    final SimpleFunctionDescriptor it2 = (SimpleFunctionDescriptor)element$iv;
                    final int n2 = 0;
                    final Name name2 = it2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (nameFilter.invoke(name2)) {
                        result.add((DeclarationDescriptor)element$iv);
                    }
                }
            }
        }
        
        private static final List declaredFunctions_delegate$lambda$0(final NoReorderImplementation this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.computeFunctions();
        }
        
        private static final List declaredProperties_delegate$lambda$1(final NoReorderImplementation this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.computeProperties();
        }
        
        private static final List allTypeAliases_delegate$lambda$2(final NoReorderImplementation this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.computeTypeAliases();
        }
        
        private static final List allFunctions_delegate$lambda$3(final NoReorderImplementation this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getDeclaredFunctions(), (Iterable<?>)this$0.computeAllNonDeclaredFunctions());
        }
        
        private static final List allProperties_delegate$lambda$4(final NoReorderImplementation this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getDeclaredProperties(), (Iterable<?>)this$0.computeAllNonDeclaredProperties());
        }
        
        private static final Map typeAliasesByName_delegate$lambda$6(final NoReorderImplementation this$0) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_0         /* this$0 */
            //     8: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.getAllTypeAliases:()Ljava/util/List;
            //    11: checkcast       Ljava/lang/Iterable;
            //    14: astore_1        /* $this$associateBy$iv */
            //    15: iconst_0       
            //    16: istore_2        /* $i$f$associateBy */
            //    17: aload_1         /* $this$associateBy$iv */
            //    18: bipush          10
            //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    23: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
            //    26: bipush          16
            //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
            //    31: istore_3        /* capacity$iv */
            //    32: aload_1         /* $this$associateBy$iv */
            //    33: astore          4
            //    35: new             Ljava/util/LinkedHashMap;
            //    38: dup            
            //    39: iload_3         /* capacity$iv */
            //    40: invokespecial   java/util/LinkedHashMap.<init>:(I)V
            //    43: checkcast       Ljava/util/Map;
            //    46: astore          destination$iv$iv
            //    48: iconst_0       
            //    49: istore          $i$f$associateByTo
            //    51: aload           $this$associateByTo$iv$iv
            //    53: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    58: astore          7
            //    60: aload           7
            //    62: invokeinterface java/util/Iterator.hasNext:()Z
            //    67: ifeq            121
            //    70: aload           7
            //    72: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    77: astore          element$iv$iv
            //    79: aload           destination$iv$iv
            //    81: aload           element$iv$iv
            //    83: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
            //    86: astore          9
            //    88: astore          11
            //    90: iconst_0       
            //    91: istore          $i$a$-associateBy-DeserializedMemberScope$NoReorderImplementation$typeAliasesByName$2$1
            //    93: aload           it
            //    95: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   100: dup            
            //   101: ldc_w           "getName(...)"
            //   104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   107: aload           11
            //   109: swap           
            //   110: aload           element$iv$iv
            //   112: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   117: pop            
            //   118: goto            60
            //   121: aload           destination$iv$iv
            //   123: nop            
            //   124: areturn        
            //    StackMapTable: 00 02 FF 00 3C 00 08 00 00 00 00 00 07 00 C2 00 07 00 DA 00 00 F9 00 3C
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Map functionsByName_delegate$lambda$8(final NoReorderImplementation this$0) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_0         /* this$0 */
            //     8: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.getAllFunctions:()Ljava/util/List;
            //    11: checkcast       Ljava/lang/Iterable;
            //    14: astore_1        /* $this$groupBy$iv */
            //    15: iconst_0       
            //    16: istore_2        /* $i$f$groupBy */
            //    17: aload_1         /* $this$groupBy$iv */
            //    18: astore_3       
            //    19: new             Ljava/util/LinkedHashMap;
            //    22: dup            
            //    23: invokespecial   java/util/LinkedHashMap.<init>:()V
            //    26: checkcast       Ljava/util/Map;
            //    29: astore          destination$iv$iv
            //    31: iconst_0       
            //    32: istore          $i$f$groupByTo
            //    34: aload_3         /* $this$groupByTo$iv$iv */
            //    35: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    40: astore          6
            //    42: aload           6
            //    44: invokeinterface java/util/Iterator.hasNext:()Z
            //    49: ifeq            163
            //    52: aload           6
            //    54: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    59: astore          element$iv$iv
            //    61: aload           element$iv$iv
            //    63: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
            //    66: astore          it
            //    68: iconst_0       
            //    69: istore          $i$a$-groupBy-DeserializedMemberScope$NoReorderImplementation$functionsByName$2$1
            //    71: aload           it
            //    73: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    78: dup            
            //    79: ldc_w           "getName(...)"
            //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    85: astore          key$iv$iv
            //    87: aload           destination$iv$iv
            //    89: astore          $this$getOrPut$iv$iv$iv
            //    91: iconst_0       
            //    92: istore          $i$f$getOrPut
            //    94: aload           $this$getOrPut$iv$iv$iv
            //    96: aload           key$iv$iv
            //    98: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //   103: astore          value$iv$iv$iv
            //   105: aload           value$iv$iv$iv
            //   107: ifnonnull       142
            //   110: iconst_0       
            //   111: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
            //   113: new             Ljava/util/ArrayList;
            //   116: dup            
            //   117: invokespecial   java/util/ArrayList.<init>:()V
            //   120: checkcast       Ljava/util/List;
            //   123: astore          answer$iv$iv$iv
            //   125: aload           $this$getOrPut$iv$iv$iv
            //   127: aload           key$iv$iv
            //   129: aload           answer$iv$iv$iv
            //   131: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   136: pop            
            //   137: aload           answer$iv$iv$iv
            //   139: goto            144
            //   142: aload           value$iv$iv$iv
            //   144: nop            
            //   145: checkcast       Ljava/util/List;
            //   148: astore          list$iv$iv
            //   150: aload           list$iv$iv
            //   152: aload           element$iv$iv
            //   154: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
            //   159: pop            
            //   160: goto            42
            //   163: aload           destination$iv$iv
            //   165: nop            
            //   166: areturn        
            //    StackMapTable: 00 04 FF 00 2A 00 07 00 00 00 00 07 00 C2 00 07 00 DA 00 00 FF 00 63 00 0E 00 00 00 00 07 00 C2 00 07 00 DA 07 00 04 00 00 00 00 00 07 00 04 00 00 FF 00 01 00 08 00 00 00 00 07 00 C2 00 07 00 DA 07 00 04 00 01 07 00 04 F8 00 12
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Map propertiesByName_delegate$lambda$10(final NoReorderImplementation this$0) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_0         /* this$0 */
            //     8: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.getAllProperties:()Ljava/util/List;
            //    11: checkcast       Ljava/lang/Iterable;
            //    14: astore_1        /* $this$groupBy$iv */
            //    15: iconst_0       
            //    16: istore_2        /* $i$f$groupBy */
            //    17: aload_1         /* $this$groupBy$iv */
            //    18: astore_3       
            //    19: new             Ljava/util/LinkedHashMap;
            //    22: dup            
            //    23: invokespecial   java/util/LinkedHashMap.<init>:()V
            //    26: checkcast       Ljava/util/Map;
            //    29: astore          destination$iv$iv
            //    31: iconst_0       
            //    32: istore          $i$f$groupByTo
            //    34: aload_3         /* $this$groupByTo$iv$iv */
            //    35: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    40: astore          6
            //    42: aload           6
            //    44: invokeinterface java/util/Iterator.hasNext:()Z
            //    49: ifeq            163
            //    52: aload           6
            //    54: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    59: astore          element$iv$iv
            //    61: aload           element$iv$iv
            //    63: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
            //    66: astore          it
            //    68: iconst_0       
            //    69: istore          $i$a$-groupBy-DeserializedMemberScope$NoReorderImplementation$propertiesByName$2$1
            //    71: aload           it
            //    73: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    78: dup            
            //    79: ldc_w           "getName(...)"
            //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    85: astore          key$iv$iv
            //    87: aload           destination$iv$iv
            //    89: astore          $this$getOrPut$iv$iv$iv
            //    91: iconst_0       
            //    92: istore          $i$f$getOrPut
            //    94: aload           $this$getOrPut$iv$iv$iv
            //    96: aload           key$iv$iv
            //    98: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //   103: astore          value$iv$iv$iv
            //   105: aload           value$iv$iv$iv
            //   107: ifnonnull       142
            //   110: iconst_0       
            //   111: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
            //   113: new             Ljava/util/ArrayList;
            //   116: dup            
            //   117: invokespecial   java/util/ArrayList.<init>:()V
            //   120: checkcast       Ljava/util/List;
            //   123: astore          answer$iv$iv$iv
            //   125: aload           $this$getOrPut$iv$iv$iv
            //   127: aload           key$iv$iv
            //   129: aload           answer$iv$iv$iv
            //   131: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   136: pop            
            //   137: aload           answer$iv$iv$iv
            //   139: goto            144
            //   142: aload           value$iv$iv$iv
            //   144: nop            
            //   145: checkcast       Ljava/util/List;
            //   148: astore          list$iv$iv
            //   150: aload           list$iv$iv
            //   152: aload           element$iv$iv
            //   154: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
            //   159: pop            
            //   160: goto            42
            //   163: aload           destination$iv$iv
            //   165: nop            
            //   166: areturn        
            //    StackMapTable: 00 04 FF 00 2A 00 07 00 00 00 00 07 00 C2 00 07 00 DA 00 00 FF 00 63 00 0E 00 00 00 00 07 00 C2 00 07 00 DA 07 00 04 00 00 00 00 00 07 00 04 00 00 FF 00 01 00 08 00 00 00 00 07 00 C2 00 07 00 DA 07 00 04 00 01 07 00 04 F8 00 12
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Set functionNames_delegate$lambda$12(final NoReorderImplementation this$0, final DeserializedMemberScope this$1) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_1         /* this$1 */
            //     8: ldc_w           "this$1"
            //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    14: aload_0         /* this$0 */
            //    15: astore_2       
            //    16: aload_0         /* this$0 */
            //    17: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.functionList:Ljava/util/List;
            //    20: astore_3        /* $this$mapToNames$iv */
            //    21: iconst_0       
            //    22: istore          $i$f$mapToNames
            //    24: aload_3         /* $this$mapToNames$iv */
            //    25: checkcast       Ljava/lang/Iterable;
            //    28: astore          5
            //    30: new             Ljava/util/LinkedHashSet;
            //    33: dup            
            //    34: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    37: checkcast       Ljava/util/Set;
            //    40: checkcast       Ljava/util/Collection;
            //    43: astore          6
            //    45: aload_2         /* this_$iv */
            //    46: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    49: astore          7
            //    51: iconst_0       
            //    52: istore          $i$f$mapTo
            //    54: aload           $this$mapTo$iv$iv
            //    56: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    61: astore          9
            //    63: aload           9
            //    65: invokeinterface java/util/Iterator.hasNext:()Z
            //    70: ifeq            142
            //    73: aload           9
            //    75: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    80: astore          item$iv$iv
            //    82: aload           destination$iv$iv
            //    84: aload           item$iv$iv
            //    86: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //    89: astore          11
            //    91: astore          12
            //    93: iconst_0       
            //    94: istore          $i$a$-mapTo-DeserializedMemberScope$NoReorderImplementation$mapToNames$1$iv
            //    96: aload           7
            //    98: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   101: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   104: aload           it$iv
            //   106: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
            //   109: astore          14
            //   111: astore          16
            //   113: iconst_0       
            //   114: istore          $i$a$-mapToNames-DeserializedMemberScope$NoReorderImplementation$functionNames$2$1
            //   116: aload           it
            //   118: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
            //   121: istore          17
            //   123: aload           16
            //   125: iload           17
            //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   130: aload           12
            //   132: swap           
            //   133: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   138: pop            
            //   139: goto            63
            //   142: aload           destination$iv$iv
            //   144: checkcast       Ljava/util/Set;
            //   147: nop            
            //   148: aload_1         /* this$1 */
            //   149: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getNonDeclaredFunctionNames:()Ljava/util/Set;
            //   152: checkcast       Ljava/lang/Iterable;
            //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
            //   158: areturn        
            //    StackMapTable: 00 02 FF 00 3F 00 0A 00 07 00 1C 00 00 00 00 07 00 D4 07 00 1C 00 07 00 DA 00 00 F8 00 4E
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Set variableNames_delegate$lambda$14(final NoReorderImplementation this$0, final DeserializedMemberScope this$1) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_1         /* this$1 */
            //     8: ldc_w           "this$1"
            //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    14: aload_0         /* this$0 */
            //    15: astore_2       
            //    16: aload_0         /* this$0 */
            //    17: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.propertyList:Ljava/util/List;
            //    20: astore_3        /* $this$mapToNames$iv */
            //    21: iconst_0       
            //    22: istore          $i$f$mapToNames
            //    24: aload_3         /* $this$mapToNames$iv */
            //    25: checkcast       Ljava/lang/Iterable;
            //    28: astore          5
            //    30: new             Ljava/util/LinkedHashSet;
            //    33: dup            
            //    34: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    37: checkcast       Ljava/util/Set;
            //    40: checkcast       Ljava/util/Collection;
            //    43: astore          6
            //    45: aload_2         /* this_$iv */
            //    46: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;
            //    49: astore          7
            //    51: iconst_0       
            //    52: istore          $i$f$mapTo
            //    54: aload           $this$mapTo$iv$iv
            //    56: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    61: astore          9
            //    63: aload           9
            //    65: invokeinterface java/util/Iterator.hasNext:()Z
            //    70: ifeq            142
            //    73: aload           9
            //    75: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    80: astore          item$iv$iv
            //    82: aload           destination$iv$iv
            //    84: aload           item$iv$iv
            //    86: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            //    89: astore          11
            //    91: astore          12
            //    93: iconst_0       
            //    94: istore          $i$a$-mapTo-DeserializedMemberScope$NoReorderImplementation$mapToNames$1$iv
            //    96: aload           7
            //    98: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   101: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   104: aload           it$iv
            //   106: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //   109: astore          14
            //   111: astore          16
            //   113: iconst_0       
            //   114: istore          $i$a$-mapToNames-DeserializedMemberScope$NoReorderImplementation$variableNames$2$1
            //   116: aload           it
            //   118: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getName:()I
            //   121: istore          17
            //   123: aload           16
            //   125: iload           17
            //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   130: aload           12
            //   132: swap           
            //   133: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   138: pop            
            //   139: goto            63
            //   142: aload           destination$iv$iv
            //   144: checkcast       Ljava/util/Set;
            //   147: nop            
            //   148: aload_1         /* this$1 */
            //   149: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getNonDeclaredVariableNames:()Ljava/util/Set;
            //   152: checkcast       Ljava/lang/Iterable;
            //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
            //   158: areturn        
            //    StackMapTable: 00 02 FF 00 3F 00 0A 00 07 00 1C 00 00 00 00 07 00 D4 07 00 1C 00 07 00 DA 00 00 F8 00 4E
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "allProperties", "getAllProperties()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NoReorderImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;")) };
        }
    }
    
    private interface Implementation
    {
        @NotNull
        Set<Name> getFunctionNames();
        
        @NotNull
        Set<Name> getVariableNames();
        
        @NotNull
        Set<Name> getTypeAliasNames();
        
        @NotNull
        Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name p0, @NotNull final LookupLocation p1);
        
        @NotNull
        Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name p0, @NotNull final LookupLocation p1);
        
        @Nullable
        TypeAliasDescriptor getTypeAliasByName(@NotNull final Name p0);
        
        void addFunctionsAndPropertiesTo(@NotNull final Collection<DeclarationDescriptor> p0, @NotNull final DescriptorKindFilter p1, @NotNull final Function1<? super Name, Boolean> p2, @NotNull final LookupLocation p3);
    }
}
