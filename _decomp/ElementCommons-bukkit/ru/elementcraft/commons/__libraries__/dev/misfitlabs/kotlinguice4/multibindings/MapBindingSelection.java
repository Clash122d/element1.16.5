// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.Lazy;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\u001f\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\b¢\u0006\u0002\u0010\nJ\u0013\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\b\u0010V\u001a\u00020WH\u0016R¸\u0001\u0010\u000b\u001a\u009e\u0001\u0012H\u0012F\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\r \u0010*\"\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\r\u0018\u00010\f0\f \u0010*N\u0012H\u0012F\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\r \u0010*\"\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\r\u0018\u00010\f0\f\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R¸\u0001\u0010\u0015\u001a\u009e\u0001\u0012H\u0012F\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\u000f \u0010*\"\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\u000f\u0018\u00010\f0\f \u0010*N\u0012H\u0012F\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\u000f \u0010*\"\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\u000f\u0018\u00010\f0\f\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0012R \u0001\u0010\u0018\u001a\u0086\u0001\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\f \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\f\u0018\u00010\t0\t \u0010*B\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\f \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\f\u0018\u00010\t0\t\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0019\u0010\u0012R\u0087\u0001\u0010\u001b\u001an\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0018\u00010\t0\t \u0010*6\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0018\u00010\t0\t\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001c\u0010\u0012R \u0001\u0010\u001e\u001a\u0086\u0001\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u001f \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u001f\u0018\u00010\t0\t \u0010*B\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u001f \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u001f\u0018\u00010\t0\t\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b \u0010\u0012R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u0087\u0001\u0010#\u001an\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001f \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001f\u0018\u00010\t0\t \u0010*6\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001f \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001f\u0018\u00010\t0\t\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0014\u001a\u0004\b$\u0010\u0012R¸\u0001\u0010&\u001a\u009e\u0001\u0012H\u0012F\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\r \u0010*\"\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\r\u0018\u00010'0' \u0010*N\u0012H\u0012F\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\r \u0010*\"\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\r\u0018\u00010'0'\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0014\u001a\u0004\b(\u0010\u0012R¸\u0001\u0010*\u001a\u009e\u0001\u0012H\u0012F\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\u000f \u0010*\"\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\u000f\u0018\u00010'0' \u0010*N\u0012H\u0012F\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\u000f \u0010*\"\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e0\u000f\u0018\u00010'0'\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0014\u001a\u0004\b+\u0010\u0012R \u0001\u0010-\u001a\u0086\u0001\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0' \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0'\u0018\u00010.0. \u0010*B\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0' \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0'\u0018\u00010.0.\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0014\u001a\u0004\b/\u0010\u0012R\u0087\u0001\u00101\u001an\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0018\u00010.0. \u0010*6\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0018\u00010.0.\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u0014\u001a\u0004\b2\u0010\u0012R \u0001\u00104\u001a\u0086\u0001\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r05 \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r05\u0018\u00010.0. \u0010*B\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r05 \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r05\u0018\u00010.0.\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0014\u001a\u0004\b6\u0010\u0012R\u0087\u0001\u00108\u001an\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000105 \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000105\u0018\u00010.0. \u0010*6\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000105 \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000105\u0018\u00010.0.\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0014\u001a\u0004\b9\u0010\u0012R \u0001\u0010;\u001a\u0086\u0001\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0' \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0'\u0018\u00010.0. \u0010*B\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0' \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0'\u0018\u00010.0.\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0014\u001a\u0004\b<\u0010\u0012R\u0087\u0001\u0010>\u001an\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f\u0018\u00010.0. \u0010*6\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f\u0018\u00010.0.\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u0014\u001a\u0004\b?\u0010\u0012R \u0001\u0010A\u001a\u0086\u0001\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f05 \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f05\u0018\u00010.0. \u0010*B\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f05 \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f05\u0018\u00010.0.\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0014\u001a\u0004\bB\u0010\u0012R \u0001\u0010D\u001a\u0086\u0001\u0012<\u0012:\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000e \u0010*\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000e\u0018\u00010505 \u0010*B\u0012<\u0012:\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000e \u0010*\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000e\u0018\u00010505\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u0014\u001a\u0004\bE\u0010\u0012R \u0001\u0010G\u001a\u0086\u0001\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\f \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\f\u0018\u00010\t0\t \u0010*B\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\f \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\f\u0018\u00010\t0\t\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u0014\u001a\u0004\bH\u0010\u0012R\u0087\u0001\u0010J\u001an\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f\u0018\u00010\t0\t \u0010*6\u00120\u0012.\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f \u0010*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f\u0018\u00010\t0\t\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0014\u001a\u0004\bK\u0010\u0012R \u0001\u0010M\u001a\u0086\u0001\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u001f \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u001f\u0018\u00010\t0\t \u0010*B\u0012<\u0012:\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u001f \u0010*\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u001f\u0018\u00010\t0\t\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u0014\u001a\u0004\bN\u0010\u0012R \u0001\u0010P\u001a\u0086\u0001\u0012<\u0012:\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000e \u0010*\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000e\u0018\u00010\u001f0\u001f \u0010*B\u0012<\u0012:\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000e \u0010*\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000e\u0018\u00010\u001f0\u001f\u0018\u00010\b0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u0014\u001a\u0004\bQ\u0010\u0012R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/MapBindingSelection;", "K", "V", "", "keyType", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "valueType", "mapKey", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "", "(Lcom/google/inject/TypeLiteral;Lcom/google/inject/TypeLiteral;Lcom/google/inject/Key;)V", "collectionOfJakartaProviderOfEntryOfProviderKey", "", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "kotlin.jvm.PlatformType", "getCollectionOfJakartaProviderOfEntryOfProviderKey", "()Lcom/google/inject/Key;", "collectionOfJakartaProviderOfEntryOfProviderKey$delegate", "Lkotlin/Lazy;", "collectionOfProviderOfEntryOfProviderKey", "getCollectionOfProviderOfEntryOfProviderKey", "collectionOfProviderOfEntryOfProviderKey$delegate", "jakartaProviderCollectionMultimapKey", "getJakartaProviderCollectionMultimapKey", "jakartaProviderCollectionMultimapKey$delegate", "jakartaProviderMapKey", "getJakartaProviderMapKey", "jakartaProviderMapKey$delegate", "jakartaProviderSetMultimapKey", "", "getJakartaProviderSetMultimapKey", "jakartaProviderSetMultimapKey$delegate", "getMapKey", "multimapKey", "getMultimapKey", "multimapKey$delegate", "mutableCollectionOfJakartaProviderOfEntryOfProviderKey", "", "getMutableCollectionOfJakartaProviderOfEntryOfProviderKey", "mutableCollectionOfJakartaProviderOfEntryOfProviderKey$delegate", "mutableCollectionOfProviderOfEntryOfProviderKey", "getMutableCollectionOfProviderOfEntryOfProviderKey", "mutableCollectionOfProviderOfEntryOfProviderKey$delegate", "mutableJakartaProviderCollectionMultimapKey", "", "getMutableJakartaProviderCollectionMultimapKey", "mutableJakartaProviderCollectionMultimapKey$delegate", "mutableJakartaProviderMapKey", "getMutableJakartaProviderMapKey", "mutableJakartaProviderMapKey$delegate", "mutableJakartaProviderSetMultimapKey", "", "getMutableJakartaProviderSetMultimapKey", "mutableJakartaProviderSetMultimapKey$delegate", "mutableMultimapKey", "getMutableMultimapKey", "mutableMultimapKey$delegate", "mutableProviderCollectionMultimapKey", "getMutableProviderCollectionMultimapKey", "mutableProviderCollectionMultimapKey$delegate", "mutableProviderMapKey", "getMutableProviderMapKey", "mutableProviderMapKey$delegate", "mutableProviderSetMultimapKey", "getMutableProviderSetMultimapKey", "mutableProviderSetMultimapKey$delegate", "mutableSetOfEntryOfJakartaProviderKey", "getMutableSetOfEntryOfJakartaProviderKey", "mutableSetOfEntryOfJakartaProviderKey$delegate", "providerCollectionMultimapKey", "getProviderCollectionMultimapKey", "providerCollectionMultimapKey$delegate", "providerMapKey", "getProviderMapKey", "providerMapKey$delegate", "providerSetMultimapKey", "getProviderSetMultimapKey", "providerSetMultimapKey$delegate", "setOfEntryOfJakartaProviderKey", "getSetOfEntryOfJakartaProviderKey", "setOfEntryOfJakartaProviderKey$delegate", "equals", "", "other", "hashCode", "", "kotlin-guice" })
public final class MapBindingSelection<K, V>
{
    private final Lazy providerMapKey$delegate;
    private final Lazy mutableProviderMapKey$delegate;
    private final Lazy jakartaProviderMapKey$delegate;
    private final Lazy mutableJakartaProviderMapKey$delegate;
    private final Lazy setOfEntryOfJakartaProviderKey$delegate;
    private final Lazy mutableSetOfEntryOfJakartaProviderKey$delegate;
    private final Lazy collectionOfProviderOfEntryOfProviderKey$delegate;
    private final Lazy mutableCollectionOfProviderOfEntryOfProviderKey$delegate;
    private final Lazy collectionOfJakartaProviderOfEntryOfProviderKey$delegate;
    private final Lazy mutableCollectionOfJakartaProviderOfEntryOfProviderKey$delegate;
    private final Lazy multimapKey$delegate;
    private final Lazy mutableMultimapKey$delegate;
    private final Lazy providerSetMultimapKey$delegate;
    private final Lazy mutableProviderSetMultimapKey$delegate;
    private final Lazy jakartaProviderSetMultimapKey$delegate;
    private final Lazy mutableJakartaProviderSetMultimapKey$delegate;
    private final Lazy providerCollectionMultimapKey$delegate;
    private final Lazy mutableProviderCollectionMultimapKey$delegate;
    private final Lazy jakartaProviderCollectionMultimapKey$delegate;
    private final Lazy mutableJakartaProviderCollectionMultimapKey$delegate;
    private final TypeLiteral<K> keyType;
    private final TypeLiteral<V> valueType;
    @NotNull
    private final Key<Map<K, V>> mapKey;
    
    public final Key<Map<K, Provider<V>>> getProviderMapKey() {
        return this.providerMapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Provider<V>>> getMutableProviderMapKey() {
        return this.mutableProviderMapKey$delegate.getValue();
    }
    
    public final Key<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> getJakartaProviderMapKey() {
        return this.jakartaProviderMapKey$delegate.getValue();
    }
    
    public final Key<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> getMutableJakartaProviderMapKey() {
        return this.mutableJakartaProviderMapKey$delegate.getValue();
    }
    
    public final Key<Set<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getSetOfEntryOfJakartaProviderKey() {
        return this.setOfEntryOfJakartaProviderKey$delegate.getValue();
    }
    
    public final Key<Set<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getMutableSetOfEntryOfJakartaProviderKey() {
        return this.mutableSetOfEntryOfJakartaProviderKey$delegate.getValue();
    }
    
    public final Key<Collection<Provider<Map.Entry<K, Provider<V>>>>> getCollectionOfProviderOfEntryOfProviderKey() {
        return this.collectionOfProviderOfEntryOfProviderKey$delegate.getValue();
    }
    
    public final Key<Collection<Provider<Map.Entry<K, Provider<V>>>>> getMutableCollectionOfProviderOfEntryOfProviderKey() {
        return this.mutableCollectionOfProviderOfEntryOfProviderKey$delegate.getValue();
    }
    
    public final Key<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<Map.Entry<K, Provider<V>>>>> getCollectionOfJakartaProviderOfEntryOfProviderKey() {
        return this.collectionOfJakartaProviderOfEntryOfProviderKey$delegate.getValue();
    }
    
    public final Key<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<Map.Entry<K, Provider<V>>>>> getMutableCollectionOfJakartaProviderOfEntryOfProviderKey() {
        return this.mutableCollectionOfJakartaProviderOfEntryOfProviderKey$delegate.getValue();
    }
    
    public final Key<Map<K, Set<V>>> getMultimapKey() {
        return this.multimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Set<V>>> getMutableMultimapKey() {
        return this.mutableMultimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Set<Provider<V>>>> getProviderSetMultimapKey() {
        return this.providerSetMultimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Set<Provider<V>>>> getMutableProviderSetMultimapKey() {
        return this.mutableProviderSetMultimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getJakartaProviderSetMultimapKey() {
        return this.jakartaProviderSetMultimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getMutableJakartaProviderSetMultimapKey() {
        return this.mutableJakartaProviderSetMultimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Collection<Provider<V>>>> getProviderCollectionMultimapKey() {
        return this.providerCollectionMultimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Collection<Provider<V>>>> getMutableProviderCollectionMultimapKey() {
        return this.mutableProviderCollectionMultimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getJakartaProviderCollectionMultimapKey() {
        return this.jakartaProviderCollectionMultimapKey$delegate.getValue();
    }
    
    public final Key<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getMutableJakartaProviderCollectionMultimapKey() {
        return this.mutableJakartaProviderCollectionMultimapKey$delegate.getValue();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (Intrinsics.areEqual((other != null) ? other.getClass() : null, this.getClass()) ^ true) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type dev.misfitlabs.kotlinguice4.multibindings.MapBindingSelection<*, *>");
        }
        final MapBindingSelection mapBindingSelection = (MapBindingSelection)other;
        return !(Intrinsics.areEqual(this.mapKey, ((MapBindingSelection)other).mapKey) ^ true);
    }
    
    @Override
    public int hashCode() {
        return this.mapKey.hashCode();
    }
    
    @NotNull
    public final Key<Map<K, V>> getMapKey() {
        return this.mapKey;
    }
    
    public MapBindingSelection(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType, @NotNull final Key<Map<K, V>> mapKey) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(mapKey, "mapKey");
        this.keyType = keyType;
        this.valueType = valueType;
        this.mapKey = mapKey;
        this.providerMapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$providerMapKey.MapBindingSelection$providerMapKey$2(this));
        this.mutableProviderMapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableProviderMapKey.MapBindingSelection$mutableProviderMapKey$2(this));
        this.jakartaProviderMapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$jakartaProviderMapKey.MapBindingSelection$jakartaProviderMapKey$2(this));
        this.mutableJakartaProviderMapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableJakartaProviderMapKey.MapBindingSelection$mutableJakartaProviderMapKey$2(this));
        this.setOfEntryOfJakartaProviderKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$setOfEntryOfJakartaProviderKey.MapBindingSelection$setOfEntryOfJakartaProviderKey$2(this));
        this.mutableSetOfEntryOfJakartaProviderKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableSetOfEntryOfJakartaProviderKey.MapBindingSelection$mutableSetOfEntryOfJakartaProviderKey$2(this));
        this.collectionOfProviderOfEntryOfProviderKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$collectionOfProviderOfEntryOfProviderKey.MapBindingSelection$collectionOfProviderOfEntryOfProviderKey$2(this));
        this.mutableCollectionOfProviderOfEntryOfProviderKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableCollectionOfProviderOfEntryOfProviderKey.MapBindingSelection$mutableCollectionOfProviderOfEntryOfProviderKey$2(this));
        this.collectionOfJakartaProviderOfEntryOfProviderKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$collectionOfJakartaProviderOfEntryOfProviderKey.MapBindingSelection$collectionOfJakartaProviderOfEntryOfProviderKey$2(this));
        this.mutableCollectionOfJakartaProviderOfEntryOfProviderKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableCollectionOfJakartaProviderOfEntryOfProviderKey.MapBindingSelection$mutableCollectionOfJakartaProviderOfEntryOfProviderKey$2(this));
        this.multimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$multimapKey.MapBindingSelection$multimapKey$2(this));
        this.mutableMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableMultimapKey.MapBindingSelection$mutableMultimapKey$2(this));
        this.providerSetMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$providerSetMultimapKey.MapBindingSelection$providerSetMultimapKey$2(this));
        this.mutableProviderSetMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableProviderSetMultimapKey.MapBindingSelection$mutableProviderSetMultimapKey$2(this));
        this.jakartaProviderSetMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$jakartaProviderSetMultimapKey.MapBindingSelection$jakartaProviderSetMultimapKey$2(this));
        this.mutableJakartaProviderSetMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableJakartaProviderSetMultimapKey.MapBindingSelection$mutableJakartaProviderSetMultimapKey$2(this));
        this.providerCollectionMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$providerCollectionMultimapKey.MapBindingSelection$providerCollectionMultimapKey$2(this));
        this.mutableProviderCollectionMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableProviderCollectionMultimapKey.MapBindingSelection$mutableProviderCollectionMultimapKey$2(this));
        this.jakartaProviderCollectionMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$jakartaProviderCollectionMultimapKey.MapBindingSelection$jakartaProviderCollectionMultimapKey$2(this));
        this.mutableJakartaProviderCollectionMultimapKey$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new MapBindingSelection$mutableJakartaProviderCollectionMultimapKey.MapBindingSelection$mutableJakartaProviderCollectionMultimapKey$2(this));
    }
}
