package com.runanywhere.startup_hackathon20

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import org.junit.Test
import org.junit.Assert.*

/**
 * Comprehensive tests for CodeFormatter
 * Tests code detection, extraction, and formatting
 */
class CodeFormatterTest {

    // ========== CODE BLOCK DETECTION TESTS ==========

    @Test
    fun hasCodeBlocks_detectsSimpleCodeBlock() {
        val text = """
            Here is some code:
            ```python
            def hello():
                print("Hello")
            ```
        """.trimIndent()

        assertTrue("Should detect code block", CodeFormatter.hasCodeBlocks(text))
    }

    @Test
    fun hasCodeBlocks_detectsMultipleCodeBlocks() {
        val text = """
            First block:
            ```java
            System.out.println();
            ```
            Second block:
            ```kotlin
            println()
            ```
        """.trimIndent()

        assertTrue("Should detect multiple code blocks", CodeFormatter.hasCodeBlocks(text))
    }

    @Test
    fun hasCodeBlocks_returnsFalseForNoCodeBlocks() {
        val text = "This is just plain text without any code blocks."
        assertFalse("Should not detect code blocks", CodeFormatter.hasCodeBlocks(text))
    }

    @Test
    fun hasCodeBlocks_returnsFalseForInlineCode() {
        val text = "Use `print()` function to output text."
        assertFalse("Should not detect inline code as code block", CodeFormatter.hasCodeBlocks(text))
    }

    @Test
    fun hasCodeBlocks_detectsCodeBlockWithoutLanguage() {
        val text = """
            ```
            some code here
            ```
        """.trimIndent()

        assertTrue("Should detect code block without language", CodeFormatter.hasCodeBlocks(text))
    }

    // ========== CODE BLOCK EXTRACTION TESTS ==========

    @Test
    fun extractCodeBlocks_extractsSingleBlock() {
        val text = """
            ```python
            print("Hello")
            ```
        """.trimIndent()

        val blocks = CodeFormatter.extractCodeBlocks(text)

        assertEquals("Should extract one block", 1, blocks.size)
        assertEquals("Should extract Python language", "python", blocks[0].first)
        assertEquals("Should extract code", "print(\"Hello\")", blocks[0].second)
    }

    @Test
    fun extractCodeBlocks_extractsMultipleBlocks() {
        val text = """
            First:
            ```java
            System.out.println();
            ```
            Second:
            ```kotlin
            println()
            ```
        """.trimIndent()

        val blocks = CodeFormatter.extractCodeBlocks(text)

        assertEquals("Should extract two blocks", 2, blocks.size)
        assertEquals("First should be Java", "java", blocks[0].first)
        assertEquals("Second should be Kotlin", "kotlin", blocks[1].first)
    }

    @Test
    fun extractCodeBlocks_handlesBlockWithoutLanguage() {
        val text = """
            ```
            generic code
            ```
        """.trimIndent()

        val blocks = CodeFormatter.extractCodeBlocks(text)

        assertEquals("Should extract one block", 1, blocks.size)
        assertNull("Language should be null", blocks[0].first)
        assertEquals("Should extract code", "generic code", blocks[0].second)
    }

    @Test
    fun extractCodeBlocks_handlesMultilineCode() {
        val text = """
            ```python
            def factorial(n):
                if n == 0:
                    return 1
                return n * factorial(n-1)
            ```
        """.trimIndent()

        val blocks = CodeFormatter.extractCodeBlocks(text)

        assertEquals("Should extract one block", 1, blocks.size)
        assertTrue("Should preserve multiple lines", blocks[0].second.contains("\n"))
        assertTrue("Should contain function definition", blocks[0].second.contains("def factorial"))
    }

    @Test
    fun extractCodeBlocks_returnsEmptyForNoBlocks() {
        val text = "Just plain text here"
        val blocks = CodeFormatter.extractCodeBlocks(text)

        assertEquals("Should return empty list", 0, blocks.size)
    }

    @Test
    fun extractCodeBlocks_trimsWhitespace() {
        val text = """
            ```python

            print("test")

            ```
        """.trimIndent()

        val blocks = CodeFormatter.extractCodeBlocks(text)

        assertEquals("Should extract one block", 1, blocks.size)
        assertEquals("Should trim whitespace", "print(\"test\")", blocks[0].second)
    }

    // ========== PLAIN TEXT EXTRACTION TESTS ==========

    @Test
    fun getPlainText_removesCodeBlockMarkers() {
        val text = """
            Here is code:
            ```python
            print("Hello")
            ```
            Done.
        """.trimIndent()

        val plain = CodeFormatter.getPlainText(text)

        assertFalse("Should remove ``` markers", plain.contains("```"))
        assertTrue("Should keep code content", plain.contains("print(\"Hello\")"))
        assertTrue("Should keep regular text", plain.contains("Here is code"))
    }

    @Test
    fun getPlainText_removesInlineCodeMarkers() {
        val text = "Use the `print()` function here."
        val plain = CodeFormatter.getPlainText(text)

        assertEquals("Should remove inline code markers", "Use the print() function here.", plain)
    }

    @Test
    fun getPlainText_trimsResult() {
        val text = """

            ```python
            code
            ```

        """.trimIndent()

        val plain = CodeFormatter.getPlainText(text)

        assertEquals("Should trim whitespace", "code", plain)
    }

    // ========== CODE ONLY EXTRACTION TESTS ==========

    @Test
    fun extractCodeOnly_extractsJustCode() {
        val text = """
            Here is the solution:
            ```python
            def add(a, b):
                return a + b
            ```
            This adds two numbers.
        """.trimIndent()

        val codeOnly = CodeFormatter.extractCodeOnly(text)

        assertTrue("Should contain function", codeOnly.contains("def add"))
        assertFalse("Should not contain explanation", codeOnly.contains("solution"))
        assertFalse("Should not contain description", codeOnly.contains("This adds"))
    }

    @Test
    fun extractCodeOnly_handlesMultipleBlocks() {
        val text = """
            ```java
            System.out.println("First");
            ```
            Some text
            ```java
            System.out.println("Second");
            ```
        """.trimIndent()

        val codeOnly = CodeFormatter.extractCodeOnly(text)

        assertTrue("Should contain first block", codeOnly.contains("First"))
        assertTrue("Should contain second block", codeOnly.contains("Second"))
        assertFalse("Should not contain explanatory text", codeOnly.contains("Some text"))
    }

    @Test
    fun extractCodeOnly_returnsOriginalIfNoBlocks() {
        val text = "Just plain text"
        val codeOnly = CodeFormatter.extractCodeOnly(text)

        assertEquals("Should return original text", text, codeOnly)
    }

    // ========== CODE DETECTION HEURISTIC TESTS ==========

    @Test
    fun looksLikeCode_detectsSimpleFunction() {
        val text = """
            def hello():
                print("Hello")
        """.trimIndent()

        assertTrue("Should detect Python function", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun looksLikeCode_detectsJavaClass() {
        val text = """
            public class Main {
                public static void main(String[] args) {
                    System.out.println("Hello");
                }
            }
        """.trimIndent()

        assertTrue("Should detect Java class", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun looksLikeCode_detectsKotlinFunction() {
        val text = """
            fun greet() {
                println("Hello")
            }
        """.trimIndent()

        assertTrue("Should detect Kotlin function", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun looksLikeCode_detectsImportStatements() {
        val text = """
            import java.util.List;
            from math import sqrt
        """.trimIndent()

        assertTrue("Should detect import statements", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun looksLikeCode_detectsBraces() {
        val text = """
            {
                "key": "value"
            }
        """.trimIndent()

        assertTrue("Should detect braces", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun looksLikeCode_detectsControlStructures() {
        val text = """
            if (x > 0) {
                return true;
            }
            for (int i = 0; i < 10; i++) {
                print(i);
            }
        """.trimIndent()

        assertTrue("Should detect control structures", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun looksLikeCode_returnsFalseForPlainText() {
        val text = "This is just a regular sentence explaining something."
        assertFalse("Should not detect plain text as code", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun looksLikeCode_returnsFalseForShortText() {
        val text = "Hello world"
        assertFalse("Should not detect short text as code", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun looksLikeCode_requiresMultipleIndicators() {
        val text = "The function returns a value."
        // Only one indicator ("return"), should not be detected as code
        assertFalse("Should require multiple code indicators", CodeFormatter.looksLikeCode(text))
    }

    // ========== AUTO WRAP CODE TESTS ==========

    @Test
    fun autoWrapCode_wrapsDetectedCode() {
        val text = """
            def hello():
                print("Hello")
        """.trimIndent()

        val wrapped = CodeFormatter.autoWrapCode(text, "python")

        assertTrue("Should wrap in code block", wrapped.startsWith("```python"))
        assertTrue("Should end with markers", wrapped.endsWith("```"))
        assertTrue("Should contain original code", wrapped.contains(text))
    }

    @Test
    fun autoWrapCode_doesNotWrapAlreadyWrappedCode() {
        val text = """
            ```python
            print("Hello")
            ```
        """.trimIndent()

        val wrapped = CodeFormatter.autoWrapCode(text, "python")

        assertEquals("Should not double wrap", text, wrapped)
    }

    @Test
    fun autoWrapCode_doesNotWrapPlainText() {
        val text = "This is just plain text."
        val wrapped = CodeFormatter.autoWrapCode(text, "python")

        assertEquals("Should not wrap plain text", text, wrapped)
    }

    @Test
    fun autoWrapCode_handlesEmptyLanguage() {
        val text = """
            public class Test {
                // code
            }
        """.trimIndent()

        val wrapped = CodeFormatter.autoWrapCode(text, "")

        assertTrue("Should wrap with empty language", wrapped.startsWith("```"))
        assertTrue("Should not have language after markers", wrapped.startsWith("```\n"))
    }

    // ========== FORMAT WITH CODE BLOCKS TESTS ==========

    @Test
    fun formatWithCodeBlocks_returnsAnnotatedString() {
        val text = """
            Here is code:
            ```python
            print("Hello")
            ```
        """.trimIndent()

        val formatted = CodeFormatter.formatWithCodeBlocks(
            text,
            codeColor = Color.Blue,
            regularColor = Color.Black
        )

        // AnnotatedString should contain the text
        assertTrue("Should contain text", formatted.text.contains("Here is code"))
        assertTrue("Should contain code", formatted.text.contains("print(\"Hello\")"))
    }

    @Test
    fun formatWithCodeBlocks_handlesMultipleBlocks() {
        val text = """
            First:
            ```java
            System.out.println();
            ```
            Second:
            ```kotlin
            println()
            ```
        """.trimIndent()

        val formatted = CodeFormatter.formatWithCodeBlocks(
            text,
            codeColor = Color.Blue,
            regularColor = Color.Black
        )

        assertTrue("Should contain all text", formatted.text.contains("First"))
        assertTrue("Should contain all text", formatted.text.contains("Second"))
        assertTrue("Should contain both code blocks", formatted.text.contains("System.out.println()"))
        assertTrue("Should contain both code blocks", formatted.text.contains("println()"))
    }

    // ========== INLINE CODE FORMAT TESTS ==========

    @Test
    fun formatInlineCode_formatsInlineCode() {
        val text = "Use the `print()` function to output."

        val formatted = CodeFormatter.formatInlineCode(
            text,
            codeColor = Color.Blue,
            regularColor = Color.Black
        )

        assertTrue("Should contain text", formatted.text.contains("Use the"))
        assertTrue("Should contain code", formatted.text.contains("print()"))
        assertTrue("Should contain rest of text", formatted.text.contains("function to output"))
    }

    @Test
    fun formatInlineCode_handlesMultipleInlineBlocks() {
        val text = "Compare `x` and `y` values."

        val formatted = CodeFormatter.formatInlineCode(
            text,
            codeColor = Color.Blue,
            regularColor = Color.Black
        )

        assertTrue("Should contain all text", formatted.text.contains("Compare"))
        assertTrue("Should contain x", formatted.text.contains("x"))
        assertTrue("Should contain y", formatted.text.contains("y"))
        assertTrue("Should contain values", formatted.text.contains("values"))
    }

    @Test
    fun formatInlineCode_handlesNoInlineCode() {
        val text = "Plain text without any inline code."

        val formatted = CodeFormatter.formatInlineCode(
            text,
            codeColor = Color.Blue,
            regularColor = Color.Black
        )

        assertEquals("Should preserve text", text, formatted.text)
    }

    // ========== FULL FORMAT TESTS ==========

    @Test
    fun format_choosesCodeBlockFormatting() {
        val text = """
            ```python
            print("Hello")
            ```
        """.trimIndent()

        val formatted = CodeFormatter.format(
            text,
            codeColor = Color.Blue,
            regularColor = Color.Black
        )

        assertTrue("Should format code blocks", formatted.text.contains("print(\"Hello\")"))
    }

    @Test
    fun format_choosesInlineFormattingWhenNoBlocks() {
        val text = "Use `print()` here."

        val formatted = CodeFormatter.format(
            text,
            codeColor = Color.Blue,
            regularColor = Color.Black
        )

        assertTrue("Should format inline code", formatted.text.contains("print()"))
    }

    @Test
    fun format_handlesPlainText() {
        val text = "Just plain text."

        val formatted = CodeFormatter.format(
            text,
            codeColor = Color.Blue,
            regularColor = Color.Black
        )

        assertEquals("Should preserve plain text", text, formatted.text)
    }

    // ========== EDGE CASES ==========

    @Test
    fun hasCodeBlocks_handlesEmptyString() {
        assertFalse("Empty string should have no blocks", CodeFormatter.hasCodeBlocks(""))
    }

    @Test
    fun extractCodeBlocks_handlesEmptyString() {
        val blocks = CodeFormatter.extractCodeBlocks("")
        assertEquals("Should return empty list", 0, blocks.size)
    }

    @Test
    fun looksLikeCode_handlesEmptyString() {
        assertFalse("Empty string should not look like code", CodeFormatter.looksLikeCode(""))
    }

    @Test
    fun getPlainText_handlesEmptyString() {
        assertEquals("Should return empty string", "", CodeFormatter.getPlainText(""))
    }

    @Test
    fun hasCodeBlocks_handlesIncompleteMarkers() {
        val text = "Code: ``` python print()"
        // Missing closing ```
        assertFalse("Should handle incomplete markers", CodeFormatter.hasCodeBlocks(text))
    }

    @Test
    fun extractCodeBlocks_handlesNestedBackticks() {
        val text = """
            ```python
            # Use ```python to start
            print("test")
            ```
        """.trimIndent()

        val blocks = CodeFormatter.extractCodeBlocks(text)

        // Should still extract the outer block correctly
        assertEquals("Should extract one block", 1, blocks.size)
        assertTrue("Should contain comment", blocks[0].second.contains("# Use"))
    }

    @Test
    fun looksLikeCode_handlesWhitespaceOnly() {
        val text = "    \n    \n    "
        assertFalse("Whitespace should not look like code", CodeFormatter.looksLikeCode(text))
    }

    @Test
    fun extractCodeOnly_handlesEmptyCodeBlock() {
        val text = """
            ```python
            ```
        """.trimIndent()

        val codeOnly = CodeFormatter.extractCodeOnly(text)

        assertTrue("Should handle empty code block", codeOnly.isBlank())
    }

    // ========== PRACTICAL USE CASE TESTS ==========

    @Test
    fun practicalUseCase_aiResponseWithExplanationAndCode() {
        val aiResponse = """
            Here's how to reverse a string in Python:

            ```python
            def reverse_string(s):
                return s[::-1]
            ```

            This uses Python's slice notation to reverse the string.
        """.trimIndent()

        // Test detection
        assertTrue("Should detect code block", CodeFormatter.hasCodeBlocks(aiResponse))
        assertTrue("Should look like code content", CodeFormatter.looksLikeCode("def reverse_string"))

        // Test extraction
        val blocks = CodeFormatter.extractCodeBlocks(aiResponse)
        assertEquals("Should extract one block", 1, blocks.size)
        assertEquals("Should identify Python", "python", blocks[0].first)

        // Test code-only extraction
        val codeOnly = CodeFormatter.extractCodeOnly(aiResponse)
        assertTrue("Should contain function", codeOnly.contains("def reverse_string"))
        assertFalse("Should not contain explanation", codeOnly.contains("how to reverse"))
    }

    @Test
    fun practicalUseCase_userPastingCodeWithoutMarkers() {
        val userCode = """
            public class Main {
                public static void main(String[] args) {
                    System.out.println("Hello");
                }
            }
        """.trimIndent()

        // Should detect as code
        assertTrue("Should detect as code", CodeFormatter.looksLikeCode(userCode))

        // Should auto-wrap
        val wrapped = CodeFormatter.autoWrapCode(userCode, "java")
        assertTrue("Should wrap code", wrapped.contains("```java"))
        assertTrue("Should contain original code", wrapped.contains(userCode))
    }

    @Test
    fun practicalUseCase_copyingToClipboard() {
        val aiResponse = """
            Use this function:
            ```kotlin
            fun greet(name: String) = println("Hello, ${'$'}name")
            ```
            It's a simple greeting function.
        """.trimIndent()

        val plain = CodeFormatter.getPlainText(aiResponse)

        assertFalse("Should remove markers", plain.contains("```"))
        assertTrue("Should keep code", plain.contains("fun greet"))
        assertTrue("Should keep explanation", plain.contains("simple greeting"))
    }
}
