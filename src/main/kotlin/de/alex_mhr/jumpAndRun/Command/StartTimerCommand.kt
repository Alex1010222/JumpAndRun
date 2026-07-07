package de.alex_mhr.jumpAndRun.Command

import de.alex_mhr.jumpAndRun.Actionbar.Timer
import dev.jorel.commandapi.kotlindsl.commandTree
import dev.jorel.commandapi.kotlindsl.playerExecutor
import org.bukkit.plugin.java.JavaPlugin

fun StartTimerCommand(plugin : JavaPlugin) = commandTree("TimerStart") {
    playerExecutor { player, arguments ->
        Timer.startTimer(player, plugin)
    }
}