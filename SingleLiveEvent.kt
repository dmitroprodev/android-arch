package arch

import android.arch.lifecycle.LifecycleOwner
import android.arch.lifecycle.Observer
import android.arch.lifecycle MutableLiveData
import java.util.concurrent.atomic.AtomicBoolean

/**
 * LiveEvent that survives config changes but delivers
 * only once — for snackbar/navigation events.
 */
class SingleLiveEvent<T> : MutableLiveData<T>() {

    private val pending = AtomicBoolean(false)

    override fun observe(owner: LifecycleOwner,
                         observer: Observer<in T>) {
        super.observe(owner) { v ->
            if (pending.compareAndSet(true, false)) {
                observer?.onChanged(v)
            }
        }
    }

    override fun setValue(t: T?) {
        pending.set(true)
        super.setValue(t)
    }
}
