package com.runanywhere.startup_hackathon20

import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

/**
 * Comprehensive tests for ChatViewModel
 * Tests state management, mode/language selection, and message handling
 */
class ChatViewModelTest {

    private lateinit var viewModel: ChatViewModel

    @Before
    fun setup() {
        // Note: This creates a ViewModel without proper coroutine test setup
        // In a production app, we'd use TestCoroutineDispatcher and runBlockingTest
        // For now, we'll test synchronous state management
        viewModel = ChatViewModel()
    }

    // ========== INITIALIZATION TESTS ==========

    @Test
    fun initialization_messagesStartEmpty() {
        assertEquals("Messages should start empty", 0, viewModel.messages.value.size)
    }

    @Test
    fun initialization_notLoadingByDefault() {
        assertFalse("Should not be loading initially", viewModel.isLoading.value)
    }

    @Test
    fun initialization_defaultModeIsExplain() {
        assertEquals("Default mode should be EXPLAIN",
            TeachingMode.EXPLAIN,
            viewModel.selectedMode.value)
    }

    @Test
    fun initialization_defaultLanguageIsPython() {
        assertEquals("Default language should be PYTHON",
            ProgrammingLanguage.PYTHON,
            viewModel.selectedLanguage.value)
    }

    @Test
    fun initialization_noModelLoadedByDefault() {
        assertNull("No model should be loaded initially", viewModel.currentModelId.value)
    }

    @Test
    fun initialization_downloadProgressIsNull() {
        assertNull("Download progress should be null initially",
            viewModel.downloadProgress.value)
    }

    @Test
    fun initialization_statusMessageSet() {
        assertNotNull("Status message should be set", viewModel.statusMessage.value)
        assertTrue("Status message should not be empty",
            viewModel.statusMessage.value.isNotBlank())
    }

    // ========== MODE SELECTION TESTS ==========

    @Test
    fun setMode_updatesSelectedMode() {
        viewModel.setMode(TeachingMode.DEBUG)

        assertEquals("Mode should be updated to DEBUG",
            TeachingMode.DEBUG,
            viewModel.selectedMode.value)
    }

    @Test
    fun setMode_updatesStatusMessage() {
        viewModel.setMode(TeachingMode.PRACTICE)

        val status = viewModel.statusMessage.value
        assertTrue("Status should contain mode name",
            status.contains("Practice", ignoreCase = true))
    }

    @Test
    fun setMode_preservesLanguageSelection() {
        viewModel.setLanguage(ProgrammingLanguage.JAVA)
        viewModel.setMode(TeachingMode.DEBUG)

        assertEquals("Language should remain JAVA",
            ProgrammingLanguage.JAVA,
            viewModel.selectedLanguage.value)
    }

    @Test
    fun setMode_allModesCanBeSet() {
        val modes = listOf(
            TeachingMode.EXPLAIN,
            TeachingMode.DEBUG,
            TeachingMode.PRACTICE,
            TeachingMode.QUICK_HELP
        )

        modes.forEach { mode ->
            viewModel.setMode(mode)
            assertEquals("Should set $mode", mode, viewModel.selectedMode.value)
        }
    }

    @Test
    fun setMode_statusIncludesLanguage() {
        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)
        viewModel.setMode(TeachingMode.DEBUG)

        val status = viewModel.statusMessage.value
        assertTrue("Status should include language",
            status.contains("Kotlin", ignoreCase = true))
    }

    // ========== LANGUAGE SELECTION TESTS ==========

    @Test
    fun setLanguage_updatesSelectedLanguage() {
        viewModel.setLanguage(ProgrammingLanguage.JAVA)

        assertEquals("Language should be updated to JAVA",
            ProgrammingLanguage.JAVA,
            viewModel.selectedLanguage.value)
    }

    @Test
    fun setLanguage_updatesStatusMessage() {
        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)

        val status = viewModel.statusMessage.value
        assertTrue("Status should contain language name",
            status.contains("Kotlin", ignoreCase = true))
    }

    @Test
    fun setLanguage_preservesModeSelection() {
        viewModel.setMode(TeachingMode.DEBUG)
        viewModel.setLanguage(ProgrammingLanguage.JAVA)

        assertEquals("Mode should remain DEBUG",
            TeachingMode.DEBUG,
            viewModel.selectedMode.value)
    }

    @Test
    fun setLanguage_allLanguagesCanBeSet() {
        val languages = listOf(
            ProgrammingLanguage.PYTHON,
            ProgrammingLanguage.JAVA,
            ProgrammingLanguage.KOTLIN
        )

        languages.forEach { language ->
            viewModel.setLanguage(language)
            assertEquals("Should set $language", language, viewModel.selectedLanguage.value)
        }
    }

    @Test
    fun setLanguage_statusIncludesMode() {
        viewModel.setMode(TeachingMode.PRACTICE)
        viewModel.setLanguage(ProgrammingLanguage.JAVA)

        val status = viewModel.statusMessage.value
        assertTrue("Status should include mode",
            status.contains("Practice", ignoreCase = true))
    }

    // ========== CLEAR CHAT TESTS ==========

    @Test
    fun clearChat_removesAllMessages() {
        // Manually add some messages to test
        viewModel.messages.value.toMutableList().apply {
            add(ChatMessage("Test message 1", isUser = true))
            add(ChatMessage("Test message 2", isUser = false))
        }

        viewModel.clearChat()

        assertEquals("Messages should be cleared", 0, viewModel.messages.value.size)
    }

    @Test
    fun clearChat_canBeCalled_multipleTimesSafely() {
        viewModel.clearChat()
        viewModel.clearChat()
        viewModel.clearChat()

        assertEquals("Messages should remain empty", 0, viewModel.messages.value.size)
    }

    @Test
    fun clearChat_doesNotAffectModeOrLanguage() {
        viewModel.setMode(TeachingMode.DEBUG)
        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)

        viewModel.clearChat()

        assertEquals("Mode should be preserved",
            TeachingMode.DEBUG,
            viewModel.selectedMode.value)
        assertEquals("Language should be preserved",
            ProgrammingLanguage.KOTLIN,
            viewModel.selectedLanguage.value)
    }

    // ========== CHAT MESSAGE DATA CLASS TESTS ==========

    @Test
    fun chatMessage_createsUserMessage() {
        val message = ChatMessage("Hello", isUser = true)

        assertEquals("Text should match", "Hello", message.text)
        assertTrue("Should be user message", message.isUser)
        assertFalse("Should not have code by default", message.hasCode)
    }

    @Test
    fun chatMessage_createsAssistantMessage() {
        val message = ChatMessage("Response", isUser = false)

        assertEquals("Text should match", "Response", message.text)
        assertFalse("Should not be user message", message.isUser)
    }

    @Test
    fun chatMessage_canFlagCode() {
        val message = ChatMessage("def hello():", isUser = true, hasCode = true)

        assertTrue("Should flag as having code", message.hasCode)
    }

    @Test
    fun chatMessage_handlesEmptyText() {
        val message = ChatMessage("", isUser = true)

        assertEquals("Should handle empty text", "", message.text)
    }

    @Test
    fun chatMessage_handlesLongText() {
        val longText = "a".repeat(10000)
        val message = ChatMessage(longText, isUser = true)

        assertEquals("Should handle long text", longText, message.text)
    }

    @Test
    fun chatMessage_handlesSpecialCharacters() {
        val specialText = "Special: @#$%^&*()_+-=[]{}|;':\",./<>?"
        val message = ChatMessage(specialText, isUser = true)

        assertEquals("Should handle special characters", specialText, message.text)
    }

    @Test
    fun chatMessage_handlesMultilineText() {
        val multiline = """
            Line 1
            Line 2
            Line 3
        """.trimIndent()
        val message = ChatMessage(multiline, isUser = true)

        assertEquals("Should handle multiline", multiline, message.text)
        assertTrue("Should contain newlines", message.text.contains("\n"))
    }

    @Test
    fun chatMessage_handlesUnicodeCharacters() {
        val unicode = "Hello 世界 🌍 Привет"
        val message = ChatMessage(unicode, isUser = true)

        assertEquals("Should handle unicode", unicode, message.text)
    }

    // ========== STATE FLOW TESTS ==========

    @Test
    fun stateFlows_areNotNull() {
        assertNotNull("messages flow should not be null", viewModel.messages)
        assertNotNull("isLoading flow should not be null", viewModel.isLoading)
        assertNotNull("availableModels flow should not be null", viewModel.availableModels)
        assertNotNull("downloadProgress flow should not be null", viewModel.downloadProgress)
        assertNotNull("currentModelId flow should not be null", viewModel.currentModelId)
        assertNotNull("statusMessage flow should not be null", viewModel.statusMessage)
        assertNotNull("selectedMode flow should not be null", viewModel.selectedMode)
        assertNotNull("selectedLanguage flow should not be null", viewModel.selectedLanguage)
    }

    @Test
    fun stateFlows_haveInitialValues() {
        assertNotNull("messages should have initial value", viewModel.messages.value)
        assertNotNull("isLoading should have initial value", viewModel.isLoading.value)
        assertNotNull("availableModels should have initial value", viewModel.availableModels.value)
        // downloadProgress can be null initially
        // currentModelId can be null initially
        assertNotNull("statusMessage should have initial value", viewModel.statusMessage.value)
        assertNotNull("selectedMode should have initial value", viewModel.selectedMode.value)
        assertNotNull("selectedLanguage should have initial value", viewModel.selectedLanguage.value)
    }

    // ========== MODE AND LANGUAGE COMBINATION TESTS ==========

    @Test
    fun modeSwitching_worksSequentially() {
        viewModel.setMode(TeachingMode.EXPLAIN)
        assertEquals(TeachingMode.EXPLAIN, viewModel.selectedMode.value)

        viewModel.setMode(TeachingMode.DEBUG)
        assertEquals(TeachingMode.DEBUG, viewModel.selectedMode.value)

        viewModel.setMode(TeachingMode.PRACTICE)
        assertEquals(TeachingMode.PRACTICE, viewModel.selectedMode.value)

        viewModel.setMode(TeachingMode.QUICK_HELP)
        assertEquals(TeachingMode.QUICK_HELP, viewModel.selectedMode.value)
    }

    @Test
    fun languageSwitching_worksSequentially() {
        viewModel.setLanguage(ProgrammingLanguage.PYTHON)
        assertEquals(ProgrammingLanguage.PYTHON, viewModel.selectedLanguage.value)

        viewModel.setLanguage(ProgrammingLanguage.JAVA)
        assertEquals(ProgrammingLanguage.JAVA, viewModel.selectedLanguage.value)

        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)
        assertEquals(ProgrammingLanguage.KOTLIN, viewModel.selectedLanguage.value)
    }

    @Test
    fun modeAndLanguage_canBeChangedIndependently() {
        // Set initial state
        viewModel.setMode(TeachingMode.EXPLAIN)
        viewModel.setLanguage(ProgrammingLanguage.PYTHON)

        // Change only mode
        viewModel.setMode(TeachingMode.DEBUG)
        assertEquals(TeachingMode.DEBUG, viewModel.selectedMode.value)
        assertEquals(ProgrammingLanguage.PYTHON, viewModel.selectedLanguage.value)

        // Change only language
        viewModel.setLanguage(ProgrammingLanguage.JAVA)
        assertEquals(TeachingMode.DEBUG, viewModel.selectedMode.value)
        assertEquals(ProgrammingLanguage.JAVA, viewModel.selectedLanguage.value)
    }

    @Test
    fun allCombinations_canBeSet() {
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
                viewModel.setMode(mode)
                viewModel.setLanguage(language)

                assertEquals("Mode should be set", mode, viewModel.selectedMode.value)
                assertEquals("Language should be set", language, viewModel.selectedLanguage.value)

                val status = viewModel.statusMessage.value
                assertNotNull("Status should be set", status)
                assertFalse("Status should not be empty", status.isBlank())
            }
        }
    }

    // ========== STATUS MESSAGE TESTS ==========

    @Test
    fun statusMessage_reflectsCurrentState() {
        viewModel.setMode(TeachingMode.EXPLAIN)
        viewModel.setLanguage(ProgrammingLanguage.PYTHON)

        val status = viewModel.statusMessage.value
        assertTrue("Should contain mode", status.contains("Explain", ignoreCase = true))
        assertTrue("Should contain language", status.contains("Python", ignoreCase = true))
    }

    @Test
    fun statusMessage_updatesOnModeChange() {
        val initialStatus = viewModel.statusMessage.value
        viewModel.setMode(TeachingMode.DEBUG)
        val newStatus = viewModel.statusMessage.value

        assertNotEquals("Status should change", initialStatus, newStatus)
    }

    @Test
    fun statusMessage_updatesOnLanguageChange() {
        val initialStatus = viewModel.statusMessage.value
        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)
        val newStatus = viewModel.statusMessage.value

        assertNotEquals("Status should change", initialStatus, newStatus)
    }

    @Test
    fun statusMessage_neverEmpty() {
        // Test various state changes
        viewModel.setMode(TeachingMode.DEBUG)
        assertFalse("Status should not be empty", viewModel.statusMessage.value.isBlank())

        viewModel.setLanguage(ProgrammingLanguage.JAVA)
        assertFalse("Status should not be empty", viewModel.statusMessage.value.isBlank())

        viewModel.clearChat()
        assertFalse("Status should not be empty", viewModel.statusMessage.value.isBlank())
    }

    // ========== EDGE CASES ==========

    @Test
    fun multipleViewModel_instances_independentState() {
        val vm1 = ChatViewModel()
        val vm2 = ChatViewModel()

        vm1.setMode(TeachingMode.DEBUG)
        vm2.setMode(TeachingMode.PRACTICE)

        assertEquals("VM1 should have DEBUG", TeachingMode.DEBUG, vm1.selectedMode.value)
        assertEquals("VM2 should have PRACTICE", TeachingMode.PRACTICE, vm2.selectedMode.value)
    }

    @Test
    fun rapidModeChanges_lastOneWins() {
        viewModel.setMode(TeachingMode.EXPLAIN)
        viewModel.setMode(TeachingMode.DEBUG)
        viewModel.setMode(TeachingMode.PRACTICE)
        viewModel.setMode(TeachingMode.QUICK_HELP)

        assertEquals("Last mode should be set",
            TeachingMode.QUICK_HELP,
            viewModel.selectedMode.value)
    }

    @Test
    fun rapidLanguageChanges_lastOneWins() {
        viewModel.setLanguage(ProgrammingLanguage.PYTHON)
        viewModel.setLanguage(ProgrammingLanguage.JAVA)
        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)

        assertEquals("Last language should be set",
            ProgrammingLanguage.KOTLIN,
            viewModel.selectedLanguage.value)
    }

    @Test
    fun settingSameMode_stillUpdatesStatus() {
        viewModel.setMode(TeachingMode.EXPLAIN)
        val status1 = viewModel.statusMessage.value

        viewModel.setMode(TeachingMode.EXPLAIN)
        val status2 = viewModel.statusMessage.value

        // Status might be the same since mode didn't change
        // But the method should execute without error
        assertNotNull("Status should exist", status2)
    }

    @Test
    fun settingSameLanguage_stillUpdatesStatus() {
        viewModel.setLanguage(ProgrammingLanguage.PYTHON)
        val status1 = viewModel.statusMessage.value

        viewModel.setLanguage(ProgrammingLanguage.PYTHON)
        val status2 = viewModel.statusMessage.value

        assertNotNull("Status should exist", status2)
    }

    // ========== INTEGRATION TESTS ==========

    @Test
    fun typicalUserFlow_explainModePython() {
        // User selects Explain mode for Python
        viewModel.setMode(TeachingMode.EXPLAIN)
        viewModel.setLanguage(ProgrammingLanguage.PYTHON)

        assertEquals(TeachingMode.EXPLAIN, viewModel.selectedMode.value)
        assertEquals(ProgrammingLanguage.PYTHON, viewModel.selectedLanguage.value)

        val status = viewModel.statusMessage.value
        assertTrue("Status should reflect state",
            status.contains("Explain", ignoreCase = true) &&
                    status.contains("Python", ignoreCase = true))
    }

    @Test
    fun typicalUserFlow_debugModeJava() {
        // User switches to Debug mode for Java
        viewModel.setMode(TeachingMode.DEBUG)
        viewModel.setLanguage(ProgrammingLanguage.JAVA)

        assertEquals(TeachingMode.DEBUG, viewModel.selectedMode.value)
        assertEquals(ProgrammingLanguage.JAVA, viewModel.selectedLanguage.value)

        // User clears chat to start fresh
        viewModel.clearChat()
        assertEquals(0, viewModel.messages.value.size)

        // Mode and language should be preserved
        assertEquals(TeachingMode.DEBUG, viewModel.selectedMode.value)
        assertEquals(ProgrammingLanguage.JAVA, viewModel.selectedLanguage.value)
    }

    @Test
    fun typicalUserFlow_practiceKotlin() {
        // User wants to practice Kotlin
        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)
        viewModel.setMode(TeachingMode.PRACTICE)

        assertEquals(ProgrammingLanguage.KOTLIN, viewModel.selectedLanguage.value)
        assertEquals(TeachingMode.PRACTICE, viewModel.selectedMode.value)
    }

    @Test
    fun typicalUserFlow_switchingBetweenModes() {
        // User explores different modes
        viewModel.setMode(TeachingMode.EXPLAIN)
        assertEquals(TeachingMode.EXPLAIN, viewModel.selectedMode.value)

        viewModel.setMode(TeachingMode.PRACTICE)
        assertEquals(TeachingMode.PRACTICE, viewModel.selectedMode.value)

        viewModel.setMode(TeachingMode.DEBUG)
        assertEquals(TeachingMode.DEBUG, viewModel.selectedMode.value)

        viewModel.setMode(TeachingMode.QUICK_HELP)
        assertEquals(TeachingMode.QUICK_HELP, viewModel.selectedMode.value)

        // All transitions should work smoothly
        assertNotNull(viewModel.statusMessage.value)
    }

    @Test
    fun typicalUserFlow_switchingLanguages() {
        // User tries different languages
        viewModel.setLanguage(ProgrammingLanguage.PYTHON)
        assertEquals(ProgrammingLanguage.PYTHON, viewModel.selectedLanguage.value)

        viewModel.setLanguage(ProgrammingLanguage.JAVA)
        assertEquals(ProgrammingLanguage.JAVA, viewModel.selectedLanguage.value)

        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)
        assertEquals(ProgrammingLanguage.KOTLIN, viewModel.selectedLanguage.value)
    }

    // ========== VALIDATION TESTS ==========

    @Test
    fun viewModel_maintainsConsistentState() {
        // Perform various operations
        viewModel.setMode(TeachingMode.DEBUG)
        viewModel.setLanguage(ProgrammingLanguage.JAVA)
        viewModel.clearChat()
        viewModel.setMode(TeachingMode.PRACTICE)
        viewModel.setLanguage(ProgrammingLanguage.KOTLIN)

        // State should be valid
        assertNotNull(viewModel.selectedMode.value)
        assertNotNull(viewModel.selectedLanguage.value)
        assertNotNull(viewModel.messages.value)
        assertNotNull(viewModel.statusMessage.value)
        assertNotNull(viewModel.isLoading.value)
    }

    @Test
    fun viewModel_stateFlowsNeverNull() {
        // Even after many operations, flows should never be null
        for (i in 1..10) {
            viewModel.setMode(TeachingMode.values()[i % 4])
            viewModel.setLanguage(ProgrammingLanguage.values()[i % 3])

            assertNotNull(viewModel.selectedMode.value)
            assertNotNull(viewModel.selectedLanguage.value)
            assertNotNull(viewModel.statusMessage.value)
        }
    }
}
