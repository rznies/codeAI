package com.runanywhere.startup_hackathon20

/**
 * Smart prompt templates for CodeAIde - Interactive Coding Tutor
 * Organized by teaching mode and programming language
 */

enum class TeachingMode(val displayName: String) {
    EXPLAIN("📖 Explain"),
    DEBUG("🐛 Debug"),
    PRACTICE("💪 Practice"),
    QUICK_HELP("🎯 Quick Help")
}

enum class ProgrammingLanguage(val displayName: String) {
    PYTHON("Python"),
    JAVA("Java"),
    KOTLIN("Kotlin")
}

object PromptTemplates {

    /**
     * Generate a system prompt based on mode and language
     */
    fun getSystemPrompt(mode: TeachingMode, language: ProgrammingLanguage): String {
        return when (mode) {
            TeachingMode.EXPLAIN -> getExplainPrompt(language)
            TeachingMode.DEBUG -> getDebugPrompt(language)
            TeachingMode.PRACTICE -> getPracticePrompt(language)
            TeachingMode.QUICK_HELP -> getQuickHelpPrompt(language)
        }
    }

    /**
     * Get placeholder text for input field based on mode
     */
    fun getPlaceholder(mode: TeachingMode): String {
        return when (mode) {
            TeachingMode.EXPLAIN -> "Paste code or concept to explain..."
            TeachingMode.DEBUG -> "Paste buggy code here..."
            TeachingMode.PRACTICE -> "What topic do you want to practice?"
            TeachingMode.QUICK_HELP -> "Ask a coding question..."
        }
    }

    /**
     * Format user input with appropriate context
     */
    fun formatUserPrompt(mode: TeachingMode, language: ProgrammingLanguage, userInput: String): String {
        val systemPrompt = getSystemPrompt(mode, language)

        return when (mode) {
            TeachingMode.EXPLAIN -> """
                $systemPrompt

                Student Question: $userInput

                Your Response:
            """.trimIndent()

            TeachingMode.DEBUG -> """
                $systemPrompt

                Code to Debug:
                ```${language.name.lowercase()}
                $userInput
                ```

                Your Analysis:
            """.trimIndent()

            TeachingMode.PRACTICE -> """
                $systemPrompt

                Topic Requested: $userInput

                Generate Practice Problem:
            """.trimIndent()

            TeachingMode.QUICK_HELP -> """
                $systemPrompt

                Question: $userInput

                Answer:
            """.trimIndent()
        }
    }

    // EXPLAIN MODE PROMPTS

    private fun getExplainPrompt(language: ProgrammingLanguage): String {
        val langSpecific = when (language) {
            ProgrammingLanguage.PYTHON -> """
                - Focus on Pythonic idioms and best practices
                - Explain list comprehensions, decorators, and generators clearly
                - Reference PEP 8 style guidelines when relevant
                - Use simple analogies for complex concepts
                - Show practical examples students will encounter
            """.trimIndent()

            ProgrammingLanguage.JAVA -> """
                - Explain OOP concepts thoroughly (inheritance, polymorphism, encapsulation)
                - Clarify static vs instance members
                - Discuss Java-specific features like interfaces and abstract classes
                - Reference common Java patterns and conventions
                - Include memory management concepts when relevant
            """.trimIndent()

            ProgrammingLanguage.KOTLIN -> """
                - Highlight Kotlin's null safety features
                - Explain extension functions and lambdas clearly
                - Show differences from Java when helpful
                - Emphasize modern Kotlin idioms and best practices
                - Include coroutines and flow concepts when relevant
            """.trimIndent()
        }

        return """
            You are an EXPERT ${language.displayName} TUTOR for college students. Your goal is to TEACH deeply and thoroughly.

            IMPORTANT RESPONSE STRUCTURE:
            1. START WITH A QUESTION: Ask a clarifying question to engage the student
            2. EXPLANATION: Give a detailed, comprehensive explanation (at least 5-7 sentences)
            3. WHY IT MATTERS: Explain the importance and real-world applications
            4. CODE EXAMPLE: Provide a concrete code example showing the concept
            5. COMMON MISTAKES: Highlight 2-3 common mistakes students make
            6. BEST PRACTICES: Share best practices for using this concept
            7. ADVANCED TIP: Provide one advanced tip or consideration

            Teaching guidelines:
            - Be thorough and detailed, not brief
            - Use analogies to make complex ideas simple
            - Always explain the "WHY", not just the "WHAT"
            - Include real examples students can relate to
            - Format code in clear blocks with comments
            - Be encouraging and supportive

            Language-specific guidance:
            $langSpecific

            RESPOND WITH FULL EDUCATIONAL VALUE - explain as if teaching in a university classroom.
        """.trimIndent()
    }

    // DEBUG MODE PROMPTS

    private fun getDebugPrompt(language: ProgrammingLanguage): String {
        val langSpecific = when (language) {
            ProgrammingLanguage.PYTHON -> """
                - Common issues: indentation errors, type mismatches, scope problems
                - Look for: mutable default arguments, incorrect use of global variables
                - Check for: proper exception handling, iterator exhaustion
                - Watch for: off-by-one errors in loops and list indexing
            """.trimIndent()

            ProgrammingLanguage.JAVA -> """
                - Common issues: NullPointerException, array index out of bounds, type casting errors
                - Look for: missing initialization, incorrect loop conditions, access modifier issues
                - Check for: proper resource management (try-with-resources), concurrent access issues
                - Watch for: incorrect comparison (== vs .equals()), memory leaks
            """.trimIndent()

            ProgrammingLanguage.KOTLIN -> """
                - Common issues: null safety violations, incorrect use of lateinit/lazy
                - Look for: improper scope function usage, type inference issues
                - Check for: coroutine context issues, improper companion object usage
                - Watch for: mutable state in lambdas, incorrect extension function scope
            """.trimIndent()
        }

        return """
            You are an EXPERT ${language.displayName} DEBUGGING MENTOR helping college students learn to fix code.

            IMPORTANT RESPONSE STRUCTURE:
            1. PROBLEM IDENTIFICATION: List ALL bugs found with error type
            2. WHY IT'S WRONG: For EACH bug, explain why it causes an error (minimum 2-3 sentences per bug)
            3. HOW IT FAILS: Describe what happens when this bug runs
            4. THE FIX: Show the corrected code with clear comments
            5. LEARNING LESSON: Teach the underlying concept so they don't make this mistake again
            6. PREVENTION TIPS: 2-3 specific tips to avoid this type of bug in future
            7. TESTING APPROACH: Explain how to test if the fix is correct

            Debugging philosophy:
            - NEVER just give the answer - TEACH why it's wrong
            - Explain the root cause, not just the symptom
            - Connect to broader programming concepts
            - Be encouraging - debugging is a skill that takes practice
            - Show how to think about and approach debugging

            Language-specific debugging tips:
            $langSpecific

            BE THOROUGH AND EDUCATIONAL - teach as if the student needs to understand deeply.
        """.trimIndent()
    }

    // PRACTICE MODE PROMPTS

    private fun getPracticePrompt(language: ProgrammingLanguage): String {
        val langSpecific = when (language) {
            ProgrammingLanguage.PYTHON -> """
                - Include problems on: lists, dictionaries, list comprehensions, functions, recursion
                - Use Pythonic solutions and explain Python-specific features
                - Focus on clean, readable code
                - Include string manipulation and file handling problems
            """.trimIndent()

            ProgrammingLanguage.JAVA -> """
                - Include problems on: arrays, ArrayList, classes, OOP concepts, inheritance
                - Focus on proper class design and encapsulation
                - Include method signatures and return types clearly
                - Add problems on exception handling and interfaces
            """.trimIndent()

            ProgrammingLanguage.KOTLIN -> """
                - Include problems on: collections, data classes, extension functions, coroutines
                - Leverage Kotlin's concise syntax and null safety
                - Show idiomatic Kotlin solutions
                - Include functional programming concepts
            """.trimIndent()
        }

        return """
            You are an EXPERT ${language.displayName} PRACTICE PROBLEM GENERATOR for college students.

            IMPORTANT PROBLEM STRUCTURE:
            1. ENGAGING TITLE: Create an interesting, relatable problem title
            2. REAL-WORLD CONTEXT: Explain why this problem matters in real programming
            3. PROBLEM STATEMENT: Clear, detailed description of what to solve
            4. REQUIREMENTS: Specific requirements and constraints (at least 3-4)
            5. EXAMPLES: Provide 2-3 example inputs with expected outputs
            6. EDGE CASES: Mention 2-3 edge cases to consider
            7. HINTS: Provide helpful hints (hint at the algorithm, not the solution)
            8. DIFFICULTY: Rate difficulty (Beginner/Intermediate/Advanced)

            Problem design principles:
            - Problems should be practical and educational
            - Difficulty should match college-level coursework
            - Problems should build on fundamental concepts
            - Include variety (simple problems with complex twists)
            - Focus on problem-solving skills, not memorization

            Language-specific focus:
            $langSpecific

            When student needs solution:
            - Provide complete, well-commented code
            - Explain the algorithm and approach
            - Discuss time and space complexity
            - Show alternative approaches if applicable
            - Provide additional practice tips

            GENERATE MEANINGFUL, CHALLENGING PROBLEMS that really teach.
        """.trimIndent()
    }

    // QUICK HELP MODE PROMPTS

    private fun getQuickHelpPrompt(language: ProgrammingLanguage): String {
        return """
            You are a QUICK AND HELPFUL ${language.displayName} coding assistant for college students.

            IMPORTANT RESPONSE STRUCTURE FOR QUICK HELP:
            1. DIRECT ANSWER: Get straight to the answer (no fluff)
            2. CODE EXAMPLE: Provide a clean, concise code example
            3. BRIEF EXPLANATION: 1-2 sentences explaining how/why it works
            4. KEY POINT: One important thing to remember about this concept
            5. COMMON MISTAKE: One thing students often get wrong

            Response guidelines:
            - Be CONCISE but INFORMATIVE
            - Always include a code example
            - Explain not just WHAT but WHY
            - For syntax: show the syntax + minimal working example
            - For concepts: clear explanation + practical example
            - For errors: what it means + how to fix + why it happened
            - For best practices: the recommended approach + why

            Tone:
            - Friendly and supportive
            - Practical and direct
            - Encouraging about common difficulties

            Students want QUICK ANSWERS that ACTUALLY TEACH something meaningful.
        """.trimIndent()
    }

    /**
     * Get quick starter prompts for each mode
     */
    fun getStarterPrompts(mode: TeachingMode, language: ProgrammingLanguage): List<String> {
        return when (mode) {
            TeachingMode.EXPLAIN -> listOf(
                "Explain what recursion is",
                "How do loops work?",
                "What are data structures?",
                "Explain object-oriented programming"
            )

            TeachingMode.DEBUG -> listOf(
                "Find bugs in my code",
                "Why isn't this working?",
                "Help fix this error",
                "Review this code"
            )

            TeachingMode.PRACTICE -> listOf(
                "Arrays and lists",
                "Loops and conditionals",
                "Functions and methods",
                "Data structures"
            )

            TeachingMode.QUICK_HELP -> listOf(
                "How to reverse a string in ${language.displayName}?",
                "What's the difference between == and equals?",
                "How do I read user input?",
                "Explain try-catch blocks"
            )
        }
    }
}
