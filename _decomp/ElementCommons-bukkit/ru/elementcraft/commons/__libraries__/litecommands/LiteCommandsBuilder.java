// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands;

import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.MultilevelArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.AnnotationBind;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.TypeBind;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.litecommands.handle.PermissionHandler;
import ru.elementcraft.commons.__libraries__.litecommands.handle.InvalidUsageHandler;
import ru.elementcraft.commons.__libraries__.litecommands.handle.Redirector;
import ru.elementcraft.commons.__libraries__.litecommands.handle.Handler;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.SchematicFormat;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.SchematicGenerator;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandEditor;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandStateFactory;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;

public interface LiteCommandsBuilder<SENDER>
{
    LiteCommandsBuilder<SENDER> platform(final RegistryPlatform<SENDER> p0);
    
    LiteCommandsBuilder<SENDER> commandFactory(final CommandStateFactory<SENDER> p0);
    
    LiteCommandsBuilder<SENDER> configureFactory(final Consumer<CommandStateFactory<SENDER>> p0);
    
    LiteCommandsBuilder<SENDER> commandEditor(final Class<?> p0, final CommandEditor p1);
    
    LiteCommandsBuilder<SENDER> commandEditor(final String p0, final CommandEditor p1);
    
    LiteCommandsBuilder<SENDER> commandGlobalEditor(final CommandEditor p0);
    
    LiteCommandsBuilder<SENDER> schematicGenerator(final SchematicGenerator p0);
    
    LiteCommandsBuilder<SENDER> schematicFormat(final SchematicFormat p0);
    
     <T> LiteCommandsBuilder<SENDER> resultHandler(final Class<T> p0, final Handler<SENDER, T> p1);
    
     <FROM, TO> LiteCommandsBuilder<SENDER> redirectResult(final Class<FROM> p0, final Class<TO> p1, final Redirector<FROM, TO> p2);
    
    LiteCommandsBuilder<SENDER> invalidUsageHandler(final InvalidUsageHandler<SENDER> p0);
    
    LiteCommandsBuilder<SENDER> permissionHandler(final PermissionHandler<SENDER> p0);
    
    LiteCommandsBuilder<SENDER> command(final Class<?>... p0);
    
    LiteCommandsBuilder<SENDER> commandInstance(final Object... p0);
    
     <T> LiteCommandsBuilder<SENDER> typeBind(final Class<T> p0, final Supplier<T> p1);
    
     <T> LiteCommandsBuilder<SENDER> typeBind(final Class<T> p0, final TypeBind<T> p1);
    
    LiteCommandsBuilder<SENDER> typeUnsafeBind(final Class<?> p0, final TypeBind<?> p1);
    
     <T, A extends Annotation> LiteCommandsBuilder<SENDER> annotatedBind(final Class<T> p0, final Class<A> p1, final AnnotationBind<T, SENDER, A> p2);
    
     <T> LiteCommandsBuilder<SENDER> contextualBind(final Class<T> p0, final Contextual<SENDER, T> p1);
    
     <T> LiteCommandsBuilder<SENDER> argument(final Class<T> p0, final OneArgument<T> p1);
    
     <T> LiteCommandsBuilder<SENDER> argument(final Class<T> p0, final String p1, final OneArgument<T> p2);
    
     <T> LiteCommandsBuilder<SENDER> argumentMultilevel(final Class<T> p0, final MultilevelArgument<T> p1);
    
     <T> LiteCommandsBuilder<SENDER> argumentMultilevel(final Class<T> p0, final String p1, final MultilevelArgument<T> p2);
    
     <A extends Annotation> LiteCommandsBuilder<SENDER> argument(final Class<A> p0, final Class<?> p1, final Argument<SENDER, A> p2);
    
     <A extends Annotation> LiteCommandsBuilder<SENDER> argument(final Class<A> p0, final Class<?> p1, final String p2, final Argument<SENDER, A> p3);
    
    LiteCommandsBuilder<SENDER> executorFactory(final CommandStateFactory<SENDER> p0);
    
    Class<SENDER> getSenderType();
    
    LiteCommandsBuilder<SENDER> beforeRegister(final LiteCommandsPreProcess<SENDER> p0);
    
    LiteCommandsBuilder<SENDER> afterRegister(final LiteCommandsPostProcess<SENDER> p0);
    
    LiteCommands<SENDER> register();
}
