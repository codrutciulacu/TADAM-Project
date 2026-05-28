package com.codrut.personal.finalprojecttadam.viewmodel

import app.cash.turbine.test
import com.codrut.personal.finalprojecttadam.data.model.User
import com.codrut.personal.finalprojecttadam.data.repository.UserRepository
import com.codrut.personal.finalprojecttadam.ui.viewmodel.HomeViewModel
import com.codrut.personal.finalprojecttadam.util.MainDispatcherRule
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `uiState exposes user name from repository`() = runTest {
        val vm = HomeViewModel(FakeUserRepository(User(name = "Maria")))

        vm.uiState.test {
            val state = awaitItem()
            assertEquals("Maria", state.userName)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `uiState todayLabel is non-empty`() = runTest {
        val vm = HomeViewModel(FakeUserRepository(User(name = "Maria")))

        vm.uiState.test {
            val state = awaitItem()
            assertTrue("todayLabel should not be blank", state.todayLabel.isNotBlank())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `uiState reflects updated user name`() = runTest {
        val repo = MutableUserRepository(User(name = "Initial"))
        val vm = HomeViewModel(repo)

        vm.uiState.test {
            assertEquals("Initial", awaitItem().userName)

            repo.emit(User(name = "Updated"))
            assertEquals("Updated", awaitItem().userName)

            cancelAndIgnoreRemainingEvents()
        }
    }
}

// ── Fakes ────────────────────────────────────────────────────────────────────

private class FakeUserRepository(private val user: User) : UserRepository {
    override fun getUser(): Flow<User> = flowOf(user)
}

private class MutableUserRepository(initial: User) : UserRepository {
    private val flow = kotlinx.coroutines.flow.MutableStateFlow(initial)
    suspend fun emit(user: User) { flow.value = user }
    override fun getUser(): Flow<User> = flow
}
