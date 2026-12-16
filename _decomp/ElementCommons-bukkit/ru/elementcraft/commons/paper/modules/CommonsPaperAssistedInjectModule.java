// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.modules;

import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.assistedinject.ScanBlocksTaskFactory;
import kotlin.Metadata;
import ru.elementcraft.commons.universal.bootstrap.modules.AssistedInjectModule;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004""" }, d2 = { "Lru/elementcraft/commons/paper/modules/CommonsPaperAssistedInjectModule;", "Lru/elementcraft/commons/universal/bootstrap/modules/AssistedInjectModule;", "<init>", "()V", "paper" })
public final class CommonsPaperAssistedInjectModule extends AssistedInjectModule
{
    public CommonsPaperAssistedInjectModule() {
        final String packageName = ScanBlocksTaskFactory.class.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        final ClassLoader classLoader = ScanBlocksTaskFactory.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
        super(packageName, classLoader);
    }
}
