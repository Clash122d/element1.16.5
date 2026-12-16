// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class JvmMemberSignature
{
    private JvmMemberSignature() {
    }
    
    @NotNull
    @Override
    public final String toString() {
        return this.asString();
    }
    
    @NotNull
    public abstract String asString();
    
    public static final class Method extends JvmMemberSignature
    {
        @NotNull
        private final String name;
        @NotNull
        private final String desc;
        
        public Method(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            super(null);
            this.name = name;
            this.desc = desc;
        }
        
        @NotNull
        public String getName() {
            return this.name;
        }
        
        @NotNull
        public String getDesc() {
            return this.desc;
        }
        
        @NotNull
        @Override
        public String asString() {
            return this.getName() + this.getDesc();
        }
        
        @NotNull
        public final Method copy(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new Method(name, desc);
        }
        
        @Override
        public int hashCode() {
            int result = this.name.hashCode();
            result = result * 31 + this.desc.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Method)) {
                return false;
            }
            final Method method = (Method)other;
            return Intrinsics.areEqual(this.name, method.name) && Intrinsics.areEqual(this.desc, method.desc);
        }
    }
    
    public static final class Field extends JvmMemberSignature
    {
        @NotNull
        private final String name;
        @NotNull
        private final String desc;
        
        public Field(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            super(null);
            this.name = name;
            this.desc = desc;
        }
        
        @NotNull
        public String getName() {
            return this.name;
        }
        
        @NotNull
        public String getDesc() {
            return this.desc;
        }
        
        @NotNull
        @Override
        public String asString() {
            return this.getName() + ':' + this.getDesc();
        }
        
        @NotNull
        public final String component1() {
            return this.name;
        }
        
        @NotNull
        public final String component2() {
            return this.desc;
        }
        
        @Override
        public int hashCode() {
            int result = this.name.hashCode();
            result = result * 31 + this.desc.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Field)) {
                return false;
            }
            final Field field = (Field)other;
            return Intrinsics.areEqual(this.name, field.name) && Intrinsics.areEqual(this.desc, field.desc);
        }
    }
}
