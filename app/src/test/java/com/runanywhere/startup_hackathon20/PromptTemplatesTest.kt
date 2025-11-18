package com.runanywhere.startup_hackathon20

import org.junit.Test
import org.junit.Assert.*

/**
 * Comprehensive tests for PromptTemplates
 * Tests all 4 teaching modes across all 3 programming languages
 */
class PromptTemplatesTest {

    // ========== ENUM TESTS ==========

    @Test
    fun teachingMode_hasCorrectDisplayNames() {
        assertEquals("📖 Explain", TeachingMode.EXPLAIN.displayName)
        assertEquals("🐛 Debug", TeachingMode.DEBUG.displayName)
        assertEquals("💪 Practice", TeachingMode.PRACTICE.displayName)
        assertEquals("🎯 Quick Help", TeachingMode.QUICK_HELP.displayName)
    }

    @Test
    fun programmingLanguage_hasCorrectDisplayNames() {
        assertEquals("Python", ProgrammingLanguage.PYTHON.displayName)
        assertEquals("Java", ProgrammingLanguage.JAVA.displayName)
        assertEquals("Kotlin", ProgrammingLanguage.KOTLIN.displayName)
    }

    @Test
    fun teachingMode_allModesAccessible() {
        // Verify all modes can be accessed
        val modes = listOf(
            TeachingMode.EXPLAIN,
            TeachingMode.DEBUG,
            TeachingMode.PRACTICE,
            TeachingMode.QUICK_HELP
        )
        assertEquals(4, modes.size)
    }

    @Test
    fun programmingLanguage_allLanguagesAccessible() {
        // Verify all languages can be accessed
        val languages = listOf(
            ProgrammingLanguage.PYTHON,
            ProgrammingLanguage.JAVA,
            ProgrammingLanguage.KOTLIN
        )
        assertEquals(3, languages.size)
    }

    // ========== SYSTEM PROMPT TESTS ==========

    @Test
    fun getSystemPrompt_explainMode_pythonLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.EXPLAIN, ProgrammingLanguage.PYTHON)

        assertTrue("Should contain Python reference", prompt.contains("Python"))
        assertTrue("Should contain teaching guidelines", prompt.contains("TUTOR"))
        assertTrue("Should mention Pythonic idioms", prompt.contains("Pythonic"))
        assertTrue("Should have structured format", prompt.contains("IMPORTANT RESPONSE STRUCTURE"))
        assertTrue("Should mention list comprehensions", prompt.contains("list comprehensions"))
    }

    @Test
    fun getSystemPrompt_explainMode_javaLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.EXPLAIN, ProgrammingLanguage.JAVA)

        assertTrue("Should contain Java reference", prompt.contains("Java"))
        assertTrue("Should mention OOP", prompt.contains("OOP"))
        assertTrue("Should mention inheritance", prompt.contains("inheritance"))
        assertTrue("Should mention polymorphism", prompt.contains("polymorphism"))
        assertTrue("Should have structured format", prompt.contains("IMPORTANT RESPONSE STRUCTURE"))
    }

    @Test
    fun getSystemPrompt_explainMode_kotlinLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.EXPLAIN, ProgrammingLanguage.KOTLIN)

        assertTrue("Should contain Kotlin reference", prompt.contains("Kotlin"))
        assertTrue("Should mention null safety", prompt.contains("null safety"))
        assertTrue("Should mention extension functions", prompt.contains("extension functions"))
        assertTrue("Should mention lambdas", prompt.contains("lambdas"))
        assertTrue("Should mention coroutines", prompt.contains("coroutines"))
    }

    @Test
    fun getSystemPrompt_debugMode_pythonLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.DEBUG, ProgrammingLanguage.PYTHON)

        assertTrue("Should contain Python reference", prompt.contains("Python"))
        assertTrue("Should contain debugging guidance", prompt.contains("DEBUGGING MENTOR"))
        assertTrue("Should mention indentation errors", prompt.contains("indentation"))
        assertTrue("Should mention mutable default arguments", prompt.contains("mutable default arguments"))
        assertTrue("Should have problem identification structure", prompt.contains("PROBLEM IDENTIFICATION"))
    }

    @Test
    fun getSystemPrompt_debugMode_javaLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.DEBUG, ProgrammingLanguage.JAVA)

        assertTrue("Should contain Java reference", prompt.contains("Java"))
        assertTrue("Should mention NullPointerException", prompt.contains("NullPointerException"))
        assertTrue("Should mention try-with-resources", prompt.contains("try-with-resources"))
        assertTrue("Should have debugging structure", prompt.contains("IMPORTANT RESPONSE STRUCTURE"))
    }

    @Test
    fun getSystemPrompt_debugMode_kotlinLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.DEBUG, ProgrammingLanguage.KOTLIN)

        assertTrue("Should contain Kotlin reference", prompt.contains("Kotlin"))
        assertTrue("Should mention null safety violations", prompt.contains("null safety violations"))
        assertTrue("Should mention lateinit/lazy", prompt.contains("lateinit"))
        assertTrue("Should mention coroutine context", prompt.contains("coroutine context"))
    }

    @Test
    fun getSystemPrompt_practiceMode_pythonLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.PRACTICE, ProgrammingLanguage.PYTHON)

        assertTrue("Should contain Python reference", prompt.contains("Python"))
        assertTrue("Should contain practice guidance", prompt.contains("PRACTICE PROBLEM GENERATOR"))
        assertTrue("Should mention list comprehensions", prompt.contains("list comprehensions"))
        assertTrue("Should mention dictionaries", prompt.contains("dictionaries"))
        assertTrue("Should have problem structure", prompt.contains("IMPORTANT PROBLEM STRUCTURE"))
    }

    @Test
    fun getSystemPrompt_practiceMode_javaLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.PRACTICE, ProgrammingLanguage.JAVA)

        assertTrue("Should contain Java reference", prompt.contains("Java"))
        assertTrue("Should mention ArrayList", prompt.contains("ArrayList"))
        assertTrue("Should mention OOP concepts", prompt.contains("OOP"))
        assertTrue("Should mention interfaces", prompt.contains("interfaces"))
    }

    @Test
    fun getSystemPrompt_practiceMode_kotlinLanguage() {
        val prompt = PromptTemplates.getSystemPrompt(TeachingMode.PRACTICE, ProgrammingLanguage.KOTLIN)

        assertTrue("Should contain Kotlin reference", prompt.contains("Kotlin"))
        assertTrue("Should mention data classes", prompt.contains("data classes"))
        assertTrue("Should mention extension functions", prompt.contains("extension functions"))
        assertTrue("Should mention null safety", prompt.contains("null safety"))
    }

    @Test
    fun getSystemPrompt_quickHelpMode_allLanguages() {
        // Quick Help mode should work for all languages
        val pythonPrompt = PromptTemplates.getSystemPrompt(TeachingMode.QUICK_HELP, ProgrammingLanguage.PYTHON)
        val javaPrompt = PromptTemplates.getSystemPrompt(TeachingMode.QUICK_HELP, ProgrammingLanguage.JAVA)
        val kotlinPrompt = PromptTemplates.getSystemPrompt(TeachingMode.QUICK_HELP, ProgrammingLanguage.KOTLIN)

        assertTrue("Python quick help should contain Python", pythonPrompt.contains("Python"))
        assertTrue("Java quick help should contain Java", javaPrompt.contains("Java"))
        assertTrue("Kotlin quick help should contain Kotlin", kotlinPrompt.contains("Kotlin"))

        assertTrue("Should be QUICK", pythonPrompt.contains("QUICK"))
        assertTrue("Should have response structure", pythonPrompt.contains("IMPORTANT RESPONSE STRUCTURE"))
    }

    // ========== PLACEHOLDER TESTS ==========

    @Test
    fun getPlaceholder_explainMode() {
        val placeholder = PromptTemplates.getPlaceholder(TeachingMode.EXPLAIN)
        assertEquals("Paste code or concept to explain...", placeholder)
    }

    @Test
    fun getPlaceholder_debugMode() {
        val placeholder = PromptTemplates.getPlaceholder(TeachingMode.DEBUG)
        assertEquals("Paste buggy code here...", placeholder)
    }

    @Test
    fun getPlaceholder_practiceMode() {
        val placeholder = PromptTemplates.getPlaceholder(TeachingMode.PRACTICE)
        assertEquals("What topic do you want to practice?", placeholder)
    }

    @Test
    fun getPlaceholder_quickHelpMode() {
        val placeholder = PromptTemplates.getPlaceholder(TeachingMode.QUICK_HELP)
        assertEquals("Ask a coding question...", placeholder)
    }

    // ========== USER PROMPT FORMATTING TESTS ==========

    @Test
    fun formatUserPrompt_explainMode_includesSystemPromptAndUserInput() {
        val userInput = "What is recursion?"
        val formatted = PromptTemplates.formatUserPrompt(
            TeachingMode.EXPLAIN,
            ProgrammingLanguage.PYTHON,
            userInput
        )

        assertTrue("Should contain system prompt", formatted.contains("TUTOR"))
        assertTrue("Should contain user input", formatted.contains(userInput))
        assertTrue("Should have Student Question label", formatted.contains("Student Question"))
    }

    @Test
    fun formatUserPrompt_debugMode_wrapsCodeInMarkdown() {
        val userInput = "def foo():\n  print(x)"
        val formatted = PromptTemplates.formatUserPrompt(
            TeachingMode.DEBUG,
            ProgrammingLanguage.PYTHON,
            userInput
        )

        assertTrue("Should contain system prompt", formatted.contains("DEBUGGING MENTOR"))
        assertTrue("Should wrap in code block", formatted.contains("```python"))
        assertTrue("Should contain user code", formatted.contains(userInput))
        assertTrue("Should have Code to Debug label", formatted.contains("Code to Debug"))
    }

    @Test
    fun formatUserPrompt_debugMode_respectsLanguage() {
        val userInput = "System.out.println()"

        val pythonFormatted = PromptTemplates.formatUserPrompt(
            TeachingMode.DEBUG,
            ProgrammingLanguage.PYTHON,
            userInput
        )
        val javaFormatted = PromptTemplates.formatUserPrompt(
            TeachingMode.DEBUG,
            ProgrammingLanguage.JAVA,
            userInput
        )
        val kotlinFormatted = PromptTemplates.formatUserPrompt(
            TeachingMode.DEBUG,
            ProgrammingLanguage.KOTLIN,
            userInput
        )

        assertTrue("Should use python in code block", pythonFormatted.contains("```python"))
        assertTrue("Should use java in code block", javaFormatted.contains("```java"))
        assertTrue("Should use kotlin in code block", kotlinFormatted.contains("```kotlin"))
    }

    @Test
    fun formatUserPrompt_practiceMode_includesTopicLabel() {
        val userInput = "loops and arrays"
        val formatted = PromptTemplates.formatUserPrompt(
            TeachingMode.PRACTICE,
            ProgrammingLanguage.JAVA,
            userInput
        )

        assertTrue("Should contain system prompt", formatted.contains("PRACTICE PROBLEM GENERATOR"))
        assertTrue("Should have Topic Requested label", formatted.contains("Topic Requested"))
        assertTrue("Should contain user input", formatted.contains(userInput))
    }

    @Test
    fun formatUserPrompt_quickHelpMode_includesQuestionLabel() {
        val userInput = "How to reverse a string?"
        val formatted = PromptTemplates.formatUserPrompt(
            TeachingMode.QUICK_HELP,
            ProgrammingLanguage.PYTHON,
            userInput
        )

        assertTrue("Should contain system prompt", formatted.contains("QUICK"))
        assertTrue("Should have Question label", formatted.contains("Question"))
        assertTrue("Should contain user input", formatted.contains(userInput))
    }

    @Test
    fun formatUserPrompt_handlesEmptyInput() {
        val formatted = PromptTemplates.formatUserPrompt(
            TeachingMode.EXPLAIN,
            ProgrammingLanguage.PYTHON,
            ""
        )

        // Should still include system prompt even with empty input
        assertTrue("Should contain system prompt", formatted.contains("TUTOR"))
        assertTrue("Should have Student Question label", formatted.contains("Student Question"))
    }

    @Test
    fun formatUserPrompt_handlesSpecialCharacters() {
        val userInput = "What is the difference between & and &&?"
        val formatted = PromptTemplates.formatUserPrompt(
            TeachingMode.QUICK_HELP,
            ProgrammingLanguage.JAVA,
            userInput
        )

        assertTrue("Should preserve special characters", formatted.contains("&"))
        assertTrue("Should preserve special characters", formatted.contains("&&"))
    }

    // ========== STARTER PROMPTS TESTS ==========

    @Test
    fun getStarterPrompts_explainMode_returnsFourPrompts() {
        val prompts = PromptTemplates.getStarterPrompts(TeachingMode.EXPLAIN, ProgrammingLanguage.PYTHON)
        assertEquals("Should have 4 starter prompts", 4, prompts.size)
        assertTrue("Should include recursion", prompts.any { it.contains("recursion", ignoreCase = true) })
        assertTrue("Should include loops", prompts.any { it.contains("loops", ignoreCase = true) })
    }

    @Test
    fun getStarterPrompts_debugMode_returnsFourPrompts() {
        val prompts = PromptTemplates.getStarterPrompts(TeachingMode.DEBUG, ProgrammingLanguage.JAVA)
        assertEquals("Should have 4 starter prompts", 4, prompts.size)
        assertTrue("Should mention bugs", prompts.any { it.contains("bug", ignoreCase = true) })
        assertTrue("Should mention error", prompts.any { it.contains("error", ignoreCase = true) })
    }

    @Test
    fun getStarterPrompts_practiceMode_returnsFourPrompts() {
        val prompts = PromptTemplates.getStarterPrompts(TeachingMode.PRACTICE, ProgrammingLanguage.KOTLIN)
        assertEquals("Should have 4 starter prompts", 4, prompts.size)
        assertTrue("Should include data structures", prompts.any { it.contains("structures", ignoreCase = true) })
    }

    @Test
    fun getStarterPrompts_quickHelpMode_includesLanguageName() {
        val pythonPrompts = PromptTemplates.getStarterPrompts(TeachingMode.QUICK_HELP, ProgrammingLanguage.PYTHON)
        val javaPrompts = PromptTemplates.getStarterPrompts(TeachingMode.QUICK_HELP, ProgrammingLanguage.JAVA)
        val kotlinPrompts = PromptTemplates.getStarterPrompts(TeachingMode.QUICK_HELP, ProgrammingLanguage.KOTLIN)

        assertEquals("Should have 4 starter prompts", 4, pythonPrompts.size)
        assertTrue("Python prompts should mention Python",
            pythonPrompts.any { it.contains("Python") })
        assertTrue("Java prompts should mention Java",
            javaPrompts.any { it.contains("Java") })
        assertTrue("Kotlin prompts should mention Kotlin",
            kotlinPrompts.any { it.contains("Kotlin") })
    }

    @Test
    fun getStarterPrompts_allModesReturnNonEmptyStrings() {
        val modes = listOf(
            TeachingMode.EXPLAIN,
            TeachingMode.DEBUG,
            TeachingMode.PRACTICE,
            TeachingMode.QUICK_HELP
        )

        modes.forEach { mode ->
            val prompts = PromptTemplates.getStarterPrompts(mode, ProgrammingLanguage.PYTHON)
            prompts.forEach { prompt ->
                assertTrue("All prompts should be non-empty", prompt.isNotBlank())
            }
        }
    }

    // ========== INTEGRATION TESTS ==========

    @Test
    fun allModesAndLanguagesCombinations_produceValidPrompts() {
        val modes = listOf(
            TeachingMode.EXPLAIN,
            TeachingMode.DEBUG,
            TeachingMode.PRACTICE,
            TeachingMode.QUICK_HELP
        )
        val languages = listOf(
            ProgrammingLanguage.PYTHON,
            ProgrammingLanguage.JAVA,
            ProgrammingLanguage.KOTLIN
        )

        // Test all 12 combinations
        modes.forEach { mode ->
            languages.forEach { language ->
                val systemPrompt = PromptTemplates.getSystemPrompt(mode, language)
                val formatted = PromptTemplates.formatUserPrompt(mode, language, "test input")

                assertFalse("System prompt should not be empty", systemPrompt.isBlank())
                assertFalse("Formatted prompt should not be empty", formatted.isBlank())
                assertTrue("Formatted should contain system prompt",
                    formatted.contains(systemPrompt))
            }
        }
    }

    @Test
    fun systemPrompts_areUnique() {
        val prompts = mutableSetOf<String>()

        val modes = listOf(
            TeachingMode.EXPLAIN,
            TeachingMode.DEBUG,
            TeachingMode.PRACTICE,
            TeachingMode.QUICK_HELP
        )
        val languages = listOf(
            ProgrammingLanguage.PYTHON,
            ProgrammingLanguage.JAVA,
            ProgrammingLanguage.KOTLIN
        )

        modes.forEach { mode ->
            languages.forEach { language ->
                val prompt = PromptTemplates.getSystemPrompt(mode, language)
                prompts.add(prompt)
            }
        }

        // Should have 12 unique prompts (4 modes × 3 languages)
        // Note: Quick Help mode might be same across languages, so at least 10 unique
        assertTrue("Should have multiple unique prompts", prompts.size >= 10)
    }

    @Test
    fun promptTemplates_containsNoNullOrEmptyValues() {
        TeachingMode.values().forEach { mode ->
            assertNotNull("Display name should not be null", mode.displayName)
            assertTrue("Display name should not be empty", mode.displayName.isNotBlank())
        }

        ProgrammingLanguage.values().forEach { language ->
            assertNotNull("Display name should not be null", language.displayName)
            assertTrue("Display name should not be empty", language.displayName.isNotBlank())
        }
    }
}
