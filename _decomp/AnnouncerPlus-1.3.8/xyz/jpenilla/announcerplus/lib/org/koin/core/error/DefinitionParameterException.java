// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.error;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/error/DefinitionParameterException;", "Ljava/lang/Exception;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Exception;", "str", "", "(Ljava/lang/String;)V", "koin-core" })
public final class DefinitionParameterException extends Exception
{
    public DefinitionParameterException(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        super(str);
    }
}
