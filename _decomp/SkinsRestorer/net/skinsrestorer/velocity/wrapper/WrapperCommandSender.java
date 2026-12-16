// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.wrapper;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shared.subjects.permissions.PermissionGroup;
import net.skinsrestorer.shared.utils.Tristate;
import net.skinsrestorer.shared.subjects.permissions.Permission;
import net.skinsrestorer.shared.utils.ComponentString;
import lombok.NonNull;
import com.velocitypowered.api.command.CommandSource;
import net.skinsrestorer.shared.subjects.AbstractSRCommandSender;

public class WrapperCommandSender extends AbstractSRCommandSender
{
    @NonNull
    final CommandSource sender;
    
    @Override
    public void sendMessage(final ComponentString messageJson) {
        this.sender.sendMessage(VelocityComponentHelper.deserialize(messageJson));
    }
    
    @Override
    public boolean hasPermission(final Permission permission) {
        return permission.checkPermission(this.settings, p -> {
            Tristate tristate = null;
            switch (this.sender.getPermissionValue(p)) {
                default: {
                    throw new IncompatibleClassChangeError();
                }
                case TRUE: {
                    tristate = Tristate.TRUE;
                    break;
                }
                case FALSE: {
                    tristate = Tristate.FALSE;
                    break;
                }
                case UNDEFINED: {
                    Tristate.fromBoolean(PermissionGroup.DEFAULT_GROUP.hasPermission(permission));
                    break;
                }
            }
            return tristate;
        });
    }
    
    protected WrapperCommandSender(final WrapperCommandSenderBuilder<?, ?> b) {
        super(b);
        this.sender = b.sender;
        if (this.sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
    }
    
    @NotNull
    public static WrapperCommandSenderBuilder<?, ?> builder() {
        return new WrapperCommandSenderBuilderImpl();
    }
    
    public abstract static class WrapperCommandSenderBuilder<C extends WrapperCommandSender, B extends WrapperCommandSenderBuilder<C, B>> extends AbstractSRCommandSenderBuilder<C, B>
    {
        CommandSource sender;
        
        @NotNull
        public B sender(@NonNull final CommandSource sender) {
            if (sender == null) {
                throw new NullPointerException("sender is marked non-null but is null");
            }
            this.sender = sender;
            return this.self();
        }
        
        @Override
        protected abstract B self();
        
        @Override
        public abstract C build();
        
        @NotNull
        @Override
        public String toString() {
            return "WrapperCommandSender.WrapperCommandSenderBuilder(super=" + (Object)super.toString() + ", sender=" + this.sender + ")";
        }
    }
    
    private static final class WrapperCommandSenderBuilderImpl extends WrapperCommandSenderBuilder<WrapperCommandSender, WrapperCommandSenderBuilderImpl>
    {
        WrapperCommandSenderBuilderImpl() {
        }
        
        @Override
        protected WrapperCommandSenderBuilderImpl self() {
            return this;
        }
        
        @NotNull
        @Override
        public WrapperCommandSender build() {
            return new WrapperCommandSender(this);
        }
    }
}
