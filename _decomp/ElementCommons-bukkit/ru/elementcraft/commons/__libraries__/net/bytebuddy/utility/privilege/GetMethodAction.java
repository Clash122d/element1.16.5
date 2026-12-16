// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege;

import java.util.Arrays;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.lang.reflect.Method;
import java.security.PrivilegedAction;

@HashCodeAndEqualsPlugin.Enhance
public class GetMethodAction implements PrivilegedAction<Method>
{
    private final String type;
    private final String name;
    private final Class<?>[] parameter;
    
    public GetMethodAction(final String type, final String name, final Class<?>... parameter) {
        this.type = type;
        this.name = name;
        this.parameter = parameter;
    }
    
    @MaybeNull
    @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
    public Method run() {
        try {
            return Class.forName(this.type).getMethod(this.name, this.parameter);
        }
        catch (final Exception ignored) {
            return null;
        }
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((GetMethodAction)o).type) && this.name.equals(((GetMethodAction)o).name) && Arrays.equals(this.parameter, ((GetMethodAction)o).parameter));
    }
    
    @Override
    public int hashCode() {
        return ((this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.name.hashCode()) * 31 + Arrays.hashCode(this.parameter);
    }
}
