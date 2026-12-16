// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.PrivateElements;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import java.util.List;

final class PrivateElementProcessor extends AbstractProcessor
{
    private final List<InjectorShell.Builder> injectorShellBuilders;
    
    PrivateElementProcessor(final Errors errors) {
        super(errors);
        this.injectorShellBuilders = (List<InjectorShell.Builder>)Lists.newArrayList();
    }
    
    @Override
    public Boolean visit(final PrivateElements privateElements) {
        final InjectorShell.Builder builder = new InjectorShell.Builder().parent(this.injector).privateElements(privateElements);
        this.injectorShellBuilders.add(builder);
        return true;
    }
    
    public List<InjectorShell.Builder> getInjectorShellBuilders() {
        return this.injectorShellBuilders;
    }
}
