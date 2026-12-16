// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.wrapper;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shared.utils.Tristate;
import net.skinsrestorer.shared.subjects.permissions.Permission;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import org.bukkit.command.BlockCommandSender;
import net.skinsrestorer.shared.utils.ComponentString;
import org.bukkit.command.CommandSender;
import lombok.NonNull;
import net.skinsrestorer.bukkit.SRBukkitAdapter;
import net.skinsrestorer.shared.subjects.AbstractSRCommandSender;

public class WrapperCommandSender extends AbstractSRCommandSender
{
    @NonNull
    protected final SRBukkitAdapter adapter;
    @NonNull
    final CommandSender sender;
    
    @Override
    public void sendMessage(final ComponentString messageJson) {
        final Component message = BukkitComponentHelper.deserialize(messageJson);
        final Runnable runnable = () -> this.adapter.getAdventure().sender(this.sender).sendMessage(message);
        if (this.sender instanceof BlockCommandSender) {
            this.adapter.runSync(runnable);
        }
        else {
            runnable.run();
        }
    }
    
    @Override
    public boolean hasPermission(final Permission permission) {
        return permission.checkPermission(this.settings, p -> {
            final boolean hasPermission = this.sender.hasPermission(p);
            final boolean explicit = hasPermission || this.sender.isPermissionSet(p);
            return explicit ? Tristate.fromBoolean(hasPermission) : Tristate.UNDEFINED;
        });
    }
    
    protected WrapperCommandSender(final WrapperCommandSenderBuilder<?, ?> b) {
        super(b);
        this.adapter = b.adapter;
        if (this.adapter == null) {
            throw new NullPointerException("adapter is marked non-null but is null");
        }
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
        SRBukkitAdapter adapter;
        CommandSender sender;
        
        @NotNull
        public B adapter(@NonNull final SRBukkitAdapter adapter) {
            if (adapter == null) {
                throw new NullPointerException("adapter is marked non-null but is null");
            }
            this.adapter = adapter;
            return this.self();
        }
        
        @NotNull
        public B sender(@NonNull final CommandSender sender) {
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
            return "WrapperCommandSender.WrapperCommandSenderBuilder(super=" + (Object)super.toString() + ", adapter=" + this.adapter + ", sender=" + this.sender + ")";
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
