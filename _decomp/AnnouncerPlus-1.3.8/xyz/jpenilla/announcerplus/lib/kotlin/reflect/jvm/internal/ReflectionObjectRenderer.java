// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\u00020\u0007*\u00060\tj\u0002`\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\fJ\u001d\u0010\r\u001a\u00020\u0007*\u00060\tj\u0002`\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 " }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectionObjectRenderer;", "", "<init>", "()V", "renderer", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;", "appendReceiverType", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "receiver", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "(Ljava/lang/StringBuilder;Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;)V", "appendReceivers", "callable", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "(Ljava/lang/StringBuilder;Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)V", "renderCallable", "", "descriptor", "renderProperty", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "renderFunction", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "renderLambda", "invoke", "renderParameter", "parameter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KParameterImpl;", "renderType", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
public final class ReflectionObjectRenderer
{
    @NotNull
    public static final ReflectionObjectRenderer INSTANCE;
    @NotNull
    private static final DescriptorRenderer renderer;
    
    private ReflectionObjectRenderer() {
    }
    
    private final void appendReceiverType(final StringBuilder $this$appendReceiverType, final ReceiverParameterDescriptor receiver) {
        if (receiver != null) {
            final KotlinType type = receiver.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            $this$appendReceiverType.append(this.renderType(type));
            $this$appendReceiverType.append(".");
        }
    }
    
    private final void appendReceivers(final StringBuilder $this$appendReceivers, final CallableDescriptor callable) {
        final ReceiverParameterDescriptor dispatchReceiver = UtilKt.getInstanceReceiverParameter(callable);
        final ReceiverParameterDescriptor extensionReceiver = callable.getExtensionReceiverParameter();
        this.appendReceiverType($this$appendReceivers, dispatchReceiver);
        final boolean addParentheses = dispatchReceiver != null && extensionReceiver != null;
        if (addParentheses) {
            $this$appendReceivers.append("(");
        }
        this.appendReceiverType($this$appendReceivers, extensionReceiver);
        if (addParentheses) {
            $this$appendReceivers.append(")");
        }
    }
    
    private final String renderCallable(final CallableDescriptor descriptor) {
        String s;
        if (descriptor instanceof PropertyDescriptor) {
            s = this.renderProperty((PropertyDescriptor)descriptor);
        }
        else {
            if (!(descriptor instanceof FunctionDescriptor)) {
                throw new IllegalStateException(("Illegal callable: " + descriptor).toString());
            }
            s = this.renderFunction((FunctionDescriptor)descriptor);
        }
        return s;
    }
    
    @NotNull
    public final String renderProperty(@NotNull final PropertyDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final StringBuilder $this$renderProperty_u24lambda_u240;
        final StringBuilder sb = $this$renderProperty_u24lambda_u240 = new StringBuilder();
        final int n = 0;
        $this$renderProperty_u24lambda_u240.append(descriptor.isVar() ? "var " : "val ");
        ReflectionObjectRenderer.INSTANCE.appendReceivers($this$renderProperty_u24lambda_u240, descriptor);
        final StringBuilder sb2 = $this$renderProperty_u24lambda_u240;
        final DescriptorRenderer renderer = ReflectionObjectRenderer.renderer;
        final Name name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(renderer.renderName(name, true));
        $this$renderProperty_u24lambda_u240.append(": ");
        final StringBuilder sb3 = $this$renderProperty_u24lambda_u240;
        final ReflectionObjectRenderer instance = ReflectionObjectRenderer.INSTANCE;
        final KotlinType type = descriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb3.append(instance.renderType(type));
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    public final String renderFunction(@NotNull final FunctionDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final StringBuilder $this$renderFunction_u24lambda_u242;
        final StringBuilder sb = $this$renderFunction_u24lambda_u242 = new StringBuilder();
        final int n = 0;
        $this$renderFunction_u24lambda_u242.append("fun ");
        ReflectionObjectRenderer.INSTANCE.appendReceivers($this$renderFunction_u24lambda_u242, descriptor);
        final StringBuilder sb2 = $this$renderFunction_u24lambda_u242;
        final DescriptorRenderer renderer = ReflectionObjectRenderer.renderer;
        final Name name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(renderer.renderName(name, true));
        final List<ValueParameterDescriptor> valueParameters = descriptor.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.joinTo$default(valueParameters, $this$renderFunction_u24lambda_u242, ", ", "(", ")", 0, null, ReflectionObjectRenderer$$Lambda$0.INSTANCE, 48, null);
        $this$renderFunction_u24lambda_u242.append(": ");
        final StringBuilder sb3 = $this$renderFunction_u24lambda_u242;
        final ReflectionObjectRenderer instance = ReflectionObjectRenderer.INSTANCE;
        final KotlinType returnType = descriptor.getReturnType();
        Intrinsics.checkNotNull(returnType);
        sb3.append(instance.renderType(returnType));
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    public final String renderLambda(@NotNull final FunctionDescriptor invoke) {
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        final StringBuilder $this$renderLambda_u24lambda_u244;
        final StringBuilder sb = $this$renderLambda_u24lambda_u244 = new StringBuilder();
        final int n = 0;
        ReflectionObjectRenderer.INSTANCE.appendReceivers($this$renderLambda_u24lambda_u244, invoke);
        final List<ValueParameterDescriptor> valueParameters = invoke.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.joinTo$default(valueParameters, $this$renderLambda_u24lambda_u244, ", ", "(", ")", 0, null, ReflectionObjectRenderer$$Lambda$1.INSTANCE, 48, null);
        $this$renderLambda_u24lambda_u244.append(" -> ");
        final StringBuilder sb2 = $this$renderLambda_u24lambda_u244;
        final ReflectionObjectRenderer instance = ReflectionObjectRenderer.INSTANCE;
        final KotlinType returnType = invoke.getReturnType();
        Intrinsics.checkNotNull(returnType);
        sb2.append(instance.renderType(returnType));
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    public final String renderParameter(@NotNull final KParameterImpl parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        final StringBuilder $this$renderParameter_u24lambda_u245;
        final StringBuilder sb = $this$renderParameter_u24lambda_u245 = new StringBuilder();
        final int n = 0;
        switch (WhenMappings.$EnumSwitchMapping$0[parameter.getKind().ordinal()]) {
            case 1: {
                $this$renderParameter_u24lambda_u245.append("extension receiver parameter");
                break;
            }
            case 2: {
                $this$renderParameter_u24lambda_u245.append("instance parameter");
                break;
            }
            case 3: {
                $this$renderParameter_u24lambda_u245.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        $this$renderParameter_u24lambda_u245.append(" of ");
        $this$renderParameter_u24lambda_u245.append(ReflectionObjectRenderer.INSTANCE.renderCallable(parameter.getCallable().getDescriptor()));
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    public final String renderType(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ReflectionObjectRenderer.renderer.renderType(type);
    }
    
    private static final CharSequence renderFunction$lambda$2$lambda$1(final ValueParameterDescriptor it) {
        final ReflectionObjectRenderer instance = ReflectionObjectRenderer.INSTANCE;
        final KotlinType type = it.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return instance.renderType(type);
    }
    
    private static final CharSequence renderLambda$lambda$4$lambda$3(final ValueParameterDescriptor it) {
        final ReflectionObjectRenderer instance = ReflectionObjectRenderer.INSTANCE;
        final KotlinType type = it.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return instance.renderType(type);
    }
    
    static {
        INSTANCE = new ReflectionObjectRenderer();
        renderer = DescriptorRenderer.FQ_NAMES_IN_TYPES;
    }
}
