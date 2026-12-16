// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.ArrayList;
import java.nio.charset.StandardCharsets;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.BufferedOutputStream;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.io.Reader;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSetMetaData;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.ResultSet;
import java.io.Writer;
import java.io.BufferedReader;

public class Csv implements SimpleRowSource
{
    private String[] columnNames;
    private String characterSet;
    private char escapeCharacter;
    private char fieldDelimiter;
    private char fieldSeparatorRead;
    private String fieldSeparatorWrite;
    private boolean caseSensitiveColumnNames;
    private boolean preserveWhitespace;
    private boolean writeColumnHeader;
    private char lineComment;
    private String lineSeparator;
    private String nullString;
    private String fileName;
    private BufferedReader input;
    private char[] inputBuffer;
    private int inputBufferPos;
    private int inputBufferStart;
    private int inputBufferEnd;
    private Writer output;
    private boolean endOfLine;
    private boolean endOfFile;
    
    public Csv() {
        this.escapeCharacter = '\"';
        this.fieldDelimiter = '\"';
        this.fieldSeparatorRead = ',';
        this.fieldSeparatorWrite = ",";
        this.writeColumnHeader = true;
        this.lineSeparator = System.lineSeparator();
        this.nullString = "";
        this.inputBufferStart = -1;
    }
    
    private int writeResultSet(final ResultSet set) throws SQLException {
        try {
            int n = 0;
            final ResultSetMetaData metaData = set.getMetaData();
            final int columnCount = metaData.getColumnCount();
            final String[] array = new String[columnCount];
            for (int i = 0; i < columnCount; ++i) {
                array[i] = metaData.getColumnLabel(i + 1);
            }
            if (this.writeColumnHeader) {
                this.writeRow(array);
            }
            while (set.next()) {
                for (int j = 0; j < columnCount; ++j) {
                    array[j] = set.getString(j + 1);
                }
                this.writeRow(array);
                ++n;
            }
            this.output.close();
            return n;
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
        finally {
            this.close();
            JdbcUtils.closeSilently(set);
        }
    }
    
    public int write(final Writer output, final ResultSet set) throws SQLException {
        this.output = output;
        return this.writeResultSet(set);
    }
    
    public int write(final String str, final ResultSet set, final String s) throws SQLException {
        this.init(str, s);
        try {
            this.initWrite();
            return this.writeResultSet(set);
        }
        catch (final IOException ex) {
            throw convertException("IOException writing " + str, ex);
        }
    }
    
    public int write(final Connection connection, final String s, final String s2, final String s3) throws SQLException {
        final Statement statement = connection.createStatement();
        final int write = this.write(s, statement.executeQuery(s2), s3);
        statement.close();
        return write;
    }
    
    public ResultSet read(final String str, final String[] array, final String s) throws SQLException {
        this.init(str, s);
        try {
            return this.readResultSet(array);
        }
        catch (final IOException ex) {
            throw convertException("IOException reading " + str, ex);
        }
    }
    
    public ResultSet read(final Reader in, final String[] array) throws IOException {
        this.init(null, null);
        this.input = (BufferedReader)((in instanceof BufferedReader) ? in : new BufferedReader(in, 4096));
        return this.readResultSet(array);
    }
    
    private ResultSet readResultSet(final String[] columnNames) throws IOException {
        this.columnNames = columnNames;
        this.initRead();
        final SimpleResultSet set = new SimpleResultSet(this);
        this.makeColumnNamesUnique();
        final String[] columnNames2 = this.columnNames;
        for (int length = columnNames2.length, i = 0; i < length; ++i) {
            set.addColumn(columnNames2[i], 12, Integer.MAX_VALUE, 0);
        }
        return set;
    }
    
    private void makeColumnNamesUnique() {
        for (int i = 0; i < this.columnNames.length; ++i) {
            final StringBuilder sb = new StringBuilder();
            final String str = this.columnNames[i];
            if (str == null || str.isEmpty()) {
                sb.append('C').append(i + 1);
            }
            else {
                sb.append(str);
            }
            for (int j = 0; j < i; ++j) {
                if (sb.toString().equals(this.columnNames[j])) {
                    sb.append('1');
                    j = -1;
                }
            }
            this.columnNames[i] = sb.toString();
        }
    }
    
    private void init(final String fileName, final String characterSet) {
        this.fileName = fileName;
        this.characterSet = characterSet;
    }
    
    private void initWrite() throws IOException {
        if (this.output == null) {
            try {
                final BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(FileUtils.newOutputStream(this.fileName, false), 4096);
                this.output = new BufferedWriter((this.characterSet != null) ? new OutputStreamWriter(bufferedOutputStream, this.characterSet) : new OutputStreamWriter(bufferedOutputStream));
            }
            catch (final Exception ex) {
                this.close();
                throw DataUtils.convertToIOException(ex);
            }
        }
    }
    
    private void writeRow(final String[] array) throws IOException {
        for (int i = 0; i < array.length; ++i) {
            if (i > 0 && this.fieldSeparatorWrite != null) {
                this.output.write(this.fieldSeparatorWrite);
            }
            final String str = array[i];
            if (str != null) {
                if (this.escapeCharacter != '\0') {
                    if (this.fieldDelimiter != '\0') {
                        this.output.write(this.fieldDelimiter);
                    }
                    this.output.write(this.escape(str));
                    if (this.fieldDelimiter != '\0') {
                        this.output.write(this.fieldDelimiter);
                    }
                }
                else {
                    this.output.write(str);
                }
            }
            else if (this.nullString != null && this.nullString.length() > 0) {
                this.output.write(this.nullString);
            }
        }
        this.output.write(this.lineSeparator);
    }
    
    private String escape(final String s) {
        if (s.indexOf(this.fieldDelimiter) < 0 && (this.escapeCharacter == this.fieldDelimiter || s.indexOf(this.escapeCharacter) < 0)) {
            return s;
        }
        final int length = s.length();
        final StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            if (char1 == this.fieldDelimiter || char1 == this.escapeCharacter) {
                sb.append(this.escapeCharacter);
            }
            sb.append(char1);
        }
        return sb.toString();
    }
    
    private void initRead() throws IOException {
        if (this.input == null) {
            try {
                this.input = FileUtils.newBufferedReader(this.fileName, (this.characterSet != null) ? Charset.forName(this.characterSet) : StandardCharsets.UTF_8);
            }
            catch (final IOException ex) {
                this.close();
                throw ex;
            }
        }
        this.input.mark(1);
        if (this.input.read() != 65279) {
            this.input.reset();
        }
        this.inputBuffer = new char[8192];
        if (this.columnNames == null) {
            this.readHeader();
        }
    }
    
    private void readHeader() throws IOException {
        final ArrayList list = new ArrayList();
        while (true) {
            String e = this.readValue();
            if (e == null) {
                if (this.endOfLine) {
                    if (this.endOfFile) {
                        break;
                    }
                    if (!list.isEmpty()) {
                        break;
                    }
                    continue;
                }
                else {
                    list.add("COLUMN" + list.size());
                }
            }
            else {
                if (e.isEmpty()) {
                    e = "COLUMN" + list.size();
                }
                else if (!this.caseSensitiveColumnNames && isSimpleColumnName(e)) {
                    e = StringUtils.toUpperEnglish(e);
                }
                list.add(e);
                if (this.endOfLine) {
                    break;
                }
                continue;
            }
        }
        this.columnNames = list.toArray(new String[0]);
    }
    
    private static boolean isSimpleColumnName(final String s) {
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (i == 0) {
                if (char1 != '_' && !Character.isLetter(char1)) {
                    return false;
                }
            }
            else if (char1 != '_' && !Character.isLetterOrDigit(char1)) {
                return false;
            }
        }
        return s.length() != 0;
    }
    
    private void pushBack() {
        --this.inputBufferPos;
    }
    
    private int readChar() throws IOException {
        if (this.inputBufferPos >= this.inputBufferEnd) {
            return this.readBuffer();
        }
        return this.inputBuffer[this.inputBufferPos++];
    }
    
    private int readBuffer() throws IOException {
        if (this.endOfFile) {
            return -1;
        }
        int n;
        if (this.inputBufferStart >= 0) {
            n = this.inputBufferPos - this.inputBufferStart;
            if (n > 0) {
                final char[] inputBuffer = this.inputBuffer;
                if (n + 4096 > inputBuffer.length) {
                    this.inputBuffer = new char[inputBuffer.length * 2];
                }
                System.arraycopy(inputBuffer, this.inputBufferStart, this.inputBuffer, 0, n);
            }
            this.inputBufferStart = 0;
        }
        else {
            n = 0;
        }
        this.inputBufferPos = n;
        final int read = this.input.read(this.inputBuffer, n, 4096);
        if (read == -1) {
            this.inputBufferEnd = -1024;
            this.endOfFile = true;
            ++this.inputBufferPos;
            return -1;
        }
        this.inputBufferEnd = n + read;
        return this.inputBuffer[this.inputBufferPos++];
    }
    
    private String readValue() throws IOException {
        this.endOfLine = false;
        this.inputBufferStart = this.inputBufferPos;
    Label_0351_Outer:
        while (true) {
            final int char1 = this.readChar();
            if (char1 == this.fieldDelimiter) {
                boolean b = false;
                this.inputBufferStart = this.inputBufferPos;
                int i;
                int n;
                while (true) {
                    i = this.readChar();
                    if (i == this.fieldDelimiter) {
                        i = this.readChar();
                        if (i != this.fieldDelimiter) {
                            n = 2;
                            break;
                        }
                        b = true;
                    }
                    else if (i == this.escapeCharacter) {
                        i = this.readChar();
                        if (i < '\0') {
                            n = 1;
                            break;
                        }
                        b = true;
                    }
                    else {
                        if (i < '\0') {
                            n = 1;
                            break;
                        }
                        continue Label_0351_Outer;
                    }
                }
                String unEscape = new String(this.inputBuffer, this.inputBufferStart, this.inputBufferPos - this.inputBufferStart - n);
                if (b) {
                    unEscape = this.unEscape(unEscape);
                }
                this.inputBufferStart = -1;
                while (i != this.fieldSeparatorRead) {
                    if (i == '\n' || i < '\0' || i == '\r') {
                        this.endOfLine = true;
                    }
                    else {
                        if (i == ' ' || i == '\t') {
                            i = this.readChar();
                            continue Label_0351_Outer;
                        }
                        this.pushBack();
                    }
                    return unEscape;
                }
                return unEscape;
            }
            if (char1 == '\n' || char1 < '\0' || char1 == '\r') {
                this.endOfLine = true;
                return null;
            }
            if (char1 == this.fieldSeparatorRead) {
                return null;
            }
            if (char1 <= ' ') {
                continue Label_0351_Outer;
            }
            if (this.lineComment != '\0' && char1 == this.lineComment) {
                this.inputBufferStart = -1;
                int char2;
                do {
                    char2 = this.readChar();
                } while (char2 != 10 && char2 >= 0 && char2 != 13);
                this.endOfLine = true;
                return null;
            }
            while (true) {
                int char3;
                do {
                    char3 = this.readChar();
                    if (char3 == this.fieldSeparatorRead) {
                        String trim = new String(this.inputBuffer, this.inputBufferStart, this.inputBufferPos - this.inputBufferStart - 1);
                        if (!this.preserveWhitespace) {
                            trim = trim.trim();
                        }
                        this.inputBufferStart = -1;
                        return this.readNull(trim);
                    }
                } while (char3 != 10 && char3 >= 0 && char3 != 13);
                this.endOfLine = true;
                continue;
            }
        }
    }
    
    private String readNull(final String s) {
        return s.equals(this.nullString) ? null : s;
    }
    
    private String unEscape(final String s) {
        final StringBuilder sb = new StringBuilder(s.length());
        int length = 0;
        char[] charArray = null;
        while (true) {
            int n = s.indexOf(this.escapeCharacter, length);
            if (n < 0) {
                n = s.indexOf(this.fieldDelimiter, length);
                if (n < 0) {
                    break;
                }
            }
            if (charArray == null) {
                charArray = s.toCharArray();
            }
            sb.append(charArray, length, n - length);
            if (n == s.length() - 1) {
                length = s.length();
                break;
            }
            sb.append(charArray[n + 1]);
            length = n + 2;
        }
        sb.append(s, length, s.length());
        return sb.toString();
    }
    
    @Override
    public Object[] readRow() throws SQLException {
        if (this.input == null) {
            return null;
        }
        final String[] array = new String[this.columnNames.length];
        try {
            int n = 0;
            while (true) {
                final String value = this.readValue();
                if (value == null && this.endOfLine) {
                    if (n != 0) {
                        break;
                    }
                    if (this.endOfFile) {
                        return null;
                    }
                    continue;
                }
                else {
                    if (n < array.length) {
                        array[n++] = value;
                    }
                    if (this.endOfLine) {
                        break;
                    }
                    continue;
                }
            }
        }
        catch (final IOException ex) {
            throw convertException("IOException reading from " + this.fileName, ex);
        }
        return array;
    }
    
    private static SQLException convertException(final String s, final Exception ex) {
        return DbException.getJdbcSQLException(90028, ex, s);
    }
    
    @Override
    public void close() {
        IOUtils.closeSilently(this.input);
        this.input = null;
        IOUtils.closeSilently(this.output);
        this.output = null;
    }
    
    @Override
    public void reset() throws SQLException {
        throw new SQLException("Method is not supported", "CSV");
    }
    
    public void setFieldSeparatorWrite(final String fieldSeparatorWrite) {
        this.fieldSeparatorWrite = fieldSeparatorWrite;
    }
    
    public String getFieldSeparatorWrite() {
        return this.fieldSeparatorWrite;
    }
    
    public void setCaseSensitiveColumnNames(final boolean caseSensitiveColumnNames) {
        this.caseSensitiveColumnNames = caseSensitiveColumnNames;
    }
    
    public boolean getCaseSensitiveColumnNames() {
        return this.caseSensitiveColumnNames;
    }
    
    public void setFieldSeparatorRead(final char fieldSeparatorRead) {
        this.fieldSeparatorRead = fieldSeparatorRead;
    }
    
    public char getFieldSeparatorRead() {
        return this.fieldSeparatorRead;
    }
    
    public void setLineCommentCharacter(final char lineComment) {
        this.lineComment = lineComment;
    }
    
    public char getLineCommentCharacter() {
        return this.lineComment;
    }
    
    public void setFieldDelimiter(final char fieldDelimiter) {
        this.fieldDelimiter = fieldDelimiter;
    }
    
    public char getFieldDelimiter() {
        return this.fieldDelimiter;
    }
    
    public void setEscapeCharacter(final char escapeCharacter) {
        this.escapeCharacter = escapeCharacter;
    }
    
    public char getEscapeCharacter() {
        return this.escapeCharacter;
    }
    
    public void setLineSeparator(final String lineSeparator) {
        this.lineSeparator = lineSeparator;
    }
    
    public String getLineSeparator() {
        return this.lineSeparator;
    }
    
    public void setNullString(final String nullString) {
        this.nullString = nullString;
    }
    
    public String getNullString() {
        return this.nullString;
    }
    
    public void setPreserveWhitespace(final boolean preserveWhitespace) {
        this.preserveWhitespace = preserveWhitespace;
    }
    
    public boolean getPreserveWhitespace() {
        return this.preserveWhitespace;
    }
    
    public void setWriteColumnHeader(final boolean writeColumnHeader) {
        this.writeColumnHeader = writeColumnHeader;
    }
    
    public boolean getWriteColumnHeader() {
        return this.writeColumnHeader;
    }
    
    public String setOptions(final String s) {
        String s2 = null;
        for (final String s3 : StringUtils.arraySplit(s, ' ', false)) {
            if (!s3.isEmpty()) {
                final int index = s3.indexOf(61);
                final String trim = StringUtils.trim(s3.substring(0, index), true, true, " ");
                final String substring = s3.substring(index + 1);
                final char c = substring.isEmpty() ? '\0' : substring.charAt(0);
                if (isParam(trim, "escape", "esc", "escapeCharacter")) {
                    this.setEscapeCharacter(c);
                }
                else if (isParam(trim, "fieldDelimiter", "fieldDelim")) {
                    this.setFieldDelimiter(c);
                }
                else if (isParam(trim, "fieldSeparator", "fieldSep")) {
                    this.setFieldSeparatorRead(c);
                    this.setFieldSeparatorWrite(substring);
                }
                else if (isParam(trim, "lineComment", "lineCommentCharacter")) {
                    this.setLineCommentCharacter(c);
                }
                else if (isParam(trim, "lineSeparator", "lineSep")) {
                    this.setLineSeparator(substring);
                }
                else if (isParam(trim, "null", "nullString")) {
                    this.setNullString(substring);
                }
                else if (isParam(trim, "charset", "characterSet")) {
                    s2 = substring;
                }
                else if (isParam(trim, "preserveWhitespace")) {
                    this.setPreserveWhitespace(Utils.parseBoolean(substring, false, false));
                }
                else if (isParam(trim, "writeColumnHeader")) {
                    this.setWriteColumnHeader(Utils.parseBoolean(substring, true, false));
                }
                else {
                    if (!isParam(trim, "caseSensitiveColumnNames")) {
                        throw DbException.getUnsupportedException(trim);
                    }
                    this.setCaseSensitiveColumnNames(Utils.parseBoolean(substring, false, false));
                }
            }
        }
        return s2;
    }
    
    private static boolean isParam(final String s, final String... array) {
        for (int length = array.length, i = 0; i < length; ++i) {
            if (s.equalsIgnoreCase(array[i])) {
                return true;
            }
        }
        return false;
    }
}
