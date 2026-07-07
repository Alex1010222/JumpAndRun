package de.alex_mhr.jumpAndRun

import de.alex_mhr.jumpAndRun.Command.StartCommand
import de.alex_mhr.jumpAndRun.Command.StartTimerCommand
import de.alex_mhr.jumpAndRun.Command.StopTimerCommand
import org.bukkit.plugin.java.JavaPlugin

class CommandManager {
    fun registerCommand(plugin : JavaPlugin) {
        StartCommand()
        StartTimerCommand(plugin)
        StopTimerCommand()
    }
}