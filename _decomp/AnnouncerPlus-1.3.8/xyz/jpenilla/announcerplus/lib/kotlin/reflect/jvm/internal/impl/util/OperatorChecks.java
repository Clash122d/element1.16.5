// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitClassReceiver;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nmodifierChecks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/OperatorChecks\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 modifierChecks.kt\norg/jetbrains/kotlin/util/AbstractModifierChecks\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n1#2:265\n171#3:266\n171#3:270\n171#3:271\n1755#4,3:267\n*S KotlinDebug\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/OperatorChecks\n*L\n189#1:266\n203#1:270\n220#1:271\n203#1:267,3\n*E\n" })
public final class OperatorChecks extends AbstractModifierChecks
{
    @NotNull
    public static final OperatorChecks INSTANCE;
    @NotNull
    private static final List<Checks> checks;
    
    private OperatorChecks() {
    }
    
    @NotNull
    @Override
    public List<Checks> getChecks$descriptors() {
        return OperatorChecks.checks;
    }
    
    private final boolean incDecCheckForExpectClass(final FunctionDescriptor $this$incDecCheckForExpectClass, final ReceiverParameterDescriptor receiver) {
        final ReceiverValue value = receiver.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        final ReceiverValue receiverValue = value;
        if (!(receiverValue instanceof ImplicitClassReceiver)) {
            return false;
        }
        final ClassDescriptor classDescriptor = ((ImplicitClassReceiver)receiverValue).getClassDescriptor();
        if (!classDescriptor.isExpect()) {
            return false;
        }
        final ClassId classId = DescriptorUtilsKt.getClassId(classDescriptor);
        if (classId == null) {
            return false;
        }
        final ClassId potentialActualAliasId = classId;
        final ClassifierDescriptor classifierAcrossModuleDependencies = FindClassInModuleKt.findClassifierAcrossModuleDependencies(DescriptorUtilsKt.getModule(classDescriptor), potentialActualAliasId);
        final TypeAliasDescriptor typeAliasDescriptor = (classifierAcrossModuleDependencies instanceof TypeAliasDescriptor) ? ((TypeAliasDescriptor)classifierAcrossModuleDependencies) : null;
        if (typeAliasDescriptor == null) {
            return false;
        }
        final TypeAliasDescriptor actualReceiverTypeAlias = typeAliasDescriptor;
        final KotlinType returnType2 = $this$incDecCheckForExpectClass.getReturnType();
        if (returnType2 != null) {
            final KotlinType returnType = returnType2;
            final int n = 0;
            return TypeUtilsKt.isSubtypeOf(returnType, actualReceiverTypeAlias.getExpandedType());
        }
        return false;
    }
    
    private static final String checks$lambda$2(final FunctionDescriptor $this$Checks) {
        Intrinsics.checkNotNullParameter($this$Checks, "$this$Checks");
        final List<ValueParameterDescriptor> valueParameters = $this$Checks.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        final ValueParameterDescriptor valueParameterDescriptor = CollectionsKt___CollectionsKt.lastOrNull((List<? extends ValueParameterDescriptor>)valueParameters);
        boolean b;
        if (valueParameterDescriptor != null) {
            final ValueParameterDescriptor it = valueParameterDescriptor;
            final int n = 0;
            b = (!DescriptorUtilsKt.declaresOrInheritsDefaultValue(it) && it.getVarargElementType() == null);
        }
        else {
            b = false;
        }
        final boolean lastIsOk = b;
        final AbstractModifierChecks this_$iv = OperatorChecks.INSTANCE;
        final int $i$f$ensure = 0;
        String s;
        if (!lastIsOk) {
            final int n2 = 0;
            s = "last parameter should not have a default value or be a vararg";
        }
        else {
            s = null;
        }
        return s;
    }
    
    private static final boolean checks$lambda$6$isAny(final DeclarationDescriptor $this$checks_u24lambda_u246_u24isAny) {
        return $this$checks_u24lambda_u246_u24isAny instanceof ClassDescriptor && KotlinBuiltIns.isAny((ClassDescriptor)$this$checks_u24lambda_u246_u24isAny);
    }
    
    private static final String checks$lambda$6(final FunctionDescriptor $this$Checks) {
        Intrinsics.checkNotNullParameter($this$Checks, "$this$Checks");
        final AbstractModifierChecks abstractModifierChecks = OperatorChecks.INSTANCE;
        final DeclarationDescriptor containingDeclaration = $this$Checks.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
        boolean b2 = false;
        Label_0141: {
            if (!checks$lambda$6$isAny(containingDeclaration)) {
                final Collection<? extends FunctionDescriptor> overriddenDescriptors = $this$Checks.getOverriddenDescriptors();
                Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
                final Iterable $this$any$iv = overriddenDescriptors;
                final int $i$f$any = 0;
                boolean b = false;
                Label_0126: {
                    if (((Collection)$this$any$iv).isEmpty()) {
                        b = false;
                    }
                    else {
                        for (final Object element$iv : $this$any$iv) {
                            final FunctionDescriptor it = (FunctionDescriptor)element$iv;
                            final int n = 0;
                            final DeclarationDescriptor containingDeclaration2 = it.getContainingDeclaration();
                            Intrinsics.checkNotNullExpressionValue(containingDeclaration2, "getContainingDeclaration(...)");
                            if (checks$lambda$6$isAny(containingDeclaration2)) {
                                b = true;
                                break Label_0126;
                            }
                        }
                        b = false;
                    }
                }
                if (!b && !DescriptorUtilKt.isTypedEqualsInValueClass($this$Checks)) {
                    b2 = false;
                    break Label_0141;
                }
            }
            b2 = true;
        }
        final boolean cond$iv = b2;
        final int $i$f$ensure = 0;
        String string;
        if (!cond$iv) {
            final int n2 = 0;
            final StringBuilder $this$checks_u24lambda_u246_u24lambda_u245_u24lambda_u244;
            final StringBuilder sb = $this$checks_u24lambda_u246_u24lambda_u245_u24lambda_u244 = new StringBuilder();
            final int n3 = 0;
            $this$checks_u24lambda_u246_u24lambda_u245_u24lambda_u244.append("must override ''equals()'' in Any");
            final DeclarationDescriptor containingDeclaration3 = $this$Checks.getContainingDeclaration();
            Intrinsics.checkNotNullExpressionValue(containingDeclaration3, "getContainingDeclaration(...)");
            if (InlineClassesUtilsKt.isValueClass(containingDeclaration3)) {
                final DescriptorRenderer short_NAMES_IN_TYPES = DescriptorRenderer.SHORT_NAMES_IN_TYPES;
                final DeclarationDescriptor containingDeclaration4 = $this$Checks.getContainingDeclaration();
                Intrinsics.checkNotNull(containingDeclaration4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                final SimpleType defaultType = ((ClassDescriptor)containingDeclaration4).getDefaultType();
                Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
                final String expectedParameterTypeRendered = short_NAMES_IN_TYPES.renderType(TypeUtilsKt.replaceArgumentsWithStarProjections(defaultType));
                $this$checks_u24lambda_u246_u24lambda_u245_u24lambda_u244.append(" or define ''equals(other: " + expectedParameterTypeRendered + "): Boolean''");
            }
            Intrinsics.checkNotNullExpressionValue(string = sb.toString(), "toString(...)");
        }
        else {
            string = null;
        }
        return string;
    }
    
    private static final String checks$lambda$8(final FunctionDescriptor $this$Checks) {
        Intrinsics.checkNotNullParameter($this$Checks, "$this$Checks");
        ReceiverParameterDescriptor receiverParameterDescriptor;
        if ((receiverParameterDescriptor = $this$Checks.getDispatchReceiverParameter()) == null) {
            receiverParameterDescriptor = $this$Checks.getExtensionReceiverParameter();
        }
        final ReceiverParameterDescriptor receiver = receiverParameterDescriptor;
        final AbstractModifierChecks abstractModifierChecks = OperatorChecks.INSTANCE;
        boolean b = false;
        Label_0085: {
            if (receiver != null) {
                final KotlinType returnType = $this$Checks.getReturnType();
                boolean subtype;
                if (returnType != null) {
                    final KotlinType type = receiver.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    subtype = TypeUtilsKt.isSubtypeOf(returnType, type);
                }
                else {
                    subtype = false;
                }
                if (subtype || OperatorChecks.INSTANCE.incDecCheckForExpectClass($this$Checks, receiver)) {
                    b = true;
                    break Label_0085;
                }
            }
            b = false;
        }
        final boolean cond$iv = b;
        final int $i$f$ensure = 0;
        String s;
        if (!cond$iv) {
            final int n = 0;
            s = "receiver must be a supertype of the return type";
        }
        else {
            s = null;
        }
        return s;
    }
    
    static {
        INSTANCE = new OperatorChecks();
        checks = CollectionsKt__CollectionsKt.listOf(new Checks[] { new Checks(OperatorNameConventions.GET, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, new ValueParameterCountCheck.AtLeast(1) }, null, 4, null), new Checks(OperatorNameConventions.SET, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, new ValueParameterCountCheck.AtLeast(2) }, OperatorChecks$$Lambda$0.INSTANCE), new Checks(OperatorNameConventions.GET_VALUE, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.AtLeast(2), IsKPropertyCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.SET_VALUE, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.AtLeast(3), IsKPropertyCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.PROVIDE_DELEGATE, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.Equals(2), IsKPropertyCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.INVOKE, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.CONTAINS, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, ReturnsCheck.ReturnsBoolean.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.ITERATOR, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.NEXT, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.HAS_NEXT, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE, ReturnsCheck.ReturnsBoolean.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.RANGE_TO, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.RANGE_UNTIL, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.EQUALS, new Check[] { MemberKindCheck.Member.INSTANCE }, OperatorChecks$$Lambda$1.INSTANCE), new Checks(OperatorNameConventions.COMPARE_TO, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ReturnsCheck.ReturnsInt.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.BINARY_OPERATION_NAMES, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.SIMPLE_UNARY_OPERATION_NAMES, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE }, null, 4, null), new Checks(CollectionsKt__CollectionsKt.listOf(new Name[] { OperatorNameConventions.INC, OperatorNameConventions.DEC }), new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE }, OperatorChecks$$Lambda$2.INSTANCE), new Checks(OperatorNameConventions.ASSIGNMENT_OPERATIONS, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ReturnsCheck.ReturnsUnit.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.COMPONENT_REGEX, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE }, null, 4, null) });
    }
}
