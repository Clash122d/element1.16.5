// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.commands;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutionHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.MutableCommandBuilder;
import java.util.logging.Level;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.util.ExtensionsKt;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.command.Commands;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.command.BaseCommand;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/command/commands/ReloadCommand;", "Lxyz/jpenilla/announcerplus/command/BaseCommand;", "<init>", "()V", "register", "", "execute", "ctx", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;", "Lxyz/jpenilla/announcerplus/command/Commander;", "AnnouncerPlus" })
public final class ReloadCommand extends BaseCommand
{
    @Override
    public void register() {
        Commands.registerSubcommand$default(this.getCommands(), "reload", false, ReloadCommand::register$lambda$0, 2, null);
    }
    
    private final void execute(final CommandContext<Commander> ctx) {
        final Commander sender = ctx.sender();
        Intrinsics.checkNotNullExpressionValue(sender, "sender(...)");
        final Commander audience = sender;
        audience.sendMessage(ExtensionsKt.center(FunctionsKt.miniMessage("<italic><gradient:" + FunctionsKt.randomColor() + ':' + FunctionsKt.randomColor() + ">Reloading " + this.getAnnouncerPlus().getName() + " config...")));
        try {
            this.getAnnouncerPlus().reload();
            audience.sendMessage(ExtensionsKt.center(FunctionsKt.miniMessage("<green>Done.")));
        }
        catch (final Exception e) {
            audience.sendMessage(Component.text("I'm sorry, but there was an error reloading the plugin. This is most likely due to misconfiguration. Check the console for more information.", NamedTextColor.RED));
            this.getAnnouncerPlus().getLogger().log(Level.WARNING, "Failed to reload configs", e);
        }
    }
    
    private static final Unit register$lambda$0(final ReloadCommand this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $this$registerSubcommand.setPermission("announcerplus.command.reload");
        final CommandDescription commandDescription = CommandDescription.commandDescription("Reloads AnnouncerPlus configs.");
        Intrinsics.checkNotNullExpressionValue(commandDescription, "commandDescription(...)");
        $this$registerSubcommand.commandDescription(commandDescription);
        $this$registerSubcommand.handler(this$0::execute);
        return Unit.INSTANCE;
    }
}
