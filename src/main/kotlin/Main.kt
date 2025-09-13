import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {

    val coldFlow = flow {
        for(i in 1..10){
            emit(i)
            delay(1000)
        }
    }

    val hotFlow = MutableStateFlow(0)

    val emitFromHotFlow = launch {
        for(i in 1..10){
            hotFlow.emit(i)
            delay(1000)
        }
    }

    val coldFlowCollector1 = launch {
        delay(5000)
        coldFlow.collect {
            println("Cold flow 1 -> $it")
        }
    }

    val coldFlowCollector2 = launch {
        delay(3000)
        coldFlow.collect {
            println("Cold flow 2 -> $it")
        }
    }

    val hotFlowCollector1 = launch {
        delay(5000)
        hotFlow.collect {
            println("Hot flow 1-> $it")
        }
    }
    val hotFlowCollector2 = launch {
        delay(3000)
        hotFlow.collect {
            println("Hot flow 2-> $it")
        }
    }

    val checkDuration = launch {
        delay(20000)
    }

    checkDuration.join()
    emitFromHotFlow.cancel()
    coldFlowCollector1.cancel()
    coldFlowCollector2.cancel()
    hotFlowCollector1.cancel()
    hotFlowCollector2.cancel()

}