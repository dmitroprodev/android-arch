package arch

import android.arch.lifecycle.LifecycleObserver
import android.arch.lifecycle.ViewModel

/**
 * Base ViewModel: a `state` SingleLiveEvent-free
 * holder for screen state, plus a way to post
 * one-shot events.
 *
 * 2017-alpha: no saved-state handling yet, this is
 * the skeleton we kept evolving through 2018.
 */
open class BaseViewModel : ViewModel() {

    /** Screen state; replace whole, do not mutate. */
    protected var state: ScreenState = ScreenState.Loading
        set(value) {
            field = value
            stateListeners.forEach { it(value) }
        }

    private val stateListeners =
        ArrayList<(ScreenState) -> Unit>()

    fun observeState(f: (ScreenState) -> Unit) {
        stateListeners.add(f)
        f(state)
    }

    fun removeStateObserver(f: (ScreenState) -> Unit) {
        stateListeners.remove(f)
    }
}

sealed class ScreenState {
object Loading : ScreenState()
    data class Ready(val data: Any) : ScreenState()
    data class Error(val message: String) : ScreenState()
}
