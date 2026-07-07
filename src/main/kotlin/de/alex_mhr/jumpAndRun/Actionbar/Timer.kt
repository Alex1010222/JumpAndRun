package de.alex_mhr.jumpAndRun.Actionbar

import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import java.util.UUID

object Timer {

    private val tasks = mutableMapOf<UUID, Int>()
    public val seconds = HashMap<UUID, Int>()
    val minutes = HashMap<UUID, Int>()

    fun startTimer(player: Player, plugin: JavaPlugin) {
        stopTimer(player) // falls schon einer läuft, erst stoppen
        seconds[player.uniqueId] = 0
        minutes[player.uniqueId] = 0
        val taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, Runnable {

            val newTime = (seconds[player.uniqueId] ?: 0) + 1

            if (newTime >= 60) {
                minutes[player.uniqueId] = (minutes[player.uniqueId] ?: 0) + 1
                seconds[player.uniqueId] = newTime - 60
            } else {
                seconds[player.uniqueId] = newTime
            }

            Bar(player)

        }, 20L, 20L)

        tasks[player.uniqueId] = taskId
    }

    fun stopTimer(player: Player): Int {
        tasks[player.uniqueId]?.let {
            Bukkit.getScheduler().cancelTask(it)
            tasks.remove(player.uniqueId)
        }
        return seconds[player.uniqueId] ?:0
    }
    fun getTime(player: Player): Int {
        return seconds[player.uniqueId] ?: 0
    }
}