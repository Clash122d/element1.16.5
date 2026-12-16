// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;

public interface ClassifierNamePolicy
{
    @NotNull
    String renderClassifier(@NotNull final ClassifierDescriptor p0, @NotNull final DescriptorRenderer p1);
    
    public static final class SHORT implements ClassifierNamePolicy
    {
        @NotNull
        public static final SHORT INSTANCE;
        
        private SHORT() {
        }
        
        @NotNull
        @Override
        public String renderClassifier(@NotNull final ClassifierDescriptor classifier, @NotNull final DescriptorRenderer renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                final Name name = classifier.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return renderer.renderName(name, false);
            }
            final ArrayList qualifiedNameElements = new ArrayList();
            DeclarationDescriptor current = classifier;
            do {
                qualifiedNameElements.add(current.getName());
                current = current.getContainingDeclaration();
            } while (current instanceof ClassDescriptor);
            return RenderingUtilsKt.renderFqName(CollectionsKt__ReversedViewsKt.asReversedMutable((List<Name>)qualifiedNameElements));
        }
        
        static {
            INSTANCE = new SHORT();
        }
    }
    
    public static final class FULLY_QUALIFIED implements ClassifierNamePolicy
    {
        @NotNull
        public static final FULLY_QUALIFIED INSTANCE;
        
        private FULLY_QUALIFIED() {
        }
        
        @NotNull
        @Override
        public String renderClassifier(@NotNull final ClassifierDescriptor classifier, @NotNull final DescriptorRenderer renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                final Name name = classifier.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return renderer.renderName(name, false);
            }
            final FqNameUnsafe fqName = DescriptorUtils.getFqName(classifier);
            Intrinsics.checkNotNullExpressionValue(fqName, "getFqName(...)");
            return renderer.renderFqName(fqName);
        }
        
        static {
            INSTANCE = new FULLY_QUALIFIED();
        }
    }
    
    public static final class SOURCE_CODE_QUALIFIED implements ClassifierNamePolicy
    {
        @NotNull
        public static final SOURCE_CODE_QUALIFIED INSTANCE;
        
        private SOURCE_CODE_QUALIFIED() {
        }
        
        @NotNull
        @Override
        public String renderClassifier(@NotNull final ClassifierDescriptor classifier, @NotNull final DescriptorRenderer renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            return this.qualifiedNameForSourceCode(classifier);
        }
        
        private final String qualifiedNameForSourceCode(final ClassifierDescriptor descriptor) {
            final Name name = descriptor.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            final String nameString = RenderingUtilsKt.render(name);
            if (descriptor instanceof TypeParameterDescriptor) {
                return nameString;
            }
            final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
            Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
            final String qualifier = this.qualifierName(containingDeclaration);
            return (qualifier != null && !Intrinsics.areEqual(qualifier, "")) ? (qualifier + '.' + nameString) : nameString;
        }
        
        private final String qualifierName(final DeclarationDescriptor descriptor) {
            return (descriptor instanceof ClassDescriptor) ? this.qualifiedNameForSourceCode((ClassifierDescriptor)descriptor) : ((descriptor instanceof PackageFragmentDescriptor) ? RenderingUtilsKt.render(((PackageFragmentDescriptor)descriptor).getFqName().toUnsafe()) : null);
        }
        
        static {
            INSTANCE = new SOURCE_CODE_QUALIFIED();
        }
    }
}
