// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.eclipse.angus.activation;

import java.util.LinkedHashMap;
import java.io.StringReader;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.InputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MailcapRegistry;

public class MailcapFile implements MailcapRegistry
{
    private Map<String, Map<String, List<String>>> type_hash;
    private Map<String, Map<String, List<String>>> fallback_hash;
    private Map<String, List<String>> native_commands;
    private static boolean addReverse;
    
    public MailcapFile(final String new_fname) throws IOException {
        this.type_hash = new HashMap<String, Map<String, List<String>>>();
        this.fallback_hash = new HashMap<String, Map<String, List<String>>>();
        this.native_commands = new HashMap<String, List<String>>();
        LogSupport.log("new MailcapFile: file " + new_fname);
        try (final BufferedReader reader = new BufferedReader(new FileReader(new_fname))) {
            this.parse(reader);
        }
    }
    
    public MailcapFile(final InputStream is) throws IOException {
        this.type_hash = new HashMap<String, Map<String, List<String>>>();
        this.fallback_hash = new HashMap<String, Map<String, List<String>>>();
        this.native_commands = new HashMap<String, List<String>>();
        LogSupport.log("new MailcapFile: InputStream");
        this.parse(new BufferedReader(new InputStreamReader(is, StandardCharsets.ISO_8859_1)));
    }
    
    public MailcapFile() {
        this.type_hash = new HashMap<String, Map<String, List<String>>>();
        this.fallback_hash = new HashMap<String, Map<String, List<String>>>();
        this.native_commands = new HashMap<String, List<String>>();
        LogSupport.log("new MailcapFile: default");
    }
    
    @Override
    public Map<String, List<String>> getMailcapList(final String mime_type) {
        return this.getMailcapList(mime_type, this.type_hash);
    }
    
    @Override
    public Map<String, List<String>> getMailcapFallbackList(final String mime_type) {
        return this.getMailcapList(mime_type, this.fallback_hash);
    }
    
    private Map<String, List<String>> getMailcapList(final String mime_type, final Map<String, Map<String, List<String>>> db) {
        Map<String, List<String>> search_result = null;
        Map<String, List<String>> wildcard_result = null;
        search_result = db.get(mime_type);
        final int separator = mime_type.indexOf(47);
        final String subtype = mime_type.substring(separator + 1);
        if (!subtype.equals("*")) {
            final String type = mime_type.substring(0, separator + 1) + "*";
            wildcard_result = db.get(type);
            if (wildcard_result != null) {
                if (search_result != null) {
                    search_result = this.mergeResults(search_result, wildcard_result);
                }
                else {
                    search_result = wildcard_result;
                }
            }
        }
        return search_result;
    }
    
    @Override
    public String[] getMimeTypes() {
        final Set<String> types = new HashSet<String>(this.type_hash.keySet());
        types.addAll(this.fallback_hash.keySet());
        types.addAll(this.native_commands.keySet());
        String[] mts = new String[types.size()];
        mts = types.toArray(mts);
        return mts;
    }
    
    @Override
    public String[] getNativeCommands(final String mime_type) {
        String[] cmds = null;
        final List<String> v = this.native_commands.get(mime_type.toLowerCase(Locale.ENGLISH));
        if (v != null) {
            cmds = new String[v.size()];
            cmds = v.toArray(cmds);
        }
        return cmds;
    }
    
    private Map<String, List<String>> mergeResults(final Map<String, List<String>> first, final Map<String, List<String>> second) {
        final Iterator<String> verb_enum = second.keySet().iterator();
        final Map<String, List<String>> clonedHash = new HashMap<String, List<String>>(first);
        while (verb_enum.hasNext()) {
            final String verb = verb_enum.next();
            List<String> cmdVector = clonedHash.get(verb);
            if (cmdVector == null) {
                clonedHash.put(verb, second.get(verb));
            }
            else {
                final List<String> oldV = second.get(verb);
                cmdVector = new ArrayList<String>(cmdVector);
                cmdVector.addAll(oldV);
                clonedHash.put(verb, cmdVector);
            }
        }
        return clonedHash;
    }
    
    @Override
    public void appendToMailcap(final String mail_cap) {
        LogSupport.log("appendToMailcap: " + mail_cap);
        try {
            this.parse(new BufferedReader(new StringReader(mail_cap)));
        }
        catch (final IOException ex) {}
    }
    
    private void parse(final BufferedReader reader) throws IOException {
        String line = null;
        String continued = null;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            try {
                if (line.charAt(0) == '#') {
                    continue;
                }
                if (line.charAt(line.length() - 1) == '\\') {
                    if (continued != null) {
                        continued += line.substring(0, line.length() - 1);
                    }
                    else {
                        continued = line.substring(0, line.length() - 1);
                    }
                }
                else if (continued != null) {
                    continued += line;
                    try {
                        this.parseLine(continued);
                    }
                    catch (final MailcapParseException ex) {}
                    continued = null;
                }
                else {
                    try {
                        this.parseLine(line);
                    }
                    catch (final MailcapParseException ex2) {}
                }
            }
            catch (final StringIndexOutOfBoundsException ex3) {}
        }
    }
    
    protected void parseLine(final String mailcapEntry) throws MailcapParseException, IOException {
        final MailcapTokenizer tokenizer = new MailcapTokenizer(mailcapEntry);
        tokenizer.setIsAutoquoting(false);
        LogSupport.log("parse: " + mailcapEntry);
        int currentToken = tokenizer.nextToken();
        if (currentToken != 2) {
            reportParseError(2, currentToken, tokenizer.getCurrentTokenValue());
        }
        final String primaryType = tokenizer.getCurrentTokenValue().toLowerCase(Locale.ENGLISH);
        String subType = "*";
        currentToken = tokenizer.nextToken();
        if (currentToken != 47 && currentToken != 59) {
            reportParseError(47, 59, currentToken, tokenizer.getCurrentTokenValue());
        }
        if (currentToken == 47) {
            currentToken = tokenizer.nextToken();
            if (currentToken != 2) {
                reportParseError(2, currentToken, tokenizer.getCurrentTokenValue());
            }
            subType = tokenizer.getCurrentTokenValue().toLowerCase(Locale.ENGLISH);
            currentToken = tokenizer.nextToken();
        }
        final String mimeType = primaryType + "/" + subType;
        LogSupport.log("  Type: " + mimeType);
        final Map<String, List<String>> commands = new LinkedHashMap<String, List<String>>();
        if (currentToken != 59) {
            reportParseError(59, currentToken, tokenizer.getCurrentTokenValue());
        }
        tokenizer.setIsAutoquoting(true);
        currentToken = tokenizer.nextToken();
        tokenizer.setIsAutoquoting(false);
        if (currentToken != 2 && currentToken != 59) {
            reportParseError(2, 59, currentToken, tokenizer.getCurrentTokenValue());
        }
        if (currentToken == 2) {
            List<String> v = this.native_commands.get(mimeType);
            if (v == null) {
                v = new ArrayList<String>();
                v.add(mailcapEntry);
                this.native_commands.put(mimeType, v);
            }
            else {
                v.add(mailcapEntry);
            }
        }
        if (currentToken != 59) {
            currentToken = tokenizer.nextToken();
        }
        if (currentToken == 59) {
            boolean isFallback = false;
            do {
                currentToken = tokenizer.nextToken();
                if (currentToken != 2) {
                    reportParseError(2, currentToken, tokenizer.getCurrentTokenValue());
                }
                final String paramName = tokenizer.getCurrentTokenValue().toLowerCase(Locale.ENGLISH);
                currentToken = tokenizer.nextToken();
                if (currentToken != 61 && currentToken != 59 && currentToken != 5) {
                    reportParseError(61, 59, 5, currentToken, tokenizer.getCurrentTokenValue());
                }
                if (currentToken == 61) {
                    tokenizer.setIsAutoquoting(true);
                    currentToken = tokenizer.nextToken();
                    tokenizer.setIsAutoquoting(false);
                    if (currentToken != 2) {
                        reportParseError(2, currentToken, tokenizer.getCurrentTokenValue());
                    }
                    final String paramValue = tokenizer.getCurrentTokenValue();
                    if (paramName.startsWith("x-java-")) {
                        final String commandName = paramName.substring(7);
                        if (commandName.equals("fallback-entry") && paramValue.equalsIgnoreCase("true")) {
                            isFallback = true;
                        }
                        else {
                            LogSupport.log("    Command: " + commandName + ", Class: " + paramValue);
                            final List<String> classes = commands.computeIfAbsent(commandName, k -> new ArrayList());
                            if (MailcapFile.addReverse) {
                                classes.add(0, paramValue);
                            }
                            else {
                                classes.add(paramValue);
                            }
                        }
                    }
                    currentToken = tokenizer.nextToken();
                }
            } while (currentToken == 59);
            final Map<String, Map<String, List<String>>> masterHash = isFallback ? this.fallback_hash : this.type_hash;
            final Map<String, List<String>> curcommands = masterHash.get(mimeType);
            if (curcommands == null) {
                masterHash.put(mimeType, commands);
            }
            else {
                LogSupport.log("Merging commands for type " + mimeType);
                for (final String cmdName : curcommands.keySet()) {
                    final List<String> ccv = curcommands.get(cmdName);
                    final List<String> cv = commands.get(cmdName);
                    if (cv == null) {
                        continue;
                    }
                    for (final String clazz : cv) {
                        if (!ccv.contains(clazz)) {
                            if (MailcapFile.addReverse) {
                                ccv.add(0, clazz);
                            }
                            else {
                                ccv.add(clazz);
                            }
                        }
                    }
                }
                for (final String cmdName : commands.keySet()) {
                    if (curcommands.containsKey(cmdName)) {
                        continue;
                    }
                    final List<String> cv2 = commands.get(cmdName);
                    curcommands.put(cmdName, cv2);
                }
            }
        }
        else if (currentToken != 5) {
            reportParseError(5, 59, currentToken, tokenizer.getCurrentTokenValue());
        }
    }
    
    protected static void reportParseError(final int expectedToken, final int actualToken, final String actualTokenValue) throws MailcapParseException {
        throw new MailcapParseException("Encountered a " + MailcapTokenizer.nameForToken(actualToken) + " token (" + actualTokenValue + ") while expecting a " + MailcapTokenizer.nameForToken(expectedToken) + " token.");
    }
    
    protected static void reportParseError(final int expectedToken, final int otherExpectedToken, final int actualToken, final String actualTokenValue) throws MailcapParseException {
        throw new MailcapParseException("Encountered a " + MailcapTokenizer.nameForToken(actualToken) + " token (" + actualTokenValue + ") while expecting a " + MailcapTokenizer.nameForToken(expectedToken) + " or a " + MailcapTokenizer.nameForToken(otherExpectedToken) + " token.");
    }
    
    protected static void reportParseError(final int expectedToken, final int otherExpectedToken, final int anotherExpectedToken, final int actualToken, final String actualTokenValue) throws MailcapParseException {
        throw new MailcapParseException("Encountered a " + MailcapTokenizer.nameForToken(actualToken) + " token (" + actualTokenValue + ") while expecting a " + MailcapTokenizer.nameForToken(expectedToken) + ", a " + MailcapTokenizer.nameForToken(otherExpectedToken) + ", or a " + MailcapTokenizer.nameForToken(anotherExpectedToken) + " token.");
    }
    
    static {
        MailcapFile.addReverse = false;
        try {
            MailcapFile.addReverse = Boolean.getBoolean("angus.activation.addreverse");
        }
        catch (final Throwable t) {}
    }
}
