// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.collections;

import java.util.List;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeIntrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalStdlibApi;
import xyz.jpenilla.announcerplus.lib.kotlin.WasExperimental;
import xyz.jpenilla.announcerplus.lib.kotlin.BuilderInference;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import java.util.LinkedHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000~\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010(\n\u0002\u0010)\n\u0002\u0010'\n\u0002\b\n\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0017\u001a`\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052%\b\u0001\u0010\u0006\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001\u001aX\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032%\b\u0001\u0010\u0006\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u001a\u001e\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\u001a1\u0010\f\u001a\u001e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\rj\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003`\u000e\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\u0087\b\u001a_\u0010\f\u001a\u001e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\rj\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003`\u000e\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u0010\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011¢\u0006\u0002\u0010\u0012\u001a1\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0014j\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003`\u0015\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\u0087\b\u001a_\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0014j\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003`\u0015\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u0010\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011¢\u0006\u0002\u0010\u0016\u001a!\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\u0087\b\u001aO\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u0010\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011¢\u0006\u0002\u0010\u0018\u001a!\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\u0087\b\u001aO\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u0010\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011¢\u0006\u0002\u0010\u0018\u001a*\u0010\u001a\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001bH\u0087\n¢\u0006\u0002\u0010\u001c\u001a*\u0010\u001d\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001bH\u0087\n¢\u0006\u0002\u0010\u001c\u001a9\u0010\u001e\u001a\u00020\u001f\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b \"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010!\u001a\u0002H\u0002H\u0087\n¢\u0006\u0002\u0010\"\u001a1\u0010#\u001a\u00020\u001f\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b *\u000e\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0002\b\u00030\u00012\u0006\u0010!\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\"\u001a7\u0010$\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u0002\"\t\b\u0001\u0010\u0003¢\u0006\u0002\b *\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010%\u001a\u0002H\u0003H\u0087\b¢\u0006\u0002\u0010\"\u001aV\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u001e\u0010'\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b\u0012\u0004\u0012\u00020\u001f0\u0007H\u0086\b\u00f8\u0001\u0000\u001aJ\u0010(\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u001f0\u0007H\u0086\b\u00f8\u0001\u0000\u001aV\u0010)\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u001e\u0010'\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b\u0012\u0004\u0012\u00020\u001f0\u0007H\u0086\b\u00f8\u0001\u0000\u001aq\u0010*\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0018\b\u0002\u0010+*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010,\u001a\u0002H+2\u001e\u0010'\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b\u0012\u0004\u0012\u00020\u001f0\u0007H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010-\u001aq\u0010.\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0018\b\u0002\u0010+*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010,\u001a\u0002H+2\u001e\u0010'\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b\u0012\u0004\u0012\u00020\u001f0\u0007H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010-\u001aJ\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u001f0\u0007H\u0086\b\u00f8\u0001\u0000\u001a;\u00100\u001a\u0004\u0018\u0001H\u0003\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b \"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010!\u001a\u0002H\u0002H\u0087\n¢\u0006\u0002\u00101\u001aP\u00102\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010!\u001a\u0002H\u00022\f\u00103\u001a\b\u0012\u0004\u0012\u0002H\u000304H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0002\u00105\u001aC\u00106\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010!\u001a\u0002H\u00022\f\u00103\u001a\b\u0012\u0004\u0012\u0002H\u000304H\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u00105\u001aC\u00107\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b2\u0006\u0010!\u001a\u0002H\u00022\f\u00103\u001a\b\u0012\u0004\u0012\u0002H\u000304H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u00105\u001a1\u00108\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010!\u001a\u0002H\u0002H\u0007¢\u0006\u0002\u00101\u001aL\u00109\u001a\u0002H:\"\u0014\b\u0000\u0010+*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001*\u0002H:\"\u0004\b\u0001\u0010:*\u0002H+2\f\u00103\u001a\b\u0012\u0004\u0012\u0002H:04H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0002\u0010;\u001a'\u0010<\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0087\b\u001a:\u0010=\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u0001H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000\u001a9\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b0?\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0087\n\u001a<\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030A0@\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\bH\u0087\n¢\u0006\u0002\bB\u001a\\\u0010C\u001a\u000e\u0012\u0004\u0012\u0002H:\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010:*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u001e\u0010D\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b\u0012\u0004\u0012\u0002H:0\u0007H\u0086\b\u00f8\u0001\u0000\u001aw\u0010E\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010:\"\u0018\b\u0003\u0010+*\u0012\u0012\u0006\b\u0000\u0012\u0002H:\u0012\u0006\b\u0000\u0012\u0002H\u00030\b*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010,\u001a\u0002H+2\u001e\u0010D\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b\u0012\u0004\u0012\u0002H:0\u0007H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010-\u001a\\\u0010F\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H:0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010:*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u001e\u0010D\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b\u0012\u0004\u0012\u0002H:0\u0007H\u0086\b\u00f8\u0001\u0000\u001aw\u0010G\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010:\"\u0018\b\u0003\u0010+*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H:0\b*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010,\u001a\u0002H+2\u001e\u0010D\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001b\u0012\u0004\u0012\u0002H:0\u0007H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010-\u001a@\u0010H\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010!\u001a\u0002H\u0002H\u0087\u0002¢\u0006\u0002\u0010I\u001aH\u0010H\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u000e\u0010J\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0010H\u0087\u0002¢\u0006\u0002\u0010K\u001aA\u0010H\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00020LH\u0087\u0002\u001aA\u0010H\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00020MH\u0087\u0002\u001a2\u0010N\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b2\u0006\u0010!\u001a\u0002H\u0002H\u0087\n¢\u0006\u0002\u0010O\u001a:\u0010N\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b2\u000e\u0010J\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0010H\u0087\n¢\u0006\u0002\u0010P\u001a3\u0010N\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b2\f\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00020LH\u0087\n\u001a3\u0010N\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b2\f\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00020MH\u0087\n\u001a0\u0010Q\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a3\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u0001H\u0087\b\u001aT\u0010S\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u001a\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u0010H\u0086\u0002¢\u0006\u0002\u0010T\u001aG\u0010S\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011H\u0086\u0002\u001aM\u0010S\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110LH\u0086\u0002\u001aI\u0010S\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0014\u0010V\u001a\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0086\u0002\u001aM\u0010S\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110MH\u0086\u0002\u001aJ\u0010W\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b2\u001a\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u0010H\u0087\n¢\u0006\u0002\u0010X\u001a=\u0010W\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011H\u0087\n\u001aC\u0010W\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110LH\u0087\n\u001a=\u0010W\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b2\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0087\n\u001aC\u0010W\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110MH\u0087\n\u001aG\u0010Y\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b2\u001a\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u0010¢\u0006\u0002\u0010X\u001a@\u0010Y\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110L\u001a@\u0010Y\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110M\u001a;\u0010Z\u001a\u0004\u0018\u0001H\u0003\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b \"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b2\u0006\u0010!\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u00101\u001a:\u0010[\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b2\u0006\u0010!\u001a\u0002H\u00022\u0006\u0010%\u001a\u0002H\u0003H\u0087\n¢\u0006\u0002\u0010\\\u001a;\u0010]\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u0010¢\u0006\u0002\u0010\u0018\u001aQ\u0010]\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0018\b\u0002\u0010+*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110\u00102\u0006\u0010,\u001a\u0002H+¢\u0006\u0002\u0010^\u001a4\u0010]\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110L\u001aO\u0010]\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0018\b\u0002\u0010+*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110L2\u0006\u0010,\u001a\u0002H+¢\u0006\u0002\u0010_\u001a2\u0010]\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0007\u001aM\u0010]\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0018\b\u0002\u0010+*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010,\u001a\u0002H+H\u0007¢\u0006\u0002\u0010`\u001a4\u0010]\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110M\u001aO\u0010]\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0018\b\u0002\u0010+*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\b*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00110M2\u0006\u0010,\u001a\u0002H+¢\u0006\u0002\u0010a\u001a2\u0010b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0007\u001a1\u0010c\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001bH\u0087\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006d" }, d2 = { "buildMap", "", "K", "V", "capacity", "", "builderAction", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "emptyMap", "hashMapOf", "Ljava/util/HashMap;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/HashMap;", "pairs", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "([Lkotlin/Pair;)Ljava/util/HashMap;", "linkedMapOf", "Ljava/util/LinkedHashMap;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/LinkedHashMap;", "([Lkotlin/Pair;)Ljava/util/LinkedHashMap;", "mapOf", "([Lkotlin/Pair;)Ljava/util/Map;", "mutableMapOf", "component1", "", "(Ljava/util/Map$Entry;)Ljava/lang/Object;", "component2", "contains", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/internal/OnlyInputTypes;", "key", "(Ljava/util/Map;Ljava/lang/Object;)Z", "containsKey", "containsValue", "value", "filter", "predicate", "filterKeys", "filterNot", "filterNotTo", "M", "destination", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "filterTo", "filterValues", "get", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "getOrElse", "defaultValue", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Ljava/util/Map;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getOrElseNullable", "getOrPut", "getValue", "ifEmpty", "R", "(Ljava/util/Map;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isNotEmpty", "isNullOrEmpty", "iterator", "", "", "", "mutableIterator", "mapKeys", "transform", "mapKeysTo", "mapValues", "mapValuesTo", "minus", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;", "keys", "(Ljava/util/Map;[Ljava/lang/Object;)Ljava/util/Map;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "minusAssign", "(Ljava/util/Map;Ljava/lang/Object;)V", "(Ljava/util/Map;[Ljava/lang/Object;)V", "optimizeReadOnlyMap", "orEmpty", "plus", "(Ljava/util/Map;[Lkotlin/Pair;)Ljava/util/Map;", "pair", "map", "plusAssign", "(Ljava/util/Map;[Lkotlin/Pair;)V", "putAll", "remove", "set", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)V", "toMap", "([Lkotlin/Pair;Ljava/util/Map;)Ljava/util/Map;", "(Ljava/lang/Iterable;Ljava/util/Map;)Ljava/util/Map;", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "(Lkotlin/sequences/Sequence;Ljava/util/Map;)Ljava/util/Map;", "toMutableMap", "toPair", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt")
@SourceDebugExtension({ "SMAP\nMaps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,813:1\n412#1:823\n423#1:828\n520#1,6:833\n545#1,6:839\n1#2:814\n1246#3,4:815\n1246#3,4:819\n1246#3,4:824\n1246#3,4:829\n*S KotlinDebug\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n462#1:823\n477#1:828\n535#1:833,6\n560#1:839,6\n412#1:815,4\n423#1:819,4\n462#1:824,4\n477#1:829,4\n*E\n" })
class MapsKt__MapsKt extends MapsKt__MapsJVMKt
{
    @NotNull
    public static final <K, V> Map<K, V> emptyMap() {
        final EmptyMap instance = EmptyMap.INSTANCE;
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return instance;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> mapOf(@NotNull final Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return (Map<K, V>)((((Pair<? extends K, ? extends V>[])pairs).length > 0) ? toMap((Pair<?, ?>[])pairs, (Map<Object, Object>)new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(((Pair<? extends K, ? extends V>[])pairs).length))) : emptyMap());
    }
    
    @InlineOnly
    private static final <K, V> Map<K, V> mapOf() {
        return (Map<K, V>)emptyMap();
    }
    
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> Map<K, V> mutableMapOf() {
        return new LinkedHashMap<K, V>();
    }
    
    @NotNull
    public static final <K, V> Map<K, V> mutableMapOf(@NotNull final Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        final LinkedHashMap $this$mutableMapOf_u24lambda_u240 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(((Pair<? extends K, ? extends V>[])pairs).length));
        final int n = 0;
        putAll((Map<? super Object, ? super Object>)$this$mutableMapOf_u24lambda_u240, (Pair<?, ?>[])pairs);
        return $this$mutableMapOf_u24lambda_u240;
    }
    
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> HashMap<K, V> hashMapOf() {
        return new HashMap<K, V>();
    }
    
    @NotNull
    public static final <K, V> HashMap<K, V> hashMapOf(@NotNull final Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        final HashMap $this$hashMapOf_u24lambda_u241 = new HashMap(MapsKt__MapsJVMKt.mapCapacity(((Pair<? extends K, ? extends V>[])pairs).length));
        final int n = 0;
        putAll((Map<? super Object, ? super Object>)$this$hashMapOf_u24lambda_u241, (Pair<?, ?>[])pairs);
        return $this$hashMapOf_u24lambda_u241;
    }
    
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> LinkedHashMap<K, V> linkedMapOf() {
        return new LinkedHashMap<K, V>();
    }
    
    @NotNull
    public static final <K, V> LinkedHashMap<K, V> linkedMapOf(@NotNull final Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return toMap((Pair<?, ?>[])pairs, (LinkedHashMap<K, V>)new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(((Pair<? extends K, ? extends V>[])pairs).length)));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    @InlineOnly
    private static final <K, V> Map<K, V> buildMap(@BuilderInference final Function1<? super Map<K, V>, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        final Map<Object, Object> mapBuilder = (Map<Object, Object>)MapsKt__MapsJVMKt.createMapBuilder();
        builderAction.invoke(mapBuilder);
        return MapsKt__MapsJVMKt.build((Map<K, V>)mapBuilder);
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    @InlineOnly
    private static final <K, V> Map<K, V> buildMap(final int capacity, @BuilderInference final Function1<? super Map<K, V>, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        final Map<Object, Object> mapBuilder = (Map<Object, Object>)MapsKt__MapsJVMKt.createMapBuilder(capacity);
        builderAction.invoke(mapBuilder);
        return MapsKt__MapsJVMKt.build((Map<K, V>)mapBuilder);
    }
    
    @InlineOnly
    private static final <K, V> boolean isNotEmpty(final Map<? extends K, ? extends V> $this$isNotEmpty) {
        Intrinsics.checkNotNullParameter($this$isNotEmpty, "<this>");
        return !$this$isNotEmpty.isEmpty();
    }
    
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <K, V> boolean isNullOrEmpty(final Map<? extends K, ? extends V> $this$isNullOrEmpty) {
        return $this$isNullOrEmpty == null || $this$isNullOrEmpty.isEmpty();
    }
    
    @InlineOnly
    private static final <K, V> Map<K, V> orEmpty(final Map<K, ? extends V> $this$orEmpty) {
        Map<K, V> emptyMap = (Map<K, V>)$this$orEmpty;
        if ($this$orEmpty == null) {
            emptyMap = emptyMap();
        }
        return emptyMap;
    }
    
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <M extends Map<?, ?> & R, R> R ifEmpty(final M $this$ifEmpty, final Function0<? extends R> defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return $this$ifEmpty.isEmpty() ? defaultValue.invoke() : $this$ifEmpty;
    }
    
    @InlineOnly
    private static final <K, V> boolean contains(final Map<? extends K, ? extends V> $this$contains, final K key) {
        Intrinsics.checkNotNullParameter($this$contains, "<this>");
        return $this$contains.containsKey(key);
    }
    
    @InlineOnly
    private static final <K, V> V get(final Map<? extends K, ? extends V> $this$get, final K key) {
        Intrinsics.checkNotNullParameter($this$get, "<this>");
        return (V)$this$get.get(key);
    }
    
    @InlineOnly
    private static final <K, V> void set(final Map<K, V> $this$set, final K key, final V value) {
        Intrinsics.checkNotNullParameter($this$set, "<this>");
        $this$set.put(key, value);
    }
    
    @InlineOnly
    private static final <K> boolean containsKey(final Map<? extends K, ?> $this$containsKey, final K key) {
        Intrinsics.checkNotNullParameter($this$containsKey, "<this>");
        return $this$containsKey.containsKey(key);
    }
    
    @InlineOnly
    private static final <K, V> boolean containsValue(final Map<K, ? extends V> $this$containsValue, final V value) {
        Intrinsics.checkNotNullParameter($this$containsValue, "<this>");
        return $this$containsValue.containsValue(value);
    }
    
    @InlineOnly
    private static final <K, V> V remove(final Map<? extends K, V> $this$remove, final K key) {
        Intrinsics.checkNotNullParameter($this$remove, "<this>");
        return TypeIntrinsics.asMutableMap($this$remove).remove(key);
    }
    
    @InlineOnly
    private static final <K, V> K component1(final Map.Entry<? extends K, ? extends V> $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        return (K)$this$component1.getKey();
    }
    
    @InlineOnly
    private static final <K, V> V component2(final Map.Entry<? extends K, ? extends V> $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        return (V)$this$component2.getValue();
    }
    
    @InlineOnly
    private static final <K, V> Pair<K, V> toPair(final Map.Entry<? extends K, ? extends V> $this$toPair) {
        Intrinsics.checkNotNullParameter($this$toPair, "<this>");
        return new Pair<K, V>((K)$this$toPair.getKey(), (V)$this$toPair.getValue());
    }
    
    @InlineOnly
    private static final <K, V> V getOrElse(final Map<K, ? extends V> $this$getOrElse, final K key, final Function0<? extends V> defaultValue) {
        Intrinsics.checkNotNullParameter($this$getOrElse, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        V v;
        if ((v = (V)$this$getOrElse.get(key)) == null) {
            v = (V)defaultValue.invoke();
        }
        return v;
    }
    
    public static final <K, V> V getOrElseNullable(@NotNull final Map<K, ? extends V> $this$getOrElseNullable, final K key, @NotNull final Function0<? extends V> defaultValue) {
        Intrinsics.checkNotNullParameter($this$getOrElseNullable, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        final int $i$f$getOrElseNullable = 0;
        final Object value = $this$getOrElseNullable.get(key);
        if (value == null && !$this$getOrElseNullable.containsKey(key)) {
            return (V)defaultValue.invoke();
        }
        return (V)value;
    }
    
    @SinceKotlin(version = "1.1")
    public static final <K, V> V getValue(@NotNull final Map<K, ? extends V> $this$getValue, final K key) {
        Intrinsics.checkNotNullParameter($this$getValue, "<this>");
        return MapsKt__MapWithDefaultKt.getOrImplicitDefaultNullable($this$getValue, key);
    }
    
    public static final <K, V> V getOrPut(@NotNull final Map<K, V> $this$getOrPut, final K key, @NotNull final Function0<? extends V> defaultValue) {
        Intrinsics.checkNotNullParameter($this$getOrPut, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        final int $i$f$getOrPut = 0;
        final Object value = $this$getOrPut.get(key);
        Object o;
        if (value == null) {
            final Object answer = defaultValue.invoke();
            $this$getOrPut.put(key, (V)answer);
            o = answer;
        }
        else {
            o = value;
        }
        return (V)o;
    }
    
    @InlineOnly
    private static final <K, V> Iterator<Map.Entry<K, V>> iterator(final Map<? extends K, ? extends V> $this$iterator) {
        Intrinsics.checkNotNullParameter($this$iterator, "<this>");
        return (Iterator<Map.Entry<K, V>>)$this$iterator.entrySet().iterator();
    }
    
    @JvmName(name = "mutableIterator")
    @InlineOnly
    private static final <K, V> Iterator<Map.Entry<K, V>> mutableIterator(final Map<K, V> $this$iterator) {
        Intrinsics.checkNotNullParameter($this$iterator, "<this>");
        return $this$iterator.entrySet().iterator();
    }
    
    @NotNull
    public static final <K, V, R, M extends Map<? super K, ? super R>> M mapValuesTo(@NotNull final Map<? extends K, ? extends V> $this$mapValuesTo, @NotNull final M destination, @NotNull final Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* destination */
        //     7: ldc_w           "destination"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_2         /* transform */
        //    14: ldc_w           "transform"
        //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$mapValuesTo */
        //    22: aload_0         /* $this$mapValuesTo */
        //    23: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    28: checkcast       Ljava/lang/Iterable;
        //    31: astore          $this$associateByTo$iv
        //    33: iconst_0       
        //    34: istore          $i$f$associateByTo
        //    36: aload           $this$associateByTo$iv
        //    38: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    43: astore          6
        //    45: aload           6
        //    47: invokeinterface java/util/Iterator.hasNext:()Z
        //    52: ifeq            104
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    62: astore          element$iv
        //    64: aload_1         /* destination */
        //    65: aload           element$iv
        //    67: checkcast       Ljava/util/Map$Entry;
        //    70: astore          8
        //    72: astore          10
        //    74: iconst_0       
        //    75: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1
        //    77: aload           it
        //    79: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    84: aload           10
        //    86: swap           
        //    87: aload_2         /* transform */
        //    88: aload           element$iv
        //    90: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    95: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   100: pop            
        //   101: goto            45
        //   104: aload_1         /* destination */
        //   105: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;V:Ljava/lang/Object;R:Ljava/lang/Object;M::Ljava/util/Map<-TK;-TR;>;>(Ljava/util/Map<+TK;+TV;>;TM;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Map$Entry<+TK;+TV;>;+TR;>;)TM;
        //    StackMapTable: 00 02 FF 00 2D 00 07 07 00 74 07 00 74 07 00 C5 01 07 01 42 01 07 01 45 00 00 3A
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <K, V, R, M extends Map<? super R, ? super V>> M mapKeysTo(@NotNull final Map<? extends K, ? extends V> $this$mapKeysTo, @NotNull final M destination, @NotNull final Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* destination */
        //     7: ldc_w           "destination"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_2         /* transform */
        //    14: ldc_w           "transform"
        //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$mapKeysTo */
        //    22: aload_0         /* $this$mapKeysTo */
        //    23: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    28: checkcast       Ljava/lang/Iterable;
        //    31: astore          $this$associateByTo$iv
        //    33: iconst_0       
        //    34: istore          $i$f$associateByTo
        //    36: aload           $this$associateByTo$iv
        //    38: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    43: astore          6
        //    45: aload           6
        //    47: invokeinterface java/util/Iterator.hasNext:()Z
        //    52: ifeq            111
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    62: astore          element$iv
        //    64: aload_1         /* destination */
        //    65: aload_2         /* transform */
        //    66: aload           element$iv
        //    68: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    73: aload           element$iv
        //    75: checkcast       Ljava/util/Map$Entry;
        //    78: astore          8
        //    80: astore          11
        //    82: astore          10
        //    84: iconst_0       
        //    85: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapKeysTo$1
        //    87: aload           it
        //    89: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    94: astore          12
        //    96: aload           10
        //    98: aload           11
        //   100: aload           12
        //   102: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   107: pop            
        //   108: goto            45
        //   111: aload_1         /* destination */
        //   112: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;V:Ljava/lang/Object;R:Ljava/lang/Object;M::Ljava/util/Map<-TR;-TV;>;>(Ljava/util/Map<+TK;+TV;>;TM;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Map$Entry<+TK;+TV;>;+TR;>;)TM;
        //    StackMapTable: 00 02 FF 00 2D 00 07 07 00 74 07 00 74 07 00 C5 01 07 01 42 01 07 01 45 00 00 FB 00 41
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final <K, V> void putAll(@NotNull final Map<? super K, ? super V> $this$putAll, @NotNull final Pair<? extends K, ? extends V>[] pairs) {
        Intrinsics.checkNotNullParameter($this$putAll, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (int i = 0; i < pairs.length; ++i) {
            final Pair<? extends K, ? extends V> pair = pairs[i];
            final Object key = pair.component1();
            final Object value = pair.component2();
            $this$putAll.put((Object)key, (Object)value);
        }
    }
    
    public static final <K, V> void putAll(@NotNull final Map<? super K, ? super V> $this$putAll, @NotNull final Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.checkNotNullParameter($this$putAll, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (final Pair pair : pairs) {
            final Object key = pair.component1();
            final Object value = pair.component2();
            $this$putAll.put((Object)key, (Object)value);
        }
    }
    
    public static final <K, V> void putAll(@NotNull final Map<? super K, ? super V> $this$putAll, @NotNull final Sequence<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.checkNotNullParameter($this$putAll, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (final Pair pair : pairs) {
            final Object key = pair.component1();
            final Object value = pair.component2();
            $this$putAll.put((Object)key, (Object)value);
        }
    }
    
    @NotNull
    public static final <K, V, R> Map<K, R> mapValues(@NotNull final Map<? extends K, ? extends V> $this$mapValues, @NotNull final Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* transform */
        //     7: ldc_w           "transform"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore_2        /* $i$f$mapValues */
        //    15: aload_0         /* $this$mapValues */
        //    16: astore_3       
        //    17: new             Ljava/util/LinkedHashMap;
        //    20: dup            
        //    21: aload_0         /* $this$mapValues */
        //    22: invokeinterface java/util/Map.size:()I
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //    30: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    33: checkcast       Ljava/util/Map;
        //    36: astore          destination$iv
        //    38: iconst_0       
        //    39: istore          $i$f$mapValuesTo
        //    41: aload_3         /* $this$mapValuesTo$iv */
        //    42: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    47: checkcast       Ljava/lang/Iterable;
        //    50: astore          $this$associateByTo$iv$iv
        //    52: iconst_0       
        //    53: istore          $i$f$associateByTo
        //    55: aload           $this$associateByTo$iv$iv
        //    57: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    62: astore          8
        //    64: aload           8
        //    66: invokeinterface java/util/Iterator.hasNext:()Z
        //    71: ifeq            124
        //    74: aload           8
        //    76: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    81: astore          element$iv$iv
        //    83: aload           destination$iv
        //    85: aload           element$iv$iv
        //    87: checkcast       Ljava/util/Map$Entry;
        //    90: astore          10
        //    92: astore          11
        //    94: iconst_0       
        //    95: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv
        //    97: aload           it$iv
        //    99: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   104: aload           11
        //   106: swap           
        //   107: aload_1         /* transform */
        //   108: aload           element$iv$iv
        //   110: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   115: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   120: pop            
        //   121: goto            64
        //   124: aload           destination$iv
        //   126: nop            
        //   127: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;V:Ljava/lang/Object;R:Ljava/lang/Object;>(Ljava/util/Map<+TK;+TV;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Map$Entry<+TK;+TV;>;+TR;>;)Ljava/util/Map<TK;TR;>;
        //    StackMapTable: 00 02 FF 00 40 00 09 07 00 74 07 00 C5 01 07 00 74 07 00 74 01 07 01 42 01 07 01 45 00 00 3B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <K, V, R> Map<R, V> mapKeys(@NotNull final Map<? extends K, ? extends V> $this$mapKeys, @NotNull final Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* transform */
        //     7: ldc_w           "transform"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore_2        /* $i$f$mapKeys */
        //    15: aload_0         /* $this$mapKeys */
        //    16: astore_3       
        //    17: new             Ljava/util/LinkedHashMap;
        //    20: dup            
        //    21: aload_0         /* $this$mapKeys */
        //    22: invokeinterface java/util/Map.size:()I
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //    30: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    33: checkcast       Ljava/util/Map;
        //    36: astore          destination$iv
        //    38: iconst_0       
        //    39: istore          $i$f$mapKeysTo
        //    41: aload_3         /* $this$mapKeysTo$iv */
        //    42: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    47: checkcast       Ljava/lang/Iterable;
        //    50: astore          $this$associateByTo$iv$iv
        //    52: iconst_0       
        //    53: istore          $i$f$associateByTo
        //    55: aload           $this$associateByTo$iv$iv
        //    57: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    62: astore          8
        //    64: aload           8
        //    66: invokeinterface java/util/Iterator.hasNext:()Z
        //    71: ifeq            131
        //    74: aload           8
        //    76: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    81: astore          element$iv$iv
        //    83: aload           destination$iv
        //    85: aload_1         /* transform */
        //    86: aload           element$iv$iv
        //    88: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    93: aload           element$iv$iv
        //    95: checkcast       Ljava/util/Map$Entry;
        //    98: astore          10
        //   100: astore          11
        //   102: astore          12
        //   104: iconst_0       
        //   105: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapKeysTo$1$iv
        //   107: aload           it$iv
        //   109: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   114: astore          14
        //   116: aload           12
        //   118: aload           11
        //   120: aload           14
        //   122: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   127: pop            
        //   128: goto            64
        //   131: aload           destination$iv
        //   133: nop            
        //   134: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;V:Ljava/lang/Object;R:Ljava/lang/Object;>(Ljava/util/Map<+TK;+TV;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Map$Entry<+TK;+TV;>;+TR;>;)Ljava/util/Map<TR;TV;>;
        //    StackMapTable: 00 02 FF 00 40 00 09 07 00 74 07 00 C5 01 07 00 74 07 00 74 01 07 01 42 01 07 01 45 00 00 FB 00 42
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <K, V> Map<K, V> filterKeys(@NotNull final Map<? extends K, ? extends V> $this$filterKeys, @NotNull final Function1<? super K, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$filterKeys, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final int $i$f$filterKeys = 0;
        final LinkedHashMap result = new LinkedHashMap();
        for (final Map.Entry entry : $this$filterKeys.entrySet()) {
            if (predicate.invoke(entry.getKey())) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> filterValues(@NotNull final Map<? extends K, ? extends V> $this$filterValues, @NotNull final Function1<? super V, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$filterValues, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final int $i$f$filterValues = 0;
        final LinkedHashMap result = new LinkedHashMap();
        for (final Map.Entry entry : $this$filterValues.entrySet()) {
            if (predicate.invoke(entry.getValue())) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }
    
    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M filterTo(@NotNull final Map<? extends K, ? extends V> $this$filterTo, @NotNull final M destination, @NotNull final Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$filterTo, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final int $i$f$filterTo = 0;
        for (final Map.Entry element : $this$filterTo.entrySet()) {
            if (predicate.invoke(element)) {
                destination.put(element.getKey(), element.getValue());
            }
        }
        return destination;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> filter(@NotNull final Map<? extends K, ? extends V> $this$filter, @NotNull final Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* predicate */
        //     7: ldc_w           "predicate"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore_2        /* $i$f$filter */
        //    15: aload_0         /* $this$filter */
        //    16: astore_3       
        //    17: new             Ljava/util/LinkedHashMap;
        //    20: dup            
        //    21: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    24: checkcast       Ljava/util/Map;
        //    27: astore          destination$iv
        //    29: iconst_0       
        //    30: istore          $i$f$filterTo
        //    32: aload_3         /* $this$filterTo$iv */
        //    33: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    38: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    43: astore          6
        //    45: aload           6
        //    47: invokeinterface java/util/Iterator.hasNext:()Z
        //    52: ifeq            109
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    62: checkcast       Ljava/util/Map$Entry;
        //    65: astore          element$iv
        //    67: aload_1         /* predicate */
        //    68: aload           element$iv
        //    70: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    75: checkcast       Ljava/lang/Boolean;
        //    78: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    81: ifeq            45
        //    84: aload           destination$iv
        //    86: aload           element$iv
        //    88: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    93: aload           element$iv
        //    95: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   100: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   105: pop            
        //   106: goto            45
        //   109: aload           destination$iv
        //   111: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;V:Ljava/lang/Object;>(Ljava/util/Map<+TK;+TV;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Map$Entry<+TK;+TV;>;Ljava/lang/Boolean;>;)Ljava/util/Map<TK;TV;>;
        //    StackMapTable: 00 02 FF 00 2D 00 07 07 00 74 07 00 C5 01 07 00 74 07 00 74 01 07 01 45 00 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M filterNotTo(@NotNull final Map<? extends K, ? extends V> $this$filterNotTo, @NotNull final M destination, @NotNull final Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$filterNotTo, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final int $i$f$filterNotTo = 0;
        for (final Map.Entry element : $this$filterNotTo.entrySet()) {
            if (!predicate.invoke(element)) {
                destination.put(element.getKey(), element.getValue());
            }
        }
        return destination;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> filterNot(@NotNull final Map<? extends K, ? extends V> $this$filterNot, @NotNull final Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* predicate */
        //     7: ldc_w           "predicate"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore_2        /* $i$f$filterNot */
        //    15: aload_0         /* $this$filterNot */
        //    16: astore_3       
        //    17: new             Ljava/util/LinkedHashMap;
        //    20: dup            
        //    21: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    24: checkcast       Ljava/util/Map;
        //    27: astore          destination$iv
        //    29: iconst_0       
        //    30: istore          $i$f$filterNotTo
        //    32: aload_3         /* $this$filterNotTo$iv */
        //    33: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    38: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    43: astore          6
        //    45: aload           6
        //    47: invokeinterface java/util/Iterator.hasNext:()Z
        //    52: ifeq            109
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    62: checkcast       Ljava/util/Map$Entry;
        //    65: astore          element$iv
        //    67: aload_1         /* predicate */
        //    68: aload           element$iv
        //    70: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    75: checkcast       Ljava/lang/Boolean;
        //    78: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    81: ifne            45
        //    84: aload           destination$iv
        //    86: aload           element$iv
        //    88: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    93: aload           element$iv
        //    95: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   100: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   105: pop            
        //   106: goto            45
        //   109: aload           destination$iv
        //   111: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;V:Ljava/lang/Object;>(Ljava/util/Map<+TK;+TV;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Map$Entry<+TK;+TV;>;Ljava/lang/Boolean;>;)Ljava/util/Map<TK;TV;>;
        //    StackMapTable: 00 02 FF 00 2D 00 07 07 00 74 07 00 C5 01 07 00 74 07 00 74 01 07 01 45 00 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <K, V> Map<K, V> toMap(@NotNull final Iterable<? extends Pair<? extends K, ? extends V>> $this$toMap) {
        Intrinsics.checkNotNullParameter($this$toMap, "<this>");
        if ($this$toMap instanceof Collection) {
            return switch (((Collection)$this$toMap).size()) {
                case 0 -> emptyMap();
                case 1 -> MapsKt__MapsJVMKt.mapOf((Pair<?, ?>)(($this$toMap instanceof List) ? ((List<Pair>)$this$toMap).get(0) : $this$toMap.iterator().next()));
                default -> toMap((Iterable<? extends Pair<?, ?>>)$this$toMap, (Map<Object, Object>)new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(((Collection)$this$toMap).size())));
            };
        }
        return optimizeReadOnlyMap((Map<K, ? extends V>)toMap((Iterable<? extends Pair<?, ?>>)$this$toMap, (Map<K, ? extends V>)new LinkedHashMap()));
    }
    
    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M toMap(@NotNull final Iterable<? extends Pair<? extends K, ? extends V>> $this$toMap, @NotNull final M destination) {
        Intrinsics.checkNotNullParameter($this$toMap, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        final Map $this$toMap_u24lambda_u249 = destination;
        final int n = 0;
        putAll((Map<? super Object, ? super Object>)$this$toMap_u24lambda_u249, (Iterable<? extends Pair<?, ?>>)$this$toMap);
        return destination;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> toMap(@NotNull final Pair<? extends K, ? extends V>[] $this$toMap) {
        Intrinsics.checkNotNullParameter($this$toMap, "<this>");
        return switch (((Pair<? extends K, ? extends V>[])$this$toMap).length) {
            case 0 -> emptyMap();
            case 1 -> MapsKt__MapsJVMKt.mapOf((Pair<?, ?>)$this$toMap[0]);
            default -> toMap((Pair<?, ?>[])$this$toMap, (Map<Object, Object>)new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(((Pair<? extends K, ? extends V>[])$this$toMap).length)));
        };
    }
    
    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M toMap(@NotNull final Pair<? extends K, ? extends V>[] $this$toMap, @NotNull final M destination) {
        Intrinsics.checkNotNullParameter($this$toMap, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        final Map $this$toMap_u24lambda_u2410 = destination;
        final int n = 0;
        putAll((Map<? super Object, ? super Object>)$this$toMap_u24lambda_u2410, (Pair<?, ?>[])$this$toMap);
        return destination;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> toMap(@NotNull final Sequence<? extends Pair<? extends K, ? extends V>> $this$toMap) {
        Intrinsics.checkNotNullParameter($this$toMap, "<this>");
        return optimizeReadOnlyMap((Map<K, ? extends V>)toMap((Sequence<? extends Pair<?, ?>>)$this$toMap, (Map<K, ? extends V>)new LinkedHashMap()));
    }
    
    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M toMap(@NotNull final Sequence<? extends Pair<? extends K, ? extends V>> $this$toMap, @NotNull final M destination) {
        Intrinsics.checkNotNullParameter($this$toMap, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        final Map $this$toMap_u24lambda_u2411 = destination;
        final int n = 0;
        putAll((Map<? super Object, ? super Object>)$this$toMap_u24lambda_u2411, (Sequence<? extends Pair<?, ?>>)$this$toMap);
        return destination;
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <K, V> Map<K, V> toMap(@NotNull final Map<? extends K, ? extends V> $this$toMap) {
        Intrinsics.checkNotNullParameter($this$toMap, "<this>");
        return switch ($this$toMap.size()) {
            case 0 -> emptyMap();
            case 1 -> MapsKt__MapsJVMKt.toSingletonMap((Map<?, ?>)$this$toMap);
            default -> toMutableMap((Map<?, ?>)$this$toMap);
        };
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <K, V> Map<K, V> toMutableMap(@NotNull final Map<? extends K, ? extends V> $this$toMutableMap) {
        Intrinsics.checkNotNullParameter($this$toMutableMap, "<this>");
        return new LinkedHashMap<K, V>($this$toMutableMap);
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M toMap(@NotNull final Map<? extends K, ? extends V> $this$toMap, @NotNull final M destination) {
        Intrinsics.checkNotNullParameter($this$toMap, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        final Map $this$toMap_u24lambda_u2412 = destination;
        final int n = 0;
        $this$toMap_u24lambda_u2412.putAll($this$toMap);
        return destination;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> plus(@NotNull final Map<? extends K, ? extends V> $this$plus, @NotNull final Pair<? extends K, ? extends V> pair) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(pair, "pair");
        Map<K, V> map;
        if ($this$plus.isEmpty()) {
            map = MapsKt__MapsJVMKt.mapOf(pair);
        }
        else {
            final LinkedHashMap $this$plus_u24lambda_u2413 = new LinkedHashMap((Map<? extends K, ? extends V>)$this$plus);
            final int n = 0;
            $this$plus_u24lambda_u2413.put(pair.getFirst(), pair.getSecond());
            map = $this$plus_u24lambda_u2413;
        }
        return map;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> plus(@NotNull final Map<? extends K, ? extends V> $this$plus, @NotNull final Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Map<K, V> map;
        if ($this$plus.isEmpty()) {
            map = toMap(pairs);
        }
        else {
            final LinkedHashMap $this$plus_u24lambda_u2414 = new LinkedHashMap((Map<? extends K, ? extends V>)$this$plus);
            final int n = 0;
            putAll((Map<? super Object, ? super Object>)$this$plus_u24lambda_u2414, (Iterable<? extends Pair<?, ?>>)pairs);
            map = $this$plus_u24lambda_u2414;
        }
        return map;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> plus(@NotNull final Map<? extends K, ? extends V> $this$plus, @NotNull final Pair<? extends K, ? extends V>[] pairs) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Map<K, V> map;
        if ($this$plus.isEmpty()) {
            map = toMap(pairs);
        }
        else {
            final LinkedHashMap $this$plus_u24lambda_u2415 = new LinkedHashMap((Map<? extends K, ? extends V>)$this$plus);
            final int n = 0;
            putAll((Map<? super Object, ? super Object>)$this$plus_u24lambda_u2415, (Pair<?, ?>[])pairs);
            map = $this$plus_u24lambda_u2415;
        }
        return map;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> plus(@NotNull final Map<? extends K, ? extends V> $this$plus, @NotNull final Sequence<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        final LinkedHashMap $this$plus_u24lambda_u2416 = new LinkedHashMap((Map<? extends K, ? extends V>)$this$plus);
        final int n = 0;
        putAll((Map<? super Object, ? super Object>)$this$plus_u24lambda_u2416, (Sequence<? extends Pair<?, ?>>)pairs);
        return optimizeReadOnlyMap((Map<K, ? extends V>)$this$plus_u24lambda_u2416);
    }
    
    @NotNull
    public static final <K, V> Map<K, V> plus(@NotNull final Map<? extends K, ? extends V> $this$plus, @NotNull final Map<? extends K, ? extends V> map) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        final LinkedHashMap $this$plus_u24lambda_u2417 = new LinkedHashMap((Map<? extends K, ? extends V>)$this$plus);
        final int n = 0;
        $this$plus_u24lambda_u2417.putAll(map);
        return $this$plus_u24lambda_u2417;
    }
    
    @InlineOnly
    private static final <K, V> void plusAssign(final Map<? super K, ? super V> $this$plusAssign, final Pair<? extends K, ? extends V> pair) {
        Intrinsics.checkNotNullParameter($this$plusAssign, "<this>");
        Intrinsics.checkNotNullParameter(pair, "pair");
        $this$plusAssign.put((Object)pair.getFirst(), (Object)pair.getSecond());
    }
    
    @InlineOnly
    private static final <K, V> void plusAssign(final Map<? super K, ? super V> $this$plusAssign, final Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.checkNotNullParameter($this$plusAssign, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        putAll((Map<? super Object, ? super Object>)$this$plusAssign, (Iterable<? extends Pair<?, ?>>)pairs);
    }
    
    @InlineOnly
    private static final <K, V> void plusAssign(final Map<? super K, ? super V> $this$plusAssign, final Pair<? extends K, ? extends V>[] pairs) {
        Intrinsics.checkNotNullParameter($this$plusAssign, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        putAll((Map<? super Object, ? super Object>)$this$plusAssign, (Pair<?, ?>[])pairs);
    }
    
    @InlineOnly
    private static final <K, V> void plusAssign(final Map<? super K, ? super V> $this$plusAssign, final Sequence<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.checkNotNullParameter($this$plusAssign, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        putAll((Map<? super Object, ? super Object>)$this$plusAssign, (Sequence<? extends Pair<?, ?>>)pairs);
    }
    
    @InlineOnly
    private static final <K, V> void plusAssign(final Map<? super K, ? super V> $this$plusAssign, final Map<K, ? extends V> map) {
        Intrinsics.checkNotNullParameter($this$plusAssign, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        $this$plusAssign.putAll((Map<? extends K, ? extends V>)map);
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <K, V> Map<K, V> minus(@NotNull final Map<? extends K, ? extends V> $this$minus, final K key) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        final Map $this$minus_u24lambda_u2418;
        final Map<Object, Object> $this$optimizeReadOnlyMap = $this$minus_u24lambda_u2418 = toMutableMap((Map<?, ?>)$this$minus);
        final int n = 0;
        $this$minus_u24lambda_u2418.remove(key);
        return optimizeReadOnlyMap((Map<K, ? extends V>)$this$optimizeReadOnlyMap);
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <K, V> Map<K, V> minus(@NotNull final Map<? extends K, ? extends V> $this$minus, @NotNull final Iterable<? extends K> keys) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        final Map $this$minus_u24lambda_u2419;
        final Map<Object, Object> $this$optimizeReadOnlyMap = $this$minus_u24lambda_u2419 = toMutableMap((Map<?, ?>)$this$minus);
        final int n = 0;
        CollectionsKt__MutableCollectionsKt.removeAll((Collection<? super Object>)$this$minus_u24lambda_u2419.keySet(), (Iterable<?>)keys);
        return optimizeReadOnlyMap((Map<K, ? extends V>)$this$optimizeReadOnlyMap);
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <K, V> Map<K, V> minus(@NotNull final Map<? extends K, ? extends V> $this$minus, @NotNull final K[] keys) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        final Map $this$minus_u24lambda_u2420;
        final Map<Object, Object> $this$optimizeReadOnlyMap = $this$minus_u24lambda_u2420 = toMutableMap((Map<?, ?>)$this$minus);
        final int n = 0;
        CollectionsKt__MutableCollectionsKt.removeAll($this$minus_u24lambda_u2420.keySet(), keys);
        return optimizeReadOnlyMap((Map<K, ? extends V>)$this$optimizeReadOnlyMap);
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <K, V> Map<K, V> minus(@NotNull final Map<? extends K, ? extends V> $this$minus, @NotNull final Sequence<? extends K> keys) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        final Map $this$minus_u24lambda_u2421;
        final Map<Object, Object> $this$optimizeReadOnlyMap = $this$minus_u24lambda_u2421 = toMutableMap((Map<?, ?>)$this$minus);
        final int n = 0;
        CollectionsKt__MutableCollectionsKt.removeAll((Collection<? super Object>)$this$minus_u24lambda_u2421.keySet(), (Sequence<?>)keys);
        return optimizeReadOnlyMap((Map<K, ? extends V>)$this$optimizeReadOnlyMap);
    }
    
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> void minusAssign(final Map<K, V> $this$minusAssign, final K key) {
        Intrinsics.checkNotNullParameter($this$minusAssign, "<this>");
        $this$minusAssign.remove(key);
    }
    
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> void minusAssign(final Map<K, V> $this$minusAssign, final Iterable<? extends K> keys) {
        Intrinsics.checkNotNullParameter($this$minusAssign, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        CollectionsKt__MutableCollectionsKt.removeAll((Collection<? super Object>)$this$minusAssign.keySet(), (Iterable<?>)keys);
    }
    
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> void minusAssign(final Map<K, V> $this$minusAssign, final K[] keys) {
        Intrinsics.checkNotNullParameter($this$minusAssign, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        CollectionsKt__MutableCollectionsKt.removeAll($this$minusAssign.keySet(), keys);
    }
    
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> void minusAssign(final Map<K, V> $this$minusAssign, final Sequence<? extends K> keys) {
        Intrinsics.checkNotNullParameter($this$minusAssign, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        CollectionsKt__MutableCollectionsKt.removeAll((Collection<? super Object>)$this$minusAssign.keySet(), (Sequence<?>)keys);
    }
    
    @NotNull
    public static final <K, V> Map<K, V> optimizeReadOnlyMap(@NotNull final Map<K, ? extends V> $this$optimizeReadOnlyMap) {
        Intrinsics.checkNotNullParameter($this$optimizeReadOnlyMap, "<this>");
        return switch ($this$optimizeReadOnlyMap.size()) {
            case 0 -> emptyMap();
            case 1 -> MapsKt__MapsJVMKt.toSingletonMap((Map<?, ?>)$this$optimizeReadOnlyMap);
            default -> $this$optimizeReadOnlyMap;
        };
    }
    
    public MapsKt__MapsKt() {
    }
}
