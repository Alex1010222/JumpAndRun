package de.alex_mhr.jumpAndRun.Command

import de.alex_mhr.jumpAndRun.Actionbar.Timer
import dev.jorel.commandapi.kotlindsl.commandTree
import dev.jorel.commandapi.kotlindsl.playerExecutor

fun StopTimerCommand() = commandTree("TimerStopp") {
    playerExecutor { player, arguments ->
        Timer.stopTimer(player)
    }
}