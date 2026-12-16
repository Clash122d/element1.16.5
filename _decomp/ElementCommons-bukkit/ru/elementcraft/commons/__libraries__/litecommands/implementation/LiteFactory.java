// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandStateFactory;
import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Args;
import ru.elementcraft.commons.__libraries__.litecommands.platform.LiteSender;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.handle.LiteException;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.Schematic;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.ThaiBuddhistDateArgument;
import java.time.chrono.ThaiBuddhistDate;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.MinguoDateArgument;
import java.time.chrono.MinguoDate;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.HijrahDateArgument;
import java.time.chrono.HijrahDate;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.JapaneseEraArgument;
import java.time.chrono.JapaneseEra;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.JapaneseDateArgument;
import java.time.chrono.JapaneseDate;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.ZoneIdArgument;
import java.time.ZoneId;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.ZoneOffsetArgument;
import java.time.ZoneOffset;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.MonthDayArgument;
import java.time.MonthDay;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.YearMonthArgument;
import java.time.YearMonth;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.YearArgument;
import java.time.Year;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.LocalDateTimeArgument;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.LocalTimeArgument;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.LocalDateArgument;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.OffsetTimeArgument;
import java.time.OffsetTime;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.ZonedDateTimeArgument;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.OffsetDateTimeArgument;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.InstantArgument;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.PeriodArgument;
import java.time.Period;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.MultilevelArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time.DurationArgument;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.BigDecimalArgument;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.BigIntegerArgument;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.CharacterArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.FloatArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.DoubleArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.ByteArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.ShortArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.IntegerArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.LongArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.BooleanArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.StringArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.enumeration.EnumArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.litecommands.argument.block.BlockArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.block.Block;
import ru.elementcraft.commons.__libraries__.litecommands.argument.joiner.JoinerArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.joiner.Joiner;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.flag.FlagArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.flag.Flag;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.command.amount.Between;
import ru.elementcraft.commons.__libraries__.litecommands.command.amount.Required;
import ru.elementcraft.commons.__libraries__.litecommands.command.amount.Max;
import ru.elementcraft.commons.__libraries__.litecommands.command.amount.Min;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.ExecutedPermission;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.root.RootRoute;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.Section;
import ru.elementcraft.commons.__libraries__.litecommands.LiteCommandsBuilder;

public final class LiteFactory
{
    private LiteFactory() {
    }
    
    public static <SENDER> LiteCommandsBuilder<SENDER> builder(final Class<SENDER> senderType) {
        return LiteCommandsBuilderImpl.builder(senderType).configureFactory(factory -> {
            factory.annotationResolver(Section.RESOLVER);
            factory.annotationResolver(Route.RESOLVER);
            factory.annotationResolver(RootRoute.RESOLVER);
            factory.annotationResolver(Execute.RESOLVER);
            factory.annotationResolver(Permission.RESOLVER);
            factory.annotationResolver(Permission.REPEATABLE_RESOLVER);
            factory.annotationResolver(ExecutedPermission.RESOLVER);
            factory.annotationResolver(ExecutedPermission.REPEATABLE_RESOLVER);
            factory.annotationResolver(Min.RESOLVER);
            factory.annotationResolver(Max.RESOLVER);
            factory.annotationResolver(Required.RESOLVER);
            factory.annotationResolver(Between.RESOLVER);
            factory.annotationResolver(Async.RESOLVER);
        }).argument(Flag.class, Boolean.TYPE, new FlagArgument<SENDER>()).argument(Flag.class, Boolean.class, new FlagArgument<SENDER>()).argument(Joiner.class, String.class, new JoinerArgument<SENDER>()).argument(Block.class, Object.class, new BlockArgument<SENDER>()).argument(Arg.class, Enum.class, new EnumArgument<SENDER>()).argument(String.class, new StringArgument()).argument(Boolean.TYPE, new BooleanArgument()).argument(Boolean.class, new BooleanArgument()).argument(Long.TYPE, new LongArgument()).argument(Long.class, new LongArgument()).argument(Integer.TYPE, new IntegerArgument()).argument(Integer.class, new IntegerArgument()).argument(Short.TYPE, new ShortArgument()).argument(Short.class, new ShortArgument()).argument(Byte.TYPE, new ByteArgument()).argument(Byte.class, new ByteArgument()).argument(Double.TYPE, new DoubleArgument()).argument(Double.class, new DoubleArgument()).argument(Float.TYPE, new FloatArgument()).argument(Float.class, new FloatArgument()).argument(Character.TYPE, new CharacterArgument()).argument(Character.class, new CharacterArgument()).argument(BigInteger.class, new BigIntegerArgument()).argument(BigDecimal.class, new BigDecimalArgument()).argumentMultilevel(Duration.class, new DurationArgument()).argumentMultilevel(Period.class, new PeriodArgument()).argumentMultilevel(Instant.class, new InstantArgument()).argumentMultilevel(OffsetDateTime.class, new OffsetDateTimeArgument()).argumentMultilevel(ZonedDateTime.class, new ZonedDateTimeArgument()).argumentMultilevel(OffsetTime.class, new OffsetTimeArgument()).argumentMultilevel(LocalDate.class, new LocalDateArgument()).argumentMultilevel(LocalTime.class, new LocalTimeArgument()).argumentMultilevel(LocalDateTime.class, new LocalDateTimeArgument()).argumentMultilevel(Year.class, new YearArgument()).argumentMultilevel(YearMonth.class, new YearMonthArgument()).argumentMultilevel(MonthDay.class, new MonthDayArgument()).argumentMultilevel(ZoneOffset.class, new ZoneOffsetArgument()).argumentMultilevel(ZoneId.class, new ZoneIdArgument()).argumentMultilevel(JapaneseDate.class, JapaneseDateArgument.nativeFormat()).argumentMultilevel(JapaneseEra.class, new JapaneseEraArgument()).argumentMultilevel(HijrahDate.class, new HijrahDateArgument()).argumentMultilevel(MinguoDate.class, new MinguoDateArgument()).argumentMultilevel(ThaiBuddhistDate.class, new ThaiBuddhistDateArgument()).resultHandler(Boolean.TYPE, (sender, invocation, value) -> {}).resultHandler(Boolean.class, (sender, invocation, value) -> {}).redirectResult(Schematic.class, String.class, schematic -> schematic.join(System.lineSeparator())).redirectResult(RequiredPermissions.class, String.class, permissions -> permissions.join(System.lineSeparator())).redirectResult(LiteException.class, Object.class, LiteException::getResult).contextualBind(LiteInvocation.class, (sender, invocation) -> Result.ok(invocation.toLite())).contextualBind(LiteSender.class, (sender, invocation) -> Result.ok(invocation.sender())).contextualBind(senderType, (sender, invocation) -> Result.ok(sender)).annotatedBind(String[].class, Args.class, (invocation, parameter, annotation) -> invocation.arguments()).annotatedBind(List.class, Args.class, (invocation, parameter, annotation) -> Arrays.asList(invocation.arguments()));
    }
}
