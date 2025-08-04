package viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.tictachabits.data.Habit
import com.example.tictachabits.data.HabitCategory
import com.example.tictachabits.data.Priority

class HabitViewModel : ViewModel() {

    private val _habits = MutableStateFlow(
        listOf(
            Habit(
                id = 1,
                name = "Beber 8 vasos de agua",
                icon = "💧",
                category = HabitCategory.HEALTH,
                priority = Priority.HIGH,
                streak = 3
            ),
            Habit(
                id = 2,
                name = "Meditar 10 minutos",
                icon = "🧘",
                category = HabitCategory.MINDFULNESS,
                priority = Priority.MEDIUM,
                streak = 7
            ),
            Habit(
                id = 3,
                name = "Hacer ejercicio",
                icon = "🏃",
                category = HabitCategory.EXERCISE,
                priority = Priority.HIGH,
                streak = 1
            ),
            Habit(
                id = 4,
                name = "Leer por 30 minutos",
                icon = "📚",
                category = HabitCategory.PRODUCTIVITY,
                priority = Priority.MEDIUM,
                streak = 5
            ),
            Habit(
                id = 5,
                name = "Escribir en diario",
                icon = "📝",
                category = HabitCategory.MINDFULNESS,
                priority = Priority.LOW,
                streak = 2
            ),
            Habit(
                id = 6,
                name = "Caminar 10,000 pasos",
                icon = "👟",
                category = HabitCategory.EXERCISE,
                priority = Priority.MEDIUM,
                streak = 4
            )
        )
    )

    val habits: StateFlow<List<Habit>> = _habits.asStateFlow()

    fun toggleHabit(id: Int) {
        val currentHabits = _habits.value.toMutableList()
        val index = currentHabits.indexOfFirst { it.id == id }

        if (index != -1) {
            val habit = currentHabits[index]
            val updatedHabit = habit.copy(
                done = !habit.done,
                streak = if (!habit.done) habit.streak + 1 else maxOf(0, habit.streak - 1)
            )
            currentHabits[index] = updatedHabit
            _habits.value = currentHabits
        }
    }

    fun addHabit(name: String, icon: String, category: HabitCategory, priority: Priority) {
        val currentHabits = _habits.value.toMutableList()
        val newHabit = Habit(
            id = (currentHabits.maxOfOrNull { it.id } ?: 0) + 1,
            name = name,
            icon = icon,
            category = category,
            priority = priority
        )
        currentHabits.add(newHabit)
        _habits.value = currentHabits
    }

    fun editHabit(id: Int, name: String, icon: String, category: HabitCategory, priority: Priority) {
        val currentHabits = _habits.value.toMutableList()
        val index = currentHabits.indexOfFirst { it.id == id }

        if (index != -1) {
            val habit = currentHabits[index]
            val updatedHabit = habit.copy(
                name = name,
                icon = icon,
                category = category,
                priority = priority
            )
            currentHabits[index] = updatedHabit
            _habits.value = currentHabits
        }
    }

    fun getHabitById(id: Int): Habit? {
        return _habits.value.find { it.id == id }
    }

    fun removeHabit(id: Int) {
        val currentHabits = _habits.value.toMutableList()
        currentHabits.removeAll { it.id == id }
        _habits.value = currentHabits
    }

    fun getCompletedHabitsCount(): Int {
        return habits.value.count { it.done }
    }

    fun getTotalHabitsCount(): Int {
        return habits.value.size
    }

    fun getCompletionPercentage(): Float {
        val total = getTotalHabitsCount()
        return if (total > 0) getCompletedHabitsCount().toFloat() / total else 0f
    }
}