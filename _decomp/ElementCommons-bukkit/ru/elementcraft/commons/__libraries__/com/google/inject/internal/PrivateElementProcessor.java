// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.PrivateElements;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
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
