// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.node;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.permission.BrigadierPermissionChecker;
import com.mojang.brigadier.Command;
import org.apiguardian.api.API;
import com.mojang.brigadier.tree.CommandNode;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.*" })
public interface BrigadierNodeFactory<C, S, N extends CommandNode<S>>
{
    N createNode(final String label, final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode<C> cloudCommand, final Command<S> executor, final BrigadierPermissionChecker<C> permissionChecker);
    
    N createNode(final String label, final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command<C> cloudCommand, final Command<S> executor, final BrigadierPermissionChecker<C> permissionChecker);
    
    N createNode(final String label, final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command<C> cloudCommand, final Command<S> executor);
}
