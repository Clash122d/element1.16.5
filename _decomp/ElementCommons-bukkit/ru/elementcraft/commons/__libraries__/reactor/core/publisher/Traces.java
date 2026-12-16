// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.List;
import java.util.function.Supplier;

final class Traces
{
    static final boolean full;
    static final String CALL_SITE_GLUE = " \u21e2 ";
    static final Supplier<Supplier<String>> callSiteSupplierFactory;
    
    static boolean shouldSanitize(final String stackTraceRow) {
        return stackTraceRow.startsWith("java.util.function") || stackTraceRow.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono.onAssembly") || stackTraceRow.equals("ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono.onAssembly") || stackTraceRow.equals("ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux.onAssembly") || stackTraceRow.equals("ru.elementcraft.commons.__libraries__.reactor.core.publisher.ParallelFlux.onAssembly") || stackTraceRow.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher.SignalLogger") || stackTraceRow.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxOnAssembly") || stackTraceRow.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher.MonoOnAssembly.") || stackTraceRow.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher.MonoCallableOnAssembly.") || stackTraceRow.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxCallableOnAssembly.") || stackTraceRow.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher.Hooks") || stackTraceRow.startsWith("sun.reflect") || stackTraceRow.startsWith("java.util.concurrent.ThreadPoolExecutor") || stackTraceRow.startsWith("java.lang.reflect");
    }
    
    static String extractOperatorAssemblyInformation(final String source) {
        final String[] parts = extractOperatorAssemblyInformationParts(source);
        switch (parts.length) {
            case 0: {
                return "[no operator assembly information]";
            }
            default: {
                return String.join(" \u21e2 ", (CharSequence[])parts);
            }
        }
    }
    
    static boolean isUserCode(final String line) {
        return !line.startsWith("ru.elementcraft.commons.__libraries__.reactor.core.publisher") || line.contains("Test");
    }
    
    static String[] extractOperatorAssemblyInformationParts(final String source) {
        final String[] uncleanTraces = source.split("\n");
        final List<String> traces = Stream.of(uncleanTraces).map((Function<? super String, ?>)String::trim).filter(s -> !s.isEmpty()).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        if (traces.isEmpty()) {
            return new String[0];
        }
        int i;
        for (i = 0; i < traces.size() && !isUserCode(traces.get(i)); ++i) {}
        String apiLine;
        String userCodeLine;
        if (i == 0) {
            apiLine = "";
            userCodeLine = traces.get(0);
        }
        else if (i == traces.size()) {
            apiLine = "";
            userCodeLine = traces.get(i - 1).replaceFirst("ru.elementcraft.commons.__libraries__.reactor.core.publisher.", "");
        }
        else {
            apiLine = traces.get(i - 1);
            userCodeLine = traces.get(i);
        }
        if (apiLine.isEmpty()) {
            return new String[] { userCodeLine };
        }
        final int linePartIndex = apiLine.indexOf(40);
        if (linePartIndex > 0) {
            apiLine = apiLine.substring(0, linePartIndex);
        }
        apiLine = apiLine.replaceFirst("ru.elementcraft.commons.__libraries__.reactor.core.publisher.", "");
        return new String[] { apiLine, "at " + userCodeLine };
    }
    
    static {
        full = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.trace.assembly.fullstacktrace", "false"));
        callSiteSupplierFactory = new CallSiteSupplierFactory();
    }
}
