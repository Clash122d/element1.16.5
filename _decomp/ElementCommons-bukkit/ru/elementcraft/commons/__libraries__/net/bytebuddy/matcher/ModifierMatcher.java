// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ModifierReviewable;

@HashCodeAndEqualsPlugin.Enhance
public class ModifierMatcher<T extends ModifierReviewable> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final Mode mode;
    
    public static <T extends ModifierReviewable> ElementMatcher.Junction<T> of(final Mode mode) {
        return (ElementMatcher.Junction<T>)mode.getMatcher();
    }
    
    public ModifierMatcher(final Mode mode) {
        this.mode = mode;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return (this.mode.getModifiers() & target.getModifiers()) != 0x0;
    }
    
    @Override
    public String toString() {
        return this.mode.getDescription();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.mode.equals(((ModifierMatcher)o).mode)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.mode.hashCode();
    }
    
    public enum Mode
    {
        PUBLIC(1, "isPublic()"), 
        PROTECTED(4, "isProtected()"), 
        PRIVATE(2, "isPrivate()"), 
        FINAL(16, "isFinal()"), 
        STATIC(8, "isStatic()"), 
        SYNCHRONIZED(32, "isSynchronized()"), 
        NATIVE(256, "isNative()"), 
        STRICT(2048, "isStrict()"), 
        VAR_ARGS(128, "isVarArgs()"), 
        SYNTHETIC(4096, "isSynthetic()"), 
        BRIDGE(64, "isBridge()"), 
        ABSTRACT(1024, "isAbstract()"), 
        INTERFACE(512, "isInterface()"), 
        ANNOTATION(8192, "isAnnotation()"), 
        VOLATILE(64, "isVolatile()"), 
        TRANSIENT(128, "isTransient()"), 
        MANDATED(32768, "isMandated()"), 
        ENUMERATION(16384, "isEnum()");
        
        private final int modifiers;
        private final String description;
        private final ModifierMatcher<?> matcher;
        
        private Mode(final int modifiers, final String description) {
            this.modifiers = modifiers;
            this.description = description;
            this.matcher = new ModifierMatcher<Object>(this);
        }
        
        protected String getDescription() {
            return this.description;
        }
        
        protected int getModifiers() {
            return this.modifiers;
        }
        
        protected ModifierMatcher<?> getMatcher() {
            return this.matcher;
        }
    }
}
