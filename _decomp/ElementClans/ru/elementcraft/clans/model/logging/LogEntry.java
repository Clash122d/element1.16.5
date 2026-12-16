// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.logging;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import java.time.Instant;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000"
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010	R\u0018\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\u000e\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/clans/model/logging/LogEntry;", "", "date", "Ljava/time/Instant;", "getDate", "()Ljava/time/Instant;", "fileName", "", "getFileName", "()Ljava/lang/String;", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "element-clans" })
public interface LogEntry
{
    @NotNull
    Instant getDate();
    
    @NotNull
    String getFileName();
    
    @NotNull
    Function0<String> getSerializer();
}
