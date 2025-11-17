package com.runanywhere.startup_hackathon20

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.graphics.Color

/**
 * Helper to detect and format code blocks in AI responses
 * Supports markdown-style code blocks (```language ... ```)
 */
object CodeFormatter {

    /**
     * Detects if text contains code blocks
     */
    fun hasCodeBlocks(text: String): Boolean {
        return text.contains("```")
    }

    /**
     * Extracts all code blocks from text
     * Returns list of pairs: (language, code)
     */
    fun extractCodeBlocks(text: String): List<Pair<String?, String>> {
        val codeBlocks = mutableListOf<Pair<String?, String>>()
        val pattern = Regex("```(\\w+)?\\n([\\s\\S]*?)```")

        pattern.findAll(text).forEach { match ->
            val language = match.groupValues[1].takeIf { it.isNotBlank() }
            val code = match.groupValues[2].trim()
            codeBlocks.add(language to code)
        }

        return codeBlocks
    }

    /**
     * Formats text with code blocks highlighted
     * Returns AnnotatedString for Compose Text
     */
    fun formatWithCodeBlocks(
        text: String,
        codeColor: Color,
        regularColor: Color
    ): AnnotatedString {
        return buildAnnotatedString {
            var lastIndex = 0
            val pattern = Regex("```(\\w+)?\\n([\\s\\S]*?)```")

            pattern.findAll(text).forEach { match ->
                // Add text before code block
                if (match.range.first > lastIndex) {
                    withStyle(SpanStyle(color = regularColor)) {
                        append(text.substring(lastIndex, match.range.first))
                    }
                }

                // Add code block with monospace font
                val code = match.groupValues[2].trim()
                withStyle(
                    SpanStyle(
                        fontFamily = FontFamily.Monospace,
                        color = codeColor,
                        background = Color.Black.copy(alpha = 0.05f)
                    )
                ) {
                    append("\n")
                    append(code)
                    append("\n")
                }

                lastIndex = match.range.last + 1
            }

            // Add remaining text
            if (lastIndex < text.length) {
                withStyle(SpanStyle(color = regularColor)) {
                    append(text.substring(lastIndex))
                }
            }
        }
    }

    /**
     * Simple inline code formatter for `code` syntax
     */
    fun formatInlineCode(
        text: String,
        codeColor: Color,
        regularColor: Color
    ): AnnotatedString {
        return buildAnnotatedString {
            var lastIndex = 0
            val pattern = Regex("`([^`]+)`")

            pattern.findAll(text).forEach { match ->
                // Add text before inline code
                if (match.range.first > lastIndex) {
                    withStyle(SpanStyle(color = regularColor)) {
                        append(text.substring(lastIndex, match.range.first))
                    }
                }

                // Add inline code with monospace font
                val code = match.groupValues[1]
                withStyle(
                    SpanStyle(
                        fontFamily = FontFamily.Monospace,
                        color = codeColor,
                        background = Color.Black.copy(alpha = 0.05f)
                    )
                ) {
                    append(code)
                }

                lastIndex = match.range.last + 1
            }

            // Add remaining text
            if (lastIndex < text.length) {
                withStyle(SpanStyle(color = regularColor)) {
                    append(text.substring(lastIndex))
                }
            }
        }
    }

    /**
     * Formats complete text with both code blocks and inline code
     */
    fun format(
        text: String,
        codeColor: Color,
        regularColor: Color
    ): AnnotatedString {
        // First handle code blocks, then inline code
        return if (hasCodeBlocks(text)) {
            formatWithCodeBlocks(text, codeColor, regularColor)
        } else {
            formatInlineCode(text, codeColor, regularColor)
        }
    }

    /**
     * Clean version of text without markdown code blocks
     * Useful for copy-to-clipboard
     */
    fun getPlainText(text: String): String {
        return text
            .replace(Regex("```\\w*\\n"), "")
            .replace("```", "")
            .replace(Regex("`([^`]+)`")) { it.groupValues[1] }
            .trim()
    }

    /**
     * Get just the code from a message (removes explanatory text)
     */
    fun extractCodeOnly(text: String): String {
        val codeBlocks = extractCodeBlocks(text)
        return if (codeBlocks.isNotEmpty()) {
            codeBlocks.joinToString("\n\n") { it.second }
        } else {
            text
        }
    }

    /**
     * Detect if text is likely code (heuristic based)
     */
    fun looksLikeCode(text: String): Boolean {
        val codeIndicators = listOf(
            "{", "}", "(", ")", ";",
            "def ", "class ", "function ", "public ", "private ",
            "import ", "from ", "return ", "if ", "for ", "while "
        )

        val trimmed = text.trim()
        val lines = trimmed.lines()

        // Check if multiple lines contain code indicators
        val codeLines = lines.count { line ->
            codeIndicators.any { indicator -> line.contains(indicator) }
        }

        return codeLines >= 2 || (trimmed.contains("{") && trimmed.contains("}"))
    }

    /**
     * Auto-wrap code if it looks like code but isn't wrapped in ```
     */
    fun autoWrapCode(text: String, language: String = ""): String {
        return if (looksLikeCode(text) && !hasCodeBlocks(text)) {
            "```$language\n$text\n```"
        } else {
            text
        }
    }
}
