// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Vocabulary;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATN;
import java.util.List;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATNDeserializer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.VocabularyImpl;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class InterpreterDataReader
{
    public static InterpreterData parseFile(final String fileName) {
        final InterpreterData result = new InterpreterData();
        result.ruleNames = new ArrayList<String>();
        try (final BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            final List<String> literalNames = new ArrayList<String>();
            final List<String> symbolicNames = new ArrayList<String>();
            String line = br.readLine();
            if (!line.equals("token literal names:")) {
                throw new RuntimeException("Unexpected data entry");
            }
            while ((line = br.readLine()) != null && !line.isEmpty()) {
                literalNames.add(line.equals("null") ? "" : line);
            }
            line = br.readLine();
            if (!line.equals("token symbolic names:")) {
                throw new RuntimeException("Unexpected data entry");
            }
            while ((line = br.readLine()) != null && !line.isEmpty()) {
                symbolicNames.add(line.equals("null") ? "" : line);
            }
            result.vocabulary = new VocabularyImpl(literalNames.toArray(new String[0]), symbolicNames.toArray(new String[0]));
            line = br.readLine();
            if (!line.equals("rule names:")) {
                throw new RuntimeException("Unexpected data entry");
            }
            while ((line = br.readLine()) != null && !line.isEmpty()) {
                result.ruleNames.add(line);
            }
            line = br.readLine();
            if (line.equals("channel names:")) {
                result.channels = new ArrayList<String>();
                while ((line = br.readLine()) != null && !line.isEmpty()) {
                    result.channels.add(line);
                }
                line = br.readLine();
                if (!line.equals("mode names:")) {
                    throw new RuntimeException("Unexpected data entry");
                }
                result.modes = new ArrayList<String>();
                while ((line = br.readLine()) != null) {
                    if (line.isEmpty()) {
                        break;
                    }
                    result.modes.add(line);
                }
            }
            line = br.readLine();
            if (!line.equals("atn:")) {
                throw new RuntimeException("Unexpected data entry");
            }
            line = br.readLine();
            final String[] elements = line.substring(1, line.length() - 1).split(",");
            final int[] serializedATN = new int[elements.length];
            for (int i = 0; i < elements.length; ++i) {
                serializedATN[i] = Integer.parseInt(elements[i].trim());
            }
            final ATNDeserializer deserializer = new ATNDeserializer();
            result.atn = deserializer.deserialize(serializedATN);
        }
        catch (final IOException ex) {}
        return result;
    }
    
    public static class InterpreterData
    {
        ATN atn;
        Vocabulary vocabulary;
        List<String> ruleNames;
        List<String> channels;
        List<String> modes;
    }
}
