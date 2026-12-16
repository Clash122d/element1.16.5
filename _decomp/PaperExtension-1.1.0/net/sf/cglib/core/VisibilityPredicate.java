// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.core;

import java.lang.reflect.Modifier;
import java.lang.reflect.Member;
import org.objectweb.asm.Type;

public class VisibilityPredicate implements Predicate
{
    private boolean protectedOk;
    private String pkg;
    private boolean samePackageOk;
    
    public VisibilityPredicate(final Class source, final boolean protectedOk) {
        this.protectedOk = protectedOk;
        this.samePackageOk = (source.getClassLoader() != null);
        this.pkg = TypeUtils.getPackageName(Type.getType(source));
    }
    
    public boolean evaluate(final Object arg) {
        final Member member = (Member)arg;
        final int mod = member.getModifiers();
        return !Modifier.isPrivate(mod) && (Modifier.isPublic(mod) || (Modifier.isProtected(mod) && this.protectedOk) || (this.samePackageOk && this.pkg.equals(TypeUtils.getPackageName(Type.getType((Class)member.getDeclaringClass())))));
    }
}
