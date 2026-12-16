// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.lang.invoke.MethodHandles;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Objects;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.io.OutputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import com.extendedclip.deluxemenus.libs.nashorn.internal.objects.NativeArray;
import java.io.File;
import java.io.IOException;
import java.util.function.Function;
import java.lang.invoke.MethodHandle;

public final class ScriptingFunctions
{
    public static final MethodHandle READLINE;
    public static final MethodHandle READFULLY;
    public static final MethodHandle EXEC;
    public static final String EXEC_NAME = "$EXEC";
    public static final String OUT_NAME = "$OUT";
    public static final String ERR_NAME = "$ERR";
    public static final String EXIT_NAME = "$EXIT";
    public static final String ENV_NAME = "$ENV";
    public static final String PWD_NAME = "PWD";
    private static Function<String, String> readLineHelper;
    
    private ScriptingFunctions() {
    }
    
    public static Object readLine(final Object self, final Object prompt) throws IOException {
        return readLine(prompt);
    }
    
    public static Object readFully(final Object self, final Object file) throws IOException {
        File f = null;
        if (file instanceof File) {
            f = (File)file;
        }
        else if (JSType.isString(file)) {
            f = new File(((CharSequence)file).toString());
        }
        if (f == null || !f.isFile()) {
            throw ECMAErrors.typeError("not.a.file", ScriptRuntime.safeToString(file));
        }
        return new String(Source.readFully(f));
    }
    
    public static Object exec(final Object self, final Object... args) {
        final Object arg0 = (args.length > 0) ? args[0] : ScriptRuntime.UNDEFINED;
        final Object arg2 = (args.length > 1) ? args[1] : ScriptRuntime.UNDEFINED;
        final Object arg3 = (args.length > 2) ? args[2] : ScriptRuntime.UNDEFINED;
        final Object arg4 = (args.length > 3) ? args[3] : ScriptRuntime.UNDEFINED;
        InputStream inputStream = null;
        OutputStream outputStream = null;
        OutputStream errorStream = null;
        String script = null;
        List<String> tokens = null;
        String inputString = null;
        if (arg0 instanceof NativeArray) {
            final String[] array = (String[])JSType.toJavaArray(arg0, String.class);
            tokens = new ArrayList<String>(Arrays.asList(array));
        }
        else {
            script = JSType.toString(arg0);
        }
        if (arg2 instanceof InputStream) {
            inputStream = (InputStream)arg2;
        }
        else {
            inputString = JSType.toString(arg2);
        }
        if (arg3 instanceof OutputStream) {
            outputStream = (OutputStream)arg3;
        }
        if (arg4 instanceof OutputStream) {
            errorStream = (OutputStream)arg4;
        }
        final ScriptObject global = Context.getGlobal();
        final Map<String, String> environment = new HashMap<String, String>();
        final Object env = global.get("$ENV");
        if (env instanceof ScriptObject) {
            final ScriptObject envProperties = (ScriptObject)env;
            envProperties.entrySet().forEach(entry -> environment.put(JSType.toString(entry.getKey()), JSType.toString(entry.getValue())));
        }
        final Object exec = global.get("$EXEC");
        assert exec instanceof ScriptObject : "$EXEC is not a script object!";
        final CommandExecutor executor = new CommandExecutor();
        executor.setInputString(inputString);
        executor.setInputStream(inputStream);
        executor.setOutputStream(outputStream);
        executor.setErrorStream(errorStream);
        executor.setEnvironment(environment);
        if (tokens != null) {
            executor.process(tokens);
        }
        else {
            executor.process(script);
        }
        final String outString = executor.getOutputString();
        final String errString = executor.getErrorString();
        final int exitCode = executor.getExitCode();
        global.set("$OUT", outString, 0);
        global.set("$ERR", errString, 0);
        global.set("$EXIT", exitCode, 0);
        return outString;
    }
    
    public static void setReadLineHelper(final Function<String, String> func) {
        ScriptingFunctions.readLineHelper = Objects.requireNonNull(func);
    }
    
    public static Function<String, String> getReadLineHelper() {
        return ScriptingFunctions.readLineHelper;
    }
    
    public static String readLine(final Object prompt) throws IOException {
        final String p = (prompt != ScriptRuntime.UNDEFINED) ? JSType.toString(prompt) : "";
        if (ScriptingFunctions.readLineHelper != null) {
            return ScriptingFunctions.readLineHelper.apply(p);
        }
        System.out.print(p);
        final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        return reader.readLine();
    }
    
    private static MethodHandle findOwnMH(final String name, final Class<?> rtype, final Class<?>... types) {
        return Lookup.MH.findStatic(MethodHandles.lookup(), ScriptingFunctions.class, name, Lookup.MH.type(rtype, types));
    }
    
    static {
        READLINE = findOwnMH("readLine", Object.class, Object.class, Object.class);
        READFULLY = findOwnMH("readFully", Object.class, Object.class, Object.class);
        EXEC = findOwnMH("exec", Object.class, Object.class, Object[].class);
    }
}
