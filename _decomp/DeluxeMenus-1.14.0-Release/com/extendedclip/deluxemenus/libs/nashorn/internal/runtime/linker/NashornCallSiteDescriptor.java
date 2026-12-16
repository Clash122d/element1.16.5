// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import java.util.stream.Stream;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.AccessControlContextFactory;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import java.util.WeakHashMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import jdk.dynalink.Namespace;
import jdk.dynalink.StandardOperation;
import jdk.dynalink.NamespaceOperation;
import jdk.dynalink.StandardNamespace;
import java.security.AccessController;
import java.util.Objects;
import java.lang.ref.WeakReference;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import jdk.dynalink.NamedOperation;
import java.lang.ref.Reference;
import java.security.AccessControlContext;
import java.util.Map;
import jdk.dynalink.Operation;
import jdk.dynalink.CallSiteDescriptor;

public final class NashornCallSiteDescriptor extends CallSiteDescriptor
{
    public static final int GET_PROPERTY = 0;
    public static final int GET_ELEMENT = 1;
    public static final int GET_METHOD_PROPERTY = 2;
    public static final int GET_METHOD_ELEMENT = 3;
    public static final int SET_PROPERTY = 4;
    public static final int SET_ELEMENT = 5;
    public static final int REMOVE_PROPERTY = 6;
    public static final int REMOVE_ELEMENT = 7;
    public static final int CALL = 8;
    public static final int NEW = 9;
    private static final int OPERATION_MASK = 15;
    private static final Operation[] OPERATIONS;
    public static final int CALLSITE_SCOPE = 16;
    public static final int CALLSITE_STRICT = 32;
    public static final int CALLSITE_FAST_SCOPE = 64;
    public static final int CALLSITE_OPTIMISTIC = 128;
    public static final int CALLSITE_APPLY_TO_CALL = 256;
    public static final int CALLSITE_DECLARE = 512;
    public static final int CALLSITE_PROFILE = 1024;
    public static final int CALLSITE_TRACE = 2048;
    public static final int CALLSITE_TRACE_MISSES = 4096;
    public static final int CALLSITE_TRACE_ENTEREXIT = 8192;
    public static final int CALLSITE_TRACE_VALUES = 16384;
    public static final int CALLSITE_PROGRAM_POINT_SHIFT = 15;
    public static final int MAX_PROGRAM_POINT_VALUE = 131071;
    public static final int FLAGS_MASK = 32767;
    private static final ClassValue<Map<NashornCallSiteDescriptor, NashornCallSiteDescriptor>> canonicals;
    private static final AccessControlContext GET_LOOKUP_PERMISSION_CONTEXT;
    private static final Map<String, Reference<NamedOperation>>[] NAMED_OPERATIONS;
    private final int flags;
    
    public static void appendFlags(final int flags, final StringBuilder sb) {
        final int pp = flags >> 15;
        if (pp != 0) {
            sb.append(" pp=").append(pp);
        }
        if ((flags & 0x10) != 0x0) {
            if ((flags & 0x40) != 0x0) {
                sb.append(" fastscope");
            }
            else {
                sb.append(" scope");
            }
            if ((flags & 0x200) != 0x0) {
                sb.append(" declare");
            }
        }
        else {
            assert (flags & 0x40) == 0x0 : "can't be fastscope without scope";
        }
        if ((flags & 0x100) != 0x0) {
            sb.append(" apply2call");
        }
        if ((flags & 0x20) != 0x0) {
            sb.append(" strict");
        }
    }
    
    public static String getOperationName(final int flags) {
        switch (flags & 0xF) {
            case 0: {
                return "GET_PROPERTY";
            }
            case 1: {
                return "GET_ELEMENT";
            }
            case 2: {
                return "GET_METHOD_PROPERTY";
            }
            case 3: {
                return "GET_METHOD_ELEMENT";
            }
            case 4: {
                return "SET_PROPERTY";
            }
            case 5: {
                return "SET_ELEMENT";
            }
            case 6: {
                return "REMOVE_PROPERTY";
            }
            case 7: {
                return "REMOVE_ELEMENT";
            }
            case 8: {
                return "CALL";
            }
            case 9: {
                return "NEW";
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    public static NashornCallSiteDescriptor get(final MethodHandles.Lookup lookup, final String name, final MethodType methodType, final int flags) {
        final int opIndex = flags & 0xF;
        final Operation baseOp = NashornCallSiteDescriptor.OPERATIONS[opIndex];
        final String decodedName = NameCodec.decode(name);
        final Operation op = decodedName.isEmpty() ? baseOp : getNamedOperation(decodedName, opIndex, baseOp);
        return get(lookup, op, methodType, flags);
    }
    
    private static NamedOperation getNamedOperation(final String name, final int opIndex, final Operation baseOp) {
        final Map<String, Reference<NamedOperation>> namedOps = NashornCallSiteDescriptor.NAMED_OPERATIONS[opIndex];
        final Reference<NamedOperation> ref = namedOps.get(name);
        if (ref != null) {
            final NamedOperation existing = ref.get();
            if (existing != null) {
                return existing;
            }
        }
        final NamedOperation newOp = baseOp.named(name);
        namedOps.put(name, new WeakReference<NamedOperation>(newOp));
        return newOp;
    }
    
    private static NashornCallSiteDescriptor get(final MethodHandles.Lookup lookup, final Operation operation, final MethodType methodType, final int flags) {
        final NashornCallSiteDescriptor csd = new NashornCallSiteDescriptor(lookup, operation, methodType, flags);
        if (csd.isOptimistic()) {
            return csd;
        }
        final NashornCallSiteDescriptor canonical = NashornCallSiteDescriptor.canonicals.get(lookup.lookupClass()).putIfAbsent(csd, csd);
        return (canonical != null) ? canonical : csd;
    }
    
    private NashornCallSiteDescriptor(final MethodHandles.Lookup lookup, final Operation operation, final MethodType methodType, final int flags) {
        super(lookup, operation, methodType);
        this.flags = flags;
    }
    
    static MethodHandles.Lookup getLookupInternal(final CallSiteDescriptor csd) {
        if (csd instanceof NashornCallSiteDescriptor) {
            return csd.getLookupPrivileged();
        }
        Objects.requireNonNull(csd);
        return AccessController.doPrivileged(csd::getLookup, NashornCallSiteDescriptor.GET_LOOKUP_PERMISSION_CONTEXT);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return super.equals(obj) && this.flags == ((NashornCallSiteDescriptor)obj).flags;
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ this.flags;
    }
    
    public static String getOperand(final CallSiteDescriptor desc) {
        final Operation operation = desc.getOperation();
        return (operation instanceof NamedOperation) ? ((NamedOperation)operation).getName().toString() : null;
    }
    
    private static StandardNamespace findFirstStandardNamespace(final CallSiteDescriptor desc) {
        return StandardNamespace.findFirst(desc.getOperation());
    }
    
    public static boolean isMethodFirstOperation(final CallSiteDescriptor desc) {
        return findFirstStandardNamespace(desc) == StandardNamespace.METHOD;
    }
    
    public static boolean hasStandardNamespace(final CallSiteDescriptor desc) {
        return findFirstStandardNamespace(desc) != null;
    }
    
    public static Operation getBaseOperation(final CallSiteDescriptor desc) {
        return NamespaceOperation.getBaseOperation(NamedOperation.getBaseOperation(desc.getOperation()));
    }
    
    public static StandardOperation getStandardOperation(final CallSiteDescriptor desc) {
        return (StandardOperation)getBaseOperation(desc);
    }
    
    public static boolean contains(final CallSiteDescriptor desc, final StandardOperation operation, final StandardNamespace namespace) {
        return NamespaceOperation.contains(NamedOperation.getBaseOperation(desc.getOperation()), operation, namespace);
    }
    
    private String getFunctionErrorMessage(final Object obj) {
        final String funcDesc = getOperand(this);
        return (funcDesc != null) ? funcDesc : ScriptRuntime.safeToString(obj);
    }
    
    public static String getFunctionErrorMessage(final CallSiteDescriptor desc, final Object obj) {
        return (desc instanceof NashornCallSiteDescriptor) ? ((NashornCallSiteDescriptor)desc).getFunctionErrorMessage(obj) : ScriptRuntime.safeToString(obj);
    }
    
    public static int getFlags(final CallSiteDescriptor desc) {
        return (desc instanceof NashornCallSiteDescriptor) ? ((NashornCallSiteDescriptor)desc).flags : 0;
    }
    
    private boolean isFlag(final int flag) {
        return (this.flags & flag) != 0x0;
    }
    
    private static boolean isFlag(final CallSiteDescriptor desc, final int flag) {
        return (getFlags(desc) & flag) != 0x0;
    }
    
    public static boolean isScope(final CallSiteDescriptor desc) {
        return isFlag(desc, 16);
    }
    
    public static boolean isFastScope(final CallSiteDescriptor desc) {
        return isFlag(desc, 64);
    }
    
    public static boolean isStrict(final CallSiteDescriptor desc) {
        return isFlag(desc, 32);
    }
    
    public static boolean isApplyToCall(final CallSiteDescriptor desc) {
        return isFlag(desc, 256);
    }
    
    public static boolean isOptimistic(final CallSiteDescriptor desc) {
        return isFlag(desc, 128);
    }
    
    public static boolean isDeclaration(final CallSiteDescriptor desc) {
        return isFlag(desc, 512);
    }
    
    public static boolean isStrictFlag(final int flags) {
        return (flags & 0x20) != 0x0;
    }
    
    public static boolean isScopeFlag(final int flags) {
        return (flags & 0x10) != 0x0;
    }
    
    public static boolean isDeclaration(final int flags) {
        return (flags & 0x200) != 0x0;
    }
    
    public static int getProgramPoint(final CallSiteDescriptor desc) {
        assert isOptimistic(desc) : "program point requested from non-optimistic descriptor " + desc;
        return getFlags(desc) >> 15;
    }
    
    boolean isProfile() {
        return this.isFlag(1024);
    }
    
    boolean isTrace() {
        return this.isFlag(2048);
    }
    
    boolean isTraceMisses() {
        return this.isFlag(4096);
    }
    
    boolean isTraceEnterExit() {
        return this.isFlag(8192);
    }
    
    boolean isTraceObjects() {
        return this.isFlag(16384);
    }
    
    boolean isOptimistic() {
        return this.isFlag(128);
    }
    
    public CallSiteDescriptor changeMethodTypeInternal(final MethodType newMethodType) {
        return get(this.getLookupPrivileged(), this.getOperation(), newMethodType, this.flags);
    }
    
    @Override
    protected CallSiteDescriptor changeOperationInternal(final Operation newOperation) {
        return get(this.getLookupPrivileged(), newOperation, this.getMethodType(), this.flags);
    }
    
    static {
        OPERATIONS = new Operation[] { StandardOperation.GET.withNamespaces(StandardNamespace.PROPERTY, StandardNamespace.ELEMENT, StandardNamespace.METHOD), StandardOperation.GET.withNamespaces(StandardNamespace.ELEMENT, StandardNamespace.PROPERTY, StandardNamespace.METHOD), StandardOperation.GET.withNamespaces(StandardNamespace.METHOD, StandardNamespace.PROPERTY, StandardNamespace.ELEMENT), StandardOperation.GET.withNamespaces(StandardNamespace.METHOD, StandardNamespace.ELEMENT, StandardNamespace.PROPERTY), StandardOperation.SET.withNamespaces(StandardNamespace.PROPERTY, StandardNamespace.ELEMENT), StandardOperation.SET.withNamespaces(StandardNamespace.ELEMENT, StandardNamespace.PROPERTY), StandardOperation.REMOVE.withNamespaces(StandardNamespace.PROPERTY, StandardNamespace.ELEMENT), StandardOperation.REMOVE.withNamespaces(StandardNamespace.ELEMENT, StandardNamespace.PROPERTY), StandardOperation.CALL, StandardOperation.NEW };
        canonicals = new ClassValue<Map<NashornCallSiteDescriptor, NashornCallSiteDescriptor>>() {
            @Override
            protected Map<NashornCallSiteDescriptor, NashornCallSiteDescriptor> computeValue(final Class<?> type) {
                return new ConcurrentHashMap<NashornCallSiteDescriptor, NashornCallSiteDescriptor>();
            }
        };
        GET_LOOKUP_PERMISSION_CONTEXT = AccessControlContextFactory.createAccessControlContext("dynalink.getLookup");
        NAMED_OPERATIONS = Stream.generate(() -> Collections.synchronizedMap(new WeakHashMap<Object, Object>())).limit(NashornCallSiteDescriptor.OPERATIONS.length).toArray(Map[]::new);
    }
}
