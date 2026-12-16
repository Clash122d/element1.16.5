// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.security.AccessController;
import java.io.Reader;
import java.io.StringReader;
import java.io.StreamTokenizer;
import java.util.concurrent.TimeUnit;
import java.io.ByteArrayOutputStream;
import java.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.io.File;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.io.OutputStream;
import java.io.InputStream;
import java.util.Map;

class CommandExecutor
{
    private static final int BUFFER_SIZE = 1024;
    private static final boolean IS_WINDOWS;
    private static final String CYGDRIVE = "/cygdrive/";
    private static final String HOME_DIRECTORY;
    private static final String[] redirectPrefixes;
    private static final RedirectType[] redirects;
    static final int EXIT_SUCCESS = 0;
    static final int EXIT_FAILURE = 1;
    private Map<String, String> environment;
    private String inputString;
    private String outputString;
    private String errorString;
    private int exitCode;
    private InputStream inputStream;
    private OutputStream outputStream;
    private OutputStream errorStream;
    private final List<ProcessBuilder> processBuilders;
    
    CommandExecutor() {
        this.processBuilders = new ArrayList<ProcessBuilder>();
        this.environment = new HashMap<String, String>();
        this.inputString = "";
        this.outputString = "";
        this.errorString = "";
        this.exitCode = 0;
        this.inputStream = null;
        this.outputStream = null;
        this.errorStream = null;
    }
    
    private String envVarValue(final String key, final String deflt) {
        return this.environment.getOrDefault(key, deflt);
    }
    
    private long envVarLongValue(final String key) {
        try {
            return Long.parseLong(this.envVarValue(key, "0"));
        }
        catch (final NumberFormatException ex) {
            return 0L;
        }
    }
    
    private boolean envVarBooleanValue(final String key) {
        return this.envVarLongValue(key) != 0L;
    }
    
    private static String stripQuotes(String token) {
        if ((token.startsWith("\"") && token.endsWith("\"")) || (token.startsWith("'") && token.endsWith("'"))) {
            token = token.substring(1, token.length() - 1);
        }
        return token;
    }
    
    private static Path resolvePath(final String cwd, final String fileName) {
        return Paths.get(sanitizePath(cwd), new String[0]).resolve(fileName).normalize();
    }
    
    private boolean builtIn(final List<String> cmd, final String cwd) {
        final String s = cmd.get(0);
        switch (s) {
            case "cd": {
                final boolean cygpath = CommandExecutor.IS_WINDOWS && cwd.startsWith("/cygdrive/");
                final String newCWD = (cmd.size() < 2) ? CommandExecutor.HOME_DIRECTORY : cmd.get(1);
                final Path cwdPath = resolvePath(cwd, newCWD);
                final File file = cwdPath.toFile();
                if (!file.exists()) {
                    this.reportError("file.not.exist", file.toString());
                    return true;
                }
                if (!file.isDirectory()) {
                    this.reportError("not.directory", file.toString());
                    return true;
                }
                String scwd = cwdPath.toString();
                if (cygpath && scwd.length() >= 2 && Character.isLetter(scwd.charAt(0)) && scwd.charAt(1) == ':') {
                    scwd = "/cygdrive/" + Character.toLowerCase(scwd.charAt(0)) + "/" + scwd.substring(2);
                }
                this.environment.put("PWD", scwd);
                return true;
            }
            case "setenv": {
                if (3 <= cmd.size()) {
                    final String key = cmd.get(1);
                    final String value = cmd.get(2);
                    this.environment.put(key, value);
                }
                return true;
            }
            case "unsetenv": {
                if (2 <= cmd.size()) {
                    final String key = cmd.get(1);
                    this.environment.remove(key);
                }
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private List<String> preprocessCommand(final List<String> tokens, final String cwd, final RedirectInfo redirectInfo) {
        final List<String> command = new ArrayList<String>();
        final Iterator<String> iterator = tokens.iterator();
        while (iterator.hasNext()) {
            final String token = iterator.next();
            if (redirectInfo.check(token, iterator, cwd)) {
                continue;
            }
            command.add(stripQuotes(token));
        }
        if (command.size() > 0) {
            command.set(0, sanitizePath(command.get(0)));
        }
        return command;
    }
    
    private static String sanitizePath(final String d) {
        if (!CommandExecutor.IS_WINDOWS || !d.startsWith("/cygdrive/")) {
            return d;
        }
        final String pd = d.substring("/cygdrive/".length());
        if (pd.length() >= 2 && pd.charAt(1) == '/') {
            return pd.charAt(0) + ":" + pd.substring(1);
        }
        if (pd.length() == 1) {
            return "" + pd.charAt(0);
        }
        return d;
    }
    
    private void createProcessBuilder(final List<String> command, final String cwd, final RedirectInfo redirectInfo) {
        final ProcessBuilder pb = new ProcessBuilder(command);
        pb.directory(new File(sanitizePath(cwd)));
        final Map<String, String> processEnvironment = pb.environment();
        processEnvironment.clear();
        processEnvironment.putAll(this.environment);
        redirectInfo.apply(pb);
        this.processBuilders.add(pb);
    }
    
    private void command(final List<String> tokens, final boolean isPiped) {
        if (this.envVarBooleanValue("JJS_ECHO")) {
            System.out.println(String.join(" ", tokens));
        }
        final String cwd = this.envVarValue("PWD", CommandExecutor.HOME_DIRECTORY);
        final RedirectInfo redirectInfo = new RedirectInfo();
        final List<String> command = this.preprocessCommand(tokens, cwd, redirectInfo);
        if (command.isEmpty() || this.builtIn(command, cwd)) {
            return;
        }
        this.createProcessBuilder(command, cwd, redirectInfo);
        if (isPiped) {
            return;
        }
        final ProcessBuilder firstProcessBuilder = this.processBuilders.get(0);
        final ProcessBuilder lastProcessBuilder = this.processBuilders.get(this.processBuilders.size() - 1);
        boolean inputIsPipe = firstProcessBuilder.redirectInput() == ProcessBuilder.Redirect.PIPE;
        boolean outputIsPipe = lastProcessBuilder.redirectOutput() == ProcessBuilder.Redirect.PIPE;
        boolean errorIsPipe = lastProcessBuilder.redirectError() == ProcessBuilder.Redirect.PIPE;
        final boolean inheritIO = this.envVarBooleanValue("JJS_INHERIT_IO");
        if (inputIsPipe && (inheritIO || this.inputStream == System.in)) {
            firstProcessBuilder.redirectInput(ProcessBuilder.Redirect.INHERIT);
            inputIsPipe = false;
        }
        if (outputIsPipe && (inheritIO || this.outputStream == System.out)) {
            lastProcessBuilder.redirectOutput(ProcessBuilder.Redirect.INHERIT);
            outputIsPipe = false;
        }
        if (errorIsPipe && (inheritIO || this.errorStream == System.err)) {
            lastProcessBuilder.redirectError(ProcessBuilder.Redirect.INHERIT);
            errorIsPipe = false;
        }
        final List<Process> processes = new ArrayList<Process>();
        for (final ProcessBuilder pb : this.processBuilders) {
            try {
                processes.add(pb.start());
            }
            catch (final IOException ex) {
                this.reportError("unknown.command", String.join(" ", pb.command()));
                return;
            }
        }
        this.processBuilders.clear();
        final Process firstProcess = processes.get(0);
        final Process lastProcess = processes.get(processes.size() - 1);
        ByteArrayOutputStream byteOutputStream = null;
        ByteArrayOutputStream byteErrorStream = null;
        final List<Piper> piperThreads = new ArrayList<Piper>();
        if (inputIsPipe) {
            piperThreads.add(new Piper(Objects.requireNonNullElseGet(this.inputStream, () -> new ByteArrayInputStream(this.inputString.getBytes())), firstProcess.getOutputStream()).start());
        }
        if (outputIsPipe) {
            if (this.outputStream != null) {
                piperThreads.add(new Piper(lastProcess.getInputStream(), this.outputStream).start());
            }
            else {
                byteOutputStream = new ByteArrayOutputStream(1024);
                piperThreads.add(new Piper(lastProcess.getInputStream(), byteOutputStream).start());
            }
        }
        if (errorIsPipe) {
            if (this.errorStream != null) {
                piperThreads.add(new Piper(lastProcess.getErrorStream(), this.errorStream).start());
            }
            else {
                byteErrorStream = new ByteArrayOutputStream(1024);
                piperThreads.add(new Piper(lastProcess.getErrorStream(), byteErrorStream).start());
            }
        }
        for (int i = 0, n = processes.size() - 1; i < n; ++i) {
            final Process prev = processes.get(i);
            final Process next = processes.get(i + 1);
            piperThreads.add(new Piper(prev.getInputStream(), next.getOutputStream()).start());
        }
        try {
            final long timeout = this.envVarLongValue("JJS_TIMEOUT");
            if (timeout != 0L) {
                if (lastProcess.waitFor(timeout, TimeUnit.MILLISECONDS)) {
                    this.exitCode = lastProcess.exitValue();
                }
                else {
                    this.reportError("timeout", Long.toString(timeout));
                }
            }
            else {
                this.exitCode = lastProcess.waitFor();
            }
            for (final Piper piper : piperThreads) {
                piper.join();
            }
            this.outputString += ((byteOutputStream != null) ? byteOutputStream.toString() : "");
            this.errorString += ((byteErrorStream != null) ? byteErrorStream.toString() : "");
        }
        catch (final InterruptedException ex2) {
            processes.forEach(p -> {
                if (p.isAlive()) {
                    p.destroy();
                }
                this.exitCode = ((this.exitCode == 0) ? p.exitValue() : this.exitCode);
                return;
            });
        }
        if (this.exitCode != 0 && this.envVarBooleanValue("JJS_THROW_ON_EXIT")) {
            throw ECMAErrors.rangeError("exec.returned.non.zero", ScriptRuntime.safeToString(this.exitCode));
        }
    }
    
    private static StreamTokenizer createTokenizer(final String script) {
        final StreamTokenizer tokenizer = new StreamTokenizer(new StringReader(script));
        tokenizer.resetSyntax();
        tokenizer.wordChars(0, 255);
        tokenizer.whitespaceChars(0, 32);
        tokenizer.commentChar(35);
        tokenizer.quoteChar(34);
        tokenizer.quoteChar(39);
        tokenizer.eolIsSignificant(true);
        tokenizer.ordinaryChar(59);
        tokenizer.ordinaryChar(124);
        return tokenizer;
    }
    
    void process(final String script) {
        final StreamTokenizer tokenizer = createTokenizer(script);
        final List<String> command = new ArrayList<String>();
        final StringBuilder sb = new StringBuilder();
        try {
            while (tokenizer.nextToken() != -1) {
                String token = tokenizer.sval;
                if (token == null) {
                    if (sb.length() != 0) {
                        command.add(sb.append(token).toString());
                        sb.setLength();
                    }
                    this.command(command, tokenizer.ttype == 124);
                    if (this.exitCode != 0) {
                        return;
                    }
                    command.clear();
                }
                else if (token.endsWith("\\")) {
                    sb.append(token, 0, token.length() - 1).append(' ');
                }
                else if (sb.length() == 0) {
                    if (tokenizer.ttype != -3) {
                        sb.append((char)tokenizer.ttype);
                        sb.append(token);
                        sb.append((char)tokenizer.ttype);
                        token = sb.toString();
                        sb.setLength();
                    }
                    command.add(token);
                }
                else {
                    command.add(sb.append(token).toString());
                    sb.setLength();
                }
            }
        }
        catch (final IOException ex) {}
        if (sb.length() != 0) {
            command.add(sb.toString());
        }
        this.command(command, false);
    }
    
    void process(final List<String> tokens) {
        final List<String> command = new ArrayList<String>();
        final Iterator<String> iterator = tokens.iterator();
        while (iterator.hasNext() && this.exitCode == 0) {
            final String token = iterator.next();
            if (token == null) {
                continue;
            }
            final String s = token;
            switch (s) {
                case "|": {
                    this.command(command, true);
                    command.clear();
                    continue;
                }
                case ";": {
                    this.command(command, false);
                    command.clear();
                    continue;
                }
                default: {
                    command.add(token);
                    continue;
                }
            }
        }
        this.command(command, false);
    }
    
    void reportError(final String msg, final String object) {
        this.errorString += ECMAErrors.getMessage("range.error.exec." + msg, object);
        this.exitCode = 1;
    }
    
    String getOutputString() {
        return this.outputString;
    }
    
    String getErrorString() {
        return this.errorString;
    }
    
    int getExitCode() {
        return this.exitCode;
    }
    
    void setEnvironment(final Map<String, String> environment) {
        this.environment = environment;
    }
    
    void setInputStream(final InputStream inputStream) {
        this.inputStream = inputStream;
    }
    
    void setInputString(final String inputString) {
        this.inputString = inputString;
    }
    
    void setOutputStream(final OutputStream outputStream) {
        this.outputStream = outputStream;
    }
    
    void setErrorStream(final OutputStream errorStream) {
        this.errorStream = errorStream;
    }
    
    static {
        IS_WINDOWS = AccessController.doPrivileged(() -> System.getProperty("os.name").contains("Windows"));
        HOME_DIRECTORY = AccessController.doPrivileged(() -> System.getProperty("user.home"));
        redirectPrefixes = new String[] { "<", "0<", ">", "1>", ">>", "1>>", "2>", "2>>", "&>", "2>&1" };
        redirects = new RedirectType[] { RedirectType.REDIRECT_INPUT, RedirectType.REDIRECT_INPUT, RedirectType.REDIRECT_OUTPUT, RedirectType.REDIRECT_OUTPUT, RedirectType.REDIRECT_OUTPUT_APPEND, RedirectType.REDIRECT_OUTPUT_APPEND, RedirectType.REDIRECT_ERROR, RedirectType.REDIRECT_ERROR_APPEND, RedirectType.REDIRECT_OUTPUT_ERROR_APPEND, RedirectType.REDIRECT_ERROR_TO_OUTPUT };
    }
    
    enum RedirectType
    {
        NO_REDIRECT, 
        REDIRECT_INPUT, 
        REDIRECT_OUTPUT, 
        REDIRECT_OUTPUT_APPEND, 
        REDIRECT_ERROR, 
        REDIRECT_ERROR_APPEND, 
        REDIRECT_OUTPUT_ERROR_APPEND, 
        REDIRECT_ERROR_TO_OUTPUT;
    }
    
    private static class RedirectInfo
    {
        private boolean hasRedirects;
        private ProcessBuilder.Redirect inputRedirect;
        private ProcessBuilder.Redirect outputRedirect;
        private ProcessBuilder.Redirect errorRedirect;
        private boolean mergeError;
        
        RedirectInfo() {
            this.hasRedirects = false;
            this.inputRedirect = ProcessBuilder.Redirect.PIPE;
            this.outputRedirect = ProcessBuilder.Redirect.PIPE;
            this.errorRedirect = ProcessBuilder.Redirect.PIPE;
            this.mergeError = false;
        }
        
        boolean check(String token, final Iterator<String> iterator, final String cwd) {
            for (int i = 0; i < CommandExecutor.redirectPrefixes.length; ++i) {
                final String prefix = CommandExecutor.redirectPrefixes[i];
                if (token.startsWith(prefix)) {
                    this.hasRedirects = true;
                    final RedirectType redirect = CommandExecutor.redirects[i];
                    token = token.substring(prefix.length());
                    File file = null;
                    if (redirect != RedirectType.REDIRECT_ERROR_TO_OUTPUT) {
                        if (token.length() == 0) {
                            if (iterator.hasNext()) {
                                token = iterator.next();
                            }
                            else {
                                token = (CommandExecutor.IS_WINDOWS ? "NUL:" : "/dev/null");
                            }
                        }
                        file = CommandExecutor.resolvePath(cwd, token).toFile();
                    }
                    switch (redirect) {
                        case REDIRECT_INPUT: {
                            this.inputRedirect = ProcessBuilder.Redirect.from(file);
                            break;
                        }
                        case REDIRECT_OUTPUT: {
                            this.outputRedirect = ProcessBuilder.Redirect.to(file);
                            break;
                        }
                        case REDIRECT_OUTPUT_APPEND: {
                            this.outputRedirect = ProcessBuilder.Redirect.appendTo(file);
                            break;
                        }
                        case REDIRECT_ERROR: {
                            this.errorRedirect = ProcessBuilder.Redirect.to(file);
                            break;
                        }
                        case REDIRECT_ERROR_APPEND: {
                            this.errorRedirect = ProcessBuilder.Redirect.appendTo(file);
                            break;
                        }
                        case REDIRECT_OUTPUT_ERROR_APPEND: {
                            this.outputRedirect = ProcessBuilder.Redirect.to(file);
                            this.errorRedirect = ProcessBuilder.Redirect.to(file);
                            this.mergeError = true;
                            break;
                        }
                        case REDIRECT_ERROR_TO_OUTPUT: {
                            this.mergeError = true;
                            break;
                        }
                        default: {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        
        void apply(final ProcessBuilder pb) {
            if (this.hasRedirects) {
                final File outputFile = this.outputRedirect.file();
                final File errorFile = this.errorRedirect.file();
                if (outputFile != null && outputFile.equals(errorFile)) {
                    this.mergeError = true;
                }
                pb.redirectInput(this.inputRedirect);
                pb.redirectOutput(this.outputRedirect);
                pb.redirectError(this.errorRedirect);
                pb.redirectErrorStream(this.mergeError);
            }
        }
    }
    
    private static class Piper implements Runnable
    {
        private final InputStream input;
        private final OutputStream output;
        private final Thread thread;
        
        Piper(final InputStream input, final OutputStream output) {
            this.input = input;
            this.output = output;
            this.thread = new Thread(this, "$EXEC Piper");
        }
        
        Piper start() {
            this.thread.setDaemon(true);
            this.thread.start();
            return this;
        }
        
        @Override
        public void run() {
            try {
                final byte[] b = new byte[1024];
                int read;
                while (-1 < (read = this.input.read(b, 0, b.length))) {
                    this.output.write(b, 0, read);
                }
            }
            catch (final Exception e) {
                throw new RuntimeException("Broken pipe", e);
            }
            finally {
                try {
                    this.input.close();
                }
                catch (final IOException ex) {}
                try {
                    this.output.close();
                }
                catch (final IOException ex2) {}
            }
        }
        
        public void join() throws InterruptedException {
            this.thread.join();
        }
    }
}
