// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import org.bukkit.command.CommandSender;
import java.util.function.BiFunction;

interface BukkitNoPermission extends BiFunction<CommandSender, RequiredPermissions, Boolean>
{
}
