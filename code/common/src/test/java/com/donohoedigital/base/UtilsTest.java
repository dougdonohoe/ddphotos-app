package com.donohoedigital.base;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Created by IntelliJ IDEA.
 * User: donohoe
 * Date: Apr 23, 2010
 * Time: 2:15:08 PM
 * To change this template use File | Settings | File Templates.
 */
public class UtilsTest
{
    @Test
    public void testIsOs()
    {
        assertTrue(Utils.isLinux("linux"));
        assertTrue(Utils.isLinux("LINUX"));
        assertTrue(Utils.isMacOS("mac os x"));
        assertTrue(Utils.isMacOS("MAC OS X"));
        assertTrue(Utils.isWindows("Windows"));
        assertTrue(Utils.isWindows("windows"));

        assertFalse(Utils.isLinux("mac os x"));
        assertFalse(Utils.isLinux("windows"));
        assertFalse(Utils.isMacOS("linux"));
        assertFalse(Utils.isMacOS("windows"));
        assertFalse(Utils.isWindows("linux"));
        assertFalse(Utils.isWindows("mac os x"));
    }

    /**
     * formatExceptionText writes the stack trace into a byte buffer and reads it back, so
     * both halves have to use the same charset.  The message is written as escapes so the
     * test does not depend on the encoding of this source file.
     */
    @Test
    public void testFormatExceptionText()
    {
        assertEquals("null", Utils.formatExceptionText(null));

        @SuppressWarnings("UnnecessaryUnicodeEscape")
        String message = "caf\u00e9 na\u00efve \u65e5\u672c\u8a9e";
        String text = Utils.formatExceptionText(new IllegalStateException(message));

        assertTrue(text.contains(IllegalStateException.class.getName()), text);
        assertTrue(text.contains(message), text);
        assertTrue(text.contains("testFormatExceptionText"), "should include the stack trace: " + text);
    }

    /** Expected values use String.format so the test passes whatever the default locale's decimal mark. */
    @Test
    public void testFormatBytes()
    {
        assertEquals("0 bytes", Utils.formatBytes(0));
        assertEquals("1023 bytes", Utils.formatBytes(1023));
        assertEquals(String.format("%.1f KB", 1.0), Utils.formatBytes(1024));
        assertEquals(String.format("%.1f KB", 1.5), Utils.formatBytes(1536));
        assertEquals(String.format("%.1f MB", 1.0), Utils.formatBytes(1024L * 1024));
        assertEquals(String.format("%.1f GB", 2.5), Utils.formatBytes(1024L * 1024 * 1024 * 5 / 2));
        assertEquals(String.format("%.1f TB", 2048.0), Utils.formatBytes(1024L * 1024 * 1024 * 1024 * 2048));
    }

    /** Known SHA-256 test vectors (FIPS 180-2), plus a non-ASCII string to pin UTF-8. */
    @Test
    public void testSha256Hex()
    {
        assertEquals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855", Utils.sha256Hex(""));
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", Utils.sha256Hex("abc"));
        assertNotEquals(Utils.sha256Hex("café"), Utils.sha256Hex("cafe"));
        assertEquals(64, Utils.sha256Hex("café").length());
    }
}
