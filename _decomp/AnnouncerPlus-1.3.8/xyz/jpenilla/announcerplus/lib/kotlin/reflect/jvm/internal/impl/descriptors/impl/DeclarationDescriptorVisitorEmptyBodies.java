// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;

public class DeclarationDescriptorVisitorEmptyBodies<R, D> implements DeclarationDescriptorVisitor<R, D>
{
    public R visitDeclarationDescriptor(final DeclarationDescriptor descriptor, final D data) {
        return null;
    }
    
    public R visitVariableDescriptor(final VariableDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitFunctionDescriptor(final FunctionDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitTypeParameterDescriptor(final TypeParameterDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitPackageFragmentDescriptor(final PackageFragmentDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitPackageViewDescriptor(final PackageViewDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitClassDescriptor(final ClassDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitTypeAliasDescriptor(final TypeAliasDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitModuleDeclaration(final ModuleDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitConstructorDescriptor(final ConstructorDescriptor constructorDescriptor, final D data) {
        return this.visitFunctionDescriptor(constructorDescriptor, data);
    }
    
    @Override
    public R visitPropertyDescriptor(final PropertyDescriptor descriptor, final D data) {
        return this.visitVariableDescriptor(descriptor, data);
    }
    
    @Override
    public R visitValueParameterDescriptor(final ValueParameterDescriptor descriptor, final D data) {
        return this.visitVariableDescriptor(descriptor, data);
    }
    
    @Override
    public R visitPropertyGetterDescriptor(final PropertyGetterDescriptor descriptor, final D data) {
        return this.visitFunctionDescriptor(descriptor, data);
    }
    
    @Override
    public R visitPropertySetterDescriptor(final PropertySetterDescriptor descriptor, final D data) {
        return this.visitFunctionDescriptor(descriptor, data);
    }
    
    @Override
    public R visitReceiverParameterDescriptor(final ReceiverParameterDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
}
