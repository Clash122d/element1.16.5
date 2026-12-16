// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission;

import javax.annotation.Nullable;
import java.util.Objects;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "Permission", generator = "Immutables")
@Immutable
final class PermissionImpl implements Permission
{
    private final String permissionString;
    
    private PermissionImpl(final String permissionString) {
        this.permissionString = Objects.requireNonNull(permissionString, "permissionString");
    }
    
    private PermissionImpl(final PermissionImpl original, final String permissionString) {
        this.permissionString = permissionString;
    }
    
    @Override
    public String permissionString() {
        return this.permissionString;
    }
    
    public final PermissionImpl withPermissionString(final String value) {
        final String newValue = Objects.requireNonNull(value, "permissionString");
        if (this.permissionString.equals(newValue)) {
            return this;
        }
        return new PermissionImpl(this, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof PermissionImpl && this.equalTo(0, (PermissionImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final PermissionImpl another) {
        return this.permissionString.equals(another.permissionString);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.permissionString.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "Permission{permissionString=" + this.permissionString + "}";
    }
    
    public static PermissionImpl of(final String permissionString) {
        return new PermissionImpl(permissionString);
    }
    
    public static PermissionImpl copyOf(final Permission instance) {
        if (instance instanceof PermissionImpl) {
            return (PermissionImpl)instance;
        }
        return of(instance.permissionString());
    }
}
