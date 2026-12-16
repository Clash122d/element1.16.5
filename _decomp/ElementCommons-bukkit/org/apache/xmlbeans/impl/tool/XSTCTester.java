// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.tool;

import org.apache.xmlbeans.impl.xb.ltgfmt.FileDesc;
import org.apache.xmlbeans.impl.xb.ltgfmt.TestCase;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.xb.ltgfmt.TestsDocument;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlError;
import java.net.URI;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import java.util.Locale;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.XmlCalendar;
import java.util.Date;
import java.io.Writer;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;

public class XSTCTester
{
    private static final Pattern leadingSpace;
    
    public static void printUsage() {
        System.out.println("Usage: xstc [-showpass] [-errcode] foo_LTGfmt.xml ...");
    }
    
    public static void main(final String[] args) throws IOException {
        final Set<String> flags = new HashSet<String>();
        flags.add("h");
        flags.add("help");
        flags.add("usage");
        flags.add("version");
        flags.add("showpass");
        flags.add("errcode");
        final long start = System.currentTimeMillis();
        final CommandLine cl = new CommandLine(args, flags, Collections.EMPTY_SET);
        if (cl.getOpt("h") != null || cl.getOpt("help") != null || cl.getOpt("usage") != null) {
            printUsage();
            System.exit(0);
            return;
        }
        if (cl.getOpt("version") != null) {
            CommandLine.printVersion();
            System.exit(0);
            return;
        }
        final String[] badopts = cl.getBadOpts();
        if (badopts.length > 0) {
            for (final String badopt : badopts) {
                System.out.println("Unrecognized option: " + badopt);
            }
            printUsage();
            System.exit(0);
            return;
        }
        if (cl.args().length == 0) {
            printUsage();
            return;
        }
        final boolean showpass = cl.getOpt("showpass") != null;
        final boolean errcode = cl.getOpt("errcode") != null;
        final File[] allFiles = cl.getFiles();
        final Collection<File> ltgFiles = new ArrayList<File>();
        final Harness harness = new XMLBeanXSTCHarness();
        for (final File allFile : allFiles) {
            if (allFile.getName().contains("LTG")) {
                ltgFiles.add(allFile);
            }
        }
        final File resultsFile = new File("out.html");
        try (final PrintWriter writer = new PrintWriter(Files.newBufferedWriter(resultsFile.toPath(), StandardCharsets.ISO_8859_1, new OpenOption[0]))) {
            writer.println("<html>");
            writer.println("<style>td {border-bottom: 1px solid black} xmp {white-space: normal; word-wrap: break-word; word-break: break-all} </style>");
            writer.println("<body>");
            writer.println("<script language='JavaScript' type='text/javascript'>");
            writer.println("var w;");
            writer.println("function openWindow(schema, instance) {");
            writer.println("  if (w == null) {");
            writer.println("    w = window.open('about:blank', 'xstc');");
            writer.println("  }");
            writer.println("  if (w.closed) {");
            writer.println("    w = window.open('about:blank', 'xstc');");
            writer.println("  }");
            writer.println("  w.document.open();");
            writer.println("  w.document.write(\"<frameset rows=*,*><frame src='\" + schema + \"'><frame src='\" + instance + \"'></frameset>\");");
            writer.println("  w.document.close();");
            writer.println("  w.focus();");
            writer.println("}");
            writer.println("</script>");
            writer.println("<h1>XML Schema Test Collection Results</h1>");
            writer.println("<p>Run on " + new XmlCalendar(new Date()) + "</p>");
            writer.println("<p>Values in schema or instance valid columns are results from compiling or validating respectively.");
            writer.println("Red or orange background mean the test failed.</p>");
            writer.println("<table style='border: 1px solid black' cellpadding=0 cellspacing=0>");
            writer.println("<tr><td witdh=10%>id</td><td width=70%>Description</td><td width=10%>sch v</td><td width=10%>ins v</td></tr>");
            int failures = 0;
            int cases = 0;
            for (final File ltgFile : ltgFiles) {
                System.out.println("Processing test cases in " + ltgFile);
                final Collection<String> ltgErrors = new ArrayList<String>();
                final TestCase[] testCases = parseLTGFile(ltgFile, ltgErrors);
                final Collection<TestCaseResult> results = new ArrayList<TestCaseResult>();
                if (testCases != null) {
                    for (final TestCase testCase : testCases) {
                        final TestCaseResult result = new TestCaseResult();
                        result.testCase = testCase;
                        harness.runTestCase(result);
                        ++cases;
                        Label_0768: {
                            if (!result.succeeded(errcode)) {
                                ++failures;
                            }
                            else if (!showpass) {
                                break Label_0768;
                            }
                            results.add(result);
                        }
                    }
                }
                writer.println("<tr><td colspan=4 bgcolor=skyblue>" + ltgFile + "</td></tr>");
                if (!ltgErrors.isEmpty()) {
                    writer.println("<tr><td>Errors within the LTG file:");
                    writer.println("<xmp>");
                    for (final String ltgError : ltgErrors) {
                        writer.println(ltgError);
                    }
                    writer.println("</xmp>");
                    writer.println("</td></tr>");
                }
                else if (results.size() == 0) {
                    writer.println("<tr><td colspan=4 bgcolor=green>Nothing to report</td></tr>");
                }
                for (final TestCaseResult result2 : results) {
                    summarizeResultAsHTMLTableRows(result2, writer, errcode);
                }
            }
            writer.println("<tr><td colspan=4>Summary: " + failures + " failures out of " + cases + " cases run.</td></tr>");
            writer.println("</table>");
        }
        final long finish = System.currentTimeMillis();
        System.out.println("Time run tests: " + (finish - start) / 1000.0 + " seconds");
        System.out.println("Results output to " + resultsFile);
        final String osName = SystemProperties.getProperty("os.name");
        assert osName != null;
        if (osName.toLowerCase(Locale.ROOT).contains("windows")) {
            Runtime.getRuntime().exec("cmd /c start iexplore \"" + resultsFile.getAbsolutePath() + "\"");
        }
        else {
            Runtime.getRuntime().exec("mozilla file://" + resultsFile.getAbsolutePath());
        }
    }
    
    public static String makeHTMLLink(final File file, final boolean value) {
        if (file == null) {
            return "&nbsp;";
        }
        final URI uri = file.getAbsoluteFile().toURI();
        return "<a href=\"" + uri + "\" target=_blank>" + value + "</a>";
    }
    
    public static String makeHTMLDescription(final TestCase testCase) {
        final StringBuilder sb = new StringBuilder();
        sb.append("<a class=noline href='javascript:openWindow(\"");
        if (testCase.getSchemaFile() == null) {
            sb.append("about:No schema");
        }
        else {
            sb.append(testCase.getSchemaFile().getAbsolutePath().replaceAll("\\\\", "\\\\\\\\"));
        }
        sb.append("\", \"");
        if (testCase.getInstanceFile() == null) {
            sb.append("about:No instance");
        }
        else {
            sb.append(testCase.getInstanceFile().getAbsolutePath().replaceAll("\\\\", "\\\\\\\\"));
        }
        sb.append("\")'><xmp>");
        sb.append(XSTCTester.leadingSpace.matcher(testCase.getDescription()).replaceAll(""));
        sb.append("</xmp></a>");
        return sb.toString();
    }
    
    public static void summarizeResultAsHTMLTableRows(final TestCaseResult result, final PrintWriter out, final boolean errcode) {
        final TestCase testCase = result.getTestCase();
        final boolean errorRow = errcode && testCase.getErrorCode() != null;
        final boolean messagesRow = !result.getIvMessages().isEmpty() || !result.getSvMessages().isEmpty();
        final boolean sRight = testCase.getSchemaFile() == null || testCase.isSvExpected() == result.isSvActual();
        final boolean iRight = testCase.getInstanceFile() == null || testCase.isIvExpected() == result.isIvActual();
        boolean codeRight = true;
        if (errorRow) {
            codeRight = (errorReported(testCase.getErrorCode(), result.svMessages) || errorReported(testCase.getErrorCode(), result.ivMessages));
        }
        out.println(result.isCrash() ? "<tr bgcolor=black color=white>" : "<tr>");
        final int idRowSpan = 1 + (errorRow ? 1 : 0) + (messagesRow ? 1 : 0);
        out.println("<td rowspan=" + idRowSpan + " valign=top>" + testCase.getId() + "</td>");
        out.println("<td valign=top>" + makeHTMLDescription(testCase) + "</td>");
        String sLinks;
        if (testCase.getResourceFile() == null) {
            sLinks = makeHTMLLink(testCase.getSchemaFile(), result.isSvActual());
        }
        else {
            sLinks = makeHTMLLink(testCase.getSchemaFile(), result.isSvActual()) + "<br>" + makeHTMLLink(testCase.getResourceFile(), result.isSvActual());
        }
        out.println((sRight ? "<td valign=top>" : (result.isSvActual() ? "<td bgcolor=orange valign=top>" : "<td bgcolor=red valign=top>")) + sLinks + "</td>");
        out.println((iRight ? "<td valign=top>" : (result.isIvActual() ? "<td bgcolor=orange valign=top>" : "<td bgcolor=red valign=top>")) + makeHTMLLink(testCase.getInstanceFile(), result.isIvActual()) + "</td>");
        out.println("</tr>");
        if (errorRow) {
            out.println("<tr>");
            out.println((codeRight ? "<td colspan=4 valid=top>" : "<td colspan=4 bgcolor=orange valign=top>") + "expected error: " + testCase.getErrorCode() + "</td>");
            out.println("</tr>");
        }
        if (messagesRow) {
            if (!result.succeeded(errcode)) {
                out.println("<tr><td colspan=4 bgcolor=yellow><xmp>");
            }
            else {
                out.println("<tr><td colspan=4><xmp>");
            }
            for (final XmlError s : result.getSvMessages()) {
                out.println(s);
            }
            for (final XmlError xmlError : result.getIvMessages()) {
                out.println(xmlError);
            }
            out.println("</xmp></tr></td>");
        }
    }
    
    public static TestCase[] parseLTGFile(final File ltgFile, final Collection<String> outerErrors) {
        final Collection<XmlError> errors = new ArrayList<XmlError>();
        try {
            final XmlOptions ltgOptions = new XmlOptions();
            ltgOptions.setLoadSubstituteNamespaces(Collections.singletonMap("", "http://www.bea.com/2003/05/xmlbean/ltgfmt"));
            ltgOptions.setErrorListener(errors);
            ltgOptions.setLoadLineNumbers();
            final TestsDocument doc = TestsDocument.Factory.parse(ltgFile, ltgOptions);
            if (!doc.validate(ltgOptions)) {
                throw new Exception("Document " + ltgFile + " not valid.");
            }
            final org.apache.xmlbeans.impl.xb.ltgfmt.TestCase[] testCases = doc.getTests().getTestArray();
            final Collection<TestCase> result = new ArrayList<TestCase>();
            for (final org.apache.xmlbeans.impl.xb.ltgfmt.TestCase testCase : testCases) {
                final TestCase newCase = new TestCase();
                newCase.ltgFile = ltgFile;
                newCase.id = testCase.getId();
                newCase.origin = testCase.getOrigin();
                newCase.description = testCase.getDescription();
                final FileDesc[] filedescs = testCase.getFiles().getFileArray();
                testCase.getOrigin();
                for (final FileDesc filedesc : filedescs) {
                    final String dir = filedesc.getFolder();
                    final String filename = filedesc.getFileName();
                    final File theFile = new File(ltgFile.getParentFile(), dir + "/" + filename);
                    if (!theFile.exists() || !theFile.isFile() || !theFile.canRead()) {
                        outerErrors.add(XmlError.forObject("Can't read file " + theFile, filedesc).toString());
                    }
                    else {
                        switch (filedesc.getRole().intValue()) {
                            case 2: {
                                if (newCase.instanceFile != null) {
                                    outerErrors.add(XmlError.forObject("More than one instance file speicifed - ignoring all but last", filedesc).toString());
                                }
                                newCase.instanceFile = theFile;
                                newCase.ivExpected = filedesc.getValidity();
                                break;
                            }
                            case 1: {
                                if (newCase.schemaFile != null) {
                                    outerErrors.add(XmlError.forObject("More than one schema file speicifed - ignoring all but last", filedesc).toString());
                                }
                                newCase.schemaFile = theFile;
                                newCase.svExpected = filedesc.getValidity();
                                break;
                            }
                            case 3: {
                                if (newCase.resourceFile != null) {
                                    outerErrors.add(XmlError.forObject("More than one resource file speicifed - ignoring all but last", filedesc).toString());
                                }
                                newCase.resourceFile = theFile;
                                newCase.rvExpected = filedesc.getValidity();
                                break;
                            }
                            default: {
                                throw new XmlException(XmlError.forObject("Unexpected file role", filedesc));
                            }
                        }
                        if (filedesc.getCode() != null) {
                            newCase.errorCode = filedesc.getCode().getID();
                        }
                    }
                }
                result.add(newCase);
            }
            return result.toArray(new TestCase[0]);
        }
        catch (final Exception e) {
            if (errors.isEmpty()) {
                outerErrors.add(e.getMessage());
            }
            else {
                for (final XmlError error : errors) {
                    outerErrors.add(error.toString());
                }
            }
            return null;
        }
    }
    
    public static boolean errorReported(final String errorCode, final Collection<XmlError> set) {
        if (errorCode == null || set == null || set.size() == 0) {
            return false;
        }
        for (final XmlError xmlError : set) {
            if (errorCode.equals(xmlError.getErrorCode())) {
                return true;
            }
        }
        return false;
    }
    
    static {
        leadingSpace = Pattern.compile("^\\s+", 8);
    }
    
    public static class TestCase
    {
        private File ltgFile;
        private String id;
        private String origin;
        private String description;
        private File schemaFile;
        private File instanceFile;
        private File resourceFile;
        private boolean svExpected;
        private boolean ivExpected;
        private boolean rvExpected;
        private String errorCode;
        
        public File getLtgFile() {
            return this.ltgFile;
        }
        
        public String getId() {
            return this.id;
        }
        
        public String getOrigin() {
            return this.origin;
        }
        
        public String getDescription() {
            return this.description;
        }
        
        public File getSchemaFile() {
            return this.schemaFile;
        }
        
        public File getInstanceFile() {
            return this.instanceFile;
        }
        
        public File getResourceFile() {
            return this.resourceFile;
        }
        
        public boolean isSvExpected() {
            return this.svExpected;
        }
        
        public boolean isIvExpected() {
            return this.ivExpected;
        }
        
        public boolean isRvExpected() {
            return this.rvExpected;
        }
        
        public String getErrorCode() {
            return this.errorCode;
        }
    }
    
    public static class TestCaseResult
    {
        private TestCase testCase;
        private boolean svActual;
        private final Collection<XmlError> svMessages;
        private boolean ivActual;
        private final Collection<XmlError> ivMessages;
        private boolean crash;
        
        public TestCaseResult() {
            this.svMessages = new ArrayList<XmlError>();
            this.ivMessages = new ArrayList<XmlError>();
        }
        
        public TestCase getTestCase() {
            return this.testCase;
        }
        
        public boolean isSvActual() {
            return this.svActual;
        }
        
        public void setSvActual(final boolean svActual) {
            this.svActual = svActual;
        }
        
        public boolean isIvActual() {
            return this.ivActual;
        }
        
        public void setIvActual(final boolean ivActual) {
            this.ivActual = ivActual;
        }
        
        public Collection<XmlError> getSvMessages() {
            return Collections.unmodifiableCollection((Collection<? extends XmlError>)this.svMessages);
        }
        
        public void addSvMessages(final Collection<XmlError> svMessages) {
            this.svMessages.addAll(svMessages);
        }
        
        public Collection<XmlError> getIvMessages() {
            return Collections.unmodifiableCollection((Collection<? extends XmlError>)this.ivMessages);
        }
        
        public void addIvMessages(final Collection<XmlError> ivMessages) {
            this.ivMessages.addAll(ivMessages);
        }
        
        public void setCrash(final boolean crash) {
            this.crash = crash;
        }
        
        public boolean isCrash() {
            return this.crash;
        }
        
        public boolean succeeded(final boolean errcode) {
            boolean success = !this.crash && this.isIvActual() == this.testCase.isIvExpected() && this.isSvActual() == this.testCase.isSvExpected();
            if (errcode && this.testCase.getErrorCode() != null) {
                success &= (XSTCTester.errorReported(this.testCase.getErrorCode(), this.svMessages) || XSTCTester.errorReported(this.testCase.getErrorCode(), this.ivMessages));
            }
            return success;
        }
    }
    
    public interface Harness
    {
        void runTestCase(final TestCaseResult p0);
    }
}
