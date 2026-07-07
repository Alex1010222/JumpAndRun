package de.alex_mhr.jumpAndRun.Actionbar

import de.alex_mhr.jumpAndRun.Actionbar.Timer.minutes
import de.alex_mhr.jumpAndRun.Actionbar.Timer.seconds
import de.alex_mhr.jumpAndRun.ItemFunktion.DruckplatteFunktion
import de.alex_mhr.jumpAndRun.ItemFunktion.Respawn
import net.md_5.bungee.api.ChatMessageType
import org.bukkit.entity.Player
import java.awt.TextComponent
import java.util.TimerTask

fun Bar(player: Player) {

    val sec = seconds[player.uniqueId] ?: 0
    val min = minutes[player.uniqueId] ?: 0

    val secFormatted = sec.toString().padStart(2, '0')

    val time = "$min:$secFormatted"

    val respawn = Respawn[player.uniqueId]
    if (respawn == null) {
        player.sendActionBar("$time Sekunde 0 Respawn")
    } else {
        player.sendActionBar("$time Sekunde $respawn Respawn")
    }
}