// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import com.google.common.collect.ImmutableList;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.part.CommandPart;
import java.util.function.Supplier;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import com.google.errorprone.annotations.concurrent.LazyInit;
import org.enginehub.piston.CommandParseResult;

final class AutoValue_CommandValueImpl extends $AutoValue_CommandValueImpl
{
    @LazyInit
    private transient volatile CommandParseResult commandContext;
    
    AutoValue_CommandValueImpl(final ArgumentConverterAccess manager$, final Supplier<CommandParseResult> commandContextSupplier$, final CommandPart partContext$, final InjectedValueAccess injectedValues$, final ImmutableList<String> values$) {
        super(manager$, commandContextSupplier$, partContext$, injectedValues$, values$);
    }
    
    @Override
    CommandParseResult commandContext() {
        if (this.commandContext == null) {
            synchronized (this) {
                if (this.commandContext == null) {
                    this.commandContext = super.commandContext();
                    if (this.commandContext == null) {
                        throw new NullPointerException("commandContext() cannot return null");
                    }
                }
            }
        }
        return this.commandContext;
    }
}
