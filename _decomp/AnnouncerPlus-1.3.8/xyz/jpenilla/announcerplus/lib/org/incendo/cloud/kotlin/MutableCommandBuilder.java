// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.TypedCommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlag;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutionHandler;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.extension.CommandBuildingExtensionsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\u000fBX\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013¢\u0006\u0004\b\u0007\u0010\u0014J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J,\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001e\u0010\u001b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0011J(\u0010\u001c\u001a\u00020\u00122\u001e\u0010\u001b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0011H\u0002J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J;\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J3\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001e\u001a\u00020\n2\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J+\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J3\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001e\u001a\u00020\n2\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J;\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J1\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\"*\u00020\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\"0$2\u0006\u0010\u0015\u001a\u0002H\"¢\u0006\u0002\u0010%J0\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\"*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\"0$2\u0006\u0010\u0015\u001a\u0002H\"H\u0086\u0004¢\u0006\u0002\u0010%J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010'\u001a\u00020(J\u001b\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\n\b\u0001\u0010\"\u0018\u0001*\u00028\u0000H\u0086\bJ\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000/J\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u000005J\u0014\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00106\u001a\u00020\nJ\u0014\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00106\u001a\u000207J\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000CJ&\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0DJ\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\u0010B\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030DJ\u001e\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\u0010B\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030DJU\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0H2%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0D\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013JU\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0H2%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0D\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J[\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\"0$2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0H2%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0D\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J[\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\"0$2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0H2%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0D\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013J \u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000C0JJ,\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\u0018\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0D0JJ$\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0016\u0010I\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030D0JJ7\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u000e\"\u00020\n¢\u0006\u0002\u0010KJ\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000MJ\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000OJ\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000MJ\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000MJM\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0H¢\u0006\u0002\u0010SJj\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\f2/\u0010T\u001a+\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020V0U\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0U0\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\u0010WJM\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0X¢\u0006\u0002\u0010YJM\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0001\u0010\"2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0D¢\u0006\u0002\u0010[J3\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\\R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R$\u0010'\u001a\u00020(2\u0006\u0010'\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R8\u0010-\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u0001002\u0010\u0010.\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u0001008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00106\u001a\u00020\n2\u0006\u00106\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010<\u001a\u0002072\u0006\u00106\u001a\u0002078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006]" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/kotlin/MutableCommandBuilder;", "C", "", "commandBuilder", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/Command$Builder;", "commandManager", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/CommandManager;", "<init>", "(Lorg/incendo/cloud/Command$Builder;Lorg/incendo/cloud/CommandManager;)V", "name", "", "description", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/description/Description;", "aliases", "", "(Ljava/lang/String;Lorg/incendo/cloud/description/Description;[Ljava/lang/String;Lorg/incendo/cloud/CommandManager;)V", "lambda", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lorg/incendo/cloud/description/Description;[Ljava/lang/String;Lorg/incendo/cloud/CommandManager;Lkotlin/jvm/functions/Function1;)V", "value", "getCommandBuilder", "()Lorg/incendo/cloud/Command$Builder;", "build", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/Command;", "mutate", "mutator", "onlyMutate", "copy", "literal", "register", "registerCopy", "meta", "T", "key", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/key/CloudKey;", "(Lorg/incendo/cloud/key/CloudKey;Ljava/lang/Object;)Lorg/incendo/cloud/kotlin/MutableCommandBuilder;", "to", "commandDescription", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/description/CommandDescription;", "getCommandDescription", "()Lorg/incendo/cloud/description/CommandDescription;", "setCommandDescription", "(Lorg/incendo/cloud/description/CommandDescription;)V", "senderType", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "Lxyz/jpenilla/announcerplus/lib/io/leangen/geantyref/TypeToken;", "getSenderType", "()Lio/leangen/geantyref/TypeToken;", "setSenderType", "(Lio/leangen/geantyref/TypeToken;)V", "Ljava/lang/Class;", "permission", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/permission/Permission;", "getPermission", "()Ljava/lang/String;", "setPermission", "(Ljava/lang/String;)V", "commandPermission", "getCommandPermission", "()Lorg/incendo/cloud/permission/Permission;", "setCommandPermission", "(Lorg/incendo/cloud/permission/Permission;)V", "argument", "component", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/component/CommandComponent;", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/component/CommandComponent$Builder;", "required", "optional", "parser", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ParserDescriptor;", "componentSupplier", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Ljava/lang/String;Lorg/incendo/cloud/description/Description;[Ljava/lang/String;)Lorg/incendo/cloud/kotlin/MutableCommandBuilder;", "handler", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/execution/CommandExecutionHandler;", "futureHandler", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/execution/CommandExecutionHandler$FutureCommandExecutionHandler;", "prependHandler", "appendHandler", "flag", "(Ljava/lang/String;[Ljava/lang/String;Lorg/incendo/cloud/description/Description;Lorg/incendo/cloud/parser/ParserDescriptor;)Lorg/incendo/cloud/kotlin/MutableCommandBuilder;", "builderModifier", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/flag/CommandFlag$Builder;", "Ljava/lang/Void;", "(Ljava/lang/String;[Ljava/lang/String;Lorg/incendo/cloud/description/Description;Lkotlin/jvm/functions/Function1;)Lorg/incendo/cloud/kotlin/MutableCommandBuilder;", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/component/TypedCommandComponent;", "(Ljava/lang/String;[Ljava/lang/String;Lorg/incendo/cloud/description/Description;Lorg/incendo/cloud/component/TypedCommandComponent;)Lorg/incendo/cloud/kotlin/MutableCommandBuilder;", "componentBuilder", "(Ljava/lang/String;[Ljava/lang/String;Lorg/incendo/cloud/description/Description;Lorg/incendo/cloud/component/CommandComponent$Builder;)Lorg/incendo/cloud/kotlin/MutableCommandBuilder;", "(Ljava/lang/String;[Ljava/lang/String;Lorg/incendo/cloud/description/Description;)Lorg/incendo/cloud/kotlin/MutableCommandBuilder;", "cloud-kotlin-extensions" })
@SourceDebugExtension({ "SMAP\nMutableCommandBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableCommandBuilder.kt\norg/incendo/cloud/kotlin/MutableCommandBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,663:1\n1#2:664\n*E\n" })
public final class MutableCommandBuilder<C>
{
    @NotNull
    private final CommandManager<C> commandManager;
    @NotNull
    private Command.Builder<C> commandBuilder;
    
    public MutableCommandBuilder(@NotNull final Command.Builder<C> commandBuilder, @NotNull final CommandManager<C> commandManager) {
        Intrinsics.checkNotNullParameter(commandBuilder, "commandBuilder");
        Intrinsics.checkNotNullParameter(commandManager, "commandManager");
        this.commandManager = commandManager;
        this.commandBuilder = commandBuilder;
    }
    
    @NotNull
    public final Command.Builder<C> getCommandBuilder() {
        return this.commandBuilder;
    }
    
    public MutableCommandBuilder(@NotNull final String name, @NotNull final Description description, @NotNull final String[] aliases, @NotNull final CommandManager<C> commandManager) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(commandManager, "commandManager");
        final Command.Builder<Object> commandBuilder = commandManager.commandBuilder(name, description, (String[])Arrays.copyOf(aliases, aliases.length));
        Intrinsics.checkNotNullExpressionValue(commandBuilder, "commandBuilder(...)");
        this(commandBuilder, (CommandManager<Object>)commandManager);
    }
    
    public MutableCommandBuilder(@NotNull final String name, @NotNull final Description description, @NotNull final String[] aliases, @NotNull final CommandManager<C> commandManager, @NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(commandManager, "commandManager");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        this(name, description, aliases, commandManager);
        lambda.invoke(this);
    }
    
    @NotNull
    public final Command<C> build() {
        final Command<C> build = this.commandBuilder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }
    
    @NotNull
    public final Command<C> build(@NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        lambda.invoke(this);
        final Command<C> build = this.commandBuilder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }
    
    @NotNull
    public final MutableCommandBuilder<C> mutate(@NotNull final Function1<? super Command.Builder<C>, Command.Builder<C>> mutator) {
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        this.commandBuilder = mutator.invoke(this.commandBuilder);
        return this;
    }
    
    private final void onlyMutate(final Function1<? super Command.Builder<C>, Command.Builder<C>> mutator) {
        this.mutate(mutator);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> copy() {
        return new MutableCommandBuilder<C>(this.commandBuilder, this.commandManager);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> copy(@NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        final MutableCommandBuilder $this$copy_u24lambda_u240 = this.copy();
        final int n = 0;
        lambda.invoke($this$copy_u24lambda_u240);
        return $this$copy_u24lambda_u240;
    }
    
    @NotNull
    public final MutableCommandBuilder<C> copy(@NotNull final String literal, @NotNull final Description description, @NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(literal, "literal");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        final MutableCommandBuilder $this$copy_u24lambda_u241;
        final MutableCommandBuilder<C> mutableCommandBuilder = $this$copy_u24lambda_u241 = this.copy();
        final int n = 0;
        $this$copy_u24lambda_u241.literal(literal, description, new String[0]);
        lambda.invoke($this$copy_u24lambda_u241);
        return mutableCommandBuilder;
    }
    
    @NotNull
    public final MutableCommandBuilder<C> copy(@NotNull final String literal, @NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(literal, "literal");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        final MutableCommandBuilder $this$copy_u24lambda_u242;
        final MutableCommandBuilder<C> mutableCommandBuilder = $this$copy_u24lambda_u242 = this.copy();
        final int n = 0;
        literal$default($this$copy_u24lambda_u242, literal, null, new String[0], 2, null);
        lambda.invoke($this$copy_u24lambda_u242);
        return mutableCommandBuilder;
    }
    
    @NotNull
    public final MutableCommandBuilder<C> register() {
        final MutableCommandBuilder $this$register_u24lambda_u243 = this;
        final int n = 0;
        CommandBuildingExtensionsKt.command($this$register_u24lambda_u243.commandManager, $this$register_u24lambda_u243);
        return this;
    }
    
    @NotNull
    public final MutableCommandBuilder<C> registerCopy(@NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        return this.copy(lambda).register();
    }
    
    @NotNull
    public final MutableCommandBuilder<C> registerCopy(@NotNull final String literal, @NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(literal, "literal");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        return this.copy(literal, lambda).register();
    }
    
    @NotNull
    public final MutableCommandBuilder<C> registerCopy(@NotNull final String literal, @NotNull final Description description, @NotNull final Function1<? super MutableCommandBuilder<C>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(literal, "literal");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        return this.copy(literal, description, lambda).register();
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> meta(@NotNull final CloudKey<T> key, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.mutate(MutableCommandBuilder::meta$lambda$4);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> to(@NotNull final CloudKey<T> $this$to, @NotNull final T value) {
        Intrinsics.checkNotNullParameter($this$to, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.meta((CloudKey<Object>)$this$to, value);
    }
    
    @NotNull
    public final CommandDescription getCommandDescription() {
        final CommandDescription commandDescription = this.commandBuilder.commandDescription();
        Intrinsics.checkNotNullExpressionValue(commandDescription, "commandDescription(...)");
        return commandDescription;
    }
    
    public final void setCommandDescription(@NotNull final CommandDescription commandDescription) {
        Intrinsics.checkNotNullParameter(commandDescription, "commandDescription");
        this.onlyMutate(MutableCommandBuilder::_set_commandDescription_$lambda$5);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> commandDescription(@NotNull final CommandDescription commandDescription) {
        Intrinsics.checkNotNullParameter(commandDescription, "commandDescription");
        return this.mutate(MutableCommandBuilder::commandDescription$lambda$6);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> senderType(@NotNull final KClass<? extends C> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.mutate(MutableCommandBuilder::senderType$lambda$7);
    }
    
    @Nullable
    public final TypeToken<? extends C> getSenderType() {
        return this.commandBuilder.senderType();
    }
    
    public final void setSenderType(@Nullable final TypeToken<? extends C> type) {
        if (type == null) {
            throw new UnsupportedOperationException("Cannot set a null sender type");
        }
        this.onlyMutate(MutableCommandBuilder::_set_senderType_$lambda$8);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> senderType(@NotNull final Class<? extends C> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.mutate(MutableCommandBuilder::senderType$lambda$9);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> permission(@NotNull final String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return this.mutate(MutableCommandBuilder::permission$lambda$10);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> permission(@NotNull final Permission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return this.mutate(MutableCommandBuilder::permission$lambda$11);
    }
    
    @NotNull
    public final String getPermission() {
        return this.commandBuilder.commandPermission().toString();
    }
    
    public final void setPermission(@NotNull final String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.onlyMutate(MutableCommandBuilder::_set_permission_$lambda$12);
    }
    
    @NotNull
    public final Permission getCommandPermission() {
        final Permission commandPermission = this.commandBuilder.commandPermission();
        Intrinsics.checkNotNullExpressionValue(commandPermission, "commandPermission(...)");
        return commandPermission;
    }
    
    public final void setCommandPermission(@NotNull final Permission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.onlyMutate(MutableCommandBuilder::_set_commandPermission_$lambda$13);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> argument(@NotNull final CommandComponent<C> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return this.mutate(MutableCommandBuilder::argument$lambda$14);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> argument(@NotNull final CommandComponent.Builder<C, T> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return this.mutate(MutableCommandBuilder::argument$lambda$15);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> required(@NotNull final CommandComponent.Builder<C, ?> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return this.mutate(MutableCommandBuilder::required$lambda$16);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> optional(@NotNull final CommandComponent.Builder<C, ?> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return this.mutate(MutableCommandBuilder::optional$lambda$17);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> required(@NotNull final String name, @NotNull final ParserDescriptor<C, T> parser, @NotNull final Function1<? super CommandComponent.Builder<C, T>, Unit> mutator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        final CommandComponent.Builder<C, T> builder = CommandComponent.builder(name, (ParserDescriptor<? super C, T>)parser);
        mutator.invoke((CommandComponent.Builder<Object, T>)builder);
        final CommandComponent.Builder<C, T> builder2 = builder;
        Intrinsics.checkNotNullExpressionValue(builder2, "also(...)");
        return this.argument(builder2);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> optional(@NotNull final String name, @NotNull final ParserDescriptor<C, T> parser, @NotNull final Function1<? super CommandComponent.Builder<C, T>, Unit> mutator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        final CommandComponent.Builder<C, T> optional = CommandComponent.builder(name, (ParserDescriptor<? super C, T>)parser).optional();
        mutator.invoke(optional);
        final CommandComponent.Builder<C, T> builder = optional;
        Intrinsics.checkNotNullExpressionValue(builder, "also(...)");
        return this.argument(builder);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> required(@NotNull final CloudKey<T> name, @NotNull final ParserDescriptor<C, T> parser, @NotNull final Function1<? super CommandComponent.Builder<C, T>, Unit> mutator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        final CommandComponent.Builder<C, T> builder = CommandComponent.builder(name, (ParserDescriptor<? super C, T>)parser);
        mutator.invoke((CommandComponent.Builder<Object, T>)builder);
        final CommandComponent.Builder<C, T> builder2 = builder;
        Intrinsics.checkNotNullExpressionValue(builder2, "also(...)");
        return this.argument(builder2);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> optional(@NotNull final CloudKey<T> name, @NotNull final ParserDescriptor<C, T> parser, @NotNull final Function1<? super CommandComponent.Builder<C, T>, Unit> mutator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        final CommandComponent.Builder<C, T> optional = CommandComponent.builder(name, (ParserDescriptor<? super C, T>)parser).optional();
        mutator.invoke(optional);
        final CommandComponent.Builder<C, T> builder = optional;
        Intrinsics.checkNotNullExpressionValue(builder, "also(...)");
        return this.argument(builder);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> argument(@NotNull final Function0<? extends CommandComponent<C>> componentSupplier) {
        Intrinsics.checkNotNullParameter(componentSupplier, "componentSupplier");
        return this.argument((CommandComponent<C>)componentSupplier.invoke());
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> required(@NotNull final Function0<? extends CommandComponent.Builder<C, T>> componentSupplier) {
        Intrinsics.checkNotNullParameter(componentSupplier, "componentSupplier");
        return this.mutate(MutableCommandBuilder::required$lambda$22);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> optional(@NotNull final Function0<? extends CommandComponent.Builder<C, ?>> componentSupplier) {
        Intrinsics.checkNotNullParameter(componentSupplier, "componentSupplier");
        return this.optional((CommandComponent.Builder<C, ?>)componentSupplier.invoke());
    }
    
    @NotNull
    public final MutableCommandBuilder<C> literal(@NotNull final String name, @NotNull final Description description, @NotNull final String... aliases) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        return this.mutate(MutableCommandBuilder::literal$lambda$23);
    }
    
    public static /* synthetic */ MutableCommandBuilder literal$default(final MutableCommandBuilder mutableCommandBuilder, final String name, Description empty, final String[] aliases, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            empty = Description.empty();
        }
        return mutableCommandBuilder.literal(name, empty, aliases);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> handler(@NotNull final CommandExecutionHandler<C> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return this.mutate(MutableCommandBuilder::handler$lambda$24);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> futureHandler(@NotNull final CommandExecutionHandler.FutureCommandExecutionHandler<C> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return this.mutate(MutableCommandBuilder::futureHandler$lambda$25);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> prependHandler(@NotNull final CommandExecutionHandler<C> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return this.mutate(MutableCommandBuilder::prependHandler$lambda$26);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> appendHandler(@NotNull final CommandExecutionHandler<C> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return this.mutate(MutableCommandBuilder::appendHandler$lambda$27);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> flag(@NotNull final String name, @NotNull final String[] aliases, @NotNull final Description description, @NotNull final ParserDescriptor<C, T> parser) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(parser, "parser");
        return this.mutate(MutableCommandBuilder::flag$lambda$28);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> flag(@NotNull final String name, @NotNull final String[] aliases, @NotNull final Description description, @NotNull final Function1<? super CommandFlag.Builder<C, Void>, CommandFlag.Builder<C, T>> builderModifier) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(builderModifier, "builderModifier");
        return this.mutate(MutableCommandBuilder::flag$lambda$29);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> flag(@NotNull final String name, @NotNull final String[] aliases, @NotNull final Description description, @NotNull final TypedCommandComponent<C, T> component) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(component, "component");
        return this.mutate(MutableCommandBuilder::flag$lambda$30);
    }
    
    @NotNull
    public final <T> MutableCommandBuilder<C> flag(@NotNull final String name, @NotNull final String[] aliases, @NotNull final Description description, @NotNull final CommandComponent.Builder<C, T> componentBuilder) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(componentBuilder, "componentBuilder");
        return this.mutate(MutableCommandBuilder::flag$lambda$31);
    }
    
    @NotNull
    public final MutableCommandBuilder<C> flag(@NotNull final String name, @NotNull final String[] aliases, @NotNull final Description description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(description, "description");
        return this.mutate(MutableCommandBuilder::flag$lambda$32);
    }
    
    private static final Command.Builder meta$lambda$4(final CloudKey $key, final Object $value, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($key, "$key");
        Intrinsics.checkNotNullParameter($value, "$value");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder<Object> meta = it.meta($key, $value);
        Intrinsics.checkNotNullExpressionValue(meta, "meta(...)");
        return meta;
    }
    
    private static final Command.Builder _set_commandDescription_$lambda$5(final CommandDescription $commandDescription, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($commandDescription, "$commandDescription");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder commandDescription = it.commandDescription($commandDescription);
        Intrinsics.checkNotNullExpressionValue(commandDescription, "commandDescription(...)");
        return commandDescription;
    }
    
    private static final Command.Builder commandDescription$lambda$6(final CommandDescription $commandDescription, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($commandDescription, "$commandDescription");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder commandDescription = it.commandDescription($commandDescription);
        Intrinsics.checkNotNullExpressionValue(commandDescription, "commandDescription(...)");
        return commandDescription;
    }
    
    private static final Command.Builder senderType$lambda$7(final KClass $type, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($type, "$type");
        Intrinsics.checkNotNullParameter(it, "it");
        return CommandBuildingExtensionsKt.senderType((Command.Builder<Object>)it, $type);
    }
    
    private static final Command.Builder _set_senderType_$lambda$8(final TypeToken $type, final Command.Builder it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder senderType = it.senderType($type);
        Intrinsics.checkNotNullExpressionValue(senderType, "senderType(...)");
        return senderType;
    }
    
    private static final Command.Builder senderType$lambda$9(final Class $type, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($type, "$type");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder senderType = it.senderType($type);
        Intrinsics.checkNotNullExpressionValue(senderType, "senderType(...)");
        return senderType;
    }
    
    private static final Command.Builder permission$lambda$10(final String $permission, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($permission, "$permission");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder permission = it.permission($permission);
        Intrinsics.checkNotNullExpressionValue(permission, "permission(...)");
        return permission;
    }
    
    private static final Command.Builder permission$lambda$11(final Permission $permission, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($permission, "$permission");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder permission = it.permission($permission);
        Intrinsics.checkNotNullExpressionValue(permission, "permission(...)");
        return permission;
    }
    
    private static final Command.Builder _set_permission_$lambda$12(final String $permission, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($permission, "$permission");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder permission = it.permission($permission);
        Intrinsics.checkNotNullExpressionValue(permission, "permission(...)");
        return permission;
    }
    
    private static final Command.Builder _set_commandPermission_$lambda$13(final Permission $permission, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($permission, "$permission");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder permission = it.permission($permission);
        Intrinsics.checkNotNullExpressionValue(permission, "permission(...)");
        return permission;
    }
    
    private static final Command.Builder argument$lambda$14(final CommandComponent $component, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($component, "$component");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder argument = it.argument($component);
        Intrinsics.checkNotNullExpressionValue(argument, "argument(...)");
        return argument;
    }
    
    private static final Command.Builder argument$lambda$15(final CommandComponent.Builder $component, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($component, "$component");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder argument = it.argument($component);
        Intrinsics.checkNotNullExpressionValue(argument, "argument(...)");
        return argument;
    }
    
    private static final Command.Builder required$lambda$16(final CommandComponent.Builder $component, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($component, "$component");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder required = it.required($component);
        Intrinsics.checkNotNullExpressionValue(required, "required(...)");
        return required;
    }
    
    private static final Command.Builder optional$lambda$17(final CommandComponent.Builder $component, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($component, "$component");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder optional = it.optional($component);
        Intrinsics.checkNotNullExpressionValue(optional, "optional(...)");
        return optional;
    }
    
    private static final Unit required$lambda$18(final CommandComponent.Builder <this>) {
        Intrinsics.checkNotNullParameter(<this>, "<this>");
        return Unit.INSTANCE;
    }
    
    private static final Unit optional$lambda$19(final CommandComponent.Builder <this>) {
        Intrinsics.checkNotNullParameter(<this>, "<this>");
        return Unit.INSTANCE;
    }
    
    private static final Unit required$lambda$20(final CommandComponent.Builder <this>) {
        Intrinsics.checkNotNullParameter(<this>, "<this>");
        return Unit.INSTANCE;
    }
    
    private static final Unit optional$lambda$21(final CommandComponent.Builder <this>) {
        Intrinsics.checkNotNullParameter(<this>, "<this>");
        return Unit.INSTANCE;
    }
    
    private static final Command.Builder required$lambda$22(final Function0 $componentSupplier, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($componentSupplier, "$componentSupplier");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder required = it.required($componentSupplier.invoke());
        Intrinsics.checkNotNullExpressionValue(required, "required(...)");
        return required;
    }
    
    private static final Command.Builder literal$lambda$23(final String $name, final Description $description, final String[] $aliases, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter($aliases, "$aliases");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder literal = it.literal($name, $description, (String[])Arrays.copyOf($aliases, $aliases.length));
        Intrinsics.checkNotNullExpressionValue(literal, "literal(...)");
        return literal;
    }
    
    private static final Command.Builder handler$lambda$24(final CommandExecutionHandler $handler, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($handler, "$handler");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder handler = it.handler($handler);
        Intrinsics.checkNotNullExpressionValue(handler, "handler(...)");
        return handler;
    }
    
    private static final Command.Builder futureHandler$lambda$25(final CommandExecutionHandler.FutureCommandExecutionHandler $handler, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($handler, "$handler");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder futureHandler = it.futureHandler($handler);
        Intrinsics.checkNotNullExpressionValue(futureHandler, "futureHandler(...)");
        return futureHandler;
    }
    
    private static final Command.Builder prependHandler$lambda$26(final CommandExecutionHandler $handler, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($handler, "$handler");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder prependHandler = it.prependHandler($handler);
        Intrinsics.checkNotNullExpressionValue(prependHandler, "prependHandler(...)");
        return prependHandler;
    }
    
    private static final Command.Builder appendHandler$lambda$27(final CommandExecutionHandler $handler, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($handler, "$handler");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder appendHandler = it.appendHandler($handler);
        Intrinsics.checkNotNullExpressionValue(appendHandler, "appendHandler(...)");
        return appendHandler;
    }
    
    private static final Command.Builder flag$lambda$28(final MutableCommandBuilder this$0, final String $name, final String[] $aliases, final Description $description, final ParserDescriptor $parser, final Command.Builder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter($aliases, "$aliases");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter($parser, "$parser");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder<Object> flag = it.flag(this$0.commandManager.flagBuilder($name).withAliases((String[])Arrays.copyOf($aliases, $aliases.length)).withDescription($description).withComponent((ParserDescriptor<? super C, Object>)$parser).build());
        Intrinsics.checkNotNullExpressionValue(flag, "flag(...)");
        return flag;
    }
    
    private static final Command.Builder flag$lambda$29(final Function1 $builderModifier, final MutableCommandBuilder this$0, final String $name, final String[] $aliases, final Description $description, final Command.Builder it) {
        Intrinsics.checkNotNullParameter($builderModifier, "$builderModifier");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter($aliases, "$aliases");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter(it, "it");
        final CommandFlag.Builder<C, Void> withDescription = this$0.commandManager.flagBuilder($name).withAliases((String[])Arrays.copyOf($aliases, $aliases.length)).withDescription($description);
        Intrinsics.checkNotNullExpressionValue(withDescription, "withDescription(...)");
        final Command.Builder flag = it.flag($builderModifier.invoke(withDescription).build());
        Intrinsics.checkNotNullExpressionValue(flag, "flag(...)");
        return flag;
    }
    
    private static final Command.Builder flag$lambda$30(final MutableCommandBuilder this$0, final String $name, final String[] $aliases, final Description $description, final TypedCommandComponent $component, final Command.Builder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter($aliases, "$aliases");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter($component, "$component");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder<Object> flag = it.flag(this$0.commandManager.flagBuilder($name).withAliases((String[])Arrays.copyOf($aliases, $aliases.length)).withDescription($description).withComponent((TypedCommandComponent<C, Object>)$component).build());
        Intrinsics.checkNotNullExpressionValue(flag, "flag(...)");
        return flag;
    }
    
    private static final Command.Builder flag$lambda$31(final MutableCommandBuilder this$0, final String $name, final String[] $aliases, final Description $description, final CommandComponent.Builder $componentBuilder, final Command.Builder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter($aliases, "$aliases");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter($componentBuilder, "$componentBuilder");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder<Object> flag = it.flag(this$0.commandManager.flagBuilder($name).withAliases((String[])Arrays.copyOf($aliases, $aliases.length)).withDescription($description).withComponent((CommandComponent.Builder<C, Object>)$componentBuilder).build());
        Intrinsics.checkNotNullExpressionValue(flag, "flag(...)");
        return flag;
    }
    
    private static final Command.Builder flag$lambda$32(final MutableCommandBuilder this$0, final String $name, final String[] $aliases, final Description $description, final Command.Builder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter($aliases, "$aliases");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter(it, "it");
        final Command.Builder<Object> flag = it.flag(this$0.commandManager.flagBuilder($name).withAliases((String[])Arrays.copyOf($aliases, $aliases.length)).withDescription($description).build());
        Intrinsics.checkNotNullExpressionValue(flag, "flag(...)");
        return flag;
    }
}
