// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee.wrapper;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shared.utils.Tristate;
import net.skinsrestorer.shared.subjects.permissions.Permission;
import net.skinsrestorer.shared.utils.ComponentString;
import net.skinsrestorer.bungee.SRBungeeAdapter;
import lombok.NonNull;
import net.md_5.bungee.api.CommandSender;
import net.skinsrestorer.shared.subjects.AbstractSRCommandSender;

public class WrapperCommandSender extends AbstractSRCommandSender
{
    @NonNull
    final CommandSender sender;
    @NonNull
    final SRBungeeAdapter adapter;
    
    @Override
    public void sendMessage(final ComponentString messageJson) {
        this.adapter.getAdventure().sender(this.sender).sendMessage(BungeeComponentHelper.deserialize(messageJson));
    }
    
    @Override
    public boolean hasPermission(final Permission permission) {
        return permission.checkPermission(this.settings, p -> {
            if (this.sender.hasPermission(p)) {
                return Tristate.TRUE;
            }
            else {
                return Tristate.UNDEFINED;
            }
        });
    }
    
    protected WrapperCommandSender(final WrapperCommandSenderBuilder<?, ?> b) {
        super(b);
        this.sender = b.sender;
        if (this.sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        this.adapter = b.adapter;
        if (this.adapter == null) {
            throw new NullPointerException("adapter is marked non-null but is null");
        }
    }
    
    @NotNull
    public static WrapperCommandSenderBuilder<?, ?> builder() {
        return new WrapperCommandSenderBuilderImpl();
    }
    
    public abstract static class WrapperCommandSenderBuilder<C extends WrapperCommandSender, B extends WrapperCommandSenderBuilder<C, B>> extends AbstractSRCommandSenderBuilder<C, B>
    {
        CommandSender sender;
        SRBungeeAdapter adapter;
        
        @NotNull
        public B sender(@NonNull final CommandSender sender) {
            if (sender == null) {
                throw new NullPointerException("sender is marked non-null but is null");
            }
            this.sender = sender;
            return this.self();
        }
        
        @NotNull
        public B adapter(@NonNull final SRBungeeAdapter adapter) {
            if (adapter == null) {
                throw new NullPointerException("adapter is marked non-null but is null");
            }
            this.adapter = adapter;
            return this.self();
        }
        
        @Override
        protected abstract B self();
        
        @Override
        public abstract C build();
        
        @NotNull
        @Override
        public String toString() {
            return "WrapperCommandSender.WrapperCommandSenderBuilder(super=" + (Object)super.toString() + ", sender=" + this.sender + ", adapter=" + this.adapter + ")";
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
