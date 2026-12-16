// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.extension;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.MutableCommandBuilder;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001af\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0001\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0002\u0010\u000f\u001af\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0001\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0002\u0010\u000f\u001aE\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u001e\u0010\u0012\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\n\"\b\u0012\u0004\u0012\u0002H\u00020\u0001¢\u0006\u0002\u0010\u0013\u001a0\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0015\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00152\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0017\u001a.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\u001aM\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0001\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e\u001a\u0010\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¨\u0006\u001c" }, d2 = { "commandBuilder", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/kotlin/MutableCommandBuilder;", "C", "", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/CommandManager;", "name", "", "description", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/description/Description;", "aliases", "", "lambda", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lorg/incendo/cloud/CommandManager;Ljava/lang/String;Lorg/incendo/cloud/description/Description;[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lorg/incendo/cloud/kotlin/MutableCommandBuilder;", "buildAndRegister", "command", "commands", "(Lorg/incendo/cloud/CommandManager;[Lorg/incendo/cloud/kotlin/MutableCommandBuilder;)Lorg/incendo/cloud/CommandManager;", "senderType", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/Command$Builder;", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "toMutable", "commandManager", "mutate", "argumentDescription", "cloud-kotlin-extensions" })
@SourceDebugExtension({ "SMAP\nCommandBuildingExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandBuildingExtensions.kt\norg/incendo/cloud/kotlin/extension/CommandBuildingExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,112:1\n1#2:113\n13346#3,2:114\n*S KotlinDebug\n*F\n+ 1 CommandBuildingExtensions.kt\norg/incendo/cloud/kotlin/extension/CommandBuildingExtensionsKt\n*L\n73#1:114,2\n*E\n" })
public final class CommandBuildingExtensionsKt
{
    @NotNull
    public static final <C> MutableCommandBuilder<C> commandBuilder(@NotNull final CommandManager<C> $this$commandBuilder, @NotNull final String name, @NotNull final Description description, @NotNull final String[] aliases, @NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter($this$commandBuilder, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        return new MutableCommandBuilder<C>(name, description, aliases, $this$commandBuilder, lambda);
    }
    
    @NotNull
    public static final <C> MutableCommandBuilder<C> buildAndRegister(@NotNull final CommandManager<C> $this$buildAndRegister, @NotNull final String name, @NotNull final Description description, @NotNull final String[] aliases, @NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter($this$buildAndRegister, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        return (MutableCommandBuilder<C>)commandBuilder((CommandManager<Object>)$this$buildAndRegister, name, description, aliases, (Function1<? super MutableCommandBuilder<Object>, Unit>)lambda).register();
    }
    
    @NotNull
    public static final <C> CommandManager<C> command(@NotNull final CommandManager<C> $this$command, @NotNull final MutableCommandBuilder<C>... commands) {
        Intrinsics.checkNotNullParameter($this$command, "<this>");
        Intrinsics.checkNotNullParameter(commands, "commands");
        final CommandManager $this$command_u24lambda_u241 = $this$command;
        final int n = 0;
        final Object[] $this$forEach$iv = commands;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final MutableCommandBuilder command;
            final Object element$iv = command = (MutableCommandBuilder)$this$forEach$iv[i];
            final int n2 = 0;
            $this$command_u24lambda_u241.command(command.build());
        }
        return $this$command;
    }
    
    @NotNull
    public static final <C> Command.Builder<C> senderType(@NotNull final Command.Builder<C> $this$senderType, @NotNull final KClass<? extends C> type) {
        Intrinsics.checkNotNullParameter($this$senderType, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        final Command.Builder<Object> senderType = (Command.Builder<Object>)$this$senderType.senderType((Class<? extends C>)JvmClassMappingKt.getJavaClass((KClass<? extends N>)type));
        Intrinsics.checkNotNullExpressionValue(senderType, "senderType(...)");
        return (Command.Builder<C>)senderType;
    }
    
    @NotNull
    public static final <C> MutableCommandBuilder<C> toMutable(@NotNull final Command.Builder<C> $this$toMutable, @NotNull final CommandManager<C> commandManager) {
        Intrinsics.checkNotNullParameter($this$toMutable, "<this>");
        Intrinsics.checkNotNullParameter(commandManager, "commandManager");
        return new MutableCommandBuilder<C>($this$toMutable, commandManager);
    }
    
    @NotNull
    public static final <C> MutableCommandBuilder<C> mutate(@NotNull final Command.Builder<C> $this$mutate, @NotNull final CommandManager<C> commandManager, @NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter($this$mutate, "<this>");
        Intrinsics.checkNotNullParameter(commandManager, "commandManager");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        final MutableCommandBuilder mutableCommandBuilder = new MutableCommandBuilder((Command.Builder<C>)$this$mutate, (CommandManager<C>)commandManager);
        lambda.invoke(mutableCommandBuilder);
        return mutableCommandBuilder;
    }
    
    @NotNull
    public static final Description argumentDescription(@NotNull final String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        Description description2;
        if (description.length() == 0) {
            Intrinsics.checkNotNullExpressionValue(description2 = Description.empty(), "empty(...)");
        }
        else {
            Intrinsics.checkNotNullExpressionValue(description2 = Description.of(description), "of(...)");
        }
        return description2;
    }
}
